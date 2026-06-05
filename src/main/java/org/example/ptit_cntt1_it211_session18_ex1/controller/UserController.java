package org.example.ptit_cntt1_it211_session18_ex1.controller;

import org.example.ptit_cntt1_it211_session18_ex1.model.dto.UserResponse;
import org.example.ptit_cntt1_it211_session18_ex1.sercurity.principal.UserPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/me")
    public UserResponse me(@AuthenticationPrincipal UserPrincipal principal) {
        return UserResponse.from(principal.getUser());
    }
}
