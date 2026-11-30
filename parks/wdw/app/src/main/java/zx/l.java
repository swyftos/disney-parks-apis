package zx;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<com.disney.wdpro.commons.adapter.c<?, ?>> {
    private final f module;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.common.adapter.b> sectionTitleAdapterProvider;

    private l(f fVar, jm0.j<com.disney.wdpro.hawkeye.ui.common.adapter.b> jVar) {
        this.module = fVar;
        this.sectionTitleAdapterProvider = jVar;
    }

    public static l a(f fVar, jm0.j<com.disney.wdpro.hawkeye.ui.common.adapter.b> jVar) {
        return new l(fVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c<?, ?> c(f fVar, com.disney.wdpro.hawkeye.ui.common.adapter.b bVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(fVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c<?, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.common.adapter.b) this.sectionTitleAdapterProvider.get());
    }
}
