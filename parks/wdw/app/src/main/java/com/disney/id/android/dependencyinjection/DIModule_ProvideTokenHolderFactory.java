package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.token.TokenHolder;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideTokenHolderFactory implements e<TokenHolder> {
    private final DIModule module;

    private DIModule_ProvideTokenHolderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideTokenHolderFactory create(DIModule dIModule) {
        return new DIModule_ProvideTokenHolderFactory(dIModule);
    }

    public static TokenHolder provideTokenHolder(DIModule dIModule) {
        return (TokenHolder) i.e(dIModule.provideTokenHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TokenHolder m104get() {
        return provideTokenHolder(this.module);
    }
}
