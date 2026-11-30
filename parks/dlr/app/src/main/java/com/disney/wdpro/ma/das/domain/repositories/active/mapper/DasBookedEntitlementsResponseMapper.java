package com.disney.wdpro.ma.das.domain.repositories.active.mapper;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailGuest;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailType;
import com.disney.wdpro.ma.das.domain.model.DasRedeemPeriod;
import com.disney.wdpro.ma.das.domain.repositories.mapper.DasEntitlementResponseAdmissionTypeMapperKt;
import com.disney.wdpro.ma.das.services.models.response.DasBookedEntitlementsResponse;
import com.disney.wdpro.ma.das.services.models.response.DasBookingEntitlementResponse;
import com.disney.wdpro.ma.das.services.models.response.DasEntitlementResponse;
import com.disney.wdpro.ma.das.services.models.response.DasExperienceBookingsResponse;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002J\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\nH\u0002J\u0016\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u000bH\u0002J\f\u0010\t\u001a\u00020\u0010*\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "invoke", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "response", "Lcom/disney/wdpro/ma/das/services/models/response/DasBookedEntitlementsResponse;", "toDomain", "Lcom/disney/wdpro/ma/das/services/models/response/DasExperienceBookingsResponse;", "Lcom/disney/wdpro/ma/das/services/models/response/DasBookingEntitlementResponse;", ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toRedeemPeriod", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookedEntitlementsResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookedEntitlementsResponseMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1374#2:95\n1460#2,5:96\n1617#2,9:102\n1869#2:111\n1870#2:113\n1626#2:114\n1563#2:115\n1634#2,3:116\n1#3:101\n1#3:112\n*S KotlinDebug\n*F\n+ 1 DasBookedEntitlementsResponseMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper\n*L\n46#1:95\n46#1:96,5\n50#1:102,9\n50#1:111\n50#1:113\n50#1:114\n64#1:115\n64#1:116,3\n50#1:112\n*E\n"})
public final class DasBookedEntitlementsResponseMapper {

    @Deprecated
    @NotNull
    public static final String ASSUMED_FACILITY_TYPE = "Attraction;destination=hkdl";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/active/mapper/DasBookedEntitlementsResponseMapper$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "ASSUMED_FACILITY_TYPE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public DasBookedEntitlementsResponseMapper() {
    }

    private final List<DasEntitlementDetail> toDomain(DasExperienceBookingsResponse dasExperienceBookingsResponse) {
        String experienceId = dasExperienceBookingsResponse.getExperienceId();
        if (experienceId != null) {
            if (experienceId.length() <= 0) {
                experienceId = null;
            }
            if (experienceId != null) {
                List bookings = dasExperienceBookingsResponse.getBookings();
                if (bookings == null) {
                    bookings = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = bookings.iterator();
                while (it.hasNext()) {
                    DasEntitlementDetail domain = toDomain((DasBookingEntitlementResponse) it.next(), experienceId);
                    if (domain != null) {
                        arrayList.add(domain);
                    }
                }
                return arrayList;
            }
        }
        return CollectionsKt.emptyList();
    }

    private final DasRedeemPeriod toRedeemPeriod(DasBookingEntitlementResponse dasBookingEntitlementResponse) {
        LocalDateTime startDateTime = dasBookingEntitlementResponse.getStartDateTime();
        if (startDateTime == null) {
            throw new IllegalArgumentException(("Booking " + dasBookingEntitlementResponse.getBookingId() + " has no startDateTime").toString());
        }
        LocalDateTime endDateTime = dasBookingEntitlementResponse.getEndDateTime();
        if (endDateTime != null) {
            return new DasRedeemPeriod(new DasRedeemPeriod.Redeem.Between(startDateTime, endDateTime), null, 2, null);
        }
        throw new IllegalArgumentException(("Booking " + dasBookingEntitlementResponse.getBookingId() + " has no endDateTime").toString());
    }

    @NotNull
    public final List<DasEntitlementDetail> invoke(@NotNull DasBookedEntitlementsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List experienceBookings = response.getExperienceBookings();
        if (experienceBookings == null) {
            experienceBookings = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = experienceBookings.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, toDomain((DasExperienceBookingsResponse) it.next()));
        }
        return arrayList;
    }

    private final DasEntitlementDetail toDomain(DasBookingEntitlementResponse dasBookingEntitlementResponse, String str) {
        String bookingId = dasBookingEntitlementResponse.getBookingId();
        if (bookingId != null) {
            String str2 = bookingId.length() > 0 ? bookingId : null;
            if (str2 != null) {
                DasRedeemPeriod redeemPeriod = toRedeemPeriod(dasBookingEntitlementResponse);
                DasEntitlementDetailType dasEntitlementDetailType = DasEntitlementDetailType.UNKNOWN;
                List entitlements = dasBookingEntitlementResponse.getEntitlements();
                if (entitlements == null) {
                    entitlements = CollectionsKt.emptyList();
                }
                List list = entitlements;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(toDomain((DasEntitlementResponse) it.next()));
                }
                return new DasEntitlementDetail(str2, str, "Attraction;destination=hkdl", null, redeemPeriod, dasEntitlementDetailType, arrayList, Intrinsics.areEqual(dasBookingEntitlementResponse.getExperienceEndsBeforeParkClose(), Boolean.TRUE));
            }
        }
        return null;
    }

    private final DasEntitlementDetailGuest toDomain(DasEntitlementResponse dasEntitlementResponse) {
        String guestId = dasEntitlementResponse.getGuestId();
        if (guestId == null) {
            guestId = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String displayedName = dasEntitlementResponse.getDisplayedName();
        if (displayedName == null) {
            displayedName = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        MAImageAssetType.MAImageUrl mAImageUrl = new MAImageAssetType.MAImageUrl(ItineraryCacheAnalyticsUtils.EMPTY_FIELD, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null);
        Boolean cancellable = dasEntitlementResponse.getCancellable();
        return new DasEntitlementDetailGuest(guestId, displayedName, mAImageUrl, cancellable != null ? cancellable.booleanValue() : false, dasEntitlementResponse.getEntitlementId(), DasEntitlementResponseAdmissionTypeMapperKt.toDetailAdmissionType(dasEntitlementResponse), false, dasEntitlementResponse.isGWD(), dasEntitlementResponse.getGuestType(), 64, null);
    }
}
