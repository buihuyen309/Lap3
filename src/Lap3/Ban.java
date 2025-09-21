package Lap3;

/**
 * @description:  Ban.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      21 Sept 2025 14:58:52
 */

public class Ban {
	private double doDai;
	private double doRong;
	
	
	public Ban(double doDai, double doRong) {
		setDoDai(doDai);
		setDoRong(doRong);
	}


	public double getDoDai() {
		return doDai;
	}


	public void setDoDai(double doDai) {
		if (doDai <= 0) throw new IllegalArgumentException("Độ dài phải > 0");
		this.doDai = doDai;
	}


	public double getDoRong() {
		return doRong;
	}


	public void setDoRong(double doRong) {
		if (doRong <= 0) throw new IllegalArgumentException("Độ rộng phải > 0");
		this.doRong = doRong;
	}
	public double canNang() {
        return doDai * doRong * 10 + getSoChan() * 10;
    }
	private int getSoChan() {
		return 0;
	}


	@Override
		public String toString() {
			return String.format("%.2f | %.2f | %.2f",
					doDai,
					doRong,
					canNang()
					);
		}
	
	
	
	

}
