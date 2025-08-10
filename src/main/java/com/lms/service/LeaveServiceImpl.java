package com.lms.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lms.entity.Leave;
import com.lms.exceptions.EmployeeNotFoundException;
import com.lms.exceptions.LeaveNotFoundException;
import com.lms.repository.LeaveRepository;

@Service
public class LeaveServiceImpl implements LeaveService{
       @Autowired
       private LeaveRepository leaveRepository;

	@Override
	public List<Leave> getAllLeaves() {
		
		return leaveRepository.findAll();
	}

	@Override
	public List<Leave> getLeavesByEmployeeId(Long employeeId) {
		
		return leaveRepository.findByEmployeeId(employeeId);
		
	}

	@Override
	public Leave getLeaveById(Long id) {
		  return leaveRepository.findById(id)
	                .orElseThrow(() -> new LeaveNotFoundException("Leave not found with id: " + id));
	}

	@Override
	public Leave applyLeave(Leave leave) {
		   leave.setStatus("PENDING");
	        leave.setAppliedDate(LocalDate.now().toString());
	        return leaveRepository.save(leave);
	}
	
	  @Override
	    public Leave approveLeave(Long id, String comments) {
	        Leave leave = getLeaveById(id);
	        leave.setStatus("APPROVED");
	        leave.setApprovedDate(LocalDate.now().toString());
	        leave.setComments(comments);
	        return leaveRepository.save(leave);
	    }

	    @Override
	    public Leave rejectLeave(Long id, String comments) {
	        Leave leave = getLeaveById(id);
	        leave.setStatus("REJECTED");
	        leave.setApprovedDate(LocalDate.now().toString());
	        leave.setComments(comments);
	        return leaveRepository.save(leave);
	    }

	    @Override
	    public Leave withdrawLeave(Long id, String comments) {
	        Leave leave = getLeaveById(id);
	        leave.setStatus("WITHDRAWN");
	        leave.setComments(comments);
	        return leaveRepository.save(leave);
	    }

	    @Override
	    public Leave cancelLeave(Long id, String comments) {
	        Leave leave = getLeaveById(id);
	        leave.setStatus("CANCELLED");
	        leave.setComments(comments);
	        return leaveRepository.save(leave);
	    }

	@Override
	public void deleteLeave(Long id) {
		
		   if (!leaveRepository.existsById(id)) {
	            throw new LeaveNotFoundException("Leave not found with id: " + id);
	        }
	        leaveRepository.deleteById(id);
	}
       
      
}
