package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class TicketSalesUIModule_ProvideResidentOfferManagerFactory implements e<ResidentOfferManager> {
    private final j<a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final TicketSalesUIModule module;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private TicketSalesUIModule_ProvideResidentOfferManagerFactory(TicketSalesUIModule ticketSalesUIModule, j<ProfileManager> jVar, j<AuthenticationManager> jVar2, j<RemoteConfiguration> jVar3, j<a> jVar4) {
        this.module = ticketSalesUIModule;
        this.profileManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static TicketSalesUIModule_ProvideResidentOfferManagerFactory create(TicketSalesUIModule ticketSalesUIModule, j<ProfileManager> jVar, j<AuthenticationManager> jVar2, j<RemoteConfiguration> jVar3, j<a> jVar4) {
        return new TicketSalesUIModule_ProvideResidentOfferManagerFactory(ticketSalesUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static ResidentOfferManager provideResidentOfferManager(TicketSalesUIModule ticketSalesUIModule, ProfileManager profileManager, AuthenticationManager authenticationManager, RemoteConfiguration remoteConfiguration, a aVar) {
        return (ResidentOfferManager) i.e(ticketSalesUIModule.provideResidentOfferManager(profileManager, authenticationManager, remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResidentOfferManager m8get() {
        return provideResidentOfferManager(this.module, (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
