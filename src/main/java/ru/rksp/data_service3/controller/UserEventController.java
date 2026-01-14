package ru.rksp.data_service3.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rksp.data_service3.entity.UserEvent;
import ru.rksp.data_service3.repository.UserEventRepository;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/events")
public class UserEventController {

    private final UserEventRepository repo;

    @GetMapping
    public ResponseEntity<List<UserEvent>> getEvents() {
        return ResponseEntity.ok(repo.findAll());
    }
}