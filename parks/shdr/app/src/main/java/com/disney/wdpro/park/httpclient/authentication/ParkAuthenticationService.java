package com.disney.wdpro.park.httpclient.authentication;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationService;
import com.disney.wdpro.park.ParkLibComponentProvider;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ParkAuthenticationService extends AuthenticationService {

    @Inject
    AuthenticationManager authManager;

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationService
    public AuthenticationManager getAuthenticationManager() {
        return this.authManager;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticationService, android.app.Service
    public void onCreate() {
        ((ParkLibComponentProvider) getApplication()).getParkLibComponent().inject(this);
        super.onCreate();
    }
}
