package com.example.esa120232196;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insertNote(NoteEntity note);

    @Query("SELECT * FROM notes ORDER BY id DESC")
    List<NoteEntity> getAllNotes();

    @Query("SELECT * FROM notes WHERE title LIKE '%' || :query || '%' ORDER BY id DESC")
    List<NoteEntity> searchNotes(String query);
}