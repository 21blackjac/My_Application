package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView

class PersonAdapter(
    private val people: List<Person>,
    private val onEdit: (Person) -> Unit,
    private val onDelete: (Person) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = people.size

    override fun getItem(position: Int): Any = people[position]

    override fun getItemId(position: Int): Long = people[position].id

    override fun hasStableIds(): Boolean = true

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_person, parent, false)
        val holder = (view.tag as? Holder) ?: Holder(view).also { view.tag = it }
        val person = people[position]
        holder.name.text = "${person.firstName} ${person.lastName}"
        holder.phone.text = person.phoneNumber
        holder.edit.setOnClickListener { onEdit(person) }
        holder.delete.setOnClickListener { onDelete(person) }
        return view
    }

    private class Holder(view: View) {
        val name: TextView = view.findViewById(R.id.personName)
        val phone: TextView = view.findViewById(R.id.personPhone)
        val edit: Button = view.findViewById(R.id.btnEditPerson)
        val delete: Button = view.findViewById(R.id.btnDeletePerson)
    }
}
