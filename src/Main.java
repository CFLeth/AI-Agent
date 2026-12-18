void main() {
    BookCopy book = new BookCopy("The Hobbit");

    IO.println("New book, isBorrowed() = " + book.isBorrowed());
    IO.println("First borrow() = " + book.borrow());
    IO.println("isBorrowed() = " + book.isBorrowed());

    IO.println("Second borrow() = " + book.borrow());
    IO.println("isBorrowed() = " + book.isBorrowed());

    book.returnBook();
    IO.println("After returnBook(), isBorrowed() = " + book.isBorrowed());

    IO.println("Borrow after return = " + book.borrow());
    IO.println("isBorrowed() = " + book.isBorrowed());
}
