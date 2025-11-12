package poly.cafe.manager;

import poly.cafe.entity.Bill;

public interface BillController extends CrudController<Bill> {

    void fillBillDetails(); // tải và hiển thị chi tiết phiếu

    void selectTimeRange(); // xử lý chọn khoảng thời gian trong cboTimeRanges

}
