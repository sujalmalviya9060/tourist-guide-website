# 🗺️ Tourist Guide Platform

A full-stack tourism web application for discovering destinations, booking hotels, and exploring attractions across India. Built with Java Spring MVC backend and React frontend.

---

## 🌟 Live Features

- 🏛️ Browse 5 major Indian destinations with rich details
- 🏨 50+ hotels with real images, amenities and pricing
- 🎯 25+ attractions with entry fees and timings
- 🔐 User authentication with session-based login
- 📅 Hotel booking with date validation and price calculation
- 👤 Profile page with booking history and status tracking
- ❌ Cancel bookings with confirmation dialog
- 🗺️ Interactive map with destination markers
- 🔍 Search across destinations, hotels and attractions
- 📱 Fully responsive design

---

## 🛠️ Tech Stack

### Frontend
| Technology | Purpose |
|---|---|
| React 19 + Vite | UI framework and build tool |
| React Router v7 | Client-side routing |
| Axios | HTTP requests |
| Custom CSS | Styling (no Tailwind) |
| Playfair Display + Inter | Typography |
| Leaflet.js | Interactive maps |

### Backend
| Technology | Purpose |
|---|---|
| Java 17 | Core language |
| Spring MVC | Web framework |
| Hibernate ORM | Database mapping |
| MySQL | Database |
| Apache Tomcat 9 | Application server |
| Maven | Build tool |

---

## 📁 Project Structure

```
tourist-guide/
│
├── frontend/                    # React application
│   ├── public/                  # Static images
│   └── src/
│       ├── api/                 # Axios API calls
│       ├── components/          # Reusable UI components
│       │   ├── common/          # Navbar, Footer, Modal, Toast
│       │   ├── destination/     # Destination cards and filters
│       │   ├── hotel/           # Hotel cards and filters
│       │   ├── attraction/      # Attraction cards
│       │   ├── review/          # Review cards and forms
│       │   └── home/            # Hero, Features, CTA sections
│       ├── context/             # Auth, Modal, Toast contexts
│       ├── hooks/               # Custom React hooks
│       ├── layouts/             # MainLayout, AuthLayout
│       ├── pages/               # All page components
│       └── styles/              # Global CSS and variables
│
└── backend/                     # Java Spring MVC application
    └── src/main/java/com/touristguide/
        ├── controller/          # REST API controllers
        ├── service/             # Business logic
        ├── dao/                 # Database access layer
        ├── model/               # Entity classes
        └── filter/              # Authentication filter
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17
- Maven
- MySQL 8+
- Node.js 18+
- Apache Tomcat 9

---

### Backend Setup

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/tourist-guide.git
cd tourist-guide/backend
```

**2. Create MySQL database**
```sql
CREATE DATABASE tourist_guide;
```

**3. Configure database connection**

Edit your `applicationContext.xml`:
```xml
<property name="url" value="jdbc:mysql://localhost:3306/tourist_guide"/>
<property name="username" value="root"/>
<property name="password" value="yourpassword"/>
```

**4. Build and deploy**
```bash
mvn clean package
./deploy.bat
```

**5. Verify backend is running**
```
http://localhost:8080/tourist-guide-backend/api/destinations
```

---

### Frontend Setup

**1. Navigate to frontend**
```bash
cd tourist-guide/frontend
```

**2. Install dependencies**
```bash
npm install
```

**3. Create environment file**

Create `.env` in the frontend folder:
```
VITE_API_BASE_URL=
```

**4. Start development server**
```bash
npm run dev
```

**5. Open in browser**
```
http://localhost:5173
```

---

## 🗄️ Database

### Tables
| Table | Description |
|---|---|
| `destination` | 5 major Indian destinations |
| `hotel` | 50+ hotels with amenities |
| `attraction` | 25+ tourist attractions |
| `user` | Registered users |
| `hotel_booking` | Booking records |
| `review` | User reviews |

