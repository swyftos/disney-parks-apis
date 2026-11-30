package com.disney.hkdlcore.di;

import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideAuthenticatorListenerFactory implements e<AuthenticatorListener> {
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideAuthenticatorListenerFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        this.module = hKDLCoreSampleEnvironmentModule;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideAuthenticatorListenerFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return new HKDLCoreSampleEnvironmentModule_ProvideAuthenticatorListenerFactory(hKDLCoreSampleEnvironmentModule);
    }

    public static AuthenticatorListener provideAuthenticatorListener(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return (AuthenticatorListener) i.e(hKDLCoreSampleEnvironmentModule.provideAuthenticatorListener());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticatorListener m308get() {
        return provideAuthenticatorListener(this.module);
    }
}
