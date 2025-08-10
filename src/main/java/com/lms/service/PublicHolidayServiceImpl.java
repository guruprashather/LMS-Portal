package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lms.entity.PublicHoliday;
import com.lms.exceptions.PublicHolidayNotFoundException;
import com.lms.repository.PublicHolidayRepository;

@Service
public class PublicHolidayServiceImpl implements PublicHolidayService{
  @Autowired
  private PublicHolidayRepository publicHolidayRepository;
	@Override
	public List<PublicHoliday> getAllHolidays() {
		return publicHolidayRepository.findAll();
	}

	@Override
	public PublicHoliday getHolidayById(Long id) throws PublicHolidayNotFoundException {
	    return publicHolidayRepository.findById(id)
	            .orElseThrow(() -> new PublicHolidayNotFoundException("Public Holiday not found with id: " + id));
	}
	@Override
	public PublicHoliday addHoliday(PublicHoliday publicHoliday) {
		return publicHolidayRepository.save(publicHoliday);
	}

	@Override
	public void deleteHoliday(Long id) throws PublicHolidayNotFoundException {
	    if (!publicHolidayRepository.existsById(id)) {
	        throw new PublicHolidayNotFoundException("Public Holiday not found with id: " + id);
	    }
	    publicHolidayRepository.deleteById(id);
	}

}
