package com.mashup.exam.Controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.mashup.exam.Model.Bookmark;
import com.mashup.exam.Model.User;
import com.mashup.exam.Service.BookmarkService;

import jakarta.validation.Valid;

@Controller
public class BookmarkingController {

    private final BookmarkService bookmarkService;

    public BookmarkingController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/bookmarks";
    }

    @GetMapping("/bookmarks")
    public String listBookmarks(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(required = false) String q,
                                Principal principal, Model model) {
        User user = bookmarkService.getUser(principal.getName());
        model.addAttribute("bookmarks", bookmarkService.getBookmarks(user, q, page));
        model.addAttribute("q", q);
        return "bookmarks";
    }

    @GetMapping("/bookmarks/new")
    public String showAddForm(Model model) {
        model.addAttribute("bookmark", new Bookmark());
        return "add-bookmark";
    }

    @PostMapping("/bookmarks")
    public String addBookmark(@Valid @ModelAttribute("bookmark") Bookmark bookmark,
                              BindingResult result,
                              Principal principal, Model model) {
        if (result.hasErrors()) {
            return "add-bookmark";
        }

        bookmark.setId(null);   // never trust an id sent from the form
        User user = bookmarkService.getUser(principal.getName());

        if (!bookmarkService.addBookmark(bookmark, user)) {
            model.addAttribute("error", "You can only save up to 5 bookmarks.");
            return "add-bookmark";
        }
        return "redirect:/bookmarks";
    }

    @GetMapping("/bookmarks/{id}/edit")
    public String showEditForm(@PathVariable Long id,
                               Principal principal, Model model) {
        User user = bookmarkService.getUser(principal.getName());
        model.addAttribute("bookmark", bookmarkService.getBookmark(id, user));
        return "edit-bookmark";
    }

    @PostMapping("/bookmarks/{id}/edit")
    public String updateBookmark(@PathVariable Long id,
                                 @Valid @ModelAttribute("bookmark") Bookmark bookmark,
                                 BindingResult result,
                                 Principal principal) {
        if (result.hasErrors()) {
            bookmark.setId(id);   
            return "edit-bookmark";
        }
        User user = bookmarkService.getUser(principal.getName());
        bookmarkService.updateBookmark(id, bookmark, user);
        return "redirect:/bookmarks";
    }

    @PostMapping("/bookmarks/{id}/delete")
    public String deleteBookmark(@PathVariable Long id, Principal principal) {
        User user = bookmarkService.getUser(principal.getName());
        bookmarkService.deleteBookmark(id, user);
        return "redirect:/bookmarks";
    }
}