package com.disney.wdpro.park;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class y3 implements tk0.e<List<com.disney.wdpro.support.bottombar.k>> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.p> finderConfigurationRepositoryProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.splash.f> splashAnimationHelperProvider;

    private y3(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.splash.f> jVar2, tk0.j<yn.p> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.splashAnimationHelperProvider = jVar2;
        this.finderConfigurationRepositoryProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static y3 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.splash.f> jVar2, tk0.j<yn.p> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new y3(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static List<com.disney.wdpro.support.bottombar.k> c(n1 n1Var, Context context, com.disney.wdpro.park.splash.f fVar, yn.p pVar, com.disney.wdpro.commons.utils.a aVar) {
        return (List) tk0.i.e(n1Var.J0(context, fVar, pVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.support.bottombar.k> get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.park.splash.f) this.splashAnimationHelperProvider.get(), (yn.p) this.finderConfigurationRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
