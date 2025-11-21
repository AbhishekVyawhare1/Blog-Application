package com.blog.services;

import com.blog.entities.Post;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;

import java.util.List;

public interface PostService {

    //create
    PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);

    // get
    PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortBy,String sortDic);

    //get Single Post By Id
    PostDto getPostById(Integer postId);

    //update
    PostDto updatePost(PostDto postDto, Integer postId);

    //delete
    void deletePost(Integer postId);

    //get All Post By userId
    PostResponse getPostsByUserId(Integer userId, Integer pageNumber, Integer pageSize);

    //get All Post By categoryId
    PostResponse getPostsByCategoryId(Integer categoryId, Integer pageNumber, Integer pageSize);

    //searchPost
    List<PostDto> searchPost(String keyword);
}
