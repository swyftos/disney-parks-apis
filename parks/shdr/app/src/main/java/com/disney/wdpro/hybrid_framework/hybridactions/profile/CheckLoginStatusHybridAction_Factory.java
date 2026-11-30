package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CheckLoginStatusHybridAction_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;

    public CheckLoginStatusHybridAction_Factory(Provider<AuthenticationManager> provider) {
        this.authenticationManagerProvider = provider;
    }

    public static CheckLoginStatusHybridAction_Factory create(Provider<AuthenticationManager> provider) {
        return new CheckLoginStatusHybridAction_Factory(provider);
    }

    public static CheckLoginStatusHybridAction newCheckLoginStatusHybridAction(AuthenticationManager authenticationManager) {
        return new CheckLoginStatusHybridAction(authenticationManager);
    }

    public static CheckLoginStatusHybridAction provideInstance(Provider<AuthenticationManager> provider) {
        return new CheckLoginStatusHybridAction(provider.get());
    }

    @Override // javax.inject.Provider
    public CheckLoginStatusHybridAction get() {
        return provideInstance(this.authenticationManagerProvider);
    }
}
