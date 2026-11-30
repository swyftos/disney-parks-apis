package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y implements dl0.e<x> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ps.c> facilityUIAnalyticsTrackerProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private y(dl0.j<Context> jVar, dl0.j<ps.c> jVar2, dl0.j<bp.l> jVar3) {
        this.contextProvider = jVar;
        this.facilityUIAnalyticsTrackerProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static y a(dl0.j<Context> jVar, dl0.j<ps.c> jVar2, dl0.j<bp.l> jVar3) {
        return new y(jVar, jVar2, jVar3);
    }

    public static x c(Context context, ps.c cVar, bp.l lVar) {
        return new x(context, cVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.contextProvider.get(), (ps.c) this.facilityUIAnalyticsTrackerProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
