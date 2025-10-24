package com.example.meditrackappv100.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.meditrackappv100.R
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.meditrackappv100.entity.medico
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class ListaAdapter (var lisMedico : List<medico>) : RecyclerView.Adapter<ListaAdapter.HistorialViewHolder>() {

    private var onItemClickListener : ((medico) -> Unit)? = null

    fun setOnItemClickListener(listener : (medico) -> Unit) {
        onItemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistorialViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_listado, parent, false)
        return HistorialViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistorialViewHolder, position: Int) {
        val registro = lisMedico[position]

        holder.nombre.text = registro.nombreCompleto
        holder.edad.text = "Edad: ${registro.edad}"
        holder.altura.text = "Altura: ${registro.alturaM} m"
        holder.presion.text = "Presión: ${registro.presionArterial}"
        holder.comentario.text = registro.comentario

        // HORA ACTUAL
        val fechaFormatter = SimpleDateFormat("dd/MM/yyyy", Locale("es", "PE"))
        val horaFormatter = SimpleDateFormat("HH:mm", Locale("es", "PE"))
        fechaFormatter.timeZone = TimeZone.getTimeZone("America/Lima")
        horaFormatter.timeZone = TimeZone.getTimeZone("America/Lima")

        val fechaFormateada = fechaFormatter.format(Date(registro.fechaRegistro))
        val horaFormateada = horaFormatter.format(Date(registro.fechaRegistro))

        holder.fecha.text = fechaFormateada
        holder.hora.text = horaFormateada

        holder.itemView.setOnClickListener {
            onItemClickListener?.invoke(registro)
        }
    }

    override fun getItemCount(): Int {
        return lisMedico.size
    }

    inner class HistorialViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView) {

        var fecha : TextView = itemView.findViewById(R.id.tvFecha_Registro)
        var hora : TextView = itemView.findViewById(R.id.tvHora_Registro)
        var nombre : TextView = itemView.findViewById(R.id.tvPaciente)
        var edad : TextView = itemView.findViewById(R.id.tvEdad)
        var altura : TextView = itemView.findViewById(R.id.tvAltura)
        var presion : TextView = itemView.findViewById(R.id.tvPresion)
        var comentario : TextView = itemView.findViewById(R.id.tvComentario)
    }
}