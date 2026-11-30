package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.viewmodel.AtHomeMoreViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory implements Factory<ListItemCtaDA.ActionsListener> {
    private final Provider<DclViewModelFactory<AtHomeMoreViewModel>> factoryProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory(AtHomeMoreFragmentModule module, Provider<DclViewModelFactory<AtHomeMoreViewModel>> factoryProvider) {
        this.module = module;
        this.factoryProvider = factoryProvider;
    }

    @Override // javax.inject.Provider
    public ListItemCtaDA.ActionsListener get() {
        return provideListItemCtaDelegateAdapterActionListener(this.module, this.factoryProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory create(AtHomeMoreFragmentModule module, Provider<DclViewModelFactory<AtHomeMoreViewModel>> factoryProvider) {
        return new AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory(module, factoryProvider);
    }

    public static ListItemCtaDA.ActionsListener provideListItemCtaDelegateAdapterActionListener(AtHomeMoreFragmentModule instance, DclViewModelFactory<AtHomeMoreViewModel> factory) {
        return (ListItemCtaDA.ActionsListener) Preconditions.checkNotNullFromProvides(instance.provideListItemCtaDelegateAdapterActionListener(factory));
    }
}
