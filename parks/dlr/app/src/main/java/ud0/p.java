package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class p extends q {
    private final int b;
    private final int c;

    p(int i, int i2, int i3) throws com.google.zxing.h {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw com.google.zxing.h.a();
        }
        this.b = i2;
        this.c = i3;
    }

    int b() {
        return this.b;
    }

    int c() {
        return this.c;
    }

    boolean d() {
        return this.b == 10;
    }

    boolean e() {
        return this.c == 10;
    }
}
