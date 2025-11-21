package com.blog.services.impl;

import com.blog.entities.Category;
import com.blog.entities.Post;
import com.blog.entities.User;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;
import com.blog.repositories.CategoryRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import com.blog.services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {
        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("No userId Found for this Request"));
        Category category = this.categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("No CategoryId found for this Request"));
        Post post = this.modelMapper.map(postDto, Post.class);
        post.setImageName("default.png");
        post.setAddDate(new Date());
        post.setUser(user);
        post.setCategory(category);
        Post save = this.postRepository.save(post);
        PostDto map = this.modelMapper.map(save, PostDto.class);
        return map;
    }

    @Override
    public PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortBy, String sortDic) {

        Sort sort = sortDic.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();

        Pageable p = PageRequest.of(pageNumber,pageSize, sort);
        Page<Post> pagePost = this.postRepository.findAll(p);
        List<Post> content = pagePost.getContent();
        List<PostDto> list = content.stream().map(post -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());

        PostResponse postResponse = new PostResponse();
        postResponse.setContent(list);
        postResponse.setPageNumber(pagePost.getNumber());
        postResponse.setPageSize(pagePost.getSize());
        postResponse.setTotalElements(pagePost.getTotalElements());
        postResponse.setTotalPages(pagePost.getTotalPages());
        postResponse.setLastPage(pagePost.isLast());
        return postResponse;
    }

    @Override
    public PostDto getPostById(Integer postId) {
        Post post = this.postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Given PostId Not Found for Request"));
        PostDto map = this.modelMapper.map(post, PostDto.class);
        return map;
    }

    @Override
    public PostDto updatePost(PostDto postDto, Integer postId) {
        Post post = this.postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("PostId Not Found For above given Request!!!!!!!"));
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post.setImageName(postDto.getImageName());
        Post updatedPost = this.postRepository.save(post);
        return this.modelMapper.map(updatedPost, PostDto.class);
    }

    @Override
    public void deletePost(Integer postId) {
        Post post = this.postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post Not Found For Request!!!!!!"));
        this.postRepository.delete(post);
    }

    @Override
    public PostResponse getPostsByUserId(Integer userId, Integer pageNumber, Integer pageSize) {
        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("userId Not found for this request!!!!!"));
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Post> postPage = this.postRepository.findByUser(user, pageRequest);
        List<Post> content = postPage.getContent();
        List<PostDto> collect = content.stream().map(post -> this.modelMapper.map(post, PostDto.class)).collect(Collectors.toList());


        PostResponse p = new PostResponse();
        p.setContent(collect);
        p.setPageNumber(postPage.getNumber());
        p.setPageSize(postPage.getSize());
        p.setTotalElements(postPage.getTotalElements());
        p.setTotalPages(postPage.getTotalPages());
        p.setLastPage(postPage.isLast());
        return p;
    }


    @Override
    public PostResponse getPostsByCategoryId(Integer categoryId, Integer pageNumber, Integer pageSize) {
        
        Category category = this.categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Given CategoryId not found!!!!!"));
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Post> postPage = this.postRepository.findByCategory(category,pageRequest);
        List<Post> content = postPage.getContent();
        List<PostDto> collect = content.stream()
                .map(post -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());

        PostResponse p = new PostResponse();
        p.setContent(collect);
        p.setPageNumber(postPage.getNumber());
        p.setPageSize(postPage.getSize());
        p.setTotalElements(postPage.getTotalElements());
        p.setTotalPages(postPage.getTotalPages());
        p.setLastPage(postPage.isLast());
        return p;
    }

    @Override
    public List<PostDto> searchPost(String keyword) {
        List<Post> posts = this.postRepository.findByTitleContaining(keyword);
        if (posts.isEmpty()) {
            throw new ResourceNotFoundException("No posts found with keyword: " + keyword);
        }

        return posts.stream()
                .map(post -> this.modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
    }
}
