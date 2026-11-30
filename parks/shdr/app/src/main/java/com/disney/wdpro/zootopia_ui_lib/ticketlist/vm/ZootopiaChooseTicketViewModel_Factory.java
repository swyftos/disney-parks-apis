package com.disney.wdpro.zootopia_ui_lib.ticketlist.vm;

import android.app.Application;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaChooseTicketViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Application> contextProvider;
    private final Provider<GuestPhotoApiClient> guestPhotoApiClientProvider;
    private final Provider<GuestPhotoEnvironment> guestPhotoEnvironmentProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;
    private final Provider<ZootopiaApi> zootopiaApiClientProvider;

    public ZootopiaChooseTicketViewModel_Factory(Provider<Application> provider, Provider<ACPUtils> provider2, Provider<AuthenticationManager> provider3, Provider<ZootopiaApi> provider4, Provider<ZootopiaZidInfoManager> provider5, Provider<GuestPhotoApiClient> provider6, Provider<GuestPhotoEnvironment> provider7) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.zootopiaApiClientProvider = provider4;
        this.zidInfoManagerProvider = provider5;
        this.guestPhotoApiClientProvider = provider6;
        this.guestPhotoEnvironmentProvider = provider7;
    }

    public static ZootopiaChooseTicketViewModel_Factory create(Provider<Application> provider, Provider<ACPUtils> provider2, Provider<AuthenticationManager> provider3, Provider<ZootopiaApi> provider4, Provider<ZootopiaZidInfoManager> provider5, Provider<GuestPhotoApiClient> provider6, Provider<GuestPhotoEnvironment> provider7) {
        return new ZootopiaChooseTicketViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static ZootopiaChooseTicketViewModel newZootopiaChooseTicketViewModel(Application application, ACPUtils aCPUtils, AuthenticationManager authenticationManager, ZootopiaApi zootopiaApi, ZootopiaZidInfoManager zootopiaZidInfoManager, GuestPhotoApiClient guestPhotoApiClient, GuestPhotoEnvironment guestPhotoEnvironment) {
        return new ZootopiaChooseTicketViewModel(application, aCPUtils, authenticationManager, zootopiaApi, zootopiaZidInfoManager, guestPhotoApiClient, guestPhotoEnvironment);
    }

    public static ZootopiaChooseTicketViewModel provideInstance(Provider<Application> provider, Provider<ACPUtils> provider2, Provider<AuthenticationManager> provider3, Provider<ZootopiaApi> provider4, Provider<ZootopiaZidInfoManager> provider5, Provider<GuestPhotoApiClient> provider6, Provider<GuestPhotoEnvironment> provider7) {
        return new ZootopiaChooseTicketViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaChooseTicketViewModel get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.authenticationManagerProvider, this.zootopiaApiClientProvider, this.zidInfoManagerProvider, this.guestPhotoApiClientProvider, this.guestPhotoEnvironmentProvider);
    }
}
