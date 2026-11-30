package gx;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<androidx.recyclerview.widget.r<ix.a, ?>> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a> admissionAdapterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a> magicBandAssetAdapterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a> mepAdapterProvider;
    private final h module;

    private k(h hVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a> jVar2, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a> jVar3) {
        this.module = hVar;
        this.admissionAdapterProvider = jVar;
        this.magicBandAssetAdapterProvider = jVar2;
        this.mepAdapterProvider = jVar3;
    }

    public static k a(h hVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a> jVar2, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a> jVar3) {
        return new k(hVar, jVar, jVar2, jVar3);
    }

    public static androidx.recyclerview.widget.r<ix.a, ?> c(h hVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a aVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a aVar3) {
        return (androidx.recyclerview.widget.r) jm0.i.e(hVar.c(aVar, aVar2, aVar3));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.recyclerview.widget.r<ix.a, ?> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a) this.admissionAdapterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a) this.magicBandAssetAdapterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a) this.mepAdapterProvider.get());
    }
}
