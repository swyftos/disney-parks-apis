package mx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final f module;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.f> sectionTitleAdapterProvider;

    private k(f fVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.f> jVar) {
        this.module = fVar;
        this.sectionTitleAdapterProvider = jVar;
    }

    public static k a(f fVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.f> jVar) {
        return new k(fVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c<?, ?> c(f fVar, com.disney.wdpro.hawkeye.ui.hub.party.adapter.f fVar2) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(fVar.e(fVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.hub.party.adapter.f) this.sectionTitleAdapterProvider.get());
    }
}
