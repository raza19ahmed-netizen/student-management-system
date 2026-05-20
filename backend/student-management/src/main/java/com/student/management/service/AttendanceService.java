
package com.student.management.service;

import com.student.management.dto.AttendanceDTO;
import com.student.management.dto.AttendanceResponseDTO;
import com.student.management.entity.Attendance;
import com.student.management.repository.AttendanceRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import org.springframework.stereotype.Service;


@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repo;

    public void markAttendance(AttendanceDTO dto) {

    LocalDate date = LocalDate.parse(dto.getDate());

    Attendance a = repo.findByStudentIdAndDate(dto.getStudentId(), date)
        .orElse(new Attendance());

    a.setStudentId(dto.getStudentId());
    a.setDate(date);
    a.setStatus(dto.getStatus());

    repo.save(a);
}
    // 🔥 NEW METHOD ADD HERE
    public AttendanceResponseDTO getMonthlyReport(Long id, int month, int year) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<Attendance> list =
            repo.findByStudentIdAndDateBetween(id, start, end);

        int p=0,a=0,h=0;

        for (Attendance at : list) {

            if (at.getStatus().equals("PRESENT"))
                p++;

            else if (at.getStatus().equals("ABSENT"))
                a++;

            else
                h++;
        }

        AttendanceResponseDTO res =
            new AttendanceResponseDTO();

        res.setStudentId(id);
        res.setPresent(p);
        res.setAbsent(a);
        res.setHoliday(h);

        double percent = 0;

        if ((p + a) > 0) {
            percent = (p * 100.0) / (p + a);
        }

        res.setPercentage(percent);

        return res;
    }
    public List<Attendance> getMonthly(
        Long id,
        int month,
        int year) {

    LocalDate start =
        LocalDate.of(year, month, 1);

    LocalDate end =
        start.withDayOfMonth(start.lengthOfMonth());

    return repo.findByStudentIdAndDateBetween(
            id, start, end);
}
            
    //return repo.findByStudentId(id);

}
