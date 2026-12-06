package com.example.homework13

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework13.databinding.BookCardContentBinding
import com.example.homework13.databinding.ItemBookBinding
import com.example.homework13.databinding.ItemBookExtendedBinding
import com.example.homework13.databinding.ItemHeaderBinding

class BooksAdapter(
    private val books: List<Book>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_BOOK = 1
        private const val TYPE_EXTENDED_BOOK = 2
    }

    private class HeaderHolder(binding: ItemHeaderBinding) :
        RecyclerView.ViewHolder(binding.root)

    private class BookHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    private class ExtendedBookHolder(val binding: ItemBookExtendedBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun getItemCount(): Int = books.size + 1

    override fun getItemViewType(position: Int): Int {
        if (position == 0) return TYPE_HEADER

        val book = books[position - 1]
        return if (book.description.isBlank()) TYPE_BOOK else TYPE_EXTENDED_BOOK
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
            TYPE_HEADER -> HeaderHolder(
                ItemHeaderBinding.inflate(inflater, parent, false)
            )
            TYPE_BOOK -> BookHolder(
                ItemBookBinding.inflate(inflater, parent, false)
            )
            TYPE_EXTENDED_BOOK -> ExtendedBookHolder(
                ItemBookExtendedBinding.inflate(inflater, parent, false)
            )
            else -> error("Неизвестный тип элемента: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is HeaderHolder) return

        val book = books[position - 1]
        when (holder) {
            is BookHolder -> bindBook(holder.binding.bookContent, book)

            is ExtendedBookHolder -> {
                bindBook(holder.binding.bookContent, book)
                holder.binding.bookDescription.text = book.description
            }
        }
    }

    private fun bindBook(binding: BookCardContentBinding, book: Book) {
        binding.bookTitle.text = book.title
        binding.bookAuthor.text = book.author
        binding.bookCover.setImageResource(book.coverResId)
        showFavorite(binding, book.isFavorite)

        binding.favoriteButton.setOnClickListener {
            book.isFavorite = !book.isFavorite
            showFavorite(binding, book.isFavorite)
        }
    }

    private fun showFavorite(binding: BookCardContentBinding, isFavorite: Boolean) {
        val button = binding.favoriteButton
        if (isFavorite) {
            button.setImageResource(android.R.drawable.btn_star_big_on)
            button.contentDescription = button.context.getString(R.string.remove_from_favorites)
        } else {
            button.setImageResource(android.R.drawable.btn_star_big_off)
            button.contentDescription = button.context.getString(R.string.add_to_favorites)
        }
    }
}