package com.disney.hkdlcore.di;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideAuthenticationConfigFactory implements e<AuthConfig> {
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideAuthenticationConfigFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        this.module = hKDLCoreSampleEnvironmentModule;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideAuthenticationConfigFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return new HKDLCoreSampleEnvironmentModule_ProvideAuthenticationConfigFactory(hKDLCoreSampleEnvironmentModule);
    }

    public static AuthConfig provideAuthenticationConfig(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return (AuthConfig) i.e(hKDLCoreSampleEnvironmentModule.provideAuthenticationConfig());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthConfig m306get() {
        return provideAuthenticationConfig(this.module);
    }
}
