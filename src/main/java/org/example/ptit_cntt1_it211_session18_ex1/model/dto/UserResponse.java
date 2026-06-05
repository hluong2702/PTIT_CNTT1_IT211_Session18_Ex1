package org.example.ptit_cntt1_it211_session18_ex1.model.dto;

import org.example.ptit_cntt1_it211_session18_ex1.model.entity.User;

public record UserResponse(Long id, String phone, String email, String role) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getPhone(), user.getEmail(), user.getRole());
    }
}
