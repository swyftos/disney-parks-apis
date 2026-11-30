package com.disney.id.android.dagger;

import com.disney.id.android.RecoveryContext;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideRecoveryContextFactory implements Factory<RecoveryContext> {
    private final OneIDModule module;

    public OneIDModule_ProvideRecoveryContextFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecoveryContext m334get() {
        return provideRecoveryContext(this.module);
    }

    public static OneIDModule_ProvideRecoveryContextFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideRecoveryContextFactory(oneIDModule);
    }

    public static RecoveryContext provideRecoveryContext(OneIDModule oneIDModule) {
        return (RecoveryContext) Preconditions.checkNotNullFromProvides(oneIDModule.provideRecoveryContext());
    }
}
