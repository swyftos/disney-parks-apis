package com.disney.wdpro.dlr.di;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.apcommerce.navigation.APRenewalLauncher;
import com.disney.wdpro.apcommerce.navigation.APSalesLauncher;
import com.disney.wdpro.apcommerce.navigation.APUpgradesLauncher;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import java.util.Calendar;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class ra {

    private static class a implements TicketsAndPassesConfiguration {
        private final Context context;
        private final sk0.a<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
        private final DLRSecretConfig dlrSecretConfig;

        public IntentNavigationEntry getAPRenewalNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("listOfEntitlementsResponse", listOfEntitlementsResponse);
            Calendar ticketSalesSellableOnDate = this.dlrSecretConfig.getTicketSalesSellableOnDate();
            SalesLauncher.setScreenshotEnabled(this.dlrSecretConfig.getTicketSalesScreenshotEnabled());
            return new IntentNavigationEntry.b(new APRenewalLauncher(this.context).withEntitlementResponseBundle(bundle).withSellableOnDate(ticketSalesSellableOnDate).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_RENEWALS).withGuestGroup(GuestGroup.DLR).getIntent()).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
        }

        public IntentNavigationEntry getAPSalesNavigationEntry() {
            Calendar ticketSalesSellableOnDate = this.dlrSecretConfig.getTicketSalesSellableOnDate();
            SalesLauncher.setScreenshotEnabled(this.dlrSecretConfig.getTicketSalesScreenshotEnabled());
            return new IntentNavigationEntry.b(new APSalesLauncher(this.context).withSellableOnDate(ticketSalesSellableOnDate).withNewRelicAnalyticsTracker(this.dlrSecretConfig.getNewRelicAnalyticsTrackerEnabled()).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_SALES).withGuestGroup(GuestGroup.DLR).getIntent()).v(9000).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).withLoginCheck().o().m();
        }

        public IntentNavigationEntry getAPUpgradeNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("listOfEntitlementsResponse", listOfEntitlementsResponse);
            bundle.putString("entitlementId", str);
            Calendar ticketSalesSellableOnDate = this.dlrSecretConfig.getTicketSalesSellableOnDate();
            SalesLauncher.setScreenshotEnabled(this.dlrSecretConfig.getTicketSalesScreenshotEnabled());
            return new IntentNavigationEntry.b(new APUpgradesLauncher(this.context).withEntitlementResponseBundle(bundle).withSellableOnDate(ticketSalesSellableOnDate).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_UPGRADE).withGuestGroup(GuestGroup.DLR).getIntent()).r(fragment).w(com.disney.wdpro.aligator.d.STACK).v(2).withAnimations(new SlidingUpAnimation()).o().m();
        }

        public IntentNavigationEntry getAdmissionsOverviewNavigationEntry() {
            return ((com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get()).getTicketSalesNavigationEntry();
        }

        public IntentNavigationEntry getLinkingNavigationEntry() {
            return new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.o0.c(com.disney.wdpro.commons.deeplink.o0.a(this.context, com.disney.wdpro.commons.deeplink.q.LINK_TO_ACCOUNT.getLink()))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().withAnimations(new com.disney.wdpro.support.anim.e()).v(1).o().m();
        }

        public DisneyThemePark getThemePark() {
            return DisneyThemePark.DLR;
        }

        public IntentNavigationEntry getTicketModificationNavigationEntry(ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
            return null;
        }

        public IntentNavigationEntry getTicketSalesNavigationEntry() {
            return ((com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get()).getTicketSalesNavigationEntry();
        }

        public Calendar getTicketSalesSellableDate() {
            return this.dlrSecretConfig.getTicketSalesSellableOnDate();
        }

        public boolean isLinkPassesAvailable() {
            return true;
        }

        public boolean useEnv2() {
            return false;
        }

        public boolean useMockServices() {
            return false;
        }

        private a(Context context, DLRSecretConfig dLRSecretConfig, sk0.a<com.disney.wdpro.dlr.l> aVar) {
            this.context = context;
            this.dlrSecretConfig = dLRSecretConfig;
            this.dlrNavigationEntriesProvider = aVar;
        }

        public IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2) {
            return ((com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get()).getTicketSalesNavigationEntry(str, str2);
        }
    }

    @Singleton
    TicketsAndPassesConfiguration a(Context context, DLRSecretConfig dLRSecretConfig, sk0.a<com.disney.wdpro.dlr.l> aVar) {
        return new a(context, dLRSecretConfig, aVar);
    }
}
