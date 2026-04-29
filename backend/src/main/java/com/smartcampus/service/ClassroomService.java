package com.smartcampus.service;
import com.smartcampus.model.Classroom;
import com.smartcampus.repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClassroomService {
    @Autowired
    private ClassroomRepository classroomRepository;

    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    public List<Classroom> getAvailableClassrooms() {
        return classroomRepository.findByStatus(Classroom.RoomStatus.AVAILABLE);
    }

    public Optional<Classroom> getClassroomById(Long id) {
        return classroomRepository.findById(id);
    }

    public List<Classroom> getClassroomsByType(Classroom.RoomType type) {
        return classroomRepository.findByRoomType(type);
    }

    public Classroom createClassroom(Classroom classroom) {
        return classroomRepository.save(classroom);
    }

    public Classroom updateClassroom(Long id, Classroom details) {
        return classroomRepository.findById(id).map(c -> {
            c.setStatus(details.getStatus());
            c.setCurrentOccupancy(details.getCurrentOccupancy());
            return classroomRepository.save(c);
        }).orElseThrow(() -> new RuntimeException("Classroom not found"));
    }

    public void simulateOccupancy(Long id) {
        classroomRepository.findById(id).ifPresent(c -> {
            int newOcc = (int)(Math.random() * c.getCapacity());
            c.setCurrentOccupancy(newOcc);
            c.setStatus(newOcc > c.getCapacity() * 0.7 ? Classroom.RoomStatus.OCCUPIED : Classroom.RoomStatus.AVAILABLE);
            classroomRepository.save(c);
        });
    }
}
