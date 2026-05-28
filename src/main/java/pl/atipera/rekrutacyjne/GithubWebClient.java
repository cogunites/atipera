package pl.atipera.rekrutacyjne;

import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GithubWebClient {

    private final RestClient restClient;

    public List<GithubRepository> getUserRepos(String username) {
        return restClient
                .get()
                .uri("/users/%s/repos".formatted(username))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    public List<GithubRepositoryBranch> getRepoBranches(String owner, String repo) {
        return restClient
                .get()
                .uri("/repos/%s/%s/branches".formatted(owner, repo))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
