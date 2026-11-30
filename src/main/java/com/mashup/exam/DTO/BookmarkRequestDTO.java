
package com.mashup.exam.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class BookmarkRequestDTO {

    @NotBlank(message = "Title is required.")
    @Size(max = 255, message = "Title must be 255 characters or fewer.")
    private String title;

    @NotBlank(message = "URL is required.")
    @Size(max = 255, message = "URL must be 255 characters or fewer.")
    @Pattern(
        regexp = "(?i)^https?://\\S+$",
        message = "URL must start with http:// or https:// and contain no spaces."
    )
    private String url;

    public BookmarkRequestDTO() {
    }

    public BookmarkRequestDTO(String title, String url) {
        this.title = title;
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
