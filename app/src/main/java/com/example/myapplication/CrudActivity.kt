package com.example.myapplication

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.ComponentActivity

class CrudActivity : ComponentActivity() {

    private lateinit var db: PersonDbHelper
    private lateinit var firstName: EditText
    private lateinit var lastName: EditText
    private lateinit var phoneNumber: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button
    private lateinit var adapter: PersonAdapter
    private val people = mutableListOf<Person>()
    private var editingId: Long? = null
    private var deleteDialog: android.app.AlertDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crud)
        PageNav.bind(this, PageNav.CONTACTS)

        db = PersonDbHelper(this)
        firstName = findViewById(R.id.firstName)
        lastName = findViewById(R.id.lastName)
        phoneNumber = findViewById(R.id.phoneNumber)
        btnSave = findViewById(R.id.btnSavePerson)
        btnCancel = findViewById(R.id.btnCancelEdit)
        val listView = findViewById<ListView>(R.id.personList)
        listView.emptyView = findViewById(R.id.emptyContacts)

        val savedId = savedInstanceState?.getLong(STATE_EDITING_ID, NO_ID) ?: NO_ID
        editingId = savedId.takeIf { it != NO_ID }

        people.addAll(db.getAll())
        if (editingId != null && people.none { it.id == editingId }) {
            editingId = null
        }
        adapter = PersonAdapter(people, ::startEdit, ::confirmDelete)
        listView.adapter = adapter

        btnSave.setOnClickListener { savePerson() }
        btnCancel.setOnClickListener {
            clearForm()
            hideKeyboard()
        }
        phoneNumber.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                savePerson()
                true
            } else {
                false
            }
        }
        updateSaveButton()
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        updateSaveButton()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putLong(STATE_EDITING_ID, editingId ?: NO_ID)
    }

    override fun onDestroy() {
        deleteDialog?.dismiss()
        deleteDialog = null
        if (::db.isInitialized) {
            db.close()
        }
        super.onDestroy()
    }

    private fun savePerson() {
        val rawFirst = firstName.text.toString()
        val rawLast = lastName.text.toString()
        val rawPhone = phoneNumber.text.toString()
        val error = PersonInput.errorFor(rawFirst, rawLast, rawPhone)
        if (error != null) {
            val message = when (error) {
                PersonInputError.REQUIRED -> R.string.error_required
                PersonInputError.NAME_TOO_LONG -> R.string.error_name_too_long
                PersonInputError.PHONE_INVALID -> R.string.error_phone_invalid
            }
            toast(message)
            return
        }

        val fields = PersonInput.fields(rawFirst, rawLast, rawPhone)
        val currentId = editingId
        if (currentId == null) {
            if (db.insert(fields) == -1L) {
                toast(R.string.error_save)
                return
            }
            toast(R.string.contact_saved)
        } else {
            if (db.update(currentId, fields) == 0) {
                toast(R.string.error_missing_contact)
                clearForm()
                reload()
                return
            }
            toast(R.string.contact_updated)
        }
        clearForm()
        hideKeyboard()
        reload()
    }

    private fun startEdit(person: Person) {
        editingId = person.id
        firstName.setText(person.firstName)
        lastName.setText(person.lastName)
        phoneNumber.setText(person.phoneNumber)
        updateSaveButton()
        firstName.requestFocus()
        firstName.setSelection(firstName.text.length)
    }

    private fun confirmDelete(person: Person) {
        if (isFinishing) return
        deleteDialog?.dismiss()
        deleteDialog = android.app.AlertDialog.Builder(this)
            .setTitle(R.string.delete_title)
            .setMessage(getString(R.string.delete_message, "${person.firstName} ${person.lastName}"))
            .setPositiveButton(R.string.action_delete) { _, _ ->
                db.delete(person.id)
                if (editingId == person.id) {
                    clearForm()
                }
                reload()
                toast(R.string.contact_deleted)
            }
            .setNegativeButton(R.string.action_cancel, null)
            .create()
        deleteDialog?.show()
    }

    private fun clearForm() {
        editingId = null
        firstName.text.clear()
        lastName.text.clear()
        phoneNumber.text.clear()
        updateSaveButton()
    }

    private fun updateSaveButton() {
        val editing = editingId != null
        btnSave.setText(if (editing) R.string.action_update else R.string.action_save)
        btnCancel.visibility = if (editing) android.view.View.VISIBLE else android.view.View.GONE
    }

    private fun reload() {
        people.clear()
        people.addAll(db.getAll())
        adapter.notifyDataSetChanged()
    }

    private fun hideKeyboard() {
        val token = currentFocus?.windowToken ?: phoneNumber.windowToken
        val imm = getSystemService(InputMethodManager::class.java)
        imm?.hideSoftInputFromWindow(token, 0)
    }

    private fun toast(messageRes: Int) {
        Toast.makeText(this, messageRes, Toast.LENGTH_SHORT).show()
    }

    companion object {
        private const val STATE_EDITING_ID = "editing_id"
        private const val NO_ID = -1L
    }
}
