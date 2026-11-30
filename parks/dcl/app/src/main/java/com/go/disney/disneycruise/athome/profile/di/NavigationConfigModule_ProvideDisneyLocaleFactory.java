package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.i18n.DisneyLocale;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideDisneyLocaleFactory implements Factory<DisneyLocale> {
    @Override // javax.inject.Provider
    public DisneyLocale get() {
        return provideDisneyLocale();
    }

    public static NavigationConfigModule_ProvideDisneyLocaleFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DisneyLocale provideDisneyLocale() {
        return (DisneyLocale) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideDisneyLocale());
    }

    private static final class InstanceHolder {
        static final NavigationConfigModule_ProvideDisneyLocaleFactory INSTANCE = new NavigationConfigModule_ProvideDisneyLocaleFactory();

        private InstanceHolder() {
        }
    }
}
