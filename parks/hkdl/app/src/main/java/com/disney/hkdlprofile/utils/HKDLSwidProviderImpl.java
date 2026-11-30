package com.disney.hkdlprofile.utils;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HKDLSwidProviderImpl {
    private final AuthenticationManager authenticationManager;

    @Inject
    public HKDLSwidProviderImpl(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public String getLoggedInSwid() {
        return this.authenticationManager.getUserSwid();
    }
}
