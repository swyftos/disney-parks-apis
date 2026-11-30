package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class v0 implements tk0.e<u0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<yn.m> facilityStatusRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<yn.c0> schedulesRepositoryProvider;
    private final tk0.j<List<ro.z>> themeParksProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private v0(tk0.j<Context> jVar, tk0.j<yn.l> jVar2, tk0.j<yn.c0> jVar3, tk0.j<yn.m> jVar4, tk0.j<com.disney.wdpro.commons.x> jVar5, tk0.j<List<ro.z>> jVar6, tk0.j<y0> jVar7, tk0.j<com.disney.wdpro.commons.utils.l> jVar8) {
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.schedulesRepositoryProvider = jVar3;
        this.facilityStatusRepositoryProvider = jVar4;
        this.timeProvider = jVar5;
        this.themeParksProvider = jVar6;
        this.facilityConfigProvider = jVar7;
        this.glueTextUtilProvider = jVar8;
    }

    public static v0 a(tk0.j<Context> jVar, tk0.j<yn.l> jVar2, tk0.j<yn.c0> jVar3, tk0.j<yn.m> jVar4, tk0.j<com.disney.wdpro.commons.x> jVar5, tk0.j<List<ro.z>> jVar6, tk0.j<y0> jVar7, tk0.j<com.disney.wdpro.commons.utils.l> jVar8) {
        return new v0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static u0 c(Context context, yn.l lVar, yn.c0 c0Var, yn.m mVar, com.disney.wdpro.commons.x xVar, List<ro.z> list, y0 y0Var, com.disney.wdpro.commons.utils.l lVar2) {
        return new u0(context, lVar, c0Var, mVar, xVar, list, y0Var, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u0 get() {
        return c((Context) this.contextProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (yn.c0) this.schedulesRepositoryProvider.get(), (yn.m) this.facilityStatusRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (List) this.themeParksProvider.get(), (y0) this.facilityConfigProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
