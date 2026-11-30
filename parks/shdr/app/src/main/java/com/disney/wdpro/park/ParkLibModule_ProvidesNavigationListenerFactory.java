package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidesNavigationListenerFactory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<HybridNavigationEntriesProvider> hybridNavigationEntriesProvider;
    private final ParkLibModule module;
    private final Provider<Settings<?>> settingsProvider;

    public ParkLibModule_ProvidesNavigationListenerFactory(ParkLibModule parkLibModule, Provider<Settings<?>> provider, Provider<Context> provider2, Provider<AuthenticationManager> provider3, Provider<HybridNavigationEntriesProvider> provider4, Provider<ACPUtils> provider5) {
        this.module = parkLibModule;
        this.settingsProvider = provider;
        this.contextProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.hybridNavigationEntriesProvider = provider4;
        this.acpUtilsProvider = provider5;
    }

    public static ParkLibModule_ProvidesNavigationListenerFactory create(ParkLibModule parkLibModule, Provider<Settings<?>> provider, Provider<Context> provider2, Provider<AuthenticationManager> provider3, Provider<HybridNavigationEntriesProvider> provider4, Provider<ACPUtils> provider5) {
        return new ParkLibModule_ProvidesNavigationListenerFactory(parkLibModule, provider, provider2, provider3, provider4, provider5);
    }

    public static Navigator.NavigationListener provideInstance(ParkLibModule parkLibModule, Provider<Settings<?>> provider, Provider<Context> provider2, Provider<AuthenticationManager> provider3, Provider<HybridNavigationEntriesProvider> provider4, Provider<ACPUtils> provider5) {
        return proxyProvidesNavigationListener(parkLibModule, provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    public static Navigator.NavigationListener proxyProvidesNavigationListener(ParkLibModule parkLibModule, Settings<?> settings, Context context, AuthenticationManager authenticationManager, HybridNavigationEntriesProvider hybridNavigationEntriesProvider, ACPUtils aCPUtils) {
        return (Navigator.NavigationListener) Preconditions.checkNotNull(parkLibModule.providesNavigationListener(settings, context, authenticationManager, hybridNavigationEntriesProvider, aCPUtils), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public Navigator.NavigationListener get() {
        return provideInstance(this.module, this.settingsProvider, this.contextProvider, this.authenticationManagerProvider, this.hybridNavigationEntriesProvider, this.acpUtilsProvider);
    }
}
