package com.example.demo.Mapper;

import com.example.demo.dto.request.ClassroomCreationRequest;
import com.example.demo.dto.response.ClassroomResponse;
import com.example.demo.entity.Classroom;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClassroomMapper {

    Classroom toClassroom(ClassroomCreationRequest request);

    ClassroomResponse toClassroomResponse(Classroom classroom);
}
