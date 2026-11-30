package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p0 implements dl0.e<o0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private p0(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar2, dl0.j<bp.l> jVar3) {
        this.contextProvider = jVar;
        this.facilityConfigProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static p0 a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar2, dl0.j<bp.l> jVar3) {
        return new p0(jVar, jVar2, jVar3);
    }

    public static o0 c(Context context, com.disney.wdpro.facilityui.fragments.y0 y0Var, bp.l lVar) {
        return new o0(context, y0Var, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
