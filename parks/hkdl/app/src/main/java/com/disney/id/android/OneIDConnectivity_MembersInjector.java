package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDConnectivity_MembersInjector implements bl0.b<OneIDConnectivity> {
    private final Provider<Context> appContextProvider;
    private final Provider<Logger> loggerProvider;

    public OneIDConnectivity_MembersInjector(Provider<Context> provider, Provider<Logger> provider2) {
        this.appContextProvider = provider;
        this.loggerProvider = provider2;
    }

    public static bl0.b<OneIDConnectivity> create(Provider<Context> provider, Provider<Logger> provider2) {
        return new OneIDConnectivity_MembersInjector(provider, provider2);
    }

    public static void injectAppContext(OneIDConnectivity oneIDConnectivity, Context context) {
        oneIDConnectivity.appContext = context;
    }

    public static void injectLogger(OneIDConnectivity oneIDConnectivity, Logger logger) {
        oneIDConnectivity.logger = logger;
    }

    public void injectMembers(OneIDConnectivity oneIDConnectivity) {
        injectAppContext(oneIDConnectivity, (Context) this.appContextProvider.get());
        injectLogger(oneIDConnectivity, (Logger) this.loggerProvider.get());
    }
}
