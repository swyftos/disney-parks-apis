package e6;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12190a;

    public final void f(int i6) {
        this.f12190a = i6 | this.f12190a;
    }

    public void g() {
        this.f12190a = 0;
    }

    protected final boolean h(int i6) {
        return (this.f12190a & i6) == i6;
    }

    public final boolean j() {
        return h(268435456);
    }

    public final boolean l() {
        return h(4);
    }

    public final boolean m() {
        return h(134217728);
    }

    public final boolean n() {
        return h(1);
    }

    public final boolean o() {
        return h(536870912);
    }

    public final boolean p() {
        return h(67108864);
    }

    public final void q(int i6) {
        this.f12190a = i6;
    }
}
