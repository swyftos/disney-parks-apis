package com.disney.wdpro.park.deeplink;

import android.content.Context;
import android.os.Handler;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t implements tk0.e<s> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<i> customDeepLinkHandlerProvider;
    private final tk0.j<fm.a> deepLinkManagerProvider;
    private final tk0.j<v> dynamicDeepLinkProcessorProvider;
    private final tk0.j<Handler> handlerProvider;
    private final tk0.j<l0> mainDispatcherProvider;

    private t(tk0.j<Context> jVar, tk0.j<fm.a> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<i> jVar5, tk0.j<v> jVar6, tk0.j<Handler> jVar7, tk0.j<l0> jVar8, tk0.j<l0> jVar9) {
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

    public static t a(tk0.j<Context> jVar, tk0.j<fm.a> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<i> jVar5, tk0.j<v> jVar6, tk0.j<Handler> jVar7, tk0.j<l0> jVar8, tk0.j<l0> jVar9) {
        return new t(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static s c(Context context, fm.a aVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.analytics.o oVar, i iVar, v vVar, Handler handler, l0 l0Var, l0 l0Var2) {
        return new s(context, aVar, kVar, oVar, iVar, vVar, handler, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (fm.a) this.deepLinkManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (i) this.customDeepLinkHandlerProvider.get(), (v) this.dynamicDeepLinkProcessorProvider.get(), (Handler) this.handlerProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
