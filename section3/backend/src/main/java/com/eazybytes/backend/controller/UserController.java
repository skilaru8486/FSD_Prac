package com.eazybytes.backend.controller;

import com.eazybytes.backend.dto.UserDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dummy/users")
public class UserController {

//    @GetMapping("/api/dummy/users/{userId}/posts/{postId}")
//    public String searchUserPostWithMultiPathVariables(@PathVariable Long userId, @PathVariable Long postId) {
//        return "Fetch user with userId: "+userId + " and the post: "+postId;
//    }

    @GetMapping({"/{userId}/posts/{postId}", "/api/dummy/users/{userId}"})
    public ResponseEntity<String> searchUserPostWithMultiPathVariables(@PathVariable Long userId,
                                                               @PathVariable(required = false) Long postId) {

        if (postId == null) {
            return ResponseEntity.ok( "Fetch user with userId: " + userId);
        }
        return ResponseEntity.ok ("Fetch user with userId: " + userId + " and the post: " + postId);
    }

    @GetMapping("/{userId}/orders/{orderId}")
    public String searchUserOrderWithMultiPathVariables(@PathVariable(name = "userId") Long customerId,
                                                        @PathVariable Long orderId) {
        return "Fetch user with userId: " + customerId + " and for order: " + orderId;
    }

    @GetMapping("/{userId}/address/{addressId}")
    public String searchUserAddressWithMultiPathVariables(@PathVariable Map<String, String> pathVariablesMap) {
        return "Fetch user with userId: " + pathVariablesMap.get("userId") + " and for address: " + pathVariablesMap.get("addressId");
    }

    @GetMapping("/search")
    public String searchUserWithQueryParam(@RequestParam(name = "name")  String username,
                                           @RequestParam(required = false, defaultValue = "Male") String gender) {
        return "Fetch user with query params with name: "+ username+ "  and gender: "+gender ;
    }

    @GetMapping("/search/map")
    public String searchUserWithQueryParam(@RequestParam Map <String, String>  requestParam) {
        return "Fetch user with query params with name: "+ requestParam.get("name") +
                "  and gender: "+requestParam.get("gender") ;
    }

    @GetMapping("/headers")
    public String searchUserWithHeaders(@RequestHeader("User-Agent")  String userAgent,
                                           @RequestHeader(value = "User-Location", required = false, defaultValue = "Prosper") String userLocation) {
        return "Received:  "+userAgent+ "  "+userLocation;
    }

    @GetMapping("/headers/map")
    public String searchUserWithHeadersMap(@RequestHeader  Map <String, String>  requestHeader) {
        return "Received:  "+ requestHeader.get("User-Agent")+ "  "+requestHeader.get("User-Location");
    }

    @GetMapping("/headers/http-headers")
    public String searchUserWithHttpHeadersMap(@RequestHeader HttpHeaders requestHeader) {
        return "Received:  "+ requestHeader.getFirst("User-Agent")+ "  "+requestHeader.get("User-Location");
    }

    @PostMapping ()
    public String createUser(@RequestBody UserDto userDetails) {
        return "Created user: "+userDetails;
    }

    @PostMapping ("/request-entity")
    public  ResponseEntity<String> createUserWithRequestEntity(RequestEntity<UserDto> requestEntity) {
//        HttpHeaders httpHeaders = requestEntity.getHeaders();
        UserDto userDto = requestEntity.getBody();
//        String param = requestEntity.getUrl().getQuery();
//        String path = requestEntity.getUrl().getPath();
        return ResponseEntity.status(HttpStatus.CREATED).header("Custom-Header", "ExampleValue")
                .body("Created user: "+userDto);
    }
}
