package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class v3 {
    public final int a;
    public final int b;

    public v3(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Width and mHeight must be larger than zero!");
        }
        this.a = i;
        this.b = i2;
    }
}
