package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h0 implements dl0.e<g0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private h0(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static h0 a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new h0(jVar, jVar2);
    }

    public static g0 c(Context context, bp.l lVar) {
        return new g0(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g0 get() {
        return c((Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
