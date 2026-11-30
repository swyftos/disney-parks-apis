package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class APHybridUIModule_ProvideAPHybridDeepLinksFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final APHybridUIModule module;

    private APHybridUIModule_ProvideAPHybridDeepLinksFactory(APHybridUIModule aPHybridUIModule, j<Context> jVar) {
        this.module = aPHybridUIModule;
        this.contextProvider = jVar;
    }

    public static APHybridUIModule_ProvideAPHybridDeepLinksFactory create(APHybridUIModule aPHybridUIModule, j<Context> jVar) {
        return new APHybridUIModule_ProvideAPHybridDeepLinksFactory(aPHybridUIModule, jVar);
    }

    public static c0 provideAPHybridDeepLinks(APHybridUIModule aPHybridUIModule, Context context) {
        return (c0) i.e(aPHybridUIModule.provideAPHybridDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m20get() {
        return provideAPHybridDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}
