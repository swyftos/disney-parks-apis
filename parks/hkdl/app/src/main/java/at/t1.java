package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t1 implements dl0.e<s1> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private t1(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<bp.l> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static t1 a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<bp.l> jVar3) {
        return new t1(jVar, jVar2, jVar3);
    }

    public static s1 c(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        return new s1(context, xVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s1 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
