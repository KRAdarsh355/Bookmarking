
package com.mashup.exam.Controller;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mashup.exam.DTO.BookmarkRequestDTO;
import com.mashup.exam.DTO.BookmarkResponseDTO;
import com.mashup.exam.Model.Bookmark;
import com.mashup.exam.Model.User;
import com.mashup.exam.Service.BookmarkService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookmarks")
public class BookmarkRestController {

    private final BookmarkService bookmarkService;

    public BookmarkRestController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    // Convert Bookmark entity into Response DTO
    private BookmarkResponseDTO convertToDTO(Bookmark bookmark) {

        return new BookmarkResponseDTO(
            bookmark.getId(),
            bookmark.getTitle(),
            bookmark.getUrl(),
            bookmark.getAddedTime()
        );
    }

    // 1. ADD BOOKMARK
    @PostMapping
    public ResponseEntity<?> addBookmark(
            @Valid @RequestBody BookmarkRequestDTO request,
            Principal principal) {

        User user = bookmarkService.getUser(principal.getName());

        Bookmark bookmark = new Bookmark();
        bookmark.setTitle(request.getTitle());
        bookmark.setUrl(request.getUrl());

        boolean added = bookmarkService.addBookmark(bookmark, user);

        if (!added) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("You can only save up to 5 bookmarks.");
        }

        BookmarkResponseDTO response = convertToDTO(bookmark);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. GET ALL BOOKMARKS (WITH PAGINATION AND SEARCH)
    @GetMapping
    public ResponseEntity<Page<BookmarkResponseDTO>> getBookmarks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String q,
            Principal principal) {

        User user = bookmarkService.getUser(principal.getName());

        Page<BookmarkResponseDTO> bookmarks =
                bookmarkService.getBookmarks(user, q, page)
                        .map(this::convertToDTO);

        return ResponseEntity.ok(bookmarks);
    }

    // 3. GET A SINGLE BOOKMARK
    @GetMapping("/{id}")
    public ResponseEntity<BookmarkResponseDTO> getBookmark(
            @PathVariable Long id,
            Principal principal) {

        User user = bookmarkService.getUser(principal.getName());

        Bookmark bookmark = bookmarkService.getBookmark(id, user);

        return ResponseEntity.ok(convertToDTO(bookmark));
    }

    // 4. UPDATE BOOKMARK
    @PutMapping("/{id}")
    public ResponseEntity<BookmarkResponseDTO> updateBookmark(
            @PathVariable Long id,
            @Valid @RequestBody BookmarkRequestDTO request,
            Principal principal) {

        User user = bookmarkService.getUser(principal.getName());

        Bookmark updated = new Bookmark();
        updated.setTitle(request.getTitle());
        updated.setUrl(request.getUrl());

        bookmarkService.updateBookmark(id, updated, user);

        Bookmark savedBookmark = bookmarkService.getBookmark(id, user);

        return ResponseEntity.ok(convertToDTO(savedBookmark));
    }

    // 5. DELETE BOOKMARK
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookmark(
            @PathVariable Long id,
            Principal principal) {

        User user = bookmarkService.getUser(principal.getName());

        bookmarkService.deleteBookmark(id, user);

        return ResponseEntity.noContent().build();
    }
}
