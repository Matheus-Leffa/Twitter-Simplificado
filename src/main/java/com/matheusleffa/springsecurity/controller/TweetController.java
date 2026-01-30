package com.matheusleffa.springsecurity.controller;

import com.matheusleffa.springsecurity.dtos.CreateTweetDTO;
import com.matheusleffa.springsecurity.dtos.FeedDTO;
import com.matheusleffa.springsecurity.dtos.FeedItemDTO;
import com.matheusleffa.springsecurity.entities.Role;
import com.matheusleffa.springsecurity.entities.RoleValues;
import com.matheusleffa.springsecurity.entities.Tweet;
import com.matheusleffa.springsecurity.repositories.TweetRepository;
import com.matheusleffa.springsecurity.repositories.UserRepository;
import com.matheusleffa.springsecurity.service.TweetService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
public class TweetController{

    private final TweetService tweetService;

    public TweetController(TweetService tweetService) {
        this.tweetService = tweetService;
    }

    @GetMapping("/feed")
    public ResponseEntity<FeedDTO> feed(@RequestParam(value = "page", defaultValue = "0") int page,
                                        @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {


        return ResponseEntity.ok(tweetService.getFeed(page, pageSize));
    }

    @PostMapping("/tweets")
    public ResponseEntity<Void> createTweet(@RequestBody CreateTweetDTO dto, JwtAuthenticationToken token){

        tweetService.createTweet(dto, token);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/tweets/{id}")
    public ResponseEntity<Void> deleteTweet(@PathVariable("id") Long tweetId, JwtAuthenticationToken token){

        tweetService.deleteTweet(tweetId, token);

        return ResponseEntity.ok().build();
    }
}
