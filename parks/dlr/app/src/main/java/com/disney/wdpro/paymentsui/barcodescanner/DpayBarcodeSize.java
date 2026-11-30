package com.disney.wdpro.paymentsui.barcodescanner;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DpayBarcodeSize implements Comparable<DpayBarcodeSize> {
    public final int height;
    public final int width;

    public DpayBarcodeSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DpayBarcodeSize dpayBarcodeSize = (DpayBarcodeSize) obj;
            if (this.width == dpayBarcodeSize.width && this.height == dpayBarcodeSize.height) {
                return true;
            }
        }
        return false;
    }

    public boolean fitsIn(DpayBarcodeSize dpayBarcodeSize) {
        return this.width <= dpayBarcodeSize.width && this.height <= dpayBarcodeSize.height;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public DpayBarcodeSize rotate() {
        return new DpayBarcodeSize(this.height, this.width);
    }

    public DpayBarcodeSize scale(int i, int i2) {
        return new DpayBarcodeSize((this.width * i) / i2, (this.height * i) / i2);
    }

    public DpayBarcodeSize scaleCrop(DpayBarcodeSize dpayBarcodeSize) {
        int i = this.width;
        int i2 = dpayBarcodeSize.height;
        int i3 = i * i2;
        int i4 = dpayBarcodeSize.width;
        int i5 = this.height;
        return i3 <= i4 * i5 ? new DpayBarcodeSize(i4, (i5 * i4) / i) : new DpayBarcodeSize((i * i2) / i5, i2);
    }

    public DpayBarcodeSize scaleFit(DpayBarcodeSize dpayBarcodeSize) {
        int i = this.width;
        int i2 = dpayBarcodeSize.height;
        int i3 = i * i2;
        int i4 = dpayBarcodeSize.width;
        int i5 = this.height;
        return i3 >= i4 * i5 ? new DpayBarcodeSize(i4, (i5 * i4) / i) : new DpayBarcodeSize((i * i2) / i5, i2);
    }

    public String toString() {
        return this.width + "x" + this.height;
    }

    @Override // java.lang.Comparable
    public int compareTo(DpayBarcodeSize dpayBarcodeSize) {
        int i = this.height * this.width;
        int i2 = dpayBarcodeSize.height * dpayBarcodeSize.width;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }
}
