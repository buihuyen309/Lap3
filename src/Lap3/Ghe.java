package Lap3;

/**
 * @description:  Ghe.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      21 Sept 2025 15:06:43
 */

public class Ghe extends CoSoVatChat {
    private boolean coTuaGhe;

    public Ghe(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan, boolean coTuaGhe) {
        super(ma, chatLieu, kichCo, soChan);
        this.coTuaGhe = coTuaGhe;
    }

    public boolean isCoTuaGhe() {
        return coTuaGhe;
    }

    public void setCoTuaGhe(boolean coTuaGhe) {
        this.coTuaGhe = coTuaGhe;
    }

    @Override
    public double canNang() {
        return getSoChan() * 10 + (coTuaGhe ? 20 : 0);
    }

    @Override
    public String toString() {
        return String.format("Ghe[%s, coTuaGhe=%b, canNang=%.2f]",
                super.toString(),
                coTuaGhe,
                canNang());
    }
}

