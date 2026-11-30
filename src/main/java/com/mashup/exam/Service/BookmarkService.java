package com.mashup.exam.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mashup.exam.Model.Bookmark;
import com.mashup.exam.Model.User;
import com.mashup.exam.Repository.BookmarkingRepo;
import com.mashup.exam.Repository.UserRepo;

@Service
public class BookmarkService {

    private static final int MAX_BOOKMARKS = 5;
    private static final int PAGE_SIZE = 2;

    private final BookmarkingRepo bookmarkRepository;
    private final UserRepo userRepository;

    public BookmarkService(BookmarkingRepo bookmarkRepository, UserRepo userRepository) {
        this.bookmarkRepository = bookmarkRepository;
        this.userRepository = userRepository;
    }

    public User getUser(String username) {
        return userRepository.findByUsername(username).orElseThrow();
    }

    public boolean addBookmark(Bookmark bookmark, User user) {
        if (bookmarkRepository.countByUser(user) >= MAX_BOOKMARKS) {
            return false;
        }
        bookmark.setTitle(bookmark.getTitle().trim());
        bookmark.setUrl(bookmark.getUrl().trim());
        bookmark.setUser(user);
        bookmarkRepository.save(bookmark);
        return true;
    }

    public Page<Bookmark> getBookmarks(User user, String q, int page) {
        Pageable pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE,
                Sort.by("addedTime").descending());
        if (q == null || q.isBlank()) {
            return bookmarkRepository.findByUser(user, pageable);
        }
        return bookmarkRepository.search(user, q.trim(), pageable);
    }

    public Bookmark getBookmark(Long id, User user) {
        return bookmarkRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public void updateBookmark(Long id, Bookmark updated, User user) {
        Bookmark existing = getBookmark(id, user);
        existing.setTitle(updated.getTitle().trim());
        existing.setUrl(updated.getUrl().trim());
        bookmarkRepository.save(existing);
    }

    public void deleteBookmark(Long id, User user) {
        bookmarkRepository.delete(getBookmark(id, user));
    }
}