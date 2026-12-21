package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class OneIDConnectivity_MembersInjector implements MembersInjector<OneIDConnectivity> {
    private final Provider appContextProvider;
    private final Provider loggerProvider;

    public OneIDConnectivity_MembersInjector(Provider<Context> provider, Provider<Logger> provider2) {
        this.appContextProvider = provider;
        this.loggerProvider = provider2;
    }

    public static MembersInjector<OneIDConnectivity> create(Provider<Context> provider, Provider<Logger> provider2) {
        return new OneIDConnectivity_MembersInjector(provider, provider2);
    }

    public void injectMembers(OneIDConnectivity oneIDConnectivity) {
        injectAppContext(oneIDConnectivity, (Context) this.appContextProvider.get());
        injectLogger(oneIDConnectivity, (Logger) this.loggerProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDConnectivity.appContext")
    public static void injectAppContext(OneIDConnectivity oneIDConnectivity, Context context) {
        oneIDConnectivity.appContext = context;
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDConnectivity.logger")
    public static void injectLogger(OneIDConnectivity oneIDConnectivity, Logger logger) {
        oneIDConnectivity.logger = logger;
    }
}
