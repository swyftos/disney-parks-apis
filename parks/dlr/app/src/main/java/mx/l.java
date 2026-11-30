package mx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final f module;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.common.adapter.b> sectionTitleAdapterProvider;

    private l(f fVar, tk0.j<com.disney.wdpro.hawkeye.ui.common.adapter.b> jVar) {
        this.module = fVar;
        this.sectionTitleAdapterProvider = jVar;
    }

    public static l a(f fVar, tk0.j<com.disney.wdpro.hawkeye.ui.common.adapter.b> jVar) {
        return new l(fVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c<?, ?> c(f fVar, com.disney.wdpro.hawkeye.ui.common.adapter.b bVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(fVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.common.adapter.b) this.sectionTitleAdapterProvider.get());
    }
}
