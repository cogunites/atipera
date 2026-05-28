package pl.atipera.rekrutacyjne;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GithubService {

    private final GithubWebClient githubWebClient;

    public List<GithubRepositoryDTO> findAllForUsername(String username) {
        return findAllNonForkedForUsername(username)
                .stream()
                .map(e -> {
                    var branches = this.findAllRepoBranches(e.getOwner().getLogin(), e.getName());
                    e.setBranches(branches);

                    return e;
                })
                .map(GithubRepositoryDTO::new).toList();
    }

    private List<GithubRepository> findAllNonForkedForUsername(String username) {
        return githubWebClient.getUserRepos(username).stream().filter(e -> !e.isFork()).toList();
    }

    private List<GithubRepositoryBranch> findAllRepoBranches(String username, String repo) {
        return githubWebClient.getRepoBranches(username, repo);
    }
}
