package com.disney.id.android.dependencyinjection;

import com.disney.id.android.uxproxy.DSLProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideDSLProviderFactory implements e<DSLProvider> {
    private final DIModule module;

    private DIModule_ProvideDSLProviderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideDSLProviderFactory create(DIModule dIModule) {
        return new DIModule_ProvideDSLProviderFactory(dIModule);
    }

    public static DSLProvider provideDSLProvider(DIModule dIModule) {
        return (DSLProvider) i.e(dIModule.provideDSLProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DSLProvider m65get() {
        return provideDSLProvider(this.module);
    }
}
