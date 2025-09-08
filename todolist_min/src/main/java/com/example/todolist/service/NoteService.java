package com.example.todolist.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.todolist.model.Note;

@Service
public class NoteService {

    private final Map<Long, Note> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Note> listAll() {
        return new ArrayList<>(storage.values());
    }

    public Note add(Note note) {
        long id = idGenerator.incrementAndGet();
        note.setId(id);
        storage.put(id, note);
        return note;
    }

    public void deleteById(long id) {
        Note removed = storage.remove(id);
        if (removed == null) {
            throw new NoSuchElementException("Note with id=" + id + " not found");
        }
    }

    public void update(Note note) {
        Long id = note.getId();
        if (id == null || !storage.containsKey(id)) {
            throw new NoSuchElementException("Note with id=" + id + " not found");
        }
        Note existing = storage.get(id);
        existing.setTitle(note.getTitle());
        existing.setContent(note.getContent());
        storage.put(id, existing);
    }

    public Note getById(long id) {
        Note note = storage.get(id);
        if (note == null) {
            throw new NoSuchElementException("Note with id=" + id + " not found");
        }
        return note;
    }
}
