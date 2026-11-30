package com.disney.wdpro.park.httpclient.authentication;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkAuthenticationService_MembersInjector implements MembersInjector {
    private final Provider<AuthenticationManager> authManagerProvider;

    public ParkAuthenticationService_MembersInjector(Provider<AuthenticationManager> provider) {
        this.authManagerProvider = provider;
    }

    public static MembersInjector create(Provider<AuthenticationManager> provider) {
        return new ParkAuthenticationService_MembersInjector(provider);
    }

    public static void injectAuthManager(ParkAuthenticationService parkAuthenticationService, AuthenticationManager authenticationManager) {
        parkAuthenticationService.authManager = authenticationManager;
    }

    public void injectMembers(ParkAuthenticationService parkAuthenticationService) {
        injectAuthManager(parkAuthenticationService, this.authManagerProvider.get());
    }
}
