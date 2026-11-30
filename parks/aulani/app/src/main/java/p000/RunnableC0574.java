package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖϖϖχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class RunnableC0574<TCallbackObject> implements Runnable {

    /* JADX INFO: renamed from: Ж04160416Ж04160416Ж, reason: contains not printable characters */
    private final boolean f26550416041604160416;

    /* JADX INFO: renamed from: Ж0416Ж041604160416Ж, reason: contains not printable characters */
    private final InterfaceC0599 f26560416041604160416;

    /* JADX INFO: renamed from: Ж0416ЖЖ04160416Ж, reason: contains not printable characters */
    private final InterfaceC0590<TCallbackObject> f2657041604160416;

    /* JADX INFO: renamed from: ЖЖ0416041604160416Ж, reason: contains not printable characters */
    private TCallbackObject f26580416041604160416;

    /* JADX INFO: renamed from: ЖЖ0416Ж04160416Ж, reason: contains not printable characters */
    private final long f2659041604160416;

    /* JADX INFO: renamed from: ЖЖЖ041604160416Ж, reason: contains not printable characters */
    private boolean f2660041604160416;

    public RunnableC0574(InterfaceC0599 interfaceC0599, InterfaceC0590<TCallbackObject> interfaceC0590, long j) {
        this(interfaceC0599, interfaceC0590, j, false);
    }

    public RunnableC0574(InterfaceC0599 interfaceC0599, InterfaceC0590<TCallbackObject> interfaceC0590, long j, boolean z) {
        this.f26560416041604160416 = interfaceC0599;
        this.f2659041604160416 = j;
        this.f2657041604160416 = interfaceC0590;
        this.f26550416041604160416 = z;
        this.f2660041604160416 = false;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        if (this.f2660041604160416) {
            this.f2657041604160416.mo733041A(this.f26580416041604160416);
            if (this.f26550416041604160416) {
                z = false;
            } else {
                this.f26560416041604160416.mo217204450445(this, this.f2659041604160416);
                z = true;
            }
            this.f2660041604160416 = z;
        }
    }

    /* JADX INFO: renamed from: х0445044504450445хх, reason: contains not printable characters */
    public boolean m22370445044504450445() {
        return this.f2660041604160416;
    }

    /* JADX INFO: renamed from: х04450445хх0445х, reason: contains not printable characters */
    public void m2238044504450445(TCallbackObject tcallbackobject, long j) {
        this.f26580416041604160416 = tcallbackobject;
        this.f2660041604160416 = true;
        this.f26560416041604160416.mo217204450445(this, j);
    }

    /* JADX INFO: renamed from: х0445х04450445хх, reason: contains not printable characters */
    public void m2239044504450445() {
        this.f2660041604160416 = false;
        this.f26560416041604160416.mo21740445(this);
    }

    /* JADX INFO: renamed from: х0445ххх0445х, reason: contains not printable characters */
    public void m224004450445(long j) {
        m2238044504450445(null, j);
    }

    /* JADX INFO: renamed from: хх044504450445хх, reason: contains not printable characters */
    public long m2241044504450445() {
        return this.f2659041604160416;
    }

    /* JADX INFO: renamed from: хх0445хх0445х, reason: contains not printable characters */
    public void m224204450445(TCallbackObject tcallbackobject) {
        m2238044504450445(tcallbackobject, this.f2659041604160416);
    }

    /* JADX INFO: renamed from: ххххх0445х, reason: contains not printable characters */
    public void m22430445() {
        m2238044504450445(null, this.f2659041604160416);
    }
}
