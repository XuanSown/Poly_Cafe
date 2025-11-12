package poly.cafe.ui;

import poly.cafe.entity.Bill;

public interface drinkcontroller {
    void setBill(Bill bill); // nhận bill từ BillJDialog
    void open(); // hiển thị loại và đồ uống
    void fillCategories(); // tải và hiển thị loại đồ uống
    void fillDrinks(); // tải và hiển thị đồ uống
    void addDrinkToBill(); // thêm đồ uống và
}
