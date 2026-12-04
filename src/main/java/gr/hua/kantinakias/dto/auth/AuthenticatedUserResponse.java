package gr.hua.kantinakias.dto.auth;

import gr.hua.kantinakias.entity.Role;

public record AuthenticatedUserResponse(String email, Role role) {
}
