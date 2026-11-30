package com.disney.wdpro.digital_key_core.di;

import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideApiConfigurationFactory implements Factory<ApiConfiguration> {
    private final Provider<DigitalKeyConfiguration> configurationProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideApiConfigurationFactory(DigitalKeyModule digitalKeyModule, Provider<DigitalKeyConfiguration> provider) {
        this.module = digitalKeyModule;
        this.configurationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApiConfiguration m468get() {
        return provideInstance(this.module, this.configurationProvider);
    }

    public static ApiConfiguration provideInstance(DigitalKeyModule digitalKeyModule, Provider<DigitalKeyConfiguration> provider) {
        return proxyProvideApiConfiguration(digitalKeyModule, (DigitalKeyConfiguration) provider.get());
    }

    public static DigitalKeyModule_ProvideApiConfigurationFactory create(DigitalKeyModule digitalKeyModule, Provider<DigitalKeyConfiguration> provider) {
        return new DigitalKeyModule_ProvideApiConfigurationFactory(digitalKeyModule, provider);
    }

    public static ApiConfiguration proxyProvideApiConfiguration(DigitalKeyModule digitalKeyModule, DigitalKeyConfiguration digitalKeyConfiguration) {
        return (ApiConfiguration) Preconditions.checkNotNull(digitalKeyModule.provideApiConfiguration(digitalKeyConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }
}
