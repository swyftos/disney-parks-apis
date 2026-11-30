package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<d> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<cu.c> navigationProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private f(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<cu.c> jVar3, dl0.j<bp.l> jVar4, dl0.j<js.j> jVar5) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.navigationProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.experienceRepositoryProvider = jVar5;
    }

    public static f a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<cu.c> jVar3, dl0.j<bp.l> jVar4, dl0.j<js.j> jVar5) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d c(Context context, com.disney.wdpro.commons.x xVar, cu.c cVar, bp.l lVar, js.j jVar) {
        return new d(context, xVar, cVar, lVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (cu.c) this.navigationProvider.get(), (bp.l) this.glueTextUtilProvider.get(), (js.j) this.experienceRepositoryProvider.get());
    }
}
