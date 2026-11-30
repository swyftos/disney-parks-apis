package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b0 implements tk0.e<a0> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final tk0.j<pw.b> mbpNavigatorProvider;
    private final tk0.j<nw.a> softwareUpdateScreenConfigFactoryProvider;

    private b0(tk0.j<nw.a> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, tk0.j<pw.b> jVar3, tk0.j<nv.f> jVar4) {
        this.softwareUpdateScreenConfigFactoryProvider = jVar;
        this.mapToUiSectionProvider = jVar2;
        this.mbpNavigatorProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static b0 a(tk0.j<nw.a> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, tk0.j<pw.b> jVar3, tk0.j<nv.f> jVar4) {
        return new b0(jVar, jVar2, jVar3, jVar4);
    }

    public static a0 c(nw.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, pw.b bVar, nv.f fVar) {
        return new a0(aVar, lVar, bVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((nw.a) this.softwareUpdateScreenConfigFactoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (pw.b) this.mbpNavigatorProvider.get(), (nv.f) this.analyticsHelperProvider.get());
    }
}
