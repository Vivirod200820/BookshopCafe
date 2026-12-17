# The Page & Pour Bookshop Cafe

## Description
**The Page & Pour Bookshop Cafe** is an interactive object oriented Java console application built for AP Computer Science A. It models a cozy independent bookshop and cafe where customerscan browse books, drinks, and pastries, search the catalog, build an order with live inventory updates, visit the interactive cafe front for cuated pairings, and check out with combo discounts, loyalty membership pricing, and tax.
## How to Play
1. Run 'Main.java' in your Java terminal.
2. Enter your name and specify whether you are a loyalty member ('yes' or 'no').
3. Choose an option from the interactive menu ('1'-'6'):
   - **1. View Full Catalog & Shelf Labels:** Browse all available books, drinks, and pastries along with stock counts, shelf labels ('Book.getShelfLabel()'), and estimated prep times ('CafeItem.estimatePrepMinutes()').
   - **2. Search Catalog by Keyword:** Search available items by keyword (for example, 'matcha' or 'croissant').
   - **3. Add Item to Order by ID:** Add a specific book ('B1'-'B5'), drink ('C1'-'C4'), or pastry ('P1'-'P5') to your order and see remaining stock update live.
   - **4. View Order Summary & Checkout:** View your itemized order, the most expensive item ('Order.getMostExpensiveItem()'), subtotal/combo/member discounts ('Order.calculateSubtotal()'), and final total with tax ('Order.calculateTotal(double taxRate)').
   - **5. Exit:** Close the application.
   - **6. Visit Cafe Front & Book Pairings:** Pick a cozy reading spot and claim a curated book + cafe pairing bundle.
   
## Special Features
 - **Interactive Cafe Front & Reading Nooks:** Choose between the *Rainy Bay Window Seat*, *Velvet Armchair by the Bookshelves*, or *Sunny Garden Patio Table* to get a tailored book and drink/pastry pairing with a '$1.50' budle discount.
 - **Expanded Cozy Menu:** Includes books alongside drinks (such as matcha and cold brew) and pastries (such as croissants, cinnamon buns, and scones).
 - **Live StockTracking & Out-of-Stock Feedback:** Automatically decrements stock when items are ordered and notifies customers when an itemis out of stock.
 - **OOP Architecture & Algorithmic Complexity:** Built around an abstract 'StoreItem' superclass with 'Book' and 'CafeItem' subclasses (using inheritance, overloaded constructors, static counters, object comparison via 'isMoreExpensive Than', and 'Order' management).