package aw;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<String> callingClassProvider;

    private e(jm0.j<String> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static e a(jm0.j<String> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(String str, com.disney.wdpro.analytics.k kVar) {
        return new d(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((String) this.callingClassProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
