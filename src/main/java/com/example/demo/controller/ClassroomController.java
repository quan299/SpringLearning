package com.example.demo.controller;

import com.example.demo.dto.request.ClassroomCreationRequest;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.dto.response.ClassroomResponse;
import com.example.demo.service.ClassroomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/classrooms")
public class ClassroomController {

    private final ClassroomService classroomService;

    @PostMapping
    public ResponseEntity<ApiResponse<ClassroomResponse>> createClassroom(
            @Valid @RequestBody ClassroomCreationRequest request
    ) {

        ClassroomResponse classroom =
                classroomService.createClassroom(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                1000,
                                "Success",
                                classroom
                        )
                );
    }

    @GetMapping("/{id}")
    public ApiResponse<ClassroomResponse> getClassroomById(
            @PathVariable Long id
    ) {

        return new ApiResponse<>(
                1000,
                "Success",
                classroomService.getClassroomById(id)
        );
    }
}
