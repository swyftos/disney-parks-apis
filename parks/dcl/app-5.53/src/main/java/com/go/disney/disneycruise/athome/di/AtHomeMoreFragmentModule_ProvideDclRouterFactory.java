package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.navigation.DclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideDclRouterFactory implements Factory<DclRouter> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideDclRouterFactory(AtHomeMoreFragmentModule module, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        this.module = module;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclRouter m282get() {
        return provideDclRouter(this.module, (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideDclRouterFactory create(AtHomeMoreFragmentModule module, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        return new AtHomeMoreFragmentModule_ProvideDclRouterFactory(module, atHomeConfigPreferenceProvider);
    }

    public static DclRouter provideDclRouter(AtHomeMoreFragmentModule instance, AtHomeConfigPreference atHomeConfigPreference) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(atHomeConfigPreference));
    }
}
