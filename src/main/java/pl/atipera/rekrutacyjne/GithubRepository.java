package pl.atipera.rekrutacyjne;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
public class GithubRepository {

    @JsonProperty("name")
    private String name;

    @JsonProperty("owner")
    private GithubRepoOwner owner;

    @JsonProperty("fork")
    private boolean fork;

    @Setter
    private List<GithubRepositoryBranch> branches;
}
