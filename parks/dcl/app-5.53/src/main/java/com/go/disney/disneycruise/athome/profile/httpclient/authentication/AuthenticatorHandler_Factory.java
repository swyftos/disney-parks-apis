package com.go.disney.disneycruise.athome.profile.httpclient.authentication;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AuthenticatorHandler_Factory implements Factory<AuthenticatorHandler> {
    private final Provider<StickyEventBus> busProvider;

    private AuthenticatorHandler_Factory(Provider<StickyEventBus> busProvider) {
        this.busProvider = busProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticatorHandler m461get() {
        return newInstance((StickyEventBus) this.busProvider.get());
    }

    public static AuthenticatorHandler_Factory create(Provider<StickyEventBus> busProvider) {
        return new AuthenticatorHandler_Factory(busProvider);
    }

    public static AuthenticatorHandler newInstance(StickyEventBus bus) {
        return new AuthenticatorHandler(bus);
    }
}
