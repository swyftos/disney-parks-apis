package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.viewmodel.AtHomeMoreViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory implements Factory<ListItemCtaDA.ActionsListener> {
    private final Provider<DclViewModelFactory<AtHomeMoreViewModel>> factoryProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory(AtHomeMoreFragmentModule module, Provider<DclViewModelFactory<AtHomeMoreViewModel>> factoryProvider) {
        this.module = module;
        this.factoryProvider = factoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ListItemCtaDA.ActionsListener m286get() {
        return provideListItemCtaDelegateAdapterActionListener(this.module, (DclViewModelFactory) this.factoryProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory create(AtHomeMoreFragmentModule module, Provider<DclViewModelFactory<AtHomeMoreViewModel>> factoryProvider) {
        return new AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterActionListenerFactory(module, factoryProvider);
    }

    public static ListItemCtaDA.ActionsListener provideListItemCtaDelegateAdapterActionListener(AtHomeMoreFragmentModule instance, DclViewModelFactory<AtHomeMoreViewModel> factory) {
        return (ListItemCtaDA.ActionsListener) Preconditions.checkNotNullFromProvides(instance.provideListItemCtaDelegateAdapterActionListener(factory));
    }
}
