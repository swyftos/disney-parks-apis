package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements jm0.e<a1> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<oo.n> facilityStatusRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<oo.e0> schedulesRepositoryProvider;
    private final jm0.j<List<gp.a0>> themeParksProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private b1(jm0.j<Context> jVar, jm0.j<oo.m> jVar2, jm0.j<oo.e0> jVar3, jm0.j<oo.n> jVar4, jm0.j<com.disney.wdpro.commons.x> jVar5, jm0.j<List<gp.a0>> jVar6, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar7, jm0.j<com.disney.wdpro.commons.utils.l> jVar8) {
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.schedulesRepositoryProvider = jVar3;
        this.facilityStatusRepositoryProvider = jVar4;
        this.timeProvider = jVar5;
        this.themeParksProvider = jVar6;
        this.facilityConfigProvider = jVar7;
        this.glueTextUtilProvider = jVar8;
    }

    public static b1 a(jm0.j<Context> jVar, jm0.j<oo.m> jVar2, jm0.j<oo.e0> jVar3, jm0.j<oo.n> jVar4, jm0.j<com.disney.wdpro.commons.x> jVar5, jm0.j<List<gp.a0>> jVar6, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar7, jm0.j<com.disney.wdpro.commons.utils.l> jVar8) {
        return new b1(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static a1 c(Context context, oo.m mVar, oo.e0 e0Var, oo.n nVar, com.disney.wdpro.commons.x xVar, List<gp.a0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.commons.utils.l lVar) {
        return new a1(context, mVar, e0Var, nVar, xVar, list, y0Var, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a1 get() {
        return c((Context) this.contextProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (oo.e0) this.schedulesRepositoryProvider.get(), (oo.n) this.facilityStatusRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (List) this.themeParksProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
