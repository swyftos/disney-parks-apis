package com.go.disney.disneycruise.athome.messaging;

import android.app.Application;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ConfigurationManager_Factory implements Factory<ConfigurationManager> {
    private final Provider<Application> applicationProvider;
    private final Provider<UmConfiguration> umConfigurationProvider;

    private ConfigurationManager_Factory(Provider<Application> applicationProvider, Provider<UmConfiguration> umConfigurationProvider) {
        this.applicationProvider = applicationProvider;
        this.umConfigurationProvider = umConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigurationManager m374get() {
        return newInstance((Application) this.applicationProvider.get(), (UmConfiguration) this.umConfigurationProvider.get());
    }

    public static ConfigurationManager_Factory create(Provider<Application> applicationProvider, Provider<UmConfiguration> umConfigurationProvider) {
        return new ConfigurationManager_Factory(applicationProvider, umConfigurationProvider);
    }

    public static ConfigurationManager newInstance(Application application, UmConfiguration umConfiguration) {
        return new ConfigurationManager(application, umConfiguration);
    }
}
