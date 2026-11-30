package k6;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class a {
    private int a;

    public final void a(int i) {
        this.a = i | this.a;
    }

    public void c() {
        this.a = 0;
    }

    protected final boolean d(int i) {
        return (this.a & i) == i;
    }

    public final boolean e() {
        return d(268435456);
    }

    public final boolean f() {
        return d(4);
    }

    public final boolean g() {
        return d(134217728);
    }

    public final boolean h() {
        return d(1);
    }

    public final boolean i() {
        return d(536870912);
    }

    public final boolean j() {
        return d(67108864);
    }

    public final void k(int i) {
        this.a = i;
    }
}
