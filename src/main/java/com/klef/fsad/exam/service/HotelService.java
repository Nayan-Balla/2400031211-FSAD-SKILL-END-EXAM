

package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepo;

import java.util.Optional;

@Service
public class HotelService{

    @Autowired
    private HotelRepo hotelrepo;

    public Hotel add(Hotel h) {
    	
//    	if (h.gethotelid()==-1)
//    		throw new RuntimeException("Id can not be Empty");
        return hotelrepo.save(h);
    }

    
    public Hotel Update(Hotel h) {

        Optional<Hotel> existingHotel = hotelrepo.findById(h.gethotelid());

        if (existingHotel.isPresent()) {
            return hotelrepo.save(h);
        } else {
            throw new RuntimeException("Hotel not found with id: " + h.gethotelid());
        }
    }
}