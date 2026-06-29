package com.locallife.controller;

import com.locallife.dto.Result;
import com.locallife.entity.BlogComments;
import com.locallife.service.IBlogCommentsService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 */
@RestController
@RequestMapping("/blog-comments")
public class BlogCommentsController {

    @Resource
    private IBlogCommentsService blogCommentsService;

    @GetMapping("/{blogId}")
    public Result queryCommentsByBlogId(@PathVariable("blogId") Long blogId) {
        List<BlogComments> comments = blogCommentsService.query()
                .eq("blog_id", blogId)
                .orderByAsc("create_time")
                .list();
        return Result.ok(comments);
    }

    @PostMapping
    public Result saveComment(@RequestBody BlogComments comment) {
        blogCommentsService.save(comment);
        return Result.ok(comment.getId());
    }

    @DeleteMapping("/{id}")
    public Result deleteComment(@PathVariable("id") Long id) {
        blogCommentsService.removeById(id);
        return Result.ok();
    }
}
