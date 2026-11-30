package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SignoutAction_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;

    public SignoutAction_Factory(Provider<AuthenticationManager> provider) {
        this.authenticationManagerProvider = provider;
    }

    public static SignoutAction_Factory create(Provider<AuthenticationManager> provider) {
        return new SignoutAction_Factory(provider);
    }

    public static SignoutAction newSignoutAction(AuthenticationManager authenticationManager) {
        return new SignoutAction(authenticationManager);
    }

    public static SignoutAction provideInstance(Provider<AuthenticationManager> provider) {
        return new SignoutAction(provider.get());
    }

    @Override // javax.inject.Provider
    public SignoutAction get() {
        return provideInstance(this.authenticationManagerProvider);
    }
}
