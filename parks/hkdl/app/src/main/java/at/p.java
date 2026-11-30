package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p implements dl0.e<o> {
    private final dl0.j<ps.c> analyticsTrackerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private p(dl0.j<Context> jVar, dl0.j<ps.c> jVar2, dl0.j<bp.l> jVar3) {
        this.contextProvider = jVar;
        this.analyticsTrackerProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static p a(dl0.j<Context> jVar, dl0.j<ps.c> jVar2, dl0.j<bp.l> jVar3) {
        return new p(jVar, jVar2, jVar3);
    }

    public static o c(Context context, ps.c cVar, bp.l lVar) {
        return new o(context, cVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.contextProvider.get(), (ps.c) this.analyticsTrackerProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
