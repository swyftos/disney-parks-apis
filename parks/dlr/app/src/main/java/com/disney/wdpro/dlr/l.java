package com.disney.wdpro.dlr;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.apcommerce.navigation.APSalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.utils.AdobeTargetResponseManager;
import com.disney.wdpro.commerce.admissionsoverview.ui.launcher.AdmissionsOverviewLauncher;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.general_ticket_sales_ui.GeneralTicketSalesLauncher;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.photopass_plus.PhotoPassPlusLauncher;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesIntentsLauncher;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;
import com.google.common.collect.q1;
import java.util.EnumMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
public class l implements TicketsAndPassesNavigationEntriesProvider {
    private final AdobeTargetResponseManager adobeTargetResponseManager;
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final Context context;
    private final com.disney.wdpro.park.dashboard.utils.a dashboardLinkCategoryProvider;
    private final DLRSecretConfig dlrSecretConfig;
    private final com.disney.wdpro.commons.h ticketSalesAvailability;
    private final TicketSalesHostContext ticketSalesHostContext;
    private final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private final Vendomatic vendomatic;

    @Inject
    public l(Context context, DLRSecretConfig dLRSecretConfig, Vendomatic vendomatic, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, AdobeTargetResponseManager adobeTargetResponseManager, TicketSalesHostContext ticketSalesHostContext, com.disney.wdpro.commons.h hVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.park.dashboard.utils.a aVar) {
        this.context = context;
        this.dlrSecretConfig = dLRSecretConfig;
        this.vendomatic = vendomatic;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.adobeTargetResponseManager = adobeTargetResponseManager;
        this.ticketSalesHostContext = ticketSalesHostContext;
        this.ticketSalesAvailability = hVar;
        this.authenticationManager = fVar;
        this.analyticsHelper = kVar;
        this.dashboardLinkCategoryProvider = aVar;
    }

    public IntentNavigationEntry a(CapturedMediaInfo capturedMediaInfo, Intent intent, Intent intent2, Intent intent3, int i) {
        SalesLauncher.setScreenshotEnabled(this.dlrSecretConfig.getTicketSalesScreenshotEnabled());
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withAnimations(new NavigationEntry.b(s6.do_nothing, s6.slide_out_to_right)).m();
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(intent2).withAnimations(new SlidingUpAnimation());
        com.disney.wdpro.aligator.d dVar = com.disney.wdpro.aligator.d.STACK;
        IntentNavigationEntry intentNavigationEntryM2 = bVarWithAnimations.w(dVar).sticky().m();
        IntentNavigationEntry intentNavigationEntryM3 = intent3 != null ? new IntentNavigationEntry.b(intent3).withAnimations(new NavigationEntry.b(s6.do_nothing, s6.pull_down_to_bottom)).m() : null;
        PhotoPassPlusLauncher photoPassPlusLauncher = new PhotoPassPlusLauncher(this.context);
        if (capturedMediaInfo != null) {
            photoPassPlusLauncher.forSpecificMedia(capturedMediaInfo);
        }
        IntentNavigationEntry.b bVarW = new IntentNavigationEntry.b(photoPassPlusLauncher.withLinkTicketNavigation(this.ticketsAndPassesConfiguration.getLinkingNavigationEntry()).withLinkPhotosNavigation(intentNavigationEntryM2).withPullDownButtonNavigation(intentNavigationEntryM3).withGuestGroup(GuestGroup.DLR).withProductCategoryType(ProductCategoryType.PHOTO_PASS).withConfirmationExitNavigation(intentNavigationEntryM).withHomeNavigation(intentNavigationEntryM).withSellableOnDate(this.dlrSecretConfig.getTicketSalesSellableOnDate()).withNewRelicAnalyticsTracker(this.dlrSecretConfig.getNewRelicAnalyticsTrackerEnabled()).getIntent()).withAnimations(new com.disney.wdpro.support.anim.e()).w(dVar);
        if (i > -1) {
            bVarW.v(i);
        }
        return bVarW.m();
    }

    public IntentNavigationEntry getAPSalesNavigationEntry() {
        return this.ticketsAndPassesConfiguration.getAPSalesNavigationEntry();
    }

