package com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps;

import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.analytics.maps.OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JC\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap;", "", OrionCommonAnalyticsConstants.KEY_STATUS, "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "conflictMessage", "", "searchTime", "Ljava/time/LocalTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;)V", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getEligibleGuests", "()Ljava/util/Set;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getConflictMessage", "()Ljava/lang/String;", "getSearchTime", "()Ljava/time/LocalTime;", "build", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1761#2,3:77\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/analytics/maps/OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap\n*L\n40#1:77,3\n*E\n"})
public final /* data */ class OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String conflictMessage;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @Nullable
    private final LocalTime searchTime;

    @NotNull
    private final OfferChangeStatusDTO status;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferChangeStatusDTO.values().length];
            try {
                iArr[OfferChangeStatusDTO.CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferChangeStatusDTO.PARK_HOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfferChangeStatusDTO.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap(@NotNull OfferChangeStatusDTO offerChangeStatusDTO, @NotNull Set<OrionGuestModel> set, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @Nullable LocalTime localTime) {
        Intrinsics.checkNotNullParameter(offerChangeStatusDTO, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str, "conflictMessage");
        this.status = offerChangeStatusDTO;
        this.eligibleGuests = set;
        this.orionFacilityInfo = orionFacilityInfo;
        this.conflictMessage = str;
        this.searchTime = localTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.eligibleGuests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap, String str, MAAnalyticsProductString.Builder builder) {
        String str2;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=:" + orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.orionFacilityInfo.getType());
        builder.addConversionVar("eVar104=" + str);
        LocalTime localTime = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.searchTime;
        if (localTime == null || (str2 = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str2 = "";
        }
        builder.addConversionVar("eVar101=:" + str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap copy$default(OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap, OfferChangeStatusDTO offerChangeStatusDTO, Set set, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            offerChangeStatusDTO = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.status;
        }
        if ((i & 2) != 0) {
            set = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.eligibleGuests;
        }
        if ((i & 4) != 0) {
            orionFacilityInfo = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.orionFacilityInfo;
        }
        if ((i & 8) != 0) {
            str = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.conflictMessage;
        }
        if ((i & 16) != 0) {
            localTime = orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.searchTime;
        }
        LocalTime localTime2 = localTime;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        return orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.copy(offerChangeStatusDTO, set, orionFacilityInfo2, str, localTime2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> build() throws NoWhenBranchMatchedException {
        String str;
        final String strValueOf = String.valueOf(this.eligibleGuests.size());
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: z10.e
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", this.orionFacilityInfo.getId(), this.eligibleGuests.size(), (String) null, new Function1() { // from class: z10.f
            public final Object invoke(Object obj) {
                return OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, strValueOf, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        Pair pair = TuplesKt.to("link.category", "GeniePlusReserve");
        Pair pair2 = TuplesKt.to("alert.title", OrionReviewAnalyticsConstants.VALUE_ALERT_TITLE);
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 1) {
            str = "TIME_CHANGE:" + strValueOf;
        } else if (i == 2) {
            str = "PARK_HOPPER:" + strValueOf;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("alert.message", str), TuplesKt.to("conflict.message", this.conflictMessage), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OfferChangeStatusDTO getStatus() {
        return this.status;
    }

    @NotNull
    public final Set<OrionGuestModel> component2() {
        return this.eligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap copy(@NotNull OfferChangeStatusDTO status, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String conflictMessage, @Nullable LocalTime searchTime) {
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        return new OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap(status, eligibleGuests, orionFacilityInfo, conflictMessage, searchTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap)) {
            return false;
        }
        OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap = (OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap) other;
        return this.status == orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.status && Intrinsics.areEqual(this.eligibleGuests, orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.eligibleGuests) && Intrinsics.areEqual(this.orionFacilityInfo, orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.conflictMessage, orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.conflictMessage) && Intrinsics.areEqual(this.searchTime, orionFlexReviewBookingAnalyticsTimeChangeMessageContextMap.searchTime);
    }

    @NotNull
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    public final Set<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @Nullable
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final OfferChangeStatusDTO getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.status.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.conflictMessage.hashCode()) * 31;
        LocalTime localTime = this.searchTime;
        return iHashCode + (localTime == null ? 0 : localTime.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionFlexReviewBookingAnalyticsTimeChangeMessageContextMap(status=" + this.status + ", eligibleGuests=" + this.eligibleGuests + ", orionFacilityInfo=" + this.orionFacilityInfo + ", conflictMessage=" + this.conflictMessage + ", searchTime=" + this.searchTime + ")";
    }
}
