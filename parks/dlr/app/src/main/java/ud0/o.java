package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class o extends q {
    private final String b;
    private final int c;
    private final boolean d;

    o(int i, String str) {
        super(i);
        this.b = str;
        this.d = false;
        this.c = 0;
    }

    String b() {
        return this.b;
    }

    int c() {
        return this.c;
    }

    boolean d() {
        return this.d;
    }

    o(int i, String str, int i2) {
        super(i);
        this.d = true;
        this.c = i2;
        this.b = str;
    }
}
