package com.example.alumni_network.bottomfragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.alumni_network.R
import java.text.SimpleDateFormat
import java.util.Locale

class HistoryAdapter(private val historyList: List<HistoryItem>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    inner class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val networkNameText: TextView = itemView.findViewById(R.id.networkNameText)
        val joinedAtText: TextView = itemView.findViewById(R.id.joinedAtText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = historyList[position]
        holder.networkNameText.text = "Joined ${item.networkName}"

        item.joinedAt?.let {
            val formatted = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                .format(it.toDate())
            holder.joinedAtText.text = "at $formatted"
        } ?: run {
            holder.joinedAtText.text = "at unknown time"
        }
    }

    override fun getItemCount() = historyList.size
}
