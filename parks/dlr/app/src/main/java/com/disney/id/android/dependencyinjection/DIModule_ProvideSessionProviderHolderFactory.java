package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.session.SessionProviderHolder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideSessionProviderHolderFactory implements e<SessionProviderHolder> {
    private final DIModule module;

    private DIModule_ProvideSessionProviderHolderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideSessionProviderHolderFactory create(DIModule dIModule) {
        return new DIModule_ProvideSessionProviderHolderFactory(dIModule);
    }

    public static SessionProviderHolder provideSessionProviderHolder(DIModule dIModule) {
        return (SessionProviderHolder) i.e(dIModule.provideSessionProviderHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SessionProviderHolder m95get() {
        return provideSessionProviderHolder(this.module);
    }
}
