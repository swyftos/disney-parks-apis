package com.disney.wdpro.digital_key_core.di;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideMobileKeysApiFactory implements Factory<MobileKeysApi> {
    private final Provider<ApiConfiguration> apiConfigurationProvider;
    private final Provider<Context> contextProvider;
    private final DigitalKeyModule module;
    private final Provider<ScanConfiguration> scanConfigurationProvider;

    public DigitalKeyModule_ProvideMobileKeysApiFactory(DigitalKeyModule digitalKeyModule, Provider<Context> provider, Provider<ApiConfiguration> provider2, Provider<ScanConfiguration> provider3) {
        this.module = digitalKeyModule;
        this.contextProvider = provider;
        this.apiConfigurationProvider = provider2;
        this.scanConfigurationProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileKeysApi m474get() {
        return provideInstance(this.module, this.contextProvider, this.apiConfigurationProvider, this.scanConfigurationProvider);
    }

    public static MobileKeysApi provideInstance(DigitalKeyModule digitalKeyModule, Provider<Context> provider, Provider<ApiConfiguration> provider2, Provider<ScanConfiguration> provider3) {
        return proxyProvideMobileKeysApi(digitalKeyModule, (Context) provider.get(), (ApiConfiguration) provider2.get(), (ScanConfiguration) provider3.get());
    }

    public static DigitalKeyModule_ProvideMobileKeysApiFactory create(DigitalKeyModule digitalKeyModule, Provider<Context> provider, Provider<ApiConfiguration> provider2, Provider<ScanConfiguration> provider3) {
        return new DigitalKeyModule_ProvideMobileKeysApiFactory(digitalKeyModule, provider, provider2, provider3);
    }

    public static MobileKeysApi proxyProvideMobileKeysApi(DigitalKeyModule digitalKeyModule, Context context, ApiConfiguration apiConfiguration, ScanConfiguration scanConfiguration) {
        return (MobileKeysApi) Preconditions.checkNotNull(digitalKeyModule.provideMobileKeysApi(context, apiConfiguration, scanConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }
}