### Destinations
| ID | Destination | State |
|---|---|---|
| 1 | Taj Mahal | Uttar Pradesh |
| 2 | Goa Beaches | Goa |
| 3 | Jaipur Pink City | Rajasthan |
| 4 | Kerala Backwaters | Kerala |
| 5 | Varanasi Ghats | Uttar Pradesh |

---

## 🔌 API Endpoints

### Destinations
```
GET /api/destinations
GET /api/destinations/{id}
GET /api/destinations/search?keyword=goa
GET /api/destinations/map
```

### Hotels
```
GET /api/hotels
GET /api/hotels/{id}
GET /api/hotels/destination/{id}
GET /api/hotels/filter?rating=5
GET /api/hotels/filter/price?minPrice=1000&maxPrice=5000
```

### Attractions
```
GET /api/attractions
GET /api/attractions/{id}
GET /api/attractions/destination/{id}
GET /api/attractions/free
```

### Authentication
```
POST /api/auth/login
POST /api/auth/register
POST /api/auth/logout
GET  /api/auth/profile
```

### Bookings
```
POST /api/bookings
GET  /api/bookings/user
GET  /api/bookings/{id}
PUT  /api/bookings/{id}/cancel
```

---

## 🎨 Design System

| Token | Value | Usage |
|---|---|---|
| Primary | `#F97316` | Buttons, accents |
| Primary Dark | `#EA580C` | Hover states |
| Background | `#FAF8F5` | Page background |
| Text Dark | `#1A1A1A` | Headings |
| Text Muted | `#9CA3AF` | Subtitles |
| Star | `#F59E0B` | Ratings |
| Font Serif | Playfair Display | Headings |
| Font Sans | Inter | Body text |

---

## 🔐 Authentication Flow

```
User visits protected page
        ↓
Login Modal appears (blurred background)
        ↓
User enters credentials
        ↓
Session cookie set by Tomcat
        ↓
User redirected to intended page
```

---

## 📊 Booking Status Logic

| Status | Condition |
|---|---|
| CONFIRMED | Future booking |
| ONGOING | Check-in date reached |
| COMPLETED | Past check-out date |
| NO-SHOW | 24hrs past check-in, not checked out |
| CANCELLED | Manually cancelled by user |

---

## 🗺️ Pages

| Page | Route | Access |
|---|---|---|
| Home | `/` | Public |
| Destinations | `/destinations` | Public |
| Destination Detail | `/destinations/:id` | Login required |
| Hotels | `/hotels` | Public |
| Hotel Detail | `/hotels/:id` | Login required |
| Attractions | `/attractions` | Public |
| Attraction Detail | `/attractions/:id` | Public |
| Search | `/search` | Public |
| Map | `/map` | Public |
| Login | `/login` | Public |
| Register | `/register` | Public |
| Profile | `/profile` | Login required |
| Booking | `/booking/:hotelId` | Login required |

---

## 📦 Key Dependencies

### Frontend
```json
{
  "react": "^19.2.6",
  "react-router-dom": "^7.5.3",
  "axios": "^1.7.x",
  "react-leaflet": "^5.0.0",
  "leaflet": "^1.9.4"
}
```

### Backend
```xml
spring-webmvc
hibernate-core
mysql-connector-java
jackson-databind
```

---

## 🖼️ Images

All destination and hotel images are stored in `frontend/public/` folder:

| File | Used for |
|---|---|
| `hero-bg.jpg` | Homepage hero background |
| `TajMahal.jpg` | Taj Mahal destination + hotels |
| `Goa.jpg` | Goa destination + hotels |
| `Jaipur.jpg` | Jaipur destination + hotels |
| `Kerala.jpg` | Kerala destination + hotels |
| `ladakh.jpg` | Ladakh destination + hotels |
| `Mysore.jpg` | Mysore destination + hotels |
| `Udaipur.jpg` | Udaipur destination + hotels |
| `bg.jpg` | Page background |

---

## 👨‍💻 Developer

**Ghost**
Full Stack Developer
Tourist Guide Platform — College Project

---

## 📄 License

This project is for educational purposes only.

---

*Explore · Plan · Book — Built with ❤️*
