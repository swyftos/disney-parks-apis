package com.disney.wdpro.zootopia_ui_lib.mailbox.vm;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaMailBoxViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<ZootopiaMailboxApi> apiClientProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Application> contextProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaMailBoxViewModel_Factory(Provider<Application> provider, Provider<ACPUtils> provider2, Provider<AuthenticationManager> provider3, Provider<ZootopiaMailboxApi> provider4, Provider<ZootopiaZidInfoManager> provider5) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.apiClientProvider = provider4;
        this.zidInfoManagerProvider = provider5;
    }

    public static ZootopiaMailBoxViewModel_Factory create(Provider<Application> provider, Provider<ACPUtils> provider2, Provider<AuthenticationManager> provider3, Provider<ZootopiaMailboxApi> provider4, Provider<ZootopiaZidInfoManager> provider5) {
        return new ZootopiaMailBoxViewModel_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static ZootopiaMailBoxViewModel newZootopiaMailBoxViewModel(Application application, ACPUtils aCPUtils, AuthenticationManager authenticationManager, ZootopiaMailboxApi zootopiaMailboxApi, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        return new ZootopiaMailBoxViewModel(application, aCPUtils, authenticationManager, zootopiaMailboxApi, zootopiaZidInfoManager);
    }

    public static ZootopiaMailBoxViewModel provideInstance(Provider<Application> provider, Provider<ACPUtils> provider2, Provider<AuthenticationManager> provider3, Provider<ZootopiaMailboxApi> provider4, Provider<ZootopiaZidInfoManager> provider5) {
        return new ZootopiaMailBoxViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaMailBoxViewModel get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.authenticationManagerProvider, this.apiClientProvider, this.zidInfoManagerProvider);
    }
}
