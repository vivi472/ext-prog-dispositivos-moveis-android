package com.vlv.gestor.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.vlv.gestor.Client
import com.vlv.gestor.R

class ClientsAdapter(private val clients: List<Client>) :
        RecyclerView.Adapter<ClientsAdapter.ClientViewHolder>() {

    class ClientViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textName: TextView = itemView.findViewById(R.id.textClientName)
        val textEmail: TextView = itemView.findViewById(R.id.textClientEmail)
        val textPhone: TextView = itemView.findViewById(R.id.textClientPhone)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflater(R.layout.item_client, parent, false)
        return ClientViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClientViewHolder, position: Int) {
        val Client = clients[position]
        holder.textName.text = Client.name
        holder.textEmail.text = Client.email
        holder.textPhone.text = Client.phone
    }

    override fun getItemCount() = clients.size
}
