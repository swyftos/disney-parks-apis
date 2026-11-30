package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum jd {
    RAW(0),
    UTF8(1),
    UTF16(2),
    INT8(65),
    INT16(66),
    INT32(67),
    FLOAT32(23),
    FLOAT64(24),
    IMAGE(13),
    BMP(27);

    private final int value;

    jd(int i) {
        this.value = i;
    }
}
