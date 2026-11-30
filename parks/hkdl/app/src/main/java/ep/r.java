package ep;

import android.content.Context;
import bp.l;
import dl0.e;
import dl0.j;
import js.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class r implements e<q> {
    private final j<Context> contextProvider;
    private final j<f> dashboardRepositoryProvider;
    private final j<l> glueTextUtilProvider;

    private r(j<Context> jVar, j<f> jVar2, j<l> jVar3) {
        this.contextProvider = jVar;
        this.dashboardRepositoryProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static r a(j<Context> jVar, j<f> jVar2, j<l> jVar3) {
        return new r(jVar, jVar2, jVar3);
    }

    public static q c(Context context, f fVar, l lVar) {
        return new q(context, fVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((Context) this.contextProvider.get(), (f) this.dashboardRepositoryProvider.get(), (l) this.glueTextUtilProvider.get());
    }
}
