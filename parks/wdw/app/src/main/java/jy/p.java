package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<iy.a> {
    private final jm0.j<iy.b> dlrAssignGuestAnalyticsHelperProvider;
    private final k module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<iy.d> wdwAssignGuestAnalyticsHelperProvider;

    private p(k kVar, jm0.j<iy.b> jVar, jm0.j<iy.d> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3) {
        this.module = kVar;
        this.dlrAssignGuestAnalyticsHelperProvider = jVar;
        this.wdwAssignGuestAnalyticsHelperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static p a(k kVar, jm0.j<iy.b> jVar, jm0.j<iy.d> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3) {
        return new p(kVar, jVar, jVar2, jVar3);
    }

    public static iy.a c(k kVar, iy.b bVar, iy.d dVar, com.disney.wdpro.commons.n nVar) {
        return (iy.a) jm0.i.e(kVar.e(bVar, dVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public iy.a get() {
        return c(this.module, (iy.b) this.dlrAssignGuestAnalyticsHelperProvider.get(), (iy.d) this.wdwAssignGuestAnalyticsHelperProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
