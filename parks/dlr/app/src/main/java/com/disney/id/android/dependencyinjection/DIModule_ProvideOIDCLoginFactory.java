package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.oidc.OIDCHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
    public OIDCHandler m81get() {
        return provideOIDCLogin(this.module);
    }
}
