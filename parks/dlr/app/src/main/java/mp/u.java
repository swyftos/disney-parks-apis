package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class u implements tk0.e<t> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> analyticsUtilsProvider;

    private u(tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static u a(tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new u(jVar, jVar2);
    }

    public static t c(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, com.disney.wdpro.analytics.k kVar) {
        return new t(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.analyticsUtilsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
