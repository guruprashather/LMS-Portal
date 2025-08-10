package com.lms.service;

import java.util.List;

import com.lms.entity.Leave;
import com.lms.exceptions.EmployeeNotFoundException;
import com.lms.exceptions.LeaveNotFoundException;

public interface LeaveService {
   List<Leave> getAllLeaves();
   List<Leave> getLeavesByEmployeeId(Long employeeId) throws EmployeeNotFoundException;
   Leave getLeaveById(Long id) throws LeaveNotFoundException;
   Leave applyLeave(Leave leave);
   Leave approveLeave(Long id, String comments);
   Leave rejectLeave(Long id, String comments);
   Leave withdrawLeave(Long id, String comments);
   Leave cancelLeave(Long id, String comments);
   
  

   void deleteLeave(Long id);
}
