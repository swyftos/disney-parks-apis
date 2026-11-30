package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideSignOutItemDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<BorderedWhiteButtonDA.ActionsListener> actionListenerProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideSignOutItemDelegateAdapterFactory(AtHomeMoreFragmentModule module, Provider<BorderedWhiteButtonDA.ActionsListener> actionListenerProvider) {
        this.module = module;
        this.actionListenerProvider = actionListenerProvider;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideSignOutItemDelegateAdapter(this.module, this.actionListenerProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideSignOutItemDelegateAdapterFactory create(AtHomeMoreFragmentModule module, Provider<BorderedWhiteButtonDA.ActionsListener> actionListenerProvider) {
        return new AtHomeMoreFragmentModule_ProvideSignOutItemDelegateAdapterFactory(module, actionListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideSignOutItemDelegateAdapter(AtHomeMoreFragmentModule instance, BorderedWhiteButtonDA.ActionsListener actionListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideSignOutItemDelegateAdapter(actionListener));
    }
}
