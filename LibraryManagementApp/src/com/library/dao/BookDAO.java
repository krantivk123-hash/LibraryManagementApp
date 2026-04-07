package com.library.dao;

import java.util.*;
import com.library.model.Book;

public class BookDAO {
    private List<Book> books = new ArrayList<>();
    public void add(Book b){ books.add(b); }
    public List<Book> getAll(){ return books; }
}
