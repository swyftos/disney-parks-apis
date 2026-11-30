package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapperProvider;
    private final tk0.j<pw.b> mbpNavigatorProvider;

    private g(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, tk0.j<pw.b> jVar2, tk0.j<nv.f> jVar3) {
        this.mapperProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static g a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, tk0.j<pw.b> jVar2, tk0.j<nv.f> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static f c(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, pw.b bVar, nv.f fVar) {
        return new f(lVar, bVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapperProvider.get(), (pw.b) this.mbpNavigatorProvider.get(), (nv.f) this.analyticsHelperProvider.get());
    }
}
