package pl.atipera.rekrutacyjne;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class GithubRepoOwner {

    @JsonProperty("login")
    private String login;
}
