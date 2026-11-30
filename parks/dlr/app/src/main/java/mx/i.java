package mx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.a> fullGuestCardAdapterProvider;
    private final f module;

    private i(f fVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.a> jVar) {
        this.module = fVar;
        this.fullGuestCardAdapterProvider = jVar;
    }

    public static i a(f fVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.a> jVar) {
        return new i(fVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c<?, ?> c(f fVar, com.disney.wdpro.hawkeye.ui.hub.party.adapter.a aVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(fVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.hub.party.adapter.a) this.fullGuestCardAdapterProvider.get());
    }
}
