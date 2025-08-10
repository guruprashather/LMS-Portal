package com.lms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.entity.Leave;
import com.lms.repository.LeaveRepository;
import com.lms.service.LeaveService;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @Autowired
    private LeaveRepository leaveRepository;

    @GetMapping
    public List<Leave> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    @GetMapping("/employee/{id}")
    public List<Leave> getLeavesByEmployeeId(@PathVariable Long id) {
        return leaveRepository.findByEmployeeId(id);
    }

//    @GetMapping("/{id}")
//    public Leave getLeaveById(@PathVariable Long id) {
//        return leaveService.getLeaveById(id);
//    }

    @PostMapping
    public ResponseEntity<Leave> applyLeave(@RequestBody Leave leave) {
        Leave savedLeave = leaveRepository.save(leave);
        return ResponseEntity.ok(savedLeave);
    }

    @PutMapping("/approve/{id}")
    public Leave approveLeave(@PathVariable Long id, @RequestParam String comments) {
        return leaveService.approveLeave(id, comments);
    }

    @PutMapping("/reject/{id}")
    public Leave rejectLeave(@PathVariable Long id, @RequestParam String comments) {
        return leaveService.rejectLeave(id, comments);
    }


    @PutMapping("/cancel/{id}")
    public Leave cancelLeave(@PathVariable Long id, @RequestParam String comments) {
        return leaveService.cancelLeave(id, comments);
    }

//    @DeleteMapping("/{id}")
//    public void deleteLeave(@PathVariable Long id) {
//        leaveService.deleteLeave(id);
//    }

//    @PutMapping("/{id}/status")
//    public ResponseEntity<Leave> updateLeaveStatus(@PathVariable Long id, @RequestParam String status) {
//        Leave leave = leaveRepository.findById(id).orElseThrow();
//        leave.setStatus(status.toUpperCase());
//        return ResponseEntity.ok(leaveRepository.save(leave));
//    }
}
