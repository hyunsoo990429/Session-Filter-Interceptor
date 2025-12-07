package hello.login.domain.member;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class Member {

    private  Long id;

    @NotEmpty
    private String loginId; //사용자의 실질적인 log-in Id

    @NotEmpty
    private String name;

    @NotEmpty
    private String password;
}
