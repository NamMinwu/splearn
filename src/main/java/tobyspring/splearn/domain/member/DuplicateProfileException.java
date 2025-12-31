package tobyspring.splearn.domain.member;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class DuplicateProfileException extends RuntimeException {
  public DuplicateProfileException(String message) {}

  public static record MemberRegisterRequest(
      @Email String email,
      @Size(min = 5, max = 20) String nickname,
      @Size(min = 8, max = 100) String password
  ) {
  }
}
