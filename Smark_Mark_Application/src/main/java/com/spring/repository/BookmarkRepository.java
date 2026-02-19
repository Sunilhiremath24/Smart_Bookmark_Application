package com.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.entity.Bookmark;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long>{

}
