package tw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<androidx.recyclerview.widget.r<vw.a, ?>> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a> admissionAdapterProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a> magicBandAssetAdapterProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a> mepAdapterProvider;
    private final h module;

    private k(h hVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a> jVar2, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a> jVar3) {
        this.module = hVar;
        this.admissionAdapterProvider = jVar;
        this.magicBandAssetAdapterProvider = jVar2;
        this.mepAdapterProvider = jVar3;
    }

    public static k a(h hVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a> jVar2, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a> jVar3) {
        return new k(hVar, jVar, jVar2, jVar3);
    }

    public static androidx.recyclerview.widget.r<vw.a, ?> c(h hVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a aVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a aVar3) {
        return (androidx.recyclerview.widget.r) tk0.i.e(hVar.c(aVar, aVar2, aVar3));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.recyclerview.widget.r<vw.a, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a) this.admissionAdapterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a) this.magicBandAssetAdapterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a) this.mepAdapterProvider.get());
    }
}
