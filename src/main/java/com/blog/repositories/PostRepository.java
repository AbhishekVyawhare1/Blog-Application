package com.blog.repositories;

import com.blog.entities.Category;
import com.blog.entities.Post;
import com.blog.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Integer> {


    Page<Post> findByCategory(Category category, PageRequest pageRequest);

    Page<Post> findByUser(User user, PageRequest pageRequest);

    List<Post> findByTitleContaining(String category);
}
