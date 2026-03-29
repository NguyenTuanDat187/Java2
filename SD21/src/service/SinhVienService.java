/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.SinhVien;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sn456
 */
public class SinhVienService {

    // 
    private List<SinhVien> ListSV = new ArrayList<>();

    public SinhVienService() {

        ListSV.add(new SinhVien("Dũng", 20, "PH35", "Phú Đô", true));
        ListSV.add(new SinhVien("Kiên", 19, "PH34", "Cầu Giấy", true));
        ListSV.add(new SinhVien("Hoàng", 21, "PH33", "Quán Hoa", true));
        ListSV.add(new SinhVien("Lan", 22, "PH31", "Yên Hòa", false));
        ListSV.add(new SinhVien("Yến", 23, "PH32", "Mỹ Đình", false));

    }

    public List<SinhVien> getListSV() {
        return ListSV;
    }

    public void AddSv(SinhVien sinhVien) {
        ListSV.add(sinhVien);

    }

    public void updateSv(int index, SinhVien sinhVien) {
        ListSV.set(index, sinhVien);

    }

    public void deleteSv(int index) {
        ListSV.remove(index);
    }

    public void SapXep() {
        ListSV.sort((o1, o2) -> {
            return o1.getName().compareTo(o2.getName());
        });
    }
}
