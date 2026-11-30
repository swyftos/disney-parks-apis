package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory implements Factory<BorderedWhiteButtonDA.ActionsListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public BorderedWhiteButtonDA.ActionsListener get() {
        return provideSignOutItemDelegateActionsListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideSignOutItemDelegateActionsListenerFactory(module);
    }

    public static BorderedWhiteButtonDA.ActionsListener provideSignOutItemDelegateActionsListener(AtHomeMoreFragmentModule instance) {
        return (BorderedWhiteButtonDA.ActionsListener) Preconditions.checkNotNullFromProvides(instance.provideSignOutItemDelegateActionsListener());
    }
}
