package com.disney.wdpro.zootopia_ui_lib.authentication;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiImpl;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaZidInfoManager_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<ZootopiaApiImpl> requestApiProvider;

    public ZootopiaZidInfoManager_Factory(Provider<Context> provider, Provider<ZootopiaApiImpl> provider2, Provider<AuthenticationManager> provider3) {
        this.contextProvider = provider;
        this.requestApiProvider = provider2;
        this.authenticationManagerProvider = provider3;
    }

    public static ZootopiaZidInfoManager_Factory create(Provider<Context> provider, Provider<ZootopiaApiImpl> provider2, Provider<AuthenticationManager> provider3) {
        return new ZootopiaZidInfoManager_Factory(provider, provider2, provider3);
    }

    public static ZootopiaZidInfoManager newZootopiaZidInfoManager(Context context, ZootopiaApiImpl zootopiaApiImpl, AuthenticationManager authenticationManager) {
        return new ZootopiaZidInfoManager(context, zootopiaApiImpl, authenticationManager);
    }

    public static ZootopiaZidInfoManager provideInstance(Provider<Context> provider, Provider<ZootopiaApiImpl> provider2, Provider<AuthenticationManager> provider3) {
        return new ZootopiaZidInfoManager(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaZidInfoManager get() {
        return provideInstance(this.contextProvider, this.requestApiProvider, this.authenticationManagerProvider);
    }
}
