package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class m {
    private int a = 0;
    private a b = a.NUMERIC;

    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    m() {
    }

    int a() {
        return this.a;
    }

    void b(int i) {
        this.a += i;
    }

    boolean c() {
        return this.b == a.ALPHA;
    }

    boolean d() {
        return this.b == a.ISO_IEC_646;
    }

    void e() {
        this.b = a.ALPHA;
    }

    void f() {
        this.b = a.ISO_IEC_646;
    }

    void g() {
        this.b = a.NUMERIC;
    }

    void h(int i) {
        this.a = i;
    }
}
