package pl.atipera.rekrutacyjne;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class GithubRepositoryBranch {
    @JsonProperty("name")
    private String name;

    @JsonProperty("commit")
    private GithubRepositoryBranchCommit commit;
}
