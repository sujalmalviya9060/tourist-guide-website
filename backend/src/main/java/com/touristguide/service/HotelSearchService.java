package com.touristguide.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class HotelSearchService {

    private static final Map<String, List<Map<String, Object>>> HOTEL_DATA = new HashMap<>();

    static {

        // =========================
        // GOA
        // =========================
        List<Map<String, Object>> goaHotels = new ArrayList<>();

        goaHotels.add(createHotel(
                "Taj Holiday Village Resort & Spa",
                "9.2",
                "Exceptional",
                2847,
                "₹18,500",
                "Sinquerim, Candolim, Goa",
                "https://images.unsplash.com/photo-1582719508461-905c673771fd",
                "4:00 PM",
                "11:00 AM"
        ));

        goaHotels.add(createHotel(
                "The Leela Goa",
                "9.0",
                "Wonderful",
                3124,
                "₹22,000",
                "Mobor, Cavelossim, Goa",
                "https://images.unsplash.com/photo-1571896349842-33c89424de2d",
                "3:00 PM",
                "12:00 PM"
        ));

        goaHotels.add(createHotel(
                "W Goa",
                "8.8",
                "Excellent",
                1983,
                "₹15,000",
                "Vagator Beach, Goa",
                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4",
                "3:00 PM",
                "12:00 PM"
        ));

        HOTEL_DATA.put("goa", goaHotels);
        HOTEL_DATA.put("goa beaches", goaHotels);

        // =========================
        // KERALA
        // =========================
        List<Map<String, Object>> keralaHotels = new ArrayList<>();

        keralaHotels.add(createHotel(
                "Kumarakom Lake Resort",
                "9.4",
                "Exceptional",
                1876,
                "₹25,000",
                "Kumarakom, Kerala",
                "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944",
                "2:00 PM",
                "11:00 AM"
        ));

        keralaHotels.add(createHotel(
                "Taj Bekal Resort & Spa",
                "9.1",
                "Wonderful",
                1234,
                "₹20,000",
                "Bekal, Kerala",
                "https://images.unsplash.com/photo-1540541338537-71369e48183d",
                "3:00 PM",
                "12:00 PM"
        ));

        HOTEL_DATA.put("kerala", keralaHotels);
        HOTEL_DATA.put("kerala backwaters", keralaHotels);

        // =========================
        // AGRA
        // =========================
        List<Map<String, Object>> agraHotels = new ArrayList<>();

        agraHotels.add(createHotel(
                "The Oberoi Amarvilas",
                "9.6",
                "Exceptional",
                3456,
                "₹45,000",
                "Taj East Gate Road, Agra",
                "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
                "2:00 PM",
                "12:00 PM"
        ));

        agraHotels.add(createHotel(
                "ITC Mughal Agra",
                "9.0",
                "Wonderful",
                2876,
                "₹18,000",
                "Fatehabad Road, Agra",
                "https://images.unsplash.com/photo-1549294413-26f195200c16",
                "2:00 PM",
                "12:00 PM"
        ));

        HOTEL_DATA.put("agra", agraHotels);
        HOTEL_DATA.put("taj mahal", agraHotels);

        // =========================
        // JAIPUR
        // =========================
        List<Map<String, Object>> jaipurHotels = new ArrayList<>();

        jaipurHotels.add(createHotel(
                "Rambagh Palace",
                "9.5",
                "Exceptional",
                4123,
                "₹55,000",
                "Bhawani Singh Road, Jaipur",
                "https://images.unsplash.com/photo-1571003123894-1f0594d2b5d9",
                "2:00 PM",
                "12:00 PM"
        ));

        jaipurHotels.add(createHotel(
                "Taj Jai Mahal Palace",
                "9.2",
                "Wonderful",
                2987,
                "₹25,000",
                "Jacob Road, Jaipur",
                "https://images.unsplash.com/photo-1563911302283-d2bc129e7570",
                "3:00 PM",
                "12:00 PM"
        ));

        HOTEL_DATA.put("jaipur", jaipurHotels);
        HOTEL_DATA.put("jaipur pink city", jaipurHotels);

        // =========================
        // VARANASI
        // =========================
        List<Map<String, Object>> varanasiHotels = new ArrayList<>();

        varanasiHotels.add(createHotel(
                "Taj Ganges Varanasi",
                "8.9",
                "Excellent",
                1987,
                "₹12,000",
                "Nadesar Palace Grounds, Varanasi",
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6",
                "2:00 PM",
                "12:00 PM"
        ));

        varanasiHotels.add(createHotel(
                "BrijRama Palace",
                "9.1",
                "Wonderful",
                876,
                "₹20,000",
                "Darbhanga Ghat, Varanasi",
                "https://images.unsplash.com/photo-1540541338537-71369e48183d",
                "2:00 PM",
                "11:00 AM"
        ));

        HOTEL_DATA.put("varanasi", varanasiHotels);
        HOTEL_DATA.put("varanasi ghats", varanasiHotels);

        // =========================
        // MUMBAI
        // =========================
        List<Map<String, Object>> mumbaiHotels = new ArrayList<>();

        mumbaiHotels.add(createHotel(
                "Taj Mahal Palace Mumbai",
                "9.3",
                "Exceptional",
                5432,
                "₹35,000",
                "Apollo Bunder, Colaba, Mumbai",
                "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
                "2:00 PM",
                "12:00 PM"
        ));

        mumbaiHotels.add(createHotel(
                "The Oberoi Mumbai",
                "9.1",
                "Wonderful",
                3876,
                "₹28,000",
                "Nariman Point, Mumbai",
                "https://images.unsplash.com/photo-1549294413-26f195200c16",
                "2:00 PM",
                "12:00 PM"
        ));

        HOTEL_DATA.put("mumbai", mumbaiHotels);

        // =========================
        // DELHI
        // =========================
        List<Map<String, Object>> delhiHotels = new ArrayList<>();

        delhiHotels.add(createHotel(
                "The Imperial New Delhi",
                "9.2",
                "Exceptional",
                4567,
                "₹30,000",
                "Janpath, New Delhi",
                "https://images.unsplash.com/photo-1571003123894-1f0594d2b5d9",
                "2:00 PM",
                "12:00 PM"
        ));

        delhiHotels.add(createHotel(
                "Taj Palace New Delhi",
                "9.0",
                "Wonderful",
                3456,
                "₹22,000",
                "Sardar Patel Marg, New Delhi",
                "https://images.unsplash.com/photo-1563911302283-d2bc129e7570",
                "3:00 PM",
                "12:00 PM"
        ));

        HOTEL_DATA.put("delhi", delhiHotels);
        HOTEL_DATA.put("new delhi", delhiHotels);
    }

    public List<Map<String, Object>> searchHotels(String destinationName) {

        if (destinationName == null || destinationName.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String key = destinationName.toLowerCase().trim();

        // Exact match
        if (HOTEL_DATA.containsKey(key)) {
            return HOTEL_DATA.get(key);
        }

        // Partial match
        for (Map.Entry<String, List<Map<String, Object>>> entry : HOTEL_DATA.entrySet()) {

            String destinationKey = entry.getKey();

            if (key.contains(destinationKey)
                    || destinationKey.contains(key)) {

                return entry.getValue();
            }
        }

        return new ArrayList<>();
    }

    private static Map<String, Object> createHotel(
            String name,
            String rating,
            String ratingWord,
            int reviewCount,
            String price,
            String city,
            String image,
            String checkin,
            String checkout) {

        Map<String, Object> hotel = new HashMap<>();

        hotel.put("name", name);
        hotel.put("rating", rating);
        hotel.put("ratingWord", ratingWord);
        hotel.put("reviewCount", reviewCount);
        hotel.put("price", price);
        hotel.put("city", city);
        hotel.put("image", image);
        hotel.put("checkin", checkin);
        hotel.put("checkout", checkout);

        return hotel;
    }
}