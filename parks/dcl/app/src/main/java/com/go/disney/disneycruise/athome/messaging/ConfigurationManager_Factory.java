package com.go.disney.disneycruise.athome.messaging;

import android.app.Application;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ConfigurationManager_Factory implements Factory<ConfigurationManager> {
    private final Provider<Application> applicationProvider;
    private final Provider<UmConfiguration> umConfigurationProvider;

    private ConfigurationManager_Factory(Provider<Application> applicationProvider, Provider<UmConfiguration> umConfigurationProvider) {
        this.applicationProvider = applicationProvider;
        this.umConfigurationProvider = umConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public ConfigurationManager get() {
        return newInstance(this.applicationProvider.get(), this.umConfigurationProvider.get());
    }

    public static ConfigurationManager_Factory create(Provider<Application> applicationProvider, Provider<UmConfiguration> umConfigurationProvider) {
        return new ConfigurationManager_Factory(applicationProvider, umConfigurationProvider);
    }

    public static ConfigurationManager newInstance(Application application, UmConfiguration umConfiguration) {
        return new ConfigurationManager(application, umConfiguration);
    }
}
