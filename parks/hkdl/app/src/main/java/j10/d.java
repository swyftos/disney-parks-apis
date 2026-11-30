package j10;

import android.content.Context;
import dl0.e;
import dl0.j;
import hp.t;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements e<c> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<t> experienceCtasDAOProvider;
    private final j<dt.d> findOnMapProvider;
    private final j<l0> ioDispatcherProvider;

    private d(j<Context> jVar, j<qm.j> jVar2, j<t> jVar3, j<l0> jVar4, j<dt.d> jVar5) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.experienceCtasDAOProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.findOnMapProvider = jVar5;
    }

    public static d a(j<Context> jVar, j<qm.j> jVar2, j<t> jVar3, j<l0> jVar4, j<dt.d> jVar5) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static c c(Context context, qm.j jVar, t tVar, l0 l0Var, dt.d dVar) {
        return new c(context, jVar, tVar, l0Var, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (t) this.experienceCtasDAOProvider.get(), (l0) this.ioDispatcherProvider.get(), (dt.d) this.findOnMapProvider.get());
    }
}
