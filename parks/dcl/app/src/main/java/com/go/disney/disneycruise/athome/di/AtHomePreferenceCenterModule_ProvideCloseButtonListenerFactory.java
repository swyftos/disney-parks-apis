package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory implements Factory<CommonLottieViewDA.CloseButtonListener> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CommonLottieViewDA.CloseButtonListener get() {
        return provideCloseButtonListener(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory(module);
    }

    public static CommonLottieViewDA.CloseButtonListener provideCloseButtonListener(AtHomePreferenceCenterModule instance) {
        return (CommonLottieViewDA.CloseButtonListener) Preconditions.checkNotNullFromProvides(instance.provideCloseButtonListener());
    }
}
