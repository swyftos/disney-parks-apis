package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.oidc.OIDCHandler;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideOIDCLoginFactory implements e<OIDCHandler> {
    private final DIModule module;

    private DIModule_ProvideOIDCLoginFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideOIDCLoginFactory create(DIModule dIModule) {
        return new DIModule_ProvideOIDCLoginFactory(dIModule);
    }

    public static OIDCHandler provideOIDCLogin(DIModule dIModule) {
        return (OIDCHandler) i.e(dIModule.provideOIDCLogin());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OIDCHandler m187get() {
        return provideOIDCLogin(this.module);
    }
}
