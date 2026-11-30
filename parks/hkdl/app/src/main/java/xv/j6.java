package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j6 implements dl0.e<com.disney.wdpro.park.hubcampaign.b0> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private j6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static j6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new j6(a6Var, jVar);
    }

    public static com.disney.wdpro.park.hubcampaign.b0 c(a6 a6Var, jw.f fVar) {
        return (com.disney.wdpro.park.hubcampaign.b0) dl0.i.e(a6Var.i(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.hubcampaign.b0 get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
