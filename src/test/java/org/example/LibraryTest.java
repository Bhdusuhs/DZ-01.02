package org.example;

import org.example.Library;
import org.example.Book;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LibraryTest {

    private Library library;
    private Book book1;
    private Book book2;

    @BeforeMethod
    public void setUp() {
        library = new Library();
        book1 = new Book("Война и мир", "Толстой", "123456");
        book2 = new Book("Преступление и наказание", "Достоевский", "789012");
    }

    @Test
    public void testAddBook() {
        library.addBook(book1);
        // Проверяем, что книга была добавлена, пытаясь взять её
        boolean result = library.borrowBook("123456");
        Assert.assertTrue(result, "Книга должна быть успешно добавлена и доступна для взятия");
    }

    @Test
    public void testBorrowBookNotFound() {
        boolean result = library.borrowBook("999");
        Assert.assertFalse(result);
    }

    @Test
    public void testBorrowBookSuccessfully() {
        library.addBook(book1);
        boolean result = library.borrowBook("123456");
        Assert.assertTrue(result, "Книга должна быть успешно взята");
        
        // Проверяем, что книга больше недоступна
        boolean secondBorrow = library.borrowBook("123456");
        Assert.assertFalse(secondBorrow, "Книга не должна быть доступна для повторного взятия");
    }

    @Test
    public void testReturnBook() {
        library.addBook(book1);
        library.borrowBook("123456"); // Сначала берём книгу
        
        boolean result = library.returnBook("123456");
        Assert.assertTrue(result, "Книга должна быть успешно возвращена");
        
        // Проверяем, что книга снова доступна для взятия
        boolean canBorrowAgain = library.borrowBook("123456");
        Assert.assertTrue(canBorrowAgain, "После возврата книга должна быть снова доступна");
    }

    @Test
    public void testAddDuplicateBook() {
        library.addBook(book1);
        library.addBook(book1); // Пытаемся добавить ту же книгу
        
        // Проверяем, что книга всё ещё доступна (не была добавлена дважды)
        boolean result = library.borrowBook("123456");
        Assert.assertTrue(result, "Книга должна быть доступна только один раз");
        
        // После взятия книги, она не должна быть доступна снова
        boolean secondBorrow = library.borrowBook("123456");
        Assert.assertFalse(secondBorrow, "Книга не должна быть доступна для повторного взятия");
    }
}
