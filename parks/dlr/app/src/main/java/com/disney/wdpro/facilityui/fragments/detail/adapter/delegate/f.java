package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f implements tk0.e<d> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.facilityui.model.parkhours.c> navigationProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private f(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<com.disney.wdpro.facilityui.model.parkhours.c> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4, tk0.j<yn.i> jVar5) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.navigationProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.experienceRepositoryProvider = jVar5;
    }

    public static f a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<com.disney.wdpro.facilityui.model.parkhours.c> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4, tk0.j<yn.i> jVar5) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d c(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.model.parkhours.c cVar, com.disney.wdpro.commons.utils.l lVar, yn.i iVar) {
        return new d(context, xVar, cVar, lVar, iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.facilityui.model.parkhours.c) this.navigationProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (yn.i) this.experienceRepositoryProvider.get());
    }
}
