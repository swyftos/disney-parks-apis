package mp;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class s implements tk0.e<r> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> analyticsUtilsProvider;

    private s(tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static s a(tk0.j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new s(jVar, jVar2);
    }

    public static r c(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, com.disney.wdpro.analytics.k kVar) {
        return new r(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.analyticsUtilsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
