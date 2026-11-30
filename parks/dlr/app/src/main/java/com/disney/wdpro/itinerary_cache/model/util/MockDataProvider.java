package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.google.common.collect.n1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010 \u001a\u00020!H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017¨\u0006\""}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/util/MockDataProvider;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "dashboardTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dashboardDescription", "titleImageType", "dashboardBookingDate", "dashboardBookingWindow", "dashboardDeepLink", "dashboardMinAppVersion", "myResort", "startCheckIn", "unlockDoor", "moduleClick", "resortReservationNumber", "getDlrResortMockData", "Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;", "index", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "mockItemOne", "getMockItemOne", "()Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;", "mockItemTwo", "getMockItemTwo", "mockItemThree", "getMockItemThree", "mockItemFour", "getMockItemFour", "mockItemFive", "getMockItemFive", "getLineEntitlementDetailScreenMockData", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MockDataProvider {

    @NotNull
    public static final MockDataProvider INSTANCE = new MockDataProvider();

    @NotNull
    private static final String dashboardBookingDate = "12/25/2020";

    @NotNull
    private static final String dashboardBookingWindow = "5";

    @NotNull
    private static final String dashboardDeepLink = "DEEP_LINK";

    @NotNull
    private static final String dashboardDescription = "Sep 13 – Sep 18";

    @NotNull
    private static final String dashboardMinAppVersion = "6.18";

    @NotNull
    private static final String dashboardTitle = "Disney's Grand Californian Hotel & Spa";

    @NotNull
    private static final String moduleClick = "ModuleClick";

    @NotNull
    private static final String myResort = "My Resort";

    @NotNull
    private static final String resortReservationNumber = "1234567";

    @NotNull
    private static final String startCheckIn = "Start Check-In";

    @NotNull
    private static final String titleImageType = "lottieUrl";

    @NotNull
    private static final String unlockDoor = "Unlock Door";

    private MockDataProvider() {
    }

    @JvmStatic
    @NotNull
    public static final DashboardContract getDlrResortMockData(int index) {
        if (index == 2) {
            return INSTANCE.getMockItemTwo();
        }
        if (index == 3) {
            return INSTANCE.getMockItemThree();
        }
        if (index != 4) {
            return index != 5 ? INSTANCE.getMockItemOne() : INSTANCE.getMockItemFive();
        }
        return INSTANCE.getMockItemFour();
    }

    @JvmStatic
    @NotNull
    public static final LineEntitlementDetailContract getLineEntitlementDetailScreenMockData() {
        Guest guestBuild = new Guest.Builder().xid("7E751F1C-38BA-E941-3E82-988B3FD9B1A8").swid("{A83F6C53-C109-4248-A574-5110E891E2E9}").firstName("Humming").lastName("S.").age(18).roles(n1.l(new String[]{"OWNER"})).redeemable(true).entitlementId("NONINVENTORY_AAAAC5XYCQQUQBPVWQRNQ2MDGI_6fd5bb60-3622-44de-9858-e2c44c72941e").orderId("11").itemId("22").mepSerialNumber("mepSerialNumber12345").build();
        Asset assetBuild = new Asset.Builder().content("content").location("location").land("land").excluded(true).original(true).build();
        LineEntitlementDetailContract.Builder builderType = new LineEntitlementDetailContract.Builder(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 15, null).id("id").ownerId("ownerId").loggedInGuestId("loggedInGuestId").type("type");
        Boolean bool = Boolean.TRUE;
        return builderType.manageable(bool).guests(n1.l(new Guest[]{guestBuild})).facilityId("fpItem.getFacilityId()").facilityName("fpItem.getFacilityName()").facilityAvatarUrl("facilityAvatarUrl").location("location").land("land").assets(n1.l(new Asset[]{assetBuild})).status(ItineraryItemStatus.BOOKED).subType(FastPassSubtype.STANDARD).allDay(bool).multipleExperiences(bool).multipleParks(bool).multipleLocations(bool).overrideTimes(bool).displayStartDate("displayStartDate").displayStartTime("displayStartTime").displayEndDate("displayEndDate").displayEndTime("displayEndTime").showStartTime("showStartTime").operationalDay("operationalDay").slot("slot").modifiable(bool).cancellable(bool).recommendation(bool).build();
    }

    private final DashboardContract getMockItemFive() {
        DashboardContract dashboardContractBuild = new DashboardContract.Builder().title(dashboardTitle).titleAccessibility(dashboardTitle).description(dashboardDescription).descriptionAccessibility(dashboardDescription).message("Check-Out is Available via My Resort").messageAccessibility("Check-Out is Available via My Resort").titleImage("https://").titleImageType(titleImageType).primaryCTATitle(unlockDoor).primaryCTAAccessibility(unlockDoor).primaryCTADeepLink(dashboardDeepLink).primaryCTAAnalyticsAction(moduleClick).primaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getPrimaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, unlockDoor)).secondaryCTATitle(myResort).secondaryCTAAccessibility(myResort).secondaryCTADeepLink(dashboardDeepLink).secondaryCTAAnalyticsAction(moduleClick).secondaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getSecondaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, myResort)).moduleDeepLink(dashboardDeepLink).moduleAnalyticsAction(moduleClick).moduleAnalyticsContext(ItineraryCacheAnalyticsUtils.getDashBoardModuleAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, ItineraryCacheAnalyticsUtils.EMPTY_FIELD)).moduleImpressionAnalytics(ItineraryCacheAnalyticsUtils.getModuleImpressionAnalytics(dashboardTitle, dashboardBookingDate, resortReservationNumber)).minAppVersion(dashboardMinAppVersion).build();
        Intrinsics.checkNotNullExpressionValue(dashboardContractBuild, "build(...)");
        return dashboardContractBuild;
    }

    private final DashboardContract getMockItemFour() {
        DashboardContract dashboardContractBuild = new DashboardContract.Builder().title(dashboardTitle).titleAccessibility(dashboardTitle).description(dashboardDescription).descriptionAccessibility(dashboardDescription).titleImage("https://").titleImageType(titleImageType).primaryCTATitle(unlockDoor).primaryCTAAccessibility(unlockDoor).primaryCTADeepLink(dashboardDeepLink).primaryCTAAnalyticsAction(moduleClick).primaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getPrimaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, unlockDoor)).secondaryCTATitle(myResort).secondaryCTAAccessibility(myResort).secondaryCTADeepLink(dashboardDeepLink).secondaryCTAAnalyticsAction(moduleClick).secondaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getSecondaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, myResort)).moduleDeepLink(dashboardDeepLink).moduleAnalyticsAction(moduleClick).moduleAnalyticsContext(ItineraryCacheAnalyticsUtils.getDashBoardModuleAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, ItineraryCacheAnalyticsUtils.EMPTY_FIELD)).moduleImpressionAnalytics(ItineraryCacheAnalyticsUtils.getModuleImpressionAnalytics(dashboardTitle, dashboardBookingDate, resortReservationNumber)).minAppVersion(dashboardMinAppVersion).build();
        Intrinsics.checkNotNullExpressionValue(dashboardContractBuild, "build(...)");
        return dashboardContractBuild;
    }

    private final DashboardContract getMockItemOne() {
        DashboardContract dashboardContractBuild = new DashboardContract.Builder().title(dashboardTitle).titleAccessibility(dashboardTitle).description(dashboardDescription).descriptionAccessibility(dashboardDescription).titleImage("https://").titleImageType(titleImageType).secondaryCTATitle(myResort).secondaryCTAAnalyticsAction(moduleClick).secondaryCTAAccessibility(myResort).secondaryCTADeepLink(dashboardDeepLink).secondaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getSecondaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, myResort)).moduleDeepLink(dashboardDeepLink).moduleAnalyticsAction(moduleClick).moduleAnalyticsContext(ItineraryCacheAnalyticsUtils.getDashBoardModuleAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, ItineraryCacheAnalyticsUtils.EMPTY_FIELD)).moduleImpressionAnalytics(ItineraryCacheAnalyticsUtils.getModuleImpressionAnalytics(dashboardTitle, dashboardBookingDate, resortReservationNumber)).minAppVersion(dashboardMinAppVersion).build();
        Intrinsics.checkNotNullExpressionValue(dashboardContractBuild, "build(...)");
        return dashboardContractBuild;
    }

    private final DashboardContract getMockItemThree() {
        DashboardContract dashboardContractBuild = new DashboardContract.Builder().title(dashboardTitle).titleAccessibility(dashboardTitle).description(dashboardDescription).descriptionAccessibility(dashboardDescription).message("You're All Set!").messageAccessibility("You're All Set!").addCheckMark(true).titleImage("https://").titleImageType(titleImageType).secondaryCTATitle(myResort).secondaryCTAAccessibility(myResort).secondaryCTADeepLink(dashboardDeepLink).secondaryCTAAnalyticsAction(moduleClick).secondaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getSecondaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, myResort)).moduleDeepLink(dashboardDeepLink).moduleAnalyticsAction(moduleClick).moduleAnalyticsContext(ItineraryCacheAnalyticsUtils.getDashBoardModuleAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, ItineraryCacheAnalyticsUtils.EMPTY_FIELD)).moduleImpressionAnalytics(ItineraryCacheAnalyticsUtils.getModuleImpressionAnalytics(dashboardTitle, dashboardBookingDate, resortReservationNumber)).minAppVersion(dashboardMinAppVersion).build();
        Intrinsics.checkNotNullExpressionValue(dashboardContractBuild, "build(...)");
        return dashboardContractBuild;
    }

    private final DashboardContract getMockItemTwo() {
        DashboardContract dashboardContractBuild = new DashboardContract.Builder().title(dashboardTitle).titleAccessibility(dashboardTitle).description(dashboardDescription).descriptionAccessibility(dashboardDescription).message("Check-In to Skip the Front Desk").messageAccessibility("Check-In to Skip the Front Desk").titleImage("https://").titleImageType(titleImageType).primaryCTATitle(startCheckIn).primaryCTAAccessibility(startCheckIn).primaryCTADeepLink(dashboardDeepLink).primaryCTAAnalyticsAction(moduleClick).primaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getPrimaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, startCheckIn)).secondaryCTATitle(myResort).secondaryCTAAccessibility(myResort).secondaryCTADeepLink(dashboardDeepLink).secondaryCTAAnalyticsAction(moduleClick).secondaryCTAAnalytics(ItineraryCacheAnalyticsUtils.getSecondaryCTAAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, myResort)).moduleDeepLink(dashboardDeepLink).moduleAnalyticsAction(moduleClick).moduleAnalyticsContext(ItineraryCacheAnalyticsUtils.getDashBoardModuleAnalytics(dashboardTitle, titleImageType, dashboardBookingDate, dashboardBookingWindow, ItineraryCacheAnalyticsUtils.EMPTY_FIELD)).moduleImpressionAnalytics(ItineraryCacheAnalyticsUtils.getModuleImpressionAnalytics(dashboardTitle, dashboardBookingDate, resortReservationNumber)).minAppVersion(dashboardMinAppVersion).build();
        Intrinsics.checkNotNullExpressionValue(dashboardContractBuild, "build(...)");
        return dashboardContractBuild;
    }
}
