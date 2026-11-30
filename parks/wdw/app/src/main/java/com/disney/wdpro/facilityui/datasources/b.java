package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityUIManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> finderMapPinMapperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private b(jm0.j<com.disney.wdpro.facilityui.manager.p> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2, jm0.j<l0> jVar3, jm0.j<Context> jVar4, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> jVar5) {
        this.facilityUIManagerProvider = jVar;
        this.glueTextUtilProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
        this.contextProvider = jVar4;
        this.finderMapPinMapperProvider = jVar5;
    }

    public static b a(jm0.j<com.disney.wdpro.facilityui.manager.p> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2, jm0.j<l0> jVar3, jm0.j<Context> jVar4, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> jVar5) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(com.disney.wdpro.facilityui.manager.p pVar, com.disney.wdpro.commons.utils.l lVar, l0 l0Var, Context context, com.disney.wdpro.facilityui.datasources.mappers.i iVar) {
        return new a(pVar, lVar, l0Var, context, iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.facilityui.manager.p) this.facilityUIManagerProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (l0) this.backgroundDispatcherProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.i) this.finderMapPinMapperProvider.get());
    }
}
