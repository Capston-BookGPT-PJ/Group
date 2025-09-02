package com.example.meltingbooks.network.book;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface BookApi {
    @GET("/api/books")
    Call<List<Book>> getAllBooks();

    @GET("/api/books/search")
    Call<List<Book>> searchBooks(@Query("keyword") String keyword);
}
