package com.spring.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.spring.entity.Bookmark;
import com.spring.service.BookmarkService;

@RestController
@RequestMapping("/api/bookmarks")
@CrossOrigin(origins = "http://localhost:3000")
public class BookmarkController {

    @Autowired
    private BookmarkService service;

    @GetMapping
    public List<Bookmark> getAll() {
        return service.getAllBookmarks();
    }

    @PostMapping
    public Bookmark create(@RequestBody Bookmark bookmark) {
        return service.saveBookmark(bookmark);
    }

    @PutMapping("/{id}")
    public Bookmark update(@PathVariable Long id, @RequestBody Bookmark bookmark) {
        return service.updateBookmark(id, bookmark);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteBookmark(id);
    }
}
