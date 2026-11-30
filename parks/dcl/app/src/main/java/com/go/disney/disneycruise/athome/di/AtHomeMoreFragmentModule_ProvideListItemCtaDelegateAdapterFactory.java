package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<ListItemCtaDA.ActionsListener> actionsListenerProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory(AtHomeMoreFragmentModule module, Provider<ListItemCtaDA.ActionsListener> actionsListenerProvider) {
        this.module = module;
        this.actionsListenerProvider = actionsListenerProvider;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return provideListItemCtaDelegateAdapter(this.module, this.actionsListenerProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory create(AtHomeMoreFragmentModule module, Provider<ListItemCtaDA.ActionsListener> actionsListenerProvider) {
        return new AtHomeMoreFragmentModule_ProvideListItemCtaDelegateAdapterFactory(module, actionsListenerProvider);
    }

    public static DelegateAdapter<?, ?> provideListItemCtaDelegateAdapter(AtHomeMoreFragmentModule instance, ListItemCtaDA.ActionsListener actionsListener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.provideListItemCtaDelegateAdapter(actionsListener));
    }
}
