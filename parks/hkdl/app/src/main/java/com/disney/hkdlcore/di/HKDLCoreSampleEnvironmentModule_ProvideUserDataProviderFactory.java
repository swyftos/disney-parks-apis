package com.disney.hkdlcore.di;

import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideUserDataProviderFactory implements e<UserDataProvider<?>> {
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideUserDataProviderFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        this.module = hKDLCoreSampleEnvironmentModule;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideUserDataProviderFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return new HKDLCoreSampleEnvironmentModule_ProvideUserDataProviderFactory(hKDLCoreSampleEnvironmentModule);
    }

    public static UserDataProvider<?> provideUserDataProvider(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return (UserDataProvider) i.e(hKDLCoreSampleEnvironmentModule.provideUserDataProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserDataProvider<?> m318get() {
        return provideUserDataProvider(this.module);
    }
}
