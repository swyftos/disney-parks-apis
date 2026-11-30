package com.disney.wdpro.digital_key_core.di;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideScanConfigurationFactory implements Factory<ScanConfiguration> {
    private final Provider<DigitalKeyConfiguration> configurationProvider;
    private final Provider<Context> contextProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideScanConfigurationFactory(DigitalKeyModule digitalKeyModule, Provider<Context> provider, Provider<DigitalKeyConfiguration> provider2) {
        this.module = digitalKeyModule;
        this.contextProvider = provider;
        this.configurationProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanConfiguration m479get() {
        return provideInstance(this.module, this.contextProvider, this.configurationProvider);
    }

    public static ScanConfiguration provideInstance(DigitalKeyModule digitalKeyModule, Provider<Context> provider, Provider<DigitalKeyConfiguration> provider2) {
        return proxyProvideScanConfiguration(digitalKeyModule, (Context) provider.get(), (DigitalKeyConfiguration) provider2.get());
    }

    public static DigitalKeyModule_ProvideScanConfigurationFactory create(DigitalKeyModule digitalKeyModule, Provider<Context> provider, Provider<DigitalKeyConfiguration> provider2) {
        return new DigitalKeyModule_ProvideScanConfigurationFactory(digitalKeyModule, provider, provider2);
    }

    public static ScanConfiguration proxyProvideScanConfiguration(DigitalKeyModule digitalKeyModule, Context context, DigitalKeyConfiguration digitalKeyConfiguration) {
        return (ScanConfiguration) Preconditions.checkNotNull(digitalKeyModule.provideScanConfiguration(context, digitalKeyConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }
}
