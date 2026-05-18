package org.example;

import org.example.entity.Book;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        AuthorHelper ah = new AuthorHelper();
        String[] names = {"Pushkin", "Lermontov", "Shevchenko"};

        for (String name : names) {
            Author author = new Author();
            author.setName(name);
            ah.addAuthor(author);
        }

        Author author = new Author();
        author.setName("Mazepa");
        ah.addAuthor(author);

        List<Author> authorList = ah.getAuthorList();

        for (Author a : authorList) {
            System.out.println(a.getId() + " " + a.getName());
        }

        Author a = ah.getAuthorById(3);
        System.out.println(a.getName());

        BookHelper bh = new BookHelper();
        Book book1 = new Book();
        book1.setName("Kateryna");
        book1.setAuthor_id(3);
        bh.addBook(book1);

        Book book2 = new Book();
        book2.setName("Borodyno");
        book2.setAuthor_id(2);
        bh.addBook(book2);

        Book book3 = new Book();
        book3.setName("Evheniy Onegin");
        book3.setAuthor_id(1);
        bh.addBook(book3);

        List<Book> bookList = bh.getBookList();
        for (Book b : bookList){
            System.out.println(b.getId() + " " + b.getName() + " " + b.getAuthor_id());
        }
        Book b = bh.getBookById(2);
        System.out.println(b.getName());
    }
}