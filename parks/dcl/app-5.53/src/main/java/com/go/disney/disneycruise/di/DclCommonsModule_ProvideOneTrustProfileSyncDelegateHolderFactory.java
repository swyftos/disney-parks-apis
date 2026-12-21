package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory implements Factory<OneTrustProfileSyncDelegateHolder> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OneTrustProfileSyncDelegateHolder m1085get() {
        return provideOneTrustProfileSyncDelegateHolder(this.module);
    }

    public static DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideOneTrustProfileSyncDelegateHolderFactory(dclCommonsModule);
    }

    public static OneTrustProfileSyncDelegateHolder provideOneTrustProfileSyncDelegateHolder(DclCommonsModule dclCommonsModule) {
        return (OneTrustProfileSyncDelegateHolder) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideOneTrustProfileSyncDelegateHolder());
    }
}
