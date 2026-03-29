package service;

import entity.DongVat;
import java.util.ArrayList;
import java.util.List;

public class DongVatService {

    // Danh sách chứa các đối tượng động vật
    private List<DongVat> ListDV = new ArrayList<>();

    // Constructor khởi tạo dữ liệu mẫu ban đầu
    public DongVatService() {
        ListDV.add(new DongVat("DV01", "Bò", 3, true));
        ListDV.add(new DongVat("DV02", "Chó", 5, true));
        ListDV.add(new DongVat("DV03", "Mèo", 2, false));
    }

    // Trả về toàn bộ danh sách động vật
    public List<DongVat> getListDV() {
        return ListDV;
    }

    // Thêm một đối tượng động vật mới vào danh sách
    public void AddDongVat(DongVat dongVat) {
        ListDV.add(dongVat);
    }

    // Cập nhật thông tin động vật tại vị trí i
    public void UpdateDv(int i, DongVat dongVat) {
        ListDV.set(i, dongVat);
    }

    // Xóa động vật tại vị trí i trong danh sách
    public void XoaDv(int i) {
        ListDV.remove(i);
    }

    // Sắp xếp danh sách theo tên động vật (tăng dần theo Alphabet)
    public void sapxep() {
        ListDV.sort((o1, o2) -> o1.getTendv().compareTo(o2.getTendv()));
    }

    // Tìm kiếm động vật theo khoảng cân nặng (min đến max)
    public List<DongVat> timKiemTheoCanNang(float min, float max) {
        List<DongVat> ketQua = new ArrayList<>();
        for (DongVat dv : ListDV) {
            if (dv.getCannang() >= min && dv.getCannang() <= max) {
                ketQua.add(dv);
            }
        }
        return ketQua;
    }

    // Tìm vị trí động vật trong danh sách theo mã động vật
    public int timViTriTheoMa(String ma) {
        for (int i = 0; i < ListDV.size(); i++) {
            if (ListDV.get(i).getMadv().equals(ma)) {
                return i; // Trả về vị trí tìm thấy
            }
        }
        return -1; // Không tìm thấy
    }
}
