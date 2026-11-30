package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<d> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.facilityui.model.parkhours.c> navigationProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private f(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.facilityui.model.parkhours.c> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4, jm0.j<oo.j> jVar5) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.navigationProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.experienceRepositoryProvider = jVar5;
    }

    public static f a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<com.disney.wdpro.facilityui.model.parkhours.c> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4, jm0.j<oo.j> jVar5) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d c(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.model.parkhours.c cVar, com.disney.wdpro.commons.utils.l lVar, oo.j jVar) {
        return new d(context, xVar, cVar, lVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.facilityui.model.parkhours.c) this.navigationProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (oo.j) this.experienceRepositoryProvider.get());
    }
}
