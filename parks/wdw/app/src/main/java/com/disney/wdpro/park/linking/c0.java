package com.disney.wdpro.park.linking;

import android.content.Context;
import java.util.Map;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class c0 implements jm0.e<b0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<e0> searchEntitlementHandlerProvider;
    private final jm0.j<Map<y80.b, y80.d>> validatorsProvider;

    private c0(jm0.j<oo.j> jVar, jm0.j<Map<y80.b, y80.d>> jVar2, jm0.j<Context> jVar3, jm0.j<e0> jVar4, jm0.j<l0> jVar5) {
        this.experienceRepositoryProvider = jVar;
        this.validatorsProvider = jVar2;
        this.contextProvider = jVar3;
        this.searchEntitlementHandlerProvider = jVar4;
        this.coroutineDispatcherProvider = jVar5;
    }

    public static c0 a(jm0.j<oo.j> jVar, jm0.j<Map<y80.b, y80.d>> jVar2, jm0.j<Context> jVar3, jm0.j<e0> jVar4, jm0.j<l0> jVar5) {
        return new c0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b0 c(oo.j jVar, Map<y80.b, y80.d> map, Context context, e0 e0Var, l0 l0Var) {
        return new b0(jVar, map, context, e0Var, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((oo.j) this.experienceRepositoryProvider.get(), (Map) this.validatorsProvider.get(), (Context) this.contextProvider.get(), (e0) this.searchEntitlementHandlerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
