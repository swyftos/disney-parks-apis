package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.navigation.DclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideDclRouterFactory implements Factory<DclRouter> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideDclRouterFactory(AtHomeMoreFragmentModule module, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        this.module = module;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
    }

    @Override // javax.inject.Provider
    public DclRouter get() {
        return provideDclRouter(this.module, this.atHomeConfigPreferenceProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideDclRouterFactory create(AtHomeMoreFragmentModule module, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        return new AtHomeMoreFragmentModule_ProvideDclRouterFactory(module, atHomeConfigPreferenceProvider);
    }

    public static DclRouter provideDclRouter(AtHomeMoreFragmentModule instance, AtHomeConfigPreference atHomeConfigPreference) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(atHomeConfigPreference));
    }
}
