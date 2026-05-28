package pl.atipera.rekrutacyjne;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GithubRepositoryDTO {

    private String repositoryName;
    private String ownerLogin;
    private List<GithubRepositoryBranchDTO> branches;

    public GithubRepositoryDTO(GithubRepository githubRepository) {
        this.repositoryName = githubRepository.getName();
        this.ownerLogin = githubRepository.getOwner().getLogin();

        this.branches = githubRepository.getBranches().stream()
                .map(GithubRepositoryBranchDTO::new)
                .toList();
    }
}
