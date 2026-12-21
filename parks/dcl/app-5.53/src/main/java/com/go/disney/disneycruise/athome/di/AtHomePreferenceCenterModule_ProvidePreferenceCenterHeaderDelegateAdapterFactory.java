package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory implements Factory<DelegateAdapter<?, ?>> {
    private final Provider<CommonLottieViewDA.CloseButtonListener> listenerProvider;
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory(AtHomePreferenceCenterModule module, Provider<CommonLottieViewDA.CloseButtonListener> listenerProvider) {
        this.module = module;
        this.listenerProvider = listenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DelegateAdapter<?, ?> m301get() {
        return providePreferenceCenterHeaderDelegateAdapter(this.module, (CommonLottieViewDA.CloseButtonListener) this.listenerProvider.get());
    }

    public static AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory create(AtHomePreferenceCenterModule module, Provider<CommonLottieViewDA.CloseButtonListener> listenerProvider) {
        return new AtHomePreferenceCenterModule_ProvidePreferenceCenterHeaderDelegateAdapterFactory(module, listenerProvider);
    }

    public static DelegateAdapter<?, ?> providePreferenceCenterHeaderDelegateAdapter(AtHomePreferenceCenterModule instance, CommonLottieViewDA.CloseButtonListener listener) {
        return (DelegateAdapter) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterHeaderDelegateAdapter(listener));
    }
}
