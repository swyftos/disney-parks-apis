package com.disney.wdpro.park.linking;

import android.content.Context;
import java.util.Map;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c0 implements tk0.e<b0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<e0> searchEntitlementHandlerProvider;
    private final tk0.j<Map<y70.b, y70.d>> validatorsProvider;

    private c0(tk0.j<yn.i> jVar, tk0.j<Map<y70.b, y70.d>> jVar2, tk0.j<Context> jVar3, tk0.j<e0> jVar4, tk0.j<l0> jVar5) {
        this.experienceRepositoryProvider = jVar;
        this.validatorsProvider = jVar2;
        this.contextProvider = jVar3;
        this.searchEntitlementHandlerProvider = jVar4;
        this.coroutineDispatcherProvider = jVar5;
    }

    public static c0 a(tk0.j<yn.i> jVar, tk0.j<Map<y70.b, y70.d>> jVar2, tk0.j<Context> jVar3, tk0.j<e0> jVar4, tk0.j<l0> jVar5) {
        return new c0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b0 c(yn.i iVar, Map<y70.b, y70.d> map, Context context, e0 e0Var, l0 l0Var) {
        return new b0(iVar, map, context, e0Var, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((yn.i) this.experienceRepositoryProvider.get(), (Map) this.validatorsProvider.get(), (Context) this.contextProvider.get(), (e0) this.searchEntitlementHandlerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
