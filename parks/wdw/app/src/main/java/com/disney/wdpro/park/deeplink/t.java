package com.disney.wdpro.park.deeplink;

import android.content.Context;
import android.os.Handler;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class t implements jm0.e<s> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<i> customDeepLinkHandlerProvider;
    private final jm0.j<ym.a> deepLinkManagerProvider;
    private final jm0.j<v> dynamicDeepLinkProcessorProvider;
    private final jm0.j<Handler> handlerProvider;
    private final jm0.j<l0> mainDispatcherProvider;

    private t(jm0.j<Context> jVar, jm0.j<ym.a> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<i> jVar5, jm0.j<v> jVar6, jm0.j<Handler> jVar7, jm0.j<l0> jVar8, jm0.j<l0> jVar9) {
        this.contextProvider = jVar;
        this.deepLinkManagerProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.customDeepLinkHandlerProvider = jVar5;
        this.dynamicDeepLinkProcessorProvider = jVar6;
        this.handlerProvider = jVar7;
        this.coroutineDispatcherProvider = jVar8;
        this.mainDispatcherProvider = jVar9;
    }

    public static t a(jm0.j<Context> jVar, jm0.j<ym.a> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<i> jVar5, jm0.j<v> jVar6, jm0.j<Handler> jVar7, jm0.j<l0> jVar8, jm0.j<l0> jVar9) {
        return new t(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static s c(Context context, ym.a aVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.analytics.o oVar, i iVar, v vVar, Handler handler, l0 l0Var, l0 l0Var2) {
        return new s(context, aVar, kVar, oVar, iVar, vVar, handler, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (ym.a) this.deepLinkManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (i) this.customDeepLinkHandlerProvider.get(), (v) this.dynamicDeepLinkProcessorProvider.get(), (Handler) this.handlerProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
