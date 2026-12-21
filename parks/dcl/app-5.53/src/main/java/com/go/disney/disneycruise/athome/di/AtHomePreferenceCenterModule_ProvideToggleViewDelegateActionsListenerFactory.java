package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory implements Factory<ToggleViewDA.ToggleListener> {
    private final AtHomePreferenceCenterModule module;

    private AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory(AtHomePreferenceCenterModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ToggleViewDA.ToggleListener m303get() {
        return provideToggleViewDelegateActionsListener(this.module);
    }

    public static AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory create(AtHomePreferenceCenterModule module) {
        return new AtHomePreferenceCenterModule_ProvideToggleViewDelegateActionsListenerFactory(module);
    }

    public static ToggleViewDA.ToggleListener provideToggleViewDelegateActionsListener(AtHomePreferenceCenterModule instance) {
        return (ToggleViewDA.ToggleListener) Preconditions.checkNotNullFromProvides(instance.provideToggleViewDelegateActionsListener());
    }
}
