package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class APHybridUIModule_ProvideAPHybridDeepLinksFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final APHybridUIModule module;

    private APHybridUIModule_ProvideAPHybridDeepLinksFactory(APHybridUIModule aPHybridUIModule, j<Context> jVar) {
        this.module = aPHybridUIModule;
        this.contextProvider = jVar;
    }

    public static APHybridUIModule_ProvideAPHybridDeepLinksFactory create(APHybridUIModule aPHybridUIModule, j<Context> jVar) {
        return new APHybridUIModule_ProvideAPHybridDeepLinksFactory(aPHybridUIModule, jVar);
    }

    public static a0 provideAPHybridDeepLinks(APHybridUIModule aPHybridUIModule, Context context) {
        return (a0) i.e(aPHybridUIModule.provideAPHybridDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m31get() {
        return provideAPHybridDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}
