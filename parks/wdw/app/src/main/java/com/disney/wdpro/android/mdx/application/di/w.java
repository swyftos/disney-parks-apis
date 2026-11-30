package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractorImpl;
import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractorImpl;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.TicketSalesAvailability;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.Calendar;
import java.util.Locale;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class w {
    private final Locale originalDeviceLocale;

    static class a implements AdmissionOverviewConfiguration, SpecialEventCommerceConfiguration, TicketCommerceConfiguration {
        private Context context;
        private GlobalResourceManager globalResourceManager;
        private c5 mdxSecretConfig;
        private im0.a<TicketsAndPassesConfiguration> ticketsAndPassesConfiguration;
        private com.disney.wdpro.android.mdx.application.n wdwNavigationEntriesProvider;

        a(Context context, im0.a<TicketsAndPassesConfiguration> aVar, com.disney.wdpro.android.mdx.application.n nVar, c5 c5Var, GlobalResourceManager globalResourceManager) {
            this.context = context;
            this.ticketsAndPassesConfiguration = aVar;
            this.wdwNavigationEntriesProvider = nVar;
            this.mdxSecretConfig = c5Var;
            this.globalResourceManager = globalResourceManager;
        }

        public IntentNavigationEntry getAPSalesNavigationEntry() {
            return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getAPSalesNavigationEntry();
        }

        public IntentNavigationEntry getAPUpgradeNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment) {
            return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getAPUpgradeNavigationEntry(listOfEntitlementsResponse, str, fragment);
        }

        public String getButtonTextForMobileWebUrl() {
            return this.context.getString(vk.k.disney_world_url);
        }

        public NavigationEntry getFastPassNavigationEntry() {
            return null;
        }

        public DisneyThemePark getThemePark() {
            return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getThemePark();
        }

        public NavigationEntry getTicketAndPassesNavigationEntry() {
            return this.wdwNavigationEntriesProvider.getTicketsAndPassesNavigationEntry();
        }

        public String getTicketCommerceHelpDeskPhoneNumber() {
            return this.globalResourceManager.getHelpDeskNumber("tickets");
        }

        public String getTicketCommerceMobileWebTicketsURL() {
            return this.context.getString(vk.k.mobile_web_tickets_url);
        }

        public IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2) {
            return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getTicketSalesNavigationEntry(str, str2);
        }

        public Calendar getTicketSalesSellableDate() {
            return this.mdxSecretConfig.B();
        }

        public boolean isNewRelicAnalyticsTrackerEnabled() {
            return this.mdxSecretConfig.v();
        }

        public boolean isScreenRecordingEnabled() {
            return this.mdxSecretConfig.c();
        }

        public boolean useEnv2() {
            return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).useEnv2();
        }

        public boolean useMockServices() {
            return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).useMockServices();
        }
    }

    public w(Locale locale) {
        this.originalDeviceLocale = locale;
    }

    @Singleton
    OfflineContentInteractor a(ProxyFactory proxyFactory, OfflineContentInteractorImpl offlineContentInteractorImpl) {
        return (OfflineContentInteractor) proxyFactory.createProxy(offlineContentInteractorImpl);
    }

    @Singleton
    PersistenceInteractor b(PersistenceInteractorImpl persistenceInteractorImpl) {
        return persistenceInteractorImpl;
    }

    @Singleton
    TicketCommerceConfiguration c(a aVar) {
        return aVar;
    }

    @Singleton
    protected com.disney.wdpro.commons.h d(Context context, com.disney.wdpro.commons.i iVar, RemoteConfiguration remoteConfiguration) {
        return new TicketSalesAvailability(context, iVar, this.originalDeviceLocale, remoteConfiguration);
    }

    @Singleton
    UnifiedCheckoutSecretConfig e(c5 c5Var) {
        return c5Var;
    }

    @Singleton
    AdmissionOverviewConfiguration f(a aVar) {
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    CommerceHybridConfiguration g(Context context, com.disney.wdpro.commons.n nVar, c5 c5Var, GlobalResourceManager globalResourceManager) {
        return new CommerceHybridConfiguration(nVar.h(), globalResourceManager.getHelpDeskNumber("annualPasses"), globalResourceManager.getHelpDeskNumber("eec"), globalResourceManager.getHelpDeskNumber("tickets"), c5Var.B(), ((MdxApplication) context).I(), globalResourceManager.getHelpDeskNumber("tickets"), Boolean.valueOf(c5Var.getIsUnifiedCheckoutBypassPaymentEnabled()), Boolean.valueOf(c5Var.getIsUnifiedCheckoutUseMockEnabled()), Boolean.valueOf(c5Var.c()), globalResourceManager.getHelpDeskNumber("dine"), context.getResources().getConfiguration().getLocales().get(0));
    }

    @Singleton
    SpecialEventCommerceConfiguration h(a aVar) {
        return aVar;
    }

    @Singleton
    a i(Context context, im0.a<TicketsAndPassesConfiguration> aVar, com.disney.wdpro.android.mdx.application.n nVar, c5 c5Var, GlobalResourceManager globalResourceManager) {
        return new a(context, aVar, nVar, c5Var, globalResourceManager);
    }

    @Singleton
    UniversalCheckoutConfiguration j(CommerceHybridConfiguration commerceHybridConfiguration) {
        return commerceHybridConfiguration;
    }
}
