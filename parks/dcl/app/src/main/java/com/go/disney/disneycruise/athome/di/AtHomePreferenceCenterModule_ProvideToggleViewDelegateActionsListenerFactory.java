package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory implements Factory<ToggleViewDA.ToggleListener> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public ToggleViewDA.ToggleListener get() {
        return provideToggleViewDelegateActionsListener(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory(module);
    }

    public static ToggleViewDA.ToggleListener provideToggleViewDelegateActionsListener(AtHomePreferenceCenterModule instance) {
        return (ToggleViewDA.ToggleListener) Preconditions.checkNotNullFromProvides(instance.provideToggleViewDelegateActionsListener());
    }
}
