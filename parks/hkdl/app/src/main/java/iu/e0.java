package iu;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e0 implements dl0.e<d0> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qt.h> facetCategoryConfigProvider;
    private final dl0.j<qt.m> facilityUIManagerProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private e0(dl0.j<Context> jVar, dl0.j<qm.j> jVar2, dl0.j<qt.m> jVar3, dl0.j<qt.h> jVar4, dl0.j<bp.l> jVar5) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.facilityUIManagerProvider = jVar3;
        this.facetCategoryConfigProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
    }

    public static e0 a(dl0.j<Context> jVar, dl0.j<qm.j> jVar2, dl0.j<qt.m> jVar3, dl0.j<qt.h> jVar4, dl0.j<bp.l> jVar5) {
        return new e0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d0 c(Context context, qm.j jVar, qt.m mVar, qt.h hVar, bp.l lVar) {
        return new d0(context, jVar, mVar, hVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        return c((Context) this.contextProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (qt.m) this.facilityUIManagerProvider.get(), (qt.h) this.facetCategoryConfigProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
