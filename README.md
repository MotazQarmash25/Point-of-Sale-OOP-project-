# 🍽️ Point of Sale (POS) Management System  

## 📖 Project Overview  
This project is an **Object-Oriented Programming (OOP)** assignment for the course **10636212 - Object Oriented Programming**.  
It implements a **Point of Sale (POS) Management System** for a restaurant, designed with multiple views that handle ordering, payments, and product management.  

---

## 🖼️ Main Views  

### 🏠 Home View  
- Displays restaurant name and current date.  
- Search field to look up available dishes.  
- List of restaurant categories (with a Settings icon → opens Product Management).  
- Options: **Dine in, To go, Delivery** (with tooltips).  
- Displays dishes of the selected category.  
- Order Sub-view:  
  - Order number, selected option, list of chosen dishes.  
  - Each dish shows image, price, quantity, total price, notes, and a remove button.  
  - Quantity and notes are editable.  
  - Total price is calculated.  
  - **Continue to Payment** button.  

---

### 💳 Payment View  
- Triggered by clicking **Continue to Payment**.  
- Payment options: **Credit Card** or **Cash**.  
- For credit card, fields include:  
  - Cardholder name, Card number, Expiration date, CVV number.  
- Cash requires no extra details.  
- Includes **Cancel** button and **Confirm Payment** button (shows success dialog).  

---

### 🛠️ Product (Category) Management View  
- Accessed by clicking **Settings Icon**.  
- Displays restaurant categories.  
- Allows adding new dishes: image + text fields for details.  
- Each dish has an **Edit** option to modify fields.  
- **Discard Changes** button cancels edits.  
- **Save Changes** button confirms edits and shows success message.  

---

## ⚙️ Features Summary  
✔️ Add and manage restaurant categories & dishes  
✔️ Place orders (Dine in, To go, Delivery)  
✔️ Dynamic order list with prices & quantities  
✔️ Payment system (Cash / Credit Card)  
✔️ Interactive UI with tooltips, edit, and validation  

---

## 🚀 Technologies & Concepts  
- **Object-Oriented Programming (OOP)** principles  
  - Encapsulation, Abstraction, Polymorphism, Inheritance  
- **GUI Design Concepts** (multi-view application)  
- **Data validation & user interaction**  

---

## 🏗️ How to Run  
1. Clone the repository:  
   ```bash
   git clone https://github.com/your-username/PointOfSaleSystem.git
   cd PointOfSaleSystem
   ```
2. Open the project in your IDE (e.g., Visual Studio, Eclipse, Code::Blocks).  
3. Build and run the application.  

---

## 📘 Notes  
- This project is a **course assignment** and can be extended into a full POS application.  
- Suggested improvements: database integration, receipt printing, and user authentication.  

---

## 👨‍🏫 Course Info  
- **Course**: Object Oriented Programming (10636212)  
- **Project**: Point of Sale (POS) System  
