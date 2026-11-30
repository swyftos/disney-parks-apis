package com.disney.wdpro.ticketsandpasses.link;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesIntentsLauncher;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingIntentLauncher;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.EntitlementLinkingDownFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.helpers.LinkingHelper;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.util.EnumMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y70.a;
import y70.c;
import y70.e;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014JG\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/link/TicketsAndPassesLinkValidator;", "Ly70/a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;", "ticketsAndPassesConfiguration", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;", "linkingHelper", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "linkResourceManager", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getTicketsAndPassesNavigationEntry", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getLinkingConfirmationNavigationEntry", "getWillCallOrderErrorScreenNavigationEntry", "", TicketsAndPassesConstants.KEY_ID, "", "extraData", "name", "Ly70/c;", "tabType", "Ly70/e;", "callback", "", "validateLink", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ly70/c;Ly70/e;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateTo", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToConfirmation", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/helpers/LinkingHelper;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class TicketsAndPassesLinkValidator implements a {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final LinkResourceManager linkResourceManager;

    @NotNull
    private final LinkingHelper linkingHelper;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;

    @Inject
    public TicketsAndPassesLinkValidator(@NotNull RemoteConfiguration remoteConfiguration, @NotNull n nVar, @NotNull TicketsAndPassesConfiguration ticketsAndPassesConfiguration, @NotNull LinkingHelper linkingHelper, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull LinkResourceManager linkResourceManager) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(ticketsAndPassesConfiguration, "ticketsAndPassesConfiguration");
        Intrinsics.checkNotNullParameter(linkingHelper, "linkingHelper");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(linkResourceManager, "linkResourceManager");
        this.remoteConfiguration = remoteConfiguration;
        this.parkAppConfiguration = nVar;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.linkingHelper = linkingHelper;
        this.appVersionUtils = aVar;
        this.linkResourceManager = linkResourceManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final IntentNavigationEntry getLinkingConfirmationNavigationEntry(Context context) {
        EntitlementLinkingIntentLauncher.LinkingActivityIntentBuilder linkingActivityIntentBuilderWithAlphaNumericKeyboard = new EntitlementLinkingIntentLauncher.LinkingActivityIntentBuilder(context).withAlphaNumericKeyboard();
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), "WDW")) {
            linkingActivityIntentBuilderWithAlphaNumericKeyboard.withFriendsAndFamilyAssign().withRoomTicketsLinkingFeature();
        }
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(linkingActivityIntentBuilderWithAlphaNumericKeyboard.withStartingClass(Intrinsics.areEqual(this.parkAppConfiguration.h(), "WDW") ? KEntitlementLinkingConfirmFriendsAndFamilyFragment.class : KEntitlementLinkingConfirmFragment.class).withEntitlement(this.linkingHelper.getLinkingEntitlement()).withScannerFlow(this.linkingHelper.getLinkingTabType() == c.CAMERA_VIEW).build()).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.d()).withLoginCheck().v(1).o().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getTicketsAndPassesNavigationEntry(Context context) {
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForTnpUplift");
        if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR && this.appVersionUtils.b(asString, false)) {
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(TicketsAndPassesFlutterActivity.INSTANCE.newIntent(context, "?successMessage=" + this.linkResourceManager.getAssignmentText("successMessage"))).w(d.FOUNDATION).o().q().withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }
        p pVarE = this.ticketsAndPassesConfiguration.getTicketSalesSellableDate() != null ? p.e(this.ticketsAndPassesConfiguration.getTicketSalesSellableDate()) : p.a();
        TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder mainViewActivityIntentBuilder = new TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder(context);
        EnumMap enumMapS = q1.s(Entitlement.Type.class);
        Intrinsics.checkNotNullExpressionValue(enumMapS, "newEnumMap(...)");
        EnumMap enumMapS2 = q1.s(Entitlement.Type.class);
        Intrinsics.checkNotNullExpressionValue(enumMapS2, "newEnumMap(...)");
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), "WDW")) {
            Entitlement.Type type = Entitlement.Type.TICKET;
            TicketsAndPassesIntentsLauncher.PolicyType policyType = TicketsAndPassesIntentsLauncher.PolicyType.NONE;
            enumMapS2.put(type, policyType);
            enumMapS2.put(Entitlement.Type.WDW_ENTITLEMENT, policyType);
            Entitlement.Type type2 = Entitlement.Type.ANNUAL_PASS;
            TicketsAndPassesIntentsLauncher.CalendarType calendarType = TicketsAndPassesIntentsLauncher.CalendarType.MONTH_CALENDAR;
            enumMapS.put(type2, calendarType);
            enumMapS.put(type, calendarType);
            mainViewActivityIntentBuilder.withTicketsSellableOnDate(pVarE).withTicketSalesAvailable(Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableTicketSales"), Boolean.TRUE)).withCalendarConfig(enumMapS).withPolicyConfig(enumMapS2).withTicketCountFeature().withTicketTransferFeature().withTicketModificationFeature();
        } else {
            Entitlement.Type type3 = Entitlement.Type.TICKET;
            enumMapS2.put(type3, TicketsAndPassesIntentsLauncher.PolicyType.NORMAL_POLICY);
            Entitlement.Type type4 = Entitlement.Type.ANNUAL_PASS;
            enumMapS2.put(type4, TicketsAndPassesIntentsLauncher.PolicyType.EXPANDABLE_LIST_POLICY);
            TicketsAndPassesIntentsLauncher.CalendarType calendarType2 = TicketsAndPassesIntentsLauncher.CalendarType.MONTH_CALENDAR;
            enumMapS.put(type4, calendarType2);
            enumMapS.put(type3, calendarType2);
            TicketsAndPassesIntentsLauncher.MainViewActivityIntentBuilder mainViewActivityIntentBuilderWithTicketCountFeature = mainViewActivityIntentBuilder.withTicketsSellableOnDate(pVarE).withTicketCountFeature();
            Boolean asBoolean = RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableTicketSales");
            Boolean bool = Boolean.TRUE;
            mainViewActivityIntentBuilderWithTicketCountFeature.withTicketSalesAvailable(Intrinsics.areEqual(asBoolean, bool)).withPolicyConfig(enumMapS2).withDeleteFeature().withCalendarConfig(enumMapS);
            if (Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableTicketSales"), bool)) {
                mainViewActivityIntentBuilder.withFastPassEnabled();
            }
        }
        Boolean asBoolean2 = RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableAnnualPassportRenewals");
        Boolean bool2 = Boolean.TRUE;
        mainViewActivityIntentBuilder.withAPRenewalFeature(Intrinsics.areEqual(asBoolean2, bool2)).withAPUpgradeFeature(Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableAnnualPassportUpgrades"), bool2)).withAPSalesFeature(Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableAnnualPassportSales"), bool2)).withLinkingSuccessMessage();
        IntentNavigationEntry intentNavigationEntryM2 = new IntentNavigationEntry.b(mainViewActivityIntentBuilder.build()).withLoginCheck().w(d.STACK).o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM2, "build(...)");
        return intentNavigationEntryM2;
    }

    private final IntentNavigationEntry getWillCallOrderErrorScreenNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(new EntitlementLinkingIntentLauncher.LinkingActivityIntentBuilder(context).withAlphaNumericKeyboard().withStartingClass(EntitlementLinkingDownFragment.class).build()).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.d()).v(1).o().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public NavigationEntry<?> navigateTo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getTicketsAndPassesNavigationEntry(context);
    }

    @NotNull
    public NavigationEntry<?> navigateToConfirmation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(this.linkingHelper.isWillCallToOrder(), Boolean.TRUE) ? getWillCallOrderErrorScreenNavigationEntry(context) : getLinkingConfirmationNavigationEntry(context);
    }

    public void validateLink(@NotNull String id, @Nullable Map<String, String> extraData, @Nullable String name, @NotNull c tabType, @NotNull e callback) {
        Intrinsics.checkNotNullParameter(id, TicketsAndPassesConstants.KEY_ID);
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.linkingHelper.validateLink(id, tabType, callback);
    }
}
