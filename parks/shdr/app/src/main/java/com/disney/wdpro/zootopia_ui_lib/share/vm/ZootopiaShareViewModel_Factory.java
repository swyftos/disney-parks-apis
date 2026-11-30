package com.disney.wdpro.zootopia_ui_lib.share.vm;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaShareViewModel_Factory implements Factory {
    private final Provider<ZootopiaTaskApi> apiClientProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Application> contextProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaShareViewModel_Factory(Provider<Application> provider, Provider<AuthenticationManager> provider2, Provider<ZootopiaTaskApi> provider3, Provider<ZootopiaZidInfoManager> provider4) {
        this.contextProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.apiClientProvider = provider3;
        this.zidInfoManagerProvider = provider4;
    }

    public static ZootopiaShareViewModel_Factory create(Provider<Application> provider, Provider<AuthenticationManager> provider2, Provider<ZootopiaTaskApi> provider3, Provider<ZootopiaZidInfoManager> provider4) {
        return new ZootopiaShareViewModel_Factory(provider, provider2, provider3, provider4);
    }

    public static ZootopiaShareViewModel newZootopiaShareViewModel(Application application, AuthenticationManager authenticationManager, ZootopiaTaskApi zootopiaTaskApi, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        return new ZootopiaShareViewModel(application, authenticationManager, zootopiaTaskApi, zootopiaZidInfoManager);
    }

    public static ZootopiaShareViewModel provideInstance(Provider<Application> provider, Provider<AuthenticationManager> provider2, Provider<ZootopiaTaskApi> provider3, Provider<ZootopiaZidInfoManager> provider4) {
        return new ZootopiaShareViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaShareViewModel get() {
        return provideInstance(this.contextProvider, this.authenticationManagerProvider, this.apiClientProvider, this.zidInfoManagerProvider);
    }
}
