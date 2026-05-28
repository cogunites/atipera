package pl.atipera.rekrutacyjne;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/github")
public class GithubRestController {

    private final GithubService githubService;

    @GetMapping("/{username}/repos")
    public ResponseEntity<List<GithubRepositoryDTO>> findAllForUsername(@PathVariable String username) {
        return ResponseEntity.ok(githubService.findAllForUsername(username));
    }
}
