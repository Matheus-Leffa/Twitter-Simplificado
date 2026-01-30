package com.matheusleffa.springsecurity.service;

import com.matheusleffa.springsecurity.dtos.CreateTweetDTO;
import com.matheusleffa.springsecurity.dtos.FeedDTO;
import com.matheusleffa.springsecurity.dtos.FeedItemDTO;
import com.matheusleffa.springsecurity.entities.RoleValues;
import com.matheusleffa.springsecurity.entities.Tweet;
import com.matheusleffa.springsecurity.repositories.TweetRepository;
import com.matheusleffa.springsecurity.repositories.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class TweetService {

    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    public TweetService(TweetRepository tweetRepository, UserRepository userRepository){
        this.tweetRepository = tweetRepository;
        this.userRepository = userRepository;
    }

    public void createTweet(CreateTweetDTO dto, JwtAuthenticationToken token){

        var user = userRepository.findById(UUID.fromString(token.getName()));

        var tweet = new Tweet();
        tweet.setUser(user.get());
        tweet.setContent(dto.content());

        tweetRepository.save(tweet);
    }

    public void deleteTweet( Long tweetId, JwtAuthenticationToken token){

        var user = userRepository.findById(UUID.fromString(token.getName()));

        var tweet = tweetRepository.findById(tweetId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var isAdmin = user.get().getRoles()
                .stream().anyMatch(role -> role.getName().equalsIgnoreCase(RoleValues.ADMIN.name()));

        if(isAdmin || tweet.getUser().getId().equals(UUID.fromString(token.getName()))){
            tweetRepository.deleteById(tweetId);
        }else{
            throw new RuntimeException();
        }
    }

    public FeedDTO getFeed(int page, int pageSize){

        var pageRequest = PageRequest.of(
                page,
                pageSize,
                Sort.Direction.DESC,
                "creationTimeStamp"
        );

        var tweetsPage = tweetRepository.findAll(pageRequest);

        var feedItems = tweetsPage.map(tweet ->
                new FeedItemDTO(
                        tweet.getTweetId(),
                        tweet.getContent(),
                        tweet.getUser().getUsername()
                )
        );

        return new FeedDTO(
                feedItems.getContent(),
                page,
                pageSize,
                feedItems.getTotalPages(),
                feedItems.getTotalElements()
        );

    }
}
