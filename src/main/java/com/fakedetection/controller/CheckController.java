package com.fakedetection.controller;

import com.fakedetection.dto.AddCheckRequest;
import com.fakedetection.dto.UpdateCheckRequest;
import com.fakedetection.entity.Check;
import com.fakedetection.service.CheckService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checks")
public class CheckController {

    private final CheckService checkService;

    public CheckController(CheckService checkService) {
        this.checkService = checkService;
    }

    @GetMapping
    public ResponseEntity<List<Check>> getChecks() {
        return ResponseEntity.ok(
                checkService.getChecks()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Check> getCheckById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                checkService.getCheckById(id)
        );
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<Check>> getChecksByUserId(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                checkService.getChecksByUserId(id)
        );
    }

    @PostMapping
    public ResponseEntity<Check> addCheck(
            @Valid @RequestBody AddCheckRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(checkService.addCheck(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Check> updateCheck(
            @PathVariable Integer id,
            @RequestBody UpdateCheckRequest request
    ) {
        return ResponseEntity.ok(
                checkService.updateCheck(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCheck(
            @PathVariable Integer id
    ) {
        checkService.deleteCheck(id);

        return ResponseEntity.noContent().build();
    }
}
