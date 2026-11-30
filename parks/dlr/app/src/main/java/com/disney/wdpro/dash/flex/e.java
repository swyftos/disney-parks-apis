package com.disney.wdpro.dash.flex;

import com.disney.wdpro.analytics.o;
import kotlinx.coroutines.l0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<b> {
    private final j<com.disney.wdpro.dash.dao.d> arcRepositoryProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<o> crashHelperProvider;
    private final j<l0> mainDispatcherProvider;

    private e(j<com.disney.wdpro.dash.dao.d> jVar, j<o> jVar2, j<l0> jVar3, j<l0> jVar4) {
        this.arcRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.coroutineDispatcherProvider = jVar3;
        this.mainDispatcherProvider = jVar4;
    }

    public static e a(j<com.disney.wdpro.dash.dao.d> jVar, j<o> jVar2, j<l0> jVar3, j<l0> jVar4) {
        return new e(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(com.disney.wdpro.dash.dao.d dVar, o oVar, l0 l0Var, l0 l0Var2) {
        return new b(dVar, oVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((com.disney.wdpro.dash.dao.d) this.arcRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
