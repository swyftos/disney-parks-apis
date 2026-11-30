package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r6 implements dl0.e<com.disney.wdpro.park.fragments.r4> {
    private final a6 module;

    private r6(a6 a6Var) {
        this.module = a6Var;
    }

    public static r6 a(a6 a6Var) {
        return new r6(a6Var);
    }

    public static com.disney.wdpro.park.fragments.r4 c(a6 a6Var) {
        return (com.disney.wdpro.park.fragments.r4) dl0.i.e(a6Var.q());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.fragments.r4 get() {
        return c(this.module);
    }
}
