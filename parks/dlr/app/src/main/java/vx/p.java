package vx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<ux.a> {
    private final tk0.j<ux.b> dlrAssignGuestAnalyticsHelperProvider;
    private final k module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<ux.d> wdwAssignGuestAnalyticsHelperProvider;

    private p(k kVar, tk0.j<ux.b> jVar, tk0.j<ux.d> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3) {
        this.module = kVar;
        this.dlrAssignGuestAnalyticsHelperProvider = jVar;
        this.wdwAssignGuestAnalyticsHelperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static p a(k kVar, tk0.j<ux.b> jVar, tk0.j<ux.d> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3) {
        return new p(kVar, jVar, jVar2, jVar3);
    }

    public static ux.a c(k kVar, ux.b bVar, ux.d dVar, com.disney.wdpro.commons.n nVar) {
        return (ux.a) tk0.i.e(kVar.e(bVar, dVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ux.a get() {
        return c(this.module, (ux.b) this.dlrAssignGuestAnalyticsHelperProvider.get(), (ux.d) this.wdwAssignGuestAnalyticsHelperProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
