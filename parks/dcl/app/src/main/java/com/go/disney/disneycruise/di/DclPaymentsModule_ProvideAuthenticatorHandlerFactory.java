package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideAuthenticatorHandlerFactory implements Factory<AuthenticatorListener> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthenticatorHandlerFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public AuthenticatorListener get() {
        return provideAuthenticatorHandler(this.module);
    }

    public static DclPaymentsModule_ProvideAuthenticatorHandlerFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideAuthenticatorHandlerFactory(dclPaymentsModule);
    }

    public static AuthenticatorListener provideAuthenticatorHandler(DclPaymentsModule dclPaymentsModule) {
        return (AuthenticatorListener) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthenticatorHandler());
    }
}
