package com.disney.id.android.services;

import com.disney.id.android.GuestHandler;
import com.disney.id.android.RecoveryContext;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AuthorizationInterceptor_MembersInjector implements MembersInjector<AuthorizationInterceptor> {
    private final Provider<GuestHandler> guestHandlerProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<RecoveryContext> recoveryContextProvider;

    public AuthorizationInterceptor_MembersInjector(Provider<Logger> provider, Provider<GuestHandler> provider2, Provider<RecoveryContext> provider3) {
        this.loggerProvider = provider;
        this.guestHandlerProvider = provider2;
        this.recoveryContextProvider = provider3;
    }

    public static MembersInjector<AuthorizationInterceptor> create(Provider<Logger> provider, Provider<GuestHandler> provider2, Provider<RecoveryContext> provider3) {
        return new AuthorizationInterceptor_MembersInjector(provider, provider2, provider3);
    }

    public void injectMembers(AuthorizationInterceptor authorizationInterceptor) {
        injectLogger(authorizationInterceptor, (Logger) this.loggerProvider.get());
        injectGuestHandler(authorizationInterceptor, (GuestHandler) this.guestHandlerProvider.get());
        injectRecoveryContext(authorizationInterceptor, (RecoveryContext) this.recoveryContextProvider.get());
    }

    public static void injectLogger(AuthorizationInterceptor authorizationInterceptor, Logger logger) {
        authorizationInterceptor.logger = logger;
    }

    public static void injectGuestHandler(AuthorizationInterceptor authorizationInterceptor, GuestHandler guestHandler) {
        authorizationInterceptor.guestHandler = guestHandler;
    }

    public static void injectRecoveryContext(AuthorizationInterceptor authorizationInterceptor, RecoveryContext recoveryContext) {
        authorizationInterceptor.recoveryContext = recoveryContext;
    }
}
