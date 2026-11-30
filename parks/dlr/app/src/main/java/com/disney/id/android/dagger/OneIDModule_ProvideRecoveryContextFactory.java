package com.disney.id.android.dagger;

import com.disney.id.android.RecoveryContext;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideRecoveryContextFactory implements e<RecoveryContext> {
    private final OneIDModule module;

    public OneIDModule_ProvideRecoveryContextFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideRecoveryContextFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideRecoveryContextFactory(oneIDModule);
    }

    public static RecoveryContext provideRecoveryContext(OneIDModule oneIDModule) {
        return (RecoveryContext) i.e(oneIDModule.provideRecoveryContext());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecoveryContext m52get() {
        return provideRecoveryContext(this.module);
    }
}
