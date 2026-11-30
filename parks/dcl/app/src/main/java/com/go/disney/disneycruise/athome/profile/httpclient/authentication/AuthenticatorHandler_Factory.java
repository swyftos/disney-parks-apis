package com.go.disney.disneycruise.athome.profile.httpclient.authentication;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AuthenticatorHandler_Factory implements Factory<AuthenticatorHandler> {
    private final Provider<StickyEventBus> busProvider;

    private AuthenticatorHandler_Factory(Provider<StickyEventBus> busProvider) {
        this.busProvider = busProvider;
    }

    @Override // javax.inject.Provider
    public AuthenticatorHandler get() {
        return newInstance(this.busProvider.get());
    }

    public static AuthenticatorHandler_Factory create(Provider<StickyEventBus> busProvider) {
        return new AuthenticatorHandler_Factory(busProvider);
    }

    public static AuthenticatorHandler newInstance(StickyEventBus bus) {
        return new AuthenticatorHandler(bus);
    }
}
