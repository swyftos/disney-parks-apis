package com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingAnalyticsContinueContextMap;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingSoldOutStateContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJk\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJE\u0010\u001f\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J=\u0010$\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b$\u0010%JG\u0010)\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u001c¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\f¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/OrionFlexReviewBookingAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;)V", "", "isOnboarded", "attractionName", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "searchWindow", "Ljava/time/LocalDate;", "searchDate", "Ljava/time/LocalTime;", "searchTime", "parkName", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "eligibleGuests", "ineligibleGuests", "ineligibleReason", "", "trackStateReviewScreenLoad", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;)V", "trackStateReviewContinue", "(Ljava/util/Set;Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", OrionCommonAnalyticsConstants.KEY_STATUS, "conflictMessage", "trackActionReviewArrivalTimeChangeMessage", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;)V", "alertMessage", "facilityInfo", MooPath.PATH_GUESTS, "trackStateSoldOut", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/Set;)V", "trackStateReviewSeeImportantDetails", "()V", "isExpanded", "trackStateReviewPlansDuringThisTime", "(Z)V", "trackActionChangeParty", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/OrionFlexReviewBookingAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
public final class OrionFlexReviewBookingAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionFlexReviewBookingAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.dataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
    }

    public final void trackActionChangeParty() {
        getAnalyticsHelper().b("Review_ChangeParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusReserve"), TuplesKt.to("flow.name", "Genie_Plus_Reservation")}));
    }

    public final void trackActionReviewArrivalTimeChangeMessage(@NotNull OfferChangeStatusDTO status, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String conflictMessage, @Nullable LocalTime searchTime) {
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_ARRIVE_TIME_CHANGE, new OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap(status, eligibleGuests, orionFacilityInfo, conflictMessage, searchTime).build());
    }

    public final void trackStateReviewContinue(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull LocalDate searchDate, @NotNull String searchWindow, @Nullable LocalTime searchTime, @NotNull String parkName, @NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        getAnalyticsHelper().b(OrionReviewAnalyticsConstants.ACTION_REVIEW_CONTINUE, new OrionFlexReviewBookingAnalyticsContinueContextMap(eligibleGuests, searchDate, searchWindow, searchTime, parkName, orionFacilityInfo).build());
    }

    public final void trackStateReviewPlansDuringThisTime(boolean isExpanded) {
        getAnalyticsHelper().b(isExpanded ? "Review_PlansDuringThisTimeExpand" : "Review_PlansDuringThisTimeClose", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusReserve"), TuplesKt.to("flow.name", "Genie_Plus_Reservation")}));
    }

    public final void trackStateReviewScreenLoad(boolean isOnboarded, @NotNull String attractionName, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String searchWindow, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, @NotNull String parkName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        getAnalyticsHelper().d(OrionFlexReviewBookingAnalyticsConstants.VALUE_GENIE_PLUS_REVIEW_PAGE_NAME, this.callingClass, new OrionFlexReviewBookingAnalyticsScreenLoadContextMap(getAnalyticsOnboardingStatus(isOnboarded), attractionName, orionFacilityInfo, searchWindow, searchDate, searchTime, parkName, eligibleGuests, ineligibleGuests, ineligibleReason).build());
    }

    public final void trackStateReviewSeeImportantDetails() {
        getAnalyticsHelper().b("Review_ImportantDetails", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusReserve"), TuplesKt.to("flow.name", "Genie_Plus_Reservation")}));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    public final void trackStateSoldOut(@NotNull String parkName, @NotNull String alertMessage, @Nullable LocalTime searchTime, @NotNull LocalDate searchDate, @Nullable OrionFacilityInfo facilityInfo, @NotNull Set<OrionGuestModel> guests) {
        String searchWindow;
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.dataFactory, searchTime != null ? LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime) : null, (LocalDateTime) null, searchDate, 2, (Object) null);
        if (searchTime != null) {
            LocalDateTime localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
            LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
            searchWindow = getSearchWindow(localDateTime, localDateTimeOf);
            if (searchWindow == null) {
                searchWindow = "0";
            }
        } else {
            searchWindow = "0";
        }
        getAnalyticsHelper().d(OrionFlexReviewBookingAnalyticsConstants.VALUE_GENIE_PLUS_SOLD_OUT_STATE, this.callingClass, new OrionFlexReviewBookingSoldOutStateContextMap(parkName, alertMessage, mAAnalyticsSearchDataCreate$default, guests, facilityInfo, searchTime, searchWindow).build());
    }
}
