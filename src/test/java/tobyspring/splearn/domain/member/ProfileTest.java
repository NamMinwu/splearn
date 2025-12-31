package tobyspring.splearn.domain.member;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class ProfileTest {

  @Test
  void profile(){
    new Profile("toblies");
    new Profile("toblies11");
    new Profile("toblies22");
    new Profile("");
  }

  @Test
  void profileFail(){

    Assertions.assertThatThrownBy(() -> new Profile("testeststsetsetestestestsetetsetse"))
        .isInstanceOf(IllegalArgumentException.class);
    Assertions.assertThatThrownBy(() -> new Profile("A"))
        .isInstanceOf(IllegalArgumentException.class);
    Assertions.assertThatThrownBy(() -> new Profile("프로필"))
        .isInstanceOf(IllegalArgumentException.class);

  }
  
  @Test
  void url(){
    var profile = new Profile("toblies");

    assertThat(profile.url()).isEqualTo("@toblies");
  }

}