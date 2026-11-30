package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.apcommerce.navigation.APSalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.commerce.admissionsoverview.ui.launcher.AdmissionsOverviewLauncher;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.r6;
import com.disney.wdpro.park.settings.y;
import com.disney.wdpro.photopass_plus.PhotoPassPlusLauncher;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticketcommerce.ui.launcher.TicketCommerceLauncher;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesIntentsLauncher;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;
import com.google.common.base.p;
import com.google.common.collect.t1;
import java.util.Calendar;
import java.util.EnumMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class n implements TicketsAndPassesNavigationEntriesProvider {
    private static final int NO_REQUEST_CODE = -1;
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private final c5 mdxConfig;
    private final y salesSecretConfig;
    private final com.disney.wdpro.commons.h ticketSalesAvailability;
    private final TicketSalesHostContext ticketSalesHostContext;
    private final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;
    private final Vendomatic vendomatic;

    @Inject
    public n(Context context, c5 c5Var, y yVar, Vendomatic vendomatic, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, com.disney.wdpro.commons.h hVar, TicketSalesHostContext ticketSalesHostContext, AuthenticationManager authenticationManager) {
        this.context = context;
        this.salesSecretConfig = yVar;
        this.vendomatic = vendomatic;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.mdxConfig = c5Var;
        this.ticketSalesAvailability = hVar;
        this.ticketSalesHostContext = ticketSalesHostContext;
        this.authenticationManager = authenticationManager;
    }

    private IntentNavigationEntry a(Intent intent, int i) {
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(intent).withAnimations(new SlidingUpAnimation());
        bVarWithAnimations.w(com.disney.wdpro.aligator.d.STACK);
        if (i != -1) {
            bVarWithAnimations.v(i);
        }
        return bVarWithAnimations.m();
    }

    public IntentNavigationEntry b(CapturedMediaInfo capturedMediaInfo, Intent intent, Intent intent2, int i) {
        Calendar calendarB = this.mdxConfig.B();
        SalesLauncher.setScreenshotEnabled(this.salesSecretConfig.c());
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withAnimations(new NavigationEntry.b(r6.do_nothing, r6.pull_down_to_bottom)).m();
        IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(intent2).withAnimations(new SlidingUpAnimation());
        com.disney.wdpro.aligator.d dVar = com.disney.wdpro.aligator.d.STACK;
        return new IntentNavigationEntry.b(new PhotoPassPlusLauncher(this.context).withLinkTicketNavigation(this.ticketsAndPassesConfiguration.getLinkingNavigationEntry()).withLinkPhotosNavigation(bVarWithAnimations.w(dVar).sticky().m()).forSpecificMedia(capturedMediaInfo).withGuestGroup(GuestGroup.WDW).withProductCategoryType(ProductCategoryType.MEMORY_MAKER).withConfirmationExitNavigation(intentNavigationEntryM).withHomeNavigation(intentNavigationEntryM).withSellableOnDate(calendarB).withNewRelicAnalyticsTracker(this.mdxConfig.v()).getIntent()).withAnimations(new SlidingUpAnimation()).w(dVar).v(i).m();
    }

    public IntentNavigationEntry c(int i, String str, String str2) {
        return a(new TicketCommerceLauncher(this.context).setScreenshotEnabled(am.b.TICKET_SALES_ENABLE_SCREENSHOT.isActive(this.context)).buildTicketCommerceIntent(str, str2), i);
    }

    public IntentNavigationEntry getAPSalesNavigationEntry() {
        return this.ticketsAndPassesConfiguration.getAPSalesNavigationEntry();
    }

    public IntentNavigationEntry getBuyAnnualPassesNavigationEntry() {
        IntentNavigationEntry ticketsAndPassesNavigationEntry = getTicketsAndPassesNavigationEntry();
        SalesLauncher.setScreenshotEnabled(am.b.TICKET_SALES_ENABLE_SCREENSHOT.isActive(this.context));
        return new IntentNavigationEntry.b(new APSalesLauncher(this.context).withProductCategoryType(ProductCategoryType.ANNUAL_PASS_SALES).withSellableOnDate(this.mdxConfig.B()).withNewRelicAnalyticsTracker(this.mdxConfig.v()).withGuestGroup(this.ticketSalesHostContext.getGuestGroup()).withConfirmationExitNavigation(ticketsAndPassesNavigationEntry).getIntent()).v(9000).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().withAnimations(new SlidingUpAnimation()).m();
    }

    public IntentNavigationEntry getBuyTicketsAndPassesNavigationEntry() {
        return new IntentNavigationEntry.b(new AdmissionsOverviewLauncher(this.context, getTicketSalesNavigationEntry()).buildAdmissionOverViewIntent()).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
    }

    public IntentNavigationEntry getLinkTicketsAndPassesNavigationEntry() {
        return new IntentNavigationEntry.b(q0.c(q0.a(this.context, r.LINK_TO_ACCOUNT.getLink()))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().v(1).withAnimations(new SlidingUpAnimation()).o().m();
    }

    public IntentNavigationEntry getSpecialEventsNavigationEntry(String str) {
        return new IntentNavigationEntry.b(SpecialEventTicketsActivity.createIntent(this.context, str)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).o().m();
    }

    public IntentNavigationEntry getTicketSalesNavigationEntry() {
        return c(-1, null, null);
    }

    public IntentNavigationEntry getTicketsAndPassesNavigationEntry() {
        p pVarB = p.b(this.mdxConfig.B());
        EnumMap enumMapS = t1.s(Entitlement.Type.class);
        EnumMap enumMapS2 = t1.s(Entitlement.Type.class);
        Entitlement.Type type = Entitlement.Type.TICKET;
        TicketsAndPassesIntentsLauncher.PolicyType policyType = TicketsAndPassesIntentsLauncher.PolicyType.NONE;
        enumMapS2.put(type, policyType);
        enumMapS2.put(Entitlement.Type.WDW_ENTITLEMENT, policyType);
        Entitlement.Type type2 = Entitlement.Type.ANNUAL_PASS;
        TicketsAndPassesIntentsLauncher.CalendarType calendarType = TicketsAndPassesIntentsLauncher.CalendarType.MONTH_CALENDAR;
        enumMapS.put(type2, calendarType);
        enumMapS.put(type, calendarType);
        TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder mainViewActivityIntentBuilderWithTicketModificationFeature = new TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder(this.context).withTicketsSellableOnDate(pVarB).withTicketSalesAvailable(this.ticketSalesAvailability.isTicketSalesAvailable()).withCalendarConfig(enumMapS).withPolicyConfig(enumMapS2).withTicketCountFeature().withTicketTransferFeature().withTicketModificationFeature();
        if (this.ticketSalesAvailability.isAPCommerceAvailable()) {
            mainViewActivityIntentBuilderWithTicketModificationFeature.withAPRenewalFeature(this.vendomatic.isAPRenewalsEnabled());
            mainViewActivityIntentBuilderWithTicketModificationFeature.withAPSalesFeature(this.vendomatic.isAPSalesEnabled());
            mainViewActivityIntentBuilderWithTicketModificationFeature.withAPUpgradeFeature(this.vendomatic.isAPUpgradesEnabled());
        }
        return new IntentNavigationEntry.b(mainViewActivityIntentBuilderWithTicketModificationFeature.build()).withLoginCheck().o().q().m();
    }

    public IntentNavigationEntry getTicketSalesNavigationEntry(String str, String str2) {
        return c(-1, str, str2);
    }
}
