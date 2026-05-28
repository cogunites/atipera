package pl.atipera.rekrutacyjne;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GithubRepositoryBranchDTO {

    private String name;
    private String sha;

    public GithubRepositoryBranchDTO(GithubRepositoryBranch githubRepositoryBranch) {
        this.name = githubRepositoryBranch.getName();
        this.sha = githubRepositoryBranch.getCommit().getSha();
    }
}
