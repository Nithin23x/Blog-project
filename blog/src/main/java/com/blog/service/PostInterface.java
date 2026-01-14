package com.blog.service;

import java.util.List;
import com.blog.entity.Post;

public interface PostInterface {
    public Post createPost(Post post);

    public List<Post> getAllPosts();

    public List<Post> getPostsByUserId(Integer userId);

    public Post getPostById(Integer id);

    public void deletePost(Integer id);

    public List<Post> searchPosts(String query);
}