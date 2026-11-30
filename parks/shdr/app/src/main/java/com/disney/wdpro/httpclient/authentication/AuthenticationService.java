package com.disney.wdpro.httpclient.authentication;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class AuthenticationService extends Service {
    private Authenticator mAuthenticator;

    public abstract AuthenticationManager getAuthenticationManager();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Objects.toString(intent);
        return this.mAuthenticator.getIBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        this.mAuthenticator = new Authenticator(getApplicationContext(), (AuthenticationManager) Preconditions.checkNotNull(getAuthenticationManager(), "The overrided abstract method getAuthenticationManager is returning null"));
    }

    @Override // android.app.Service
    public void onDestroy() {
    }
}
