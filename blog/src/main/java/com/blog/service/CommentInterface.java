package com.blog.service;

import java.util.List;
import com.blog.entity.Comment;

public interface CommentInterface {

    public Comment addComment(Comment comment);

    public List<Comment> getCommentsByPostId(Integer postId);

    public List<Comment> getAllComments();

}