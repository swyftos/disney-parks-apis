package jy;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements jm0.e<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.b> dlrAssignGuestAdapterViewTypeFactoryProvider;
    private final k module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.e> wdwAssignGuestAdapterViewTypeFactoryProvider;

    private t(k kVar, jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.e> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.b> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3) {
        this.module = kVar;
        this.wdwAssignGuestAdapterViewTypeFactoryProvider = jVar;
        this.dlrAssignGuestAdapterViewTypeFactoryProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static t a(k kVar, jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.e> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.link.assignGuest.item.b> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3) {
        return new t(kVar, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a c(k kVar, com.disney.wdpro.hawkeye.ui.link.assignGuest.item.e eVar, com.disney.wdpro.hawkeye.ui.link.assignGuest.item.b bVar, com.disney.wdpro.commons.n nVar) {
        return (com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a) jm0.i.e(kVar.i(eVar, bVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.link.assignGuest.item.e) this.wdwAssignGuestAdapterViewTypeFactoryProvider.get(), (com.disney.wdpro.hawkeye.ui.link.assignGuest.item.b) this.dlrAssignGuestAdapterViewTypeFactoryProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
