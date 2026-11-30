package com.mashup.exam.Repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mashup.exam.Model.Bookmark;
import com.mashup.exam.Model.User;

public interface BookmarkingRepo extends JpaRepository<Bookmark, Long> {

    long countByUser(User user);

    Page<Bookmark> findByUser(User user, Pageable pageable);

    Optional<Bookmark> findByIdAndUser(Long id, User user);

    @Query("""
        SELECT b FROM Bookmark b
        WHERE b.user = :user
          AND (LOWER(b.title) LIKE LOWER(CONCAT('%', :q, '%'))
            OR LOWER(b.url)   LIKE LOWER(CONCAT('%', :q, '%')))
        """)
    Page<Bookmark> search(@Param("user") User user,
                          @Param("q") String q,
                          Pageable pageable);
}