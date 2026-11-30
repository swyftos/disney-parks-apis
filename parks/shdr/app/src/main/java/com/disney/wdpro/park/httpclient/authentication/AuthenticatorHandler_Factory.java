package com.disney.wdpro.park.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AuthenticatorHandler_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AppConfiguration> appConfigurationProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Settings<?>> settingsProvider;

    public AuthenticatorHandler_Factory(Provider<StickyEventBus> provider, Provider<AppConfiguration> provider2, Provider<Context> provider3, Provider<ACPUtils> provider4, Provider<Settings<?>> provider5) {
        this.busProvider = provider;
        this.appConfigurationProvider = provider2;
        this.contextProvider = provider3;
        this.acpUtilsProvider = provider4;
        this.settingsProvider = provider5;
    }

    public static AuthenticatorHandler_Factory create(Provider<StickyEventBus> provider, Provider<AppConfiguration> provider2, Provider<Context> provider3, Provider<ACPUtils> provider4, Provider<Settings<?>> provider5) {
        return new AuthenticatorHandler_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static AuthenticatorHandler newAuthenticatorHandler(StickyEventBus stickyEventBus, AppConfiguration appConfiguration, Context context, ACPUtils aCPUtils, Settings<?> settings) {
        return new AuthenticatorHandler(stickyEventBus, appConfiguration, context, aCPUtils, settings);
    }

    public static AuthenticatorHandler provideInstance(Provider<StickyEventBus> provider, Provider<AppConfiguration> provider2, Provider<Context> provider3, Provider<ACPUtils> provider4, Provider<Settings<?>> provider5) {
        return new AuthenticatorHandler(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    @Override // javax.inject.Provider
    public AuthenticatorHandler get() {
        return provideInstance(this.busProvider, this.appConfigurationProvider, this.contextProvider, this.acpUtilsProvider, this.settingsProvider);
    }
}
