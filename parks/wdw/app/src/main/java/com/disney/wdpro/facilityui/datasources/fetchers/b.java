package com.disney.wdpro.facilityui.datasources.fetchers;

import com.disney.wdpro.facilityui.manager.p;
import gp.b0;
import java.util.List;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<p> facilityManagerProvider;
    private final jm0.j<List<b0>> propertiesProvider;

    private b(jm0.j<p> jVar, jm0.j<List<b0>> jVar2, jm0.j<l0> jVar3) {
        this.facilityManagerProvider = jVar;
        this.propertiesProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static b a(jm0.j<p> jVar, jm0.j<List<b0>> jVar2, jm0.j<l0> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(p pVar, List<b0> list, l0 l0Var) {
        return new a(pVar, list, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((p) this.facilityManagerProvider.get(), (List) this.propertiesProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
