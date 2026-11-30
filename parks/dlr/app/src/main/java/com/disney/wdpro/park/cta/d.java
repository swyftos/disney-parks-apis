package com.disney.wdpro.park.cta;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.dash.dao.s;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d implements e<c> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<s> experienceCtasDAOProvider;
    private final j<ho.e> findOnMapProvider;
    private final j<l0> ioDispatcherProvider;

    private d(j<Context> jVar, j<k> jVar2, j<s> jVar3, j<l0> jVar4, j<ho.e> jVar5) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.experienceCtasDAOProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
        this.findOnMapProvider = jVar5;
    }

    public static d a(j<Context> jVar, j<k> jVar2, j<s> jVar3, j<l0> jVar4, j<ho.e> jVar5) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static c c(Context context, k kVar, s sVar, l0 l0Var, ho.e eVar) {
        return new c(context, kVar, sVar, l0Var, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (k) this.analyticsHelperProvider.get(), (s) this.experienceCtasDAOProvider.get(), (l0) this.ioDispatcherProvider.get(), (ho.e) this.findOnMapProvider.get());
    }
}
