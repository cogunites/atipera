package pl.atipera.rekrutacyjne;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class GithubRepositoryBranchCommit {

    @JsonProperty("sha")
    private String sha;
}