    public IntentNavigationEntry getBuyAnnualPassesNavigationEntry() {
        IntentNavigationEntry ticketsAndPassesNavigationEntry = getTicketsAndPassesNavigationEntry();
        SalesLauncher.setScreenshotEnabled(this.dlrSecretConfig.getTicketSalesScreenshotEnabled());
        return new IntentNavigationEntry.b(new APSalesLauncher(this.context).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_SALES).withSellableOnDate(this.dlrSecretConfig.getTicketSalesSellableOnDate()).withNewRelicAnalyticsTracker(this.dlrSecretConfig.getNewRelicAnalyticsTrackerEnabled()).withGuestGroup(this.ticketSalesHostContext.getGuestGroup()).withConfirmationExitNavigation(ticketsAndPassesNavigationEntry).getIntent()).v(9000).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().withAnimations(new SlidingUpAnimation()).m();
    }

    public IntentNavigationEntry getBuyTicketsAndPassesNavigationEntry() {
        return new IntentNavigationEntry.b(new AdmissionsOverviewLauncher(this.context, getTicketSalesNavigationEntry()).buildAdmissionOverViewIntent()).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
    }

    public IntentNavigationEntry getLinkTicketsAndPassesNavigationEntry() {
        return new IntentNavigationEntry.b(o0.c(o0.a(this.context, com.disney.wdpro.commons.deeplink.q.LINK_TO_ACCOUNT.getLink()))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().v(1).withAnimations(new SlidingUpAnimation()).o().m();
    }

    public IntentNavigationEntry getSpecialEventsNavigationEntry(String str) {
        return new IntentNavigationEntry.b(SpecialEventTicketsActivity.createIntent(this.context, str)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
    }

    public IntentNavigationEntry getTicketSalesNavigationEntry() {
        return getTicketSalesNavigationEntry(null, null);
    }

    public IntentNavigationEntry getTicketsAndPassesNavigationEntry() {
        com.google.common.base.p pVarB = com.google.common.base.p.b(this.dlrSecretConfig.getTicketSalesSellableOnDate());
        EnumMap enumMapS = q1.s(Entitlement.Type.class);
        EnumMap enumMapS2 = q1.s(Entitlement.Type.class);
        Entitlement.Type type = Entitlement.Type.TICKET;
        enumMapS2.put(type, TicketsAndPassesIntentsLauncher.PolicyType.NORMAL_POLICY);
        Entitlement.Type type2 = Entitlement.Type.ANNUAL_PASS;
        enumMapS2.put(type2, TicketsAndPassesIntentsLauncher.PolicyType.EXPANDABLE_LIST_POLICY);
        TicketsAndPassesIntentsLauncher.CalendarType calendarType = TicketsAndPassesIntentsLauncher.CalendarType.MONTH_CALENDAR;
        enumMapS.put(type2, calendarType);
        enumMapS.put(type, calendarType);
        TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder mainViewActivityIntentBuilderWithCalendarConfig = new TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder(this.context).withTicketsSellableOnDate(pVarB).withTicketCountFeature().withTicketSalesAvailable(this.ticketSalesAvailability.isTicketSalesAvailable()).withPolicyConfig(enumMapS2).withDeleteFeature().withCalendarConfig(enumMapS);
        if (this.ticketSalesAvailability.isAPCommerceAvailable()) {
            mainViewActivityIntentBuilderWithCalendarConfig.withAPRenewalFeature(this.vendomatic.isAPRenewalsEnabled());
            mainViewActivityIntentBuilderWithCalendarConfig.withAPSalesFeature(this.vendomatic.isAPSalesEnabled());
            mainViewActivityIntentBuilderWithCalendarConfig.withAPUpgradeFeature(this.vendomatic.isAPUpgradesEnabled());
        }
        if (this.vendomatic.isFastPassEnabled()) {
            mainViewActivityIntentBuilderWithCalendarConfig.withFastPassEnabled();
        }
        return new IntentNavigationEntry.b(mainViewActivityIntentBuilderWithCalendarConfig.build()).withLoginCheck().o().q().m();
    }

    public IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2) {
        SalesLauncher.setScreenshotEnabled(this.dlrSecretConfig.getTicketSalesScreenshotEnabled());
        this.adobeTargetResponseManager.hideCheckBoxTargetCallback("Android_Mobile_terms_and_conditions_Mbox");
        return new IntentNavigationEntry.b(this.vendomatic.isTicketSalesHybridEnabled() ? TicketSalesHybridActivity.createIntent(this.context, "ticket-sales-entry-point") : new GeneralTicketSalesLauncher(this.context).withGuestGroup(GuestGroup.DLR).withProductCategoryType(ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS).withConfirmationExitNavigation(getTicketsAndPassesNavigationEntry()).withSellableOnDate(this.dlrSecretConfig.getTicketSalesSellableOnDate()).withNewRelicAnalyticsTracker(this.dlrSecretConfig.getNewRelicAnalyticsTrackerEnabled()).getIntent()).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
    }
}
