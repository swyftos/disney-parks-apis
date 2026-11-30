package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h implements dl0.e<g> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private h(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<bp.l> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static h a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<bp.l> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static g c(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        return new g(context, xVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
