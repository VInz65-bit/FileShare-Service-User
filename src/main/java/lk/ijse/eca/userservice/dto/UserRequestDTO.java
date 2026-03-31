package lk.ijse.eca.userservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {

    public interface OnCreate {}

    @NotBlank(message = "username is required")
    private String username;

    @NotBlank(groups = OnCreate.class, message = "email is required")
    private String email;

    @NotBlank(message = "password is required")
    private String password;

}
