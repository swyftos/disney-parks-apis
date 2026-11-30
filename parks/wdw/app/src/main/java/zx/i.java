package zx;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.a> fullGuestCardAdapterProvider;
    private final f module;

    private i(f fVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.a> jVar) {
        this.module = fVar;
        this.fullGuestCardAdapterProvider = jVar;
    }

    public static i a(f fVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.party.adapter.a> jVar) {
        return new i(fVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c<?, ?> c(f fVar, com.disney.wdpro.hawkeye.ui.hub.party.adapter.a aVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(fVar.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.hub.party.adapter.a) this.fullGuestCardAdapterProvider.get());
    }
}
