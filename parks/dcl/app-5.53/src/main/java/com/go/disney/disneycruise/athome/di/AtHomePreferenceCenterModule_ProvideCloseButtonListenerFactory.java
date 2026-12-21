package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory implements Factory<CommonLottieViewDA.CloseButtonListener> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonLottieViewDA.CloseButtonListener m295get() {
        return provideCloseButtonListener(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideCloseButtonListenerFactory(module);
    }

    public static CommonLottieViewDA.CloseButtonListener provideCloseButtonListener(AtHomePreferenceCenterModule instance) {
        return (CommonLottieViewDA.CloseButtonListener) Preconditions.checkNotNullFromProvides(instance.provideCloseButtonListener());
    }
}
