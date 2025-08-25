package ru.gb.springdemo.repository;

import org.springframework.stereotype.Repository;
import ru.gb.springdemo.model.Issue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class IssueRepository {

    private final List<Issue> issues;

    public IssueRepository() {
        this.issues = new ArrayList<>();
    }

    public void save(Issue issue) {
        issues.add(issue);
    }

    public Optional<Issue> findById(long id) {
        return issues.stream()
                .filter(issue -> issue.getId() == id)
                .findFirst();
    }

    public List<Issue> findByReaderId(long readerId) {
        return issues.stream()
                .filter(issue -> issue.getReaderId() == readerId)
                .toList();
    }

    public List<Issue> findActiveByReaderId(long readerId) {
        return issues.stream()
                .filter(issue -> issue.getReaderId() == readerId && !issue.isReturned())
                .toList();
    }

    public List<Issue> getAllIssues() {
        return new ArrayList<>(issues);
    }
}