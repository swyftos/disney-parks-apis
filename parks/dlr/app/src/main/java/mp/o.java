package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> analyticsUtilsProvider;

    private o(tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static o a(tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new o(jVar, jVar2);
    }

    public static n c(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, com.disney.wdpro.analytics.k kVar) {
        return new n(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.analyticsUtilsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
