package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsBasketOfferNotAvailableDialogStartOverContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsContinueContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsTimeChangeMessageContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewServiceErrorBannerContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewServiceErrorScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.singles_purchase.analytics.maps.OrionReviewPlansDuringThisTimeContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJm\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J-\u0010&\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'Je\u0010+\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u00112\u0006\u0010*\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J_\u0010/\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020 ¢\u0006\u0004\b1\u0010\"Je\u00106\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u000e¢\u0006\u0004\b6\u00107Jg\u0010<\u001a\u00020 2\u0006\u00109\u001a\u0002082\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u001b2\b\u0010;\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b<\u0010=JS\u0010@\u001a\u00020 2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0004¢\u0006\u0004\b@\u0010AJ=\u0010D\u001a\u00020 2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u0002¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionReviewAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;)V", "attractionName", "parkName", "", "isOnboarded", "productId", "Ljava/time/LocalDate;", "searchDate", "searchTime", "searchWindow", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", MooPath.PATH_GUESTS, "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "pricePerUnit", "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "trackStateReviewScreenLoad", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "", "trackStateReviewSeeImportantDetails", "()V", "isExpanded", "trackStateReviewViewParty", "(Z)V", "trackStateReviewPlansDuringThisTime", "(ZLjava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "bookingWindow", "bookingDate", "bookingTime", "trackStateReviewContinue", "(Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "message", "title", "trackStateReviewBasketOfferNotAvailableDialogLoad", "(Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;)V", "trackStateReviewBasketOfferNotAvailableDialogStartOver", "", "eligiblePartySize", "ineligiblePartySize", "isPrimaryIncluded", "trackStateReviewOfferNotAvailableScreenLoad", "(Ljava/lang/String;IILcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", OrionCommonAnalyticsConstants.KEY_STATUS, "conflictMessage", "availableTime", "trackStateReviewArrivalTimeChangeMessage", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "eligibleGuests", "searchDataFactory", "trackStateServiceErrorScreenLoad", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IILjava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;)V", "alertTitle", "alertMessage", "trackStateServiceErrorBanner", "(Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/OrionReviewAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1#2:350\n*E\n"})
public final class OrionReviewAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionReviewAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
    }

    public final void trackStateReviewArrivalTimeChangeMessage(@NotNull OfferChangeStatusDTO status, @NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String conflictMessage, @NotNull String pricePerUnit, @NotNull String searchWindow, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, @Nullable LocalTime availableTime) {
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_ARRIVE_TIME_CHANGE, new OrionReviewAnalyticsTimeChangeMessageContextMap(status, productId, guests, orionFacilityInfo, conflictMessage, pricePerUnit, searchWindow, searchDate, searchTime, availableTime).build());
    }

    public final void trackStateReviewBasketOfferNotAvailableDialogLoad(@NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String message, @NotNull String title, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, @Nullable String searchWindow, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_BASKET_OFFER_NOT_AVAILABLE, new OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap(productId, guests, orionFacilityInfo, message, title, MAAnalyticsSearchDataFactory.create$default(this.dataFactory, searchTime != null ? LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime) : null, (LocalDateTime) null, searchDate, 2, (Object) null), pricePerUnit, searchTime, searchWindow).build());
    }

    public final void trackStateReviewBasketOfferNotAvailableDialogStartOver() {
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_BASKET_OFFER_NOT_AVAILABLE_START_OVER, new OrionReviewAnalyticsBasketOfferNotAvailableDialogStartOverContextMap().build());
    }

    public final void trackStateReviewContinue(@NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String bookingWindow, @Nullable LocalDate bookingDate, @NotNull String bookingTime, @NotNull LocalDate searchDate, @NotNull String searchWindow, @NotNull String searchTime, @NotNull String pricePerUnit) {
        String str;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(bookingTime, "bookingTime");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        if (bookingDate == null || (str = bookingDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())) == null) {
            str = "";
        }
        String str2 = str;
        String str3 = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_CONTINUE, new OrionReviewAnalyticsContinueContextMap(productId, guests, orionFacilityInfo, bookingWindow, str2, bookingTime, str3, searchTime, searchWindow, pricePerUnit).build());
    }

    public final void trackStateReviewOfferNotAvailableScreenLoad(@NotNull String productId, int eligiblePartySize, int ineligiblePartySize, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String message, @NotNull String title, @NotNull String parkName, @NotNull String attractionName, @NotNull LocalDate searchDate, @NotNull LocalTime searchTime, boolean isPrimaryIncluded) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        LocalDateTime localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
        Intrinsics.checkNotNull(localDateTimeOf);
        getAnalyticsHelper().d(OrionReviewAnalyticsConstants.VALUE_PRODUCT_UNAVAILABLE_PAGE_NAME, this.callingClass, new OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap(productId, eligiblePartySize, ineligiblePartySize, orionFacilityInfo, message, title, parkName, attractionName, TimeExtensionsKt.toLocalDate(this.time), searchTime, getSearchWindow(localDateTime, localDateTimeOf), String.valueOf(Period.between(TimeExtensionsKt.toLocalDate(this.time), searchDate).getDays()), isPrimaryIncluded).build());
    }

    public final void trackStateReviewPlansDuringThisTime(boolean isExpanded, @NotNull LocalDate searchDate, @NotNull String searchWindow, @NotNull String searchTime) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        if (isExpanded) {
            k analyticsHelper = getAnalyticsHelper();
            String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            analyticsHelper.b("Review_PlansDuringThisTimeExpand", new OrionReviewPlansDuringThisTimeContextMap(str, searchWindow, searchTime).build());
            return;
        }
        k analyticsHelper2 = getAnalyticsHelper();
        String str2 = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        analyticsHelper2.b(OrionReviewAnalyticsConstants.ACTION_REVIEW_PLANS_DURING_THIS_TIME_COLLAPSE, new OrionReviewPlansDuringThisTimeContextMap(str2, searchWindow, searchTime).build());
    }

    @NotNull
    public final OrionOneClickAnalyticsPassThrough trackStateReviewScreenLoad(@NotNull String attractionName, @NotNull String parkName, boolean isOnboarded, @NotNull String productId, @NotNull LocalDate searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String pricePerUnit, @Nullable LocalTime startTime) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        OrionReviewAnalyticsScreenLoadContextMap.AnalyticsContext analyticsContextBuild = new OrionReviewAnalyticsScreenLoadContextMap(attractionName, parkName, analyticsOnboardingStatus, productId, guests, orionFacilityInfo, str, searchTime, searchWindow, pricePerUnit, startTime).build();
        getAnalyticsHelper().d(OrionReviewAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, analyticsContextBuild.getContextMap());
        return analyticsContextBuild.getAnalyticsPassThrough();
    }

    public final void trackStateReviewSeeImportantDetails() {
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_SEE_IMPORTANT_DETAILS, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("flow.name", "Genie_Expedited_Access")}));
    }

    public final void trackStateReviewViewParty(boolean isExpanded) {
        if (isExpanded) {
            getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_VIEW_PARTY_EXPAND, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("flow.name", "Genie_Expedited_Access")}));
        } else {
            getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_VIEW_PARTY_COLLAPSE, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("flow.name", "Genie_Expedited_Access")}));
        }
    }

    public final void trackStateServiceErrorBanner(@NotNull String attractionName, boolean isOnboarded, @NotNull String productId, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        getAnalyticsHelper().b("User Alert", new OrionReviewServiceErrorBannerContextMap(productId, orionFacilityInfo, isOnboarded, attractionName, alertTitle, alertMessage).build());
    }

    public final void trackStateServiceErrorScreenLoad(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull String attractionName, @NotNull String productId, @NotNull OrionFacilityInfo orionFacilityInfo, int eligiblePartySize, int ineligiblePartySize, @NotNull String parkName, @NotNull MAAnalyticsSearchDataFactory searchDataFactory) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDataFactory, "searchDataFactory");
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(searchDataFactory, (LocalDateTime) null, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 3, (Object) null);
        getAnalyticsHelper().d(OrionReviewAnalyticsConstants.VALUE_PAGE_NAME_ERROR, this.callingClass, new OrionReviewServiceErrorScreenLoadContextMap(eligibleGuests, productId, orionFacilityInfo, attractionName, eligiblePartySize, ineligiblePartySize, parkName, "0", mAAnalyticsSearchDataCreate$default.getSearchWindowDays(), mAAnalyticsSearchDataCreate$default.getSearchDate()).build());
    }
}
