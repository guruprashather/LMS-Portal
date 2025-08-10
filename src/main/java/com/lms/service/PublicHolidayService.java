package com.lms.service;

import java.util.List;

import com.lms.entity.PublicHoliday;
import com.lms.exceptions.PublicHolidayNotFoundException;

public interface PublicHolidayService {
     List<PublicHoliday> getAllHolidays();
     PublicHoliday getHolidayById(Long id) throws PublicHolidayNotFoundException;
     PublicHoliday addHoliday(PublicHoliday publicHoliday);
     void deleteHoliday(Long id) throws PublicHolidayNotFoundException;
}
