package P0;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9668a;

    public final void j(int i10) {
        this.f9668a = i10 | this.f9668a;
    }

    public void k() {
        this.f9668a = 0;
    }

    protected final boolean l(int i10) {
        return (this.f9668a & i10) == i10;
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

    public final void r(int i10) {
        this.f9668a = i10;
    }
}
