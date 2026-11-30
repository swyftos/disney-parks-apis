package com.disney.id.android.dagger;

import android.content.Context;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideContextFactory implements e<Context> {
    private final OneIDModule module;

    public OneIDModule_ProvideContextFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideContextFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideContextFactory(oneIDModule);
    }

    public static Context provideContext(OneIDModule oneIDModule) {
        return (Context) i.e(oneIDModule.provideContext());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Context m36get() {
        return provideContext(this.module);
    }
}
