package Q0;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3729a;

    public final void j(int i5) {
        this.f3729a = i5 | this.f3729a;
    }

    public void k() {
        this.f3729a = 0;
    }

    protected final boolean l(int i5) {
        return (this.f3729a & i5) == i5;
    }

    public final boolean m() {
        return l(268435456);
    }

    public final boolean n() {
        return l(4);
    }

    public final boolean o() {
        return l(134217728);
    }

    public final boolean p() {
        return l(1);
    }

    public final boolean q() {
        return l(536870912);
    }

    public final void r(int i5) {
        this.f3729a = i5;
    }
}
