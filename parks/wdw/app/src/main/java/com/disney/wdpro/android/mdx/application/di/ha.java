package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.navigation.APRenewalLauncher;
import com.disney.wdpro.apcommerce.navigation.APSalesLauncher;
import com.disney.wdpro.apcommerce.navigation.APUpgradesLauncher;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticketcommerce.ui.activities.ModificationsActivity;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.Calendar;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class ha {

    private static class a implements APCommerceConfiguration {
        private Context context;
        private GlobalResourceManager globalResourceManager;
        private c5 mdxSecretConfig;
        private TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
        private com.disney.wdpro.android.mdx.application.n wdwNavigationEntriesProvider;

        public a(Context context, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, c5 c5Var, com.disney.wdpro.android.mdx.application.n nVar, GlobalResourceManager globalResourceManager) {
            this.context = context;
            this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
            this.mdxSecretConfig = c5Var;
            this.wdwNavigationEntriesProvider = nVar;
            this.globalResourceManager = globalResourceManager;
        }

        public String getAPCommerceHelpDeskPhoneNumber() {
            return this.globalResourceManager.getHelpDeskNumber("annualPasses");
        }

        public IntentNavigationEntry getLinkPassesNavigationEntry() {
            return this.ticketsAndPassesConfiguration.getLinkingNavigationEntry();
        }

        public DisneyThemePark getThemePark() {
            return this.ticketsAndPassesConfiguration.getThemePark();
        }

        public String getThemeParkUrlAddress() {
            return this.context.getString(vk.k.help_and_support_id_finder_url_address);
        }

        public NavigationEntry getTicketAndPassesNavigationEntry() {
            return this.wdwNavigationEntriesProvider.getTicketsAndPassesNavigationEntry();
        }

        public boolean isNewRelicAnalyticsTrackerEnabled() {
            return this.mdxSecretConfig.v();
        }

        public boolean isScreenRecordingEnabled() {
            return this.mdxSecretConfig.c();
        }

        public boolean useEnv2() {
            return this.mdxSecretConfig.getEnv2Enabled();
        }

        public boolean useMockServices() {
            return this.ticketsAndPassesConfiguration.useMockServices();
        }
    }

    private static class b implements TicketsAndPassesConfiguration {
        private Context context;
        private c5 mdxConfig;
        private im0.a<com.disney.wdpro.android.mdx.application.n> wdwNavigationEntriesProviderLazy;

        b(Context context, im0.a<com.disney.wdpro.android.mdx.application.n> aVar, c5 c5Var) {
            this.context = context;
            this.wdwNavigationEntriesProviderLazy = aVar;
            this.mdxConfig = c5Var;
        }

        public IntentNavigationEntry getAPRenewalNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("listOfEntitlementsResponse", listOfEntitlementsResponse);
            SalesLauncher.setScreenshotEnabled(am.b.TICKET_SALES_ENABLE_SCREENSHOT.isActive(this.context));
            return new IntentNavigationEntry.b(new APRenewalLauncher(this.context).withEntitlementResponseBundle(bundle).withSellableOnDate(this.mdxConfig.B()).withNewRelicAnalyticsTracker(this.mdxConfig.v()).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_RENEWALS).withGuestGroup(GuestGroup.WDW).getIntent()).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.f()).o().m();
        }

        public IntentNavigationEntry getAPSalesNavigationEntry() {
            SalesLauncher.setScreenshotEnabled(am.b.TICKET_SALES_ENABLE_SCREENSHOT.isActive(this.context));
            return new IntentNavigationEntry.b(new APSalesLauncher(this.context).withSellableOnDate(this.mdxConfig.B()).withNewRelicAnalyticsTracker(this.mdxConfig.v()).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_SALES).withGuestGroup(GuestGroup.WDW).getIntent()).v(9000).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).withLoginCheck().o().m();
        }

        public IntentNavigationEntry getAPUpgradeNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("listOfEntitlementsResponse", listOfEntitlementsResponse);
            bundle.putString("entitlementId", str);
            SalesLauncher.setScreenshotEnabled(am.b.TICKET_SALES_ENABLE_SCREENSHOT.isActive(this.context));
            return new IntentNavigationEntry.b(new APUpgradesLauncher(this.context).withEntitlementResponseBundle(bundle).withSellableOnDate(this.mdxConfig.B()).withNewRelicAnalyticsTracker(this.mdxConfig.v()).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_UPGRADE).withGuestGroup(GuestGroup.WDW).getIntent()).r(fragment).w(com.disney.wdpro.aligator.d.STACK).v(2).withAnimations(new com.disney.wdpro.support.anim.f()).o().m();
        }

        public IntentNavigationEntry getAdmissionsOverviewNavigationEntry() {
            return ((com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProviderLazy.get()).getBuyTicketsAndPassesNavigationEntry();
        }

        public IntentNavigationEntry getLinkingNavigationEntry() {
            return new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.q0.c(com.disney.wdpro.commons.deeplink.q0.a(this.context, com.disney.wdpro.commons.deeplink.r.LINK_TO_ACCOUNT.getLink()))).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.g()).withLoginCheck().v(1).o().m();
        }

        public DisneyThemePark getThemePark() {
            return DisneyThemePark.WDW;
        }

        public IntentNavigationEntry getTicketModificationNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
            return new IntentNavigationEntry.b(ModificationsActivity.createIntent(this.context, listOfEntitlementsResponse, str)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
        }

        public IntentNavigationEntry getTicketSalesNavigationEntry() {
            return ((com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProviderLazy.get()).getTicketSalesNavigationEntry();
        }

        public Calendar getTicketSalesSellableDate() {
            return this.mdxConfig.B();
        }

        public boolean isLinkPassesAvailable() {
            return true;
        }

        public boolean useEnv2() {
            return this.mdxConfig.getEnv2Enabled();
        }

        public boolean useMockServices() {
            return false;
        }

        public IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2) {
            return ((com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProviderLazy.get()).getTicketSalesNavigationEntry(str, str2);
        }
    }

    @Singleton
    APCommerceConfiguration a(TicketsAndPassesConfiguration ticketsAndPassesConfiguration, Context context, c5 c5Var, com.disney.wdpro.android.mdx.application.n nVar, GlobalResourceManager globalResourceManager) {
        return new a(context, ticketsAndPassesConfiguration, c5Var, nVar, globalResourceManager);
    }

    @Singleton
    TicketsAndPassesConfiguration b(Context context, c5 c5Var, im0.a<com.disney.wdpro.android.mdx.application.n> aVar) {
        return new b(context, aVar, c5Var);
    }
}
