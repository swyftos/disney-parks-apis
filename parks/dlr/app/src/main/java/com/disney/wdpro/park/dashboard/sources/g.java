package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseSmallCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u0001:\u0001\u001aB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J[\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/g;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "myPlansDashboardRepository", "<init>", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;)V", "Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;", "item", "Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "f", "(Lcom/disney/wdpro/itinerary_cache/model/contract/DashboardContract;)Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "", "moduleTitle", "imageRef", "ctaTitle", "ctaDeepLink", "buttonType", "bookingDate", "bookingWindow", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "title", "accessibilityText", "Lcom/disney/wdpro/support/dashboard/TextStyle;", "textStyle", "Lcom/disney/wdpro/support/dashboard/Text;", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/TextStyle;)Lcom/disney/wdpro/support/dashboard/Text;", "", "hasCheckMark", "e", "(Ljava/lang/Boolean;)Lcom/disney/wdpro/support/dashboard/TextStyle;", com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY, "Lcom/disney/wdpro/support/dashboard/ImageType;", "d", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ImageType;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements CardSource {

    @NotNull
    private static final String LOTTIE = "lottie";

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @NotNull
    private final MyPlansDashboardRepository myPlansDashboardRepository;
    public static final int $stable = 8;

    @Inject
    public g(@NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull com.disney.wdpro.park.analytics.f fVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull MyPlansDashboardRepository myPlansDashboardRepository) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(myPlansDashboardRepository, "myPlansDashboardRepository");
        this.itineraryCacheApiClient = itineraryCacheApiClient;
        this.analyticsUtil = fVar;
        this.appVersionUtils = aVar;
        this.myPlansDashboardRepository = myPlansDashboardRepository;
    }

    private final CTA a(String moduleTitle, String imageRef, String ctaTitle, String ctaDeepLink, String buttonType, String bookingDate, String bookingWindow) {
        if (ctaDeepLink == null || StringsKt.isBlank(ctaDeepLink) || ctaTitle == null || StringsKt.isBlank(ctaTitle)) {
            return null;
        }
        Text text = new Text(ctaTitle, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Action.DeepLink deepLink = new Action.DeepLink(ctaDeepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        Map mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, ctaTitle, moduleTitle, imageRef, CardItem.Module.RESORT_RESERVATION, buttonType, null, null, null, 224, null);
        Intrinsics.checkNotNull(bookingDate);
        Map mapPlus = MapsKt.plus(mapI, TuplesKt.to(com.disney.wdpro.park.analytics.a.BOOKING_DATE, bookingDate));
        Intrinsics.checkNotNull(bookingWindow);
        return new CTA(text, deepLink, MapsKt.plus(mapPlus, TuplesKt.to(com.disney.wdpro.park.analytics.a.BOOKING_WINDOW, bookingWindow)), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA b(String moduleTitle, String imageRef, String ctaDeepLink, String bookingDate, String bookingWindow) {
        if (ctaDeepLink == null || StringsKt.isBlank(ctaDeepLink)) {
            return null;
        }
        Text text = new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Action.DeepLink deepLink = new Action.DeepLink(ctaDeepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        Map mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, "", moduleTitle, imageRef, CardItem.Module.RESORT_RESERVATION, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, null, null, null, 224, null);
        Intrinsics.checkNotNull(bookingDate);
        Map mapPlus = MapsKt.plus(mapI, TuplesKt.to(com.disney.wdpro.park.analytics.a.BOOKING_DATE, bookingDate));
        Intrinsics.checkNotNull(bookingWindow);
        return new CTA(text, deepLink, MapsKt.plus(mapPlus, TuplesKt.to(com.disney.wdpro.park.analytics.a.BOOKING_WINDOW, bookingWindow)), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final Text c(String title, String accessibilityText, TextStyle textStyle) {
        if (title == null || title.length() == 0) {
            return null;
        }
        return new Text(title, accessibilityText, textStyle, (String) null, (ColorUI) null, (ColorUI) null, 56, (DefaultConstructorMarker) null);
    }

    private final ImageType d(String type) {
        return Intrinsics.areEqual(type, LOTTIE) ? ImageType.ANIMATION : ImageType.STATIC;
    }

    private final TextStyle e(Boolean hasCheckMark) {
        return Intrinsics.areEqual(hasCheckMark, Boolean.TRUE) ? TextStyle.VERIFIED : TextStyle.DEFAULT;
    }

    private final ShowcaseSmallCardItem f(DashboardContract item) {
        Map mapPlus;
        CardItem.Module module = CardItem.Module.RESORT_RESERVATION;
        String title = item.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        String titleAccessibility = item.getTitleAccessibility();
        TextStyle textStyle = TextStyle.IMPORTANT;
        Text text = new Text(title, titleAccessibility, textStyle, (String) null, (ColorUI) null, (ColorUI) null, 56, (DefaultConstructorMarker) null);
        Text textC = c(item.getDescription(), item.getDescriptionAccessibility(), textStyle);
        Text textC2 = c(item.getMessage(), item.getMessageAccessibility(), e(Boolean.valueOf(item.isCheckMarkAdded())));
        ImageDefinition imageDefinition = new ImageDefinition(item.getTitleImage(), d(item.getTitleImageType()), (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
        String title2 = item.getTitle();
        String titleImage = item.getTitleImage();
        String primaryCTATitle = item.getPrimaryCTATitle();
        String primaryCTADeepLink = item.getPrimaryCTADeepLink();
        Map primaryCTAAnalytics = item.getPrimaryCTAAnalytics();
        String str = primaryCTAAnalytics != null ? (String) primaryCTAAnalytics.getOrDefault(com.disney.wdpro.park.analytics.a.BOOKING_DATE, "") : null;
        Map primaryCTAAnalytics2 = item.getPrimaryCTAAnalytics();
        CTA ctaA = a(title2, titleImage, primaryCTATitle, primaryCTADeepLink, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, str, primaryCTAAnalytics2 != null ? (String) primaryCTAAnalytics2.getOrDefault(com.disney.wdpro.park.analytics.a.BOOKING_WINDOW, "") : null);
        String title3 = item.getTitle();
        String titleImage2 = item.getTitleImage();
        String secondaryCTATitle = item.getSecondaryCTATitle();
        String secondaryCTADeepLink = item.getSecondaryCTADeepLink();
        Map secondaryCTAAnalytics = item.getSecondaryCTAAnalytics();
        String str2 = secondaryCTAAnalytics != null ? (String) secondaryCTAAnalytics.getOrDefault(com.disney.wdpro.park.analytics.a.BOOKING_DATE, "") : null;
        Map secondaryCTAAnalytics2 = item.getSecondaryCTAAnalytics();
        CTA ctaA2 = a(title3, titleImage2, secondaryCTATitle, secondaryCTADeepLink, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, str2, secondaryCTAAnalytics2 != null ? (String) secondaryCTAAnalytics2.getOrDefault(com.disney.wdpro.park.analytics.a.BOOKING_WINDOW, "") : null);
        String title4 = item.getTitle();
        String titleImage3 = item.getTitleImage();
        String moduleDeepLink = item.getModuleDeepLink();
        Map moduleAnalyticsContext = item.getModuleAnalyticsContext();
        String str3 = moduleAnalyticsContext != null ? (String) moduleAnalyticsContext.getOrDefault(com.disney.wdpro.park.analytics.a.BOOKING_DATE, "") : null;
        Map moduleAnalyticsContext2 = item.getModuleAnalyticsContext();
        CTA ctaB = b(title4, titleImage3, moduleDeepLink, str3, moduleAnalyticsContext2 != null ? (String) moduleAnalyticsContext2.getOrDefault(com.disney.wdpro.park.analytics.a.BOOKING_WINDOW, "") : null);
        Map moduleImpressionAnalytics = item.getModuleImpressionAnalytics();
        return new ShowcaseSmallCardItem(module, (String) null, (String) null, (Text) null, 0L, ctaA, ctaA2, ctaB, imageDefinition, text, textC, textC2, (Integer) null, (moduleImpressionAnalytics == null || (mapPlus = MapsKt.plus(moduleImpressionAnalytics, TuplesKt.to(com.disney.wdpro.park.analytics.a.TRACK_DASHBOARD, "true"))) == null) ? null : MapsKt.plus(mapPlus, TuplesKt.to("action", com.disney.wdpro.park.analytics.a.RESORT_RESERVATION_ACTION_NAME)), 4126, (DefaultConstructorMarker) null);
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        this.myPlansDashboardRepository.syncDocument();
        DashboardContract dashboardContractRetrieveDlrResortContract = this.itineraryCacheApiClient.retrieveDlrResortContract(new ItineraryCacheParams.Builder().destinationCode(DestinationCode.DLR).withServiceCallSource(ItineraryServiceCallSource.DASHBOARD).build());
        if (newConstraints.getAuthenticated()) {
            String title = dashboardContractRetrieveDlrResortContract != null ? dashboardContractRetrieveDlrResortContract.getTitle() : null;
            if (title != null && title.length() != 0) {
                if (this.appVersionUtils.b(dashboardContractRetrieveDlrResortContract != null ? dashboardContractRetrieveDlrResortContract.getMinAppVersion() : null, false)) {
                    writer.upsert(f(dashboardContractRetrieveDlrResortContract));
                    return;
                }
            }
        }
        writer.delete(CardItem.Module.RESORT_RESERVATION);
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
