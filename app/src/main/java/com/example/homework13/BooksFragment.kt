package com.example.homework13

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework13.databinding.FragmentBooksBinding

class BooksFragment : Fragment() {

    private var _binding: FragmentBooksBinding? = null
    private val binding get() = requireNotNull(_binding)

    private var nextBookNumber = 1

    private val books = mutableListOf(
        Book(
            "Мастер и Маргарита",
            "Михаил Булгаков",
            R.drawable.ic_book_cover,
            "В Москве появляется загадочный профессор Воланд со своей свитой."
        ),
        Book("Капитанская дочка", "Александр Пушкин", R.drawable.ic_book_cover),
        Book(
            "Алые паруса",
            "Александр Грин",
            R.drawable.ic_book_cover,
            "Ассоль с детства верит, что однажды за ней придёт корабль с алыми парусами."
        ),
        Book("Детство", "Максим Горький", R.drawable.ic_book_cover),
        Book("Ревизор", "Николай Гоголь", R.drawable.ic_book_cover),
        Book(
            "Белый Клык",
            "Джек Лондон",
            R.drawable.ic_book_cover,
            "Волчонок растёт на Севере и постепенно учится доверять человеку."
        ),
        Book("Дубровский", "Александр Пушкин", R.drawable.ic_book_cover),
        Book("Каштанка", "Антон Чехов", R.drawable.ic_book_cover)
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBooksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = BooksAdapter(books)
        binding.booksList.layoutManager = LinearLayoutManager(requireContext())
        binding.booksList.adapter = adapter

        binding.addBookButton.setOnClickListener {
            val book = Book(
                "Новая книга №$nextBookNumber",
                "Автор не указан",
                R.drawable.ic_book_cover
            )
            books.add(book)
            nextBookNumber++

            val position = adapter.itemCount - 1
            adapter.notifyItemInserted(position)
            binding.booksList.smoothScrollToPosition(position)
        }
    }

    override fun onDestroyView() {
        binding.booksList.adapter = null
        super.onDestroyView()
        _binding = null
    }
}