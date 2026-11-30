package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.session.SessionProviderHolder;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public SessionProviderHolder m200get() {
        return provideSessionProviderHolder(this.module);
    }
}
