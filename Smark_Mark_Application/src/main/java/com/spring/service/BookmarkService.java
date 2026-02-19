package com.spring.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.spring.entity.Bookmark;
import com.spring.repository.BookmarkRepository;

@Service
public class BookmarkService {

    @Autowired
    private BookmarkRepository repository;

    public List<Bookmark> getAllBookmarks() {
        return repository.findAll();
    }

    public Bookmark saveBookmark(Bookmark bookmark) {
        return repository.save(bookmark);
    }

    public Bookmark updateBookmark(Long id, Bookmark bookmark) {
        bookmark.setId(id);
        return repository.save(bookmark);
    }

    public void deleteBookmark(Long id) {
        repository.deleteById(id);
    }
}
