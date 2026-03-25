package com.example.bookfinder

import android.content.Intent
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class BookAdapter(private val bookList: List<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.bookTitle)
        val author: TextView = view.findViewById(R.id.bookAuthor)
        val image: ImageView = view.findViewById(R.id.bookImage)
        val favButton: ImageButton = view.findViewById(R.id.favButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = bookList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val book = bookList[position]

        // 📄 Set text
        holder.title.text = book.title
        holder.author.text = book.author

        // 📷 Load image safely
        Glide.with(holder.itemView.context)
            .load(book.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(holder.image)

        // ⭐ Favorite toggle UI
        holder.favButton.setImageResource(
            if (book.isFavorite)
                android.R.drawable.btn_star_big_on
            else
                android.R.drawable.btn_star_big_off
        )

        // ⭐ Toggle click
        holder.favButton.setOnClickListener {
            book.isFavorite = !book.isFavorite
            notifyItemChanged(holder.adapterPosition)
        }

        // 📄 Open details page (UPDATED WITH DESCRIPTION)
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context

            val intent = Intent(context, BookDetailsActivity::class.java)
            intent.putExtra("title", book.title)
            intent.putExtra("author", book.author)
            intent.putExtra("image", book.imageUrl)
            intent.putExtra("description", book.description) // ✅ NEW

            context.startActivity(intent)
        }
    }
}