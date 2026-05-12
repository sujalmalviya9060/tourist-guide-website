// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.touristguide.service;

import com.touristguide.dao.BookingDAO;
import com.touristguide.dao.HotelDAO;
import com.touristguide.model.Hotel;
import com.touristguide.model.HotelBooking;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookingService {
   @Autowired
   private BookingDAO bookingDAO;
   @Autowired
   private HotelDAO hotelDAO;

   public BookingService() {
   }

   public HotelBooking createBooking(Integer hotelId, String guestName, String guestEmail, String guestPhone, Date checkInDate, Date checkOutDate, Integer numGuests, Integer numRooms, String specialRequests, Integer userId) {
      Hotel hotel = this.hotelDAO.findById(hotelId);
      if (hotel == null) {
         return null;
      } else {
         long diffMs = checkOutDate.getTime() - checkInDate.getTime();
         long nights = TimeUnit.MILLISECONDS.toDays(diffMs);
         if (nights < 1L) {
            nights = 1L;
         }

         double totalPrice = hotel.getPricePerNight() * (double)nights * (double)numRooms;
         HotelBooking booking = new HotelBooking();
         booking.setHotel(hotel);
         booking.setGuestName(guestName);
         booking.setGuestEmail(guestEmail);
         booking.setGuestPhone(guestPhone);
         booking.setCheckInDate(checkInDate);
         booking.setCheckOutDate(checkOutDate);
         booking.setNumGuests(numGuests);
         booking.setNumRooms(numRooms);
         booking.setSpecialRequests(specialRequests);
         booking.setTotalPrice(totalPrice);
         booking.setUserId(userId);
         booking.setBookingStatus("CONFIRMED");
         this.bookingDAO.save(booking);
         return booking;
      }
   }

   public HotelBooking getBookingById(Integer bookingId) {
      return this.bookingDAO.findById(bookingId);
   }

   public List<HotelBooking> getBookingsByUser(Integer userId) {
      return this.bookingDAO.findByUserId(userId);
   }

   public void cancelBooking(Integer bookingId) {
      this.bookingDAO.cancel(bookingId);
   }
}
