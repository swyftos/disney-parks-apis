package com.disney.wdpro.ma.das.domain.repositories.detail.mapper;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailGuest;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailType;
import com.disney.wdpro.ma.das.domain.model.DasRedeemPeriod;
import com.disney.wdpro.ma.das.domain.repositories.mapper.DasEntitlementResponseAdmissionTypeMapperKt;
import com.disney.wdpro.ma.das.services.models.response.DasBookingDetailResponse;
import com.disney.wdpro.ma.das.services.models.response.DasBookingShowTimeResponse;
import com.disney.wdpro.ma.das.services.models.response.DasEntitlementResponse;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.time.LocalDate;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\f\u0010\b\u001a\u00020\t*\u00020\u0007H\u0002J\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/detail/mapper/DasBookingDetailResponseMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "response", "Lcom/disney/wdpro/ma/das/services/models/response/DasBookingDetailResponse;", "toRedeemPeriod", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;", "toDomain", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "Lcom/disney/wdpro/ma/das/services/models/response/DasEntitlementResponse;", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingDetailResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingDetailResponseMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/detail/mapper/DasBookingDetailResponseMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1#2:107\n1563#3:108\n1634#3,3:109\n*S KotlinDebug\n*F\n+ 1 DasBookingDetailResponseMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/detail/mapper/DasBookingDetailResponseMapper\n*L\n62#1:108\n62#1:109,3\n*E\n"})
public final class DasBookingDetailResponseMapper {

    @Deprecated
    @NotNull
    public static final String ASSUMED_FACILITY_TYPE = "Attraction;destination=hkdl";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/detail/mapper/DasBookingDetailResponseMapper$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "ASSUMED_FACILITY_TYPE", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public DasBookingDetailResponseMapper() {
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

    private final DasRedeemPeriod toRedeemPeriod(DasBookingDetailResponse dasBookingDetailResponse) {
        DasRedeemPeriod.Redeem after;
        LocalDateTime startDateTime = dasBookingDetailResponse.getStartDateTime();
        LocalDateTime endDateTime = dasBookingDetailResponse.getEndDateTime();
        if (startDateTime != null && endDateTime != null) {
            after = new DasRedeemPeriod.Redeem.Between(startDateTime, endDateTime);
        } else if (startDateTime != null) {
            after = new DasRedeemPeriod.Redeem.After(startDateTime);
        } else {
            if (endDateTime != null) {
                throw new IllegalArgumentException("Booking " + dasBookingDetailResponse.getBookingId() + " has an end with no start: endDateTime=" + endDateTime);
            }
            after = DasRedeemPeriod.Redeem.AllDay.INSTANCE;
        }
        DasBookingShowTimeResponse showTime = dasBookingDetailResponse.getShowTime();
        return new DasRedeemPeriod(after, showTime != null ? showTime.getStartDateTime() : null);
    }

    @NotNull
    public final DasEntitlementDetail invoke(@NotNull DasBookingDetailResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String bookingId = response.getBookingId();
        String str = (bookingId == null || bookingId.length() <= 0) ? null : bookingId;
        if (str == null) {
            throw new IllegalArgumentException("Booking detail has no bookingId");
        }
        String experienceId = response.getExperienceId();
        String str2 = (experienceId == null || experienceId.length() <= 0) ? null : experienceId;
        if (str2 == null) {
            throw new IllegalArgumentException(("Booking " + str + " has no experienceId").toString());
        }
        LocalDateTime startDateTime = response.getStartDateTime();
        LocalDate localDate = startDateTime != null ? startDateTime.toLocalDate() : null;
        DasRedeemPeriod redeemPeriod = toRedeemPeriod(response);
        DasEntitlementDetailType dasEntitlementDetailType = DasEntitlementDetailType.UNKNOWN;
        List entitlements = response.getEntitlements();
        if (entitlements == null) {
            entitlements = CollectionsKt.emptyList();
        }
        List list = entitlements;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toDomain((DasEntitlementResponse) it.next()));
        }
        return new DasEntitlementDetail(str, str2, "Attraction;destination=hkdl", localDate, redeemPeriod, dasEntitlementDetailType, arrayList, Intrinsics.areEqual(response.getExperienceEndsBeforeParkClose(), Boolean.TRUE));
    }
}
