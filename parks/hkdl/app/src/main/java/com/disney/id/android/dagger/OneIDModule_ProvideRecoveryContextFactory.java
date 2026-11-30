package com.disney.id.android.dagger;

import com.disney.id.android.RecoveryContext;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public RecoveryContext m159get() {
        return provideRecoveryContext(this.module);
    }
}
