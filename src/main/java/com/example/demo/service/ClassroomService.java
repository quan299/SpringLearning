package com.example.demo.service;

import com.example.demo.Mapper.ClassroomMapper;
import com.example.demo.dto.request.ClassroomCreationRequest;
import com.example.demo.dto.response.ClassroomResponse;
import com.example.demo.entity.Classroom;
import com.example.demo.exception.AppException;
import com.example.demo.exception.ErrorCode;
import com.example.demo.repository.ClassroomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;
    private final ClassroomMapper classroomMapper;

    public ClassroomResponse createClassroom(
            ClassroomCreationRequest request
    ) {

        Classroom classroom =
                classroomMapper.toClassroom(request);

        Classroom savedClassroom =
                classroomRepository.save(classroom);

        return classroomMapper.toClassroomResponse(savedClassroom);
    }

    public ClassroomResponse getClassroomById(Long id) {

        Classroom classroom =
                classroomRepository.findById(id)
                        .orElseThrow(() ->
                                new AppException(
                                        ErrorCode.CLASSROOM_NOT_FOUND
                                )
                        );

        return classroomMapper.toClassroomResponse(classroom);
    }
}
