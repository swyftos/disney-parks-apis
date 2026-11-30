package kn0;

import android.content.Context;
import bp.l;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;
import qt.m;
import vs.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<l0> backgroundDispatcherProvider;
    private final j<Context> contextProvider;
    private final j<m> facilityUIManagerProvider;
    private final j<i> finderMapPinMapperProvider;
    private final j<l> glueTextUtilProvider;

    private b(j<m> jVar, j<l> jVar2, j<l0> jVar3, j<Context> jVar4, j<i> jVar5) {
        this.facilityUIManagerProvider = jVar;
        this.glueTextUtilProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
        this.contextProvider = jVar4;
        this.finderMapPinMapperProvider = jVar5;
    }

    public static b a(j<m> jVar, j<l> jVar2, j<l0> jVar3, j<Context> jVar4, j<i> jVar5) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(m mVar, l lVar, l0 l0Var, Context context, i iVar) {
        return new a(mVar, lVar, l0Var, context, iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((m) this.facilityUIManagerProvider.get(), (l) this.glueTextUtilProvider.get(), (l0) this.backgroundDispatcherProvider.get(), (Context) this.contextProvider.get(), (i) this.finderMapPinMapperProvider.get());
    }
}
