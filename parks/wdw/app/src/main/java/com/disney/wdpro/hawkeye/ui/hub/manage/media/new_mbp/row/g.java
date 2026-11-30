package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapperProvider;
    private final jm0.j<cx.b> mbpNavigatorProvider;

    private g(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, jm0.j<cx.b> jVar2, jm0.j<aw.f> jVar3) {
        this.mapperProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static g a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, jm0.j<cx.b> jVar2, jm0.j<aw.f> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static f c(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, cx.b bVar, aw.f fVar) {
        return new f(lVar, bVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapperProvider.get(), (cx.b) this.mbpNavigatorProvider.get(), (aw.f) this.analyticsHelperProvider.get());
    }
}
