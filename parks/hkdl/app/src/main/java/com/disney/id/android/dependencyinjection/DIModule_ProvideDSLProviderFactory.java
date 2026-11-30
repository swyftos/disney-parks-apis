package com.disney.id.android.dependencyinjection;

import com.disney.id.android.uxproxy.DSLProvider;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public DSLProvider m172get() {
        return provideDSLProvider(this.module);
    }
}
