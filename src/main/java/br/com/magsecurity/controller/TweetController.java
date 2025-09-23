package br.com.magsecurity.controller;

import br.com.magsecurity.controller.dto.LoginRequest;
import br.com.magsecurity.controller.dto.LoginResponse;
import br.com.magsecurity.controller.dto.conteudoTweetDto;
import br.com.magsecurity.entity.Role;
import br.com.magsecurity.entity.Tweet;
import br.com.magsecurity.repository.TweetRepository;
import br.com.magsecurity.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class TweetController {

    private final UserRepository repository;
    private final TweetRepository tweetRepository;



    public TweetController(UserRepository repository, TweetRepository tweetRepository) {
        this.tweetRepository = tweetRepository;
        this.repository = repository;
    }

    @PostMapping("/tweet")
    public ResponseEntity<conteudoTweetDto> createTweet(@RequestBody conteudoTweetDto conteudo,
                                            JwtAuthenticationToken jwtAuthenticationToken){
        var user = repository.findById(UUID.fromString(jwtAuthenticationToken.getName()));
        Tweet tweet = new Tweet();
        tweet.setUser(user.get());
        tweet.setContent(conteudo.content());

        tweetRepository.save(tweet);

        return ResponseEntity.ok().build();

    }
}
