package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<CommonLottieViewDA.CloseButtonListener> listenerProvider;
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory(AtHomePreferenceCenterModule module, Provider<CommonLottieViewDA.CloseButtonListener> listenerProvider) {
        this.module = module;
        this.listenerProvider = listenerProvider;
    }

    @Override // javax.inject.Provider
    public DelegateAdapter<?, ?> get() {
        return providePreferenceCenterHeaderDelegateAdapter(this.module, this.listenerProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory create(AtHomePreferenceCenterModule module, Provider<CommonLottieViewDA.CloseButtonListener> listenerProvider) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory(module, listenerProvider);
    }

    public static DelegateAdapter<?, ?> providePreferenceCenterHeaderDelegateAdapter(AtHomePreferenceCenterModule instance, CommonLottieViewDA.CloseButtonListener listener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterHeaderDelegateAdapter(listener));
    }
}
