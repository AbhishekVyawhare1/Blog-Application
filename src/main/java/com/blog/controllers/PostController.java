package com.blog.controllers;

import com.blog.config.AppConstants;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;
import com.blog.services.FileService;
import com.blog.services.PostService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private FileService fileService;

    @Value("${project.image}")
    private String path;


    @PostMapping("/user/{userId}/{categoryId}/posts")
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto, @PathVariable Integer userId, @PathVariable Integer categoryId) {
        PostDto saved = this.postService.createPost(postDto, userId, categoryId);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PostMapping("/post/image/upload/{postId}")
    public ResponseEntity<PostDto> uploadImage(@RequestParam("image") MultipartFile file, @PathVariable Integer postId) throws IOException {
        PostDto postDto = this.postService.getPostById(postId);
        String fileName = this.fileService.uploadImage(path, file);
        postDto.setImageName(fileName);
        PostDto updatePost = this.postService.updatePost(postDto, postId);
        return new ResponseEntity<>(updatePost,HttpStatus.OK);
    }

    @GetMapping("/getAll")
    public ResponseEntity <PostResponse> getAllPosts(
            @RequestParam(value = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER ,required = false)Integer pageNumber ,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE ,required = false)Integer pageSize,
            @RequestParam(value = "sortBy",defaultValue = AppConstants.SORT_BY ,required = false)String sortBy,
            @RequestParam(value = "sortDic", defaultValue = AppConstants.SORT_DIR , required = false)String sortDic
    ) {
        PostResponse postResponse = this.postService.getAllPosts( pageNumber,  pageSize, sortBy, sortDic);
        return new ResponseEntity<>(postResponse,HttpStatus.OK);
    }

    @GetMapping(value = "/profiles/{imageName}",produces = MediaType.IMAGE_JPEG_VALUE)
    public void downLoadImage(@PathVariable String imageName, HttpServletResponse response) throws IOException {
        InputStream resource = this.fileService.getResource(path, imageName);
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource,response.getOutputStream());
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Integer postId) {
        PostDto postById = this.postService.getPostById(postId);
        return new ResponseEntity<>(postById,HttpStatus.OK);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<PostDto> updatePostById(@RequestBody PostDto postDto, @PathVariable Integer postId) {
        PostDto postDto1 = this.postService.updatePost(postDto, postId);
        return new ResponseEntity<>(postDto,HttpStatus.OK);
    }

    @DeleteMapping("/{postId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void DeleteById(@PathVariable Integer postId) {
        this.postService.deletePost(postId);
    }

    @GetMapping("/userId/{userId}")
    public ResponseEntity <PostResponse> getAllPostsByUserId(@PathVariable Integer userId,
                                                             @RequestParam(value = "pageNumber",defaultValue = "0",required = false)Integer pageNumber,
                                                             @RequestParam(value = "pageSize",defaultValue = "10",required = false)Integer pageSize) {
        PostResponse postsByUserId = this.postService.getPostsByUserId(userId,  pageNumber,  pageSize);
        return new ResponseEntity<>(postsByUserId,HttpStatus.OK);
    }

    @GetMapping("/categoryId/{categoryId}")
    public ResponseEntity <PostResponse> getAllPostsByCategoryId(@PathVariable Integer categoryId,
                                                                 @RequestParam(value = "pageNumber",defaultValue = "0", required = false)Integer pageNumber,
                                                                 @RequestParam(value = "pageSize", defaultValue = "10",required = false)Integer pageSize) {
        PostResponse postsByCategoryId = this.postService.getPostsByCategoryId(categoryId,pageNumber,pageSize);
        return new ResponseEntity<>(postsByCategoryId,HttpStatus.OK);
    }

    @GetMapping("/post/search/{keywords}")
    public ResponseEntity<List<PostDto>> searchPost(@PathVariable("keywords") String keywords) {
        List<PostDto> result = this.postService.searchPost(keywords);
        return ResponseEntity.ok(result);
    }

}
