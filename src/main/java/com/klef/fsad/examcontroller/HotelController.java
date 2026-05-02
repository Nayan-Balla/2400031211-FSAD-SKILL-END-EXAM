package com.klef.fsad.examcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.service.HotelService;

@RestController
@RequestMapping("/fsad")
public class HotelController {
	
	@Autowired
	HotelService hs;
	
	@PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel h) {
        return hs.add(h);
    }
	
	
    @PutMapping("/update")
    public Hotel updateHotel(@RequestBody Hotel h) {
        return hs.Update(h);
    }
	
	
}
