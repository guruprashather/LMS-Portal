package com.lms.repository;

import com.lms.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {
	List<Leave> findByEmployeeId(Long employeeId);

//    Long countByEmployeeId(Long employeeId);
//
//    Long countByEmployeeIdAndStatus(Long employeeId, String status);
//    List<Leave> findByStatus(LeaveStatus status);
    @Query("SELECT l.employee.id, l.employee.name, " +
    	       "COUNT(l), " +
    	       "SUM(CASE WHEN l.status = 'APPROVED' THEN 1 ELSE 0 END), " +
    	       "SUM(CASE WHEN l.status = 'REJECTED' THEN 1 ELSE 0 END), " +
    	       "SUM(CASE WHEN l.status = 'PENDING' THEN 1 ELSE 0 END) " +
    	       "FROM Leave l GROUP BY l.employee.id, l.employee.name")
    	List<Object[]> getLeaveSummaryRaw();


}
