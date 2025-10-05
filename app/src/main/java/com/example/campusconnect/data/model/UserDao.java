package com.example.campusconnect.data.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UserDao {

    @Insert
    void insert(com.google.firebase.firestore.auth.User user);

    @Query("SELECT * FROM user_table WHERE email = :email LIMIT 1")
    com.google.firebase.firestore.auth.User getUserByEmail(String email);

    @Query("SELECT * FROM user_table WHERE email = :email AND password = :password LIMIT 1")
    com.google.firebase.firestore.auth.User login(String email, String password);

    @Query("DELETE FROM user_table")
    void deleteAll();
}
