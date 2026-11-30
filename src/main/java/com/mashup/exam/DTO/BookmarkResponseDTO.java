
package com.mashup.exam.DTO;

import java.time.LocalDateTime;

public class BookmarkResponseDTO {

    private Long id;
    private String title;
    private String url;
    private LocalDateTime addedTime;

    // Default constructor
    public BookmarkResponseDTO() {
    }

    // Parameterized constructor
    public BookmarkResponseDTO(Long id, String title, String url,
                               LocalDateTime addedTime) {
        this.id = id;
        this.title = title;
        this.url = url;
        this.addedTime = addedTime;
    }

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter for title
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter for url
    public String getUrl() {
        return url;
    }

    // Setter for url
    public void setUrl(String url) {
        this.url = url;
    }

    // Getter for addedTime
    public LocalDateTime getAddedTime() {
        return addedTime;
    }

    // Setter for addedTime
    public void setAddedTime(LocalDateTime addedTime) {
        this.addedTime = addedTime;
    }
}
