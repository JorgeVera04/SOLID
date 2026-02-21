package edu.itvo.library
import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
class LibrarySystem(
    private val library: Library
) {
    private val MAX_LOANS = 3
    @RequiresApi(Build.VERSION_CODES.O)
    fun borrowBook(user: User, book: Book) {
        val activeLoans = library.getLoans().filter { it.isActive() }
        // El libro ya está prestado
        if (activeLoans.any { it.book == book }) {
            error("Book $book already loaned")
        }
        // El usuario alcanzó el límite
        val userActiveLoanCount =
            activeLoans.count { it.user == user }
        if (userActiveLoanCount >= MAX_LOANS) {
            error("User ${user.name} reached loan limit")
        }
        library.addLoan(
            Loan(
                book = book,
                user = user,
                loanDate = LocalDate.now(),
                returnDate = null
            )) } }