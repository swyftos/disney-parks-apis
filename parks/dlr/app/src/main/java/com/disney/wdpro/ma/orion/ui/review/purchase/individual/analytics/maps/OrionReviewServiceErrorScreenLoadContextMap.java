package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.OrionGeniePlusPurchaseReviewAnalyticsHelperKt;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewServiceErrorScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\"J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003Js\u0010-\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0006HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u000bHÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewServiceErrorScreenLoadContextMap;", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "productId", "", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "eligiblePartySize", "", "ineligiblePartySize", "parkName", "bookingWindow", "searchWindowDays", "searchDate", "<init>", "(Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEligibleGuests", "()Ljava/util/Set;", "getProductId", "()Ljava/lang/String;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "getEligiblePartySize", "()I", "getIneligiblePartySize", "getParkName", "getBookingWindow", "getSearchWindowDays", "getSearchDate", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewServiceErrorScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String bookingWindow;

    @NotNull
    private final Set<OrionGuestModel> eligibleGuests;
    private final int eligiblePartySize;
    private final int ineligiblePartySize;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchWindowDays;

    public OrionReviewServiceErrorScreenLoadContextMap(@NotNull Set<OrionGuestModel> set, @NotNull String str, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, int i, int i2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(set, "eligibleGuests");
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "attractionName");
        Intrinsics.checkNotNullParameter(str3, "parkName");
        Intrinsics.checkNotNullParameter(str4, "bookingWindow");
        Intrinsics.checkNotNullParameter(str5, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str6, "searchDate");
        this.eligibleGuests = set;
        this.productId = str;
        this.orionFacilityInfo = orionFacilityInfo;
        this.attractionName = str2;
        this.eligiblePartySize = i;
        this.ineligiblePartySize = i2;
        this.parkName = str3;
        this.bookingWindow = str4;
        this.searchWindowDays = str5;
        this.searchDate = str6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewServiceErrorScreenLoadContextMap orionReviewServiceErrorScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (OrionGeniePlusPurchaseReviewAnalyticsHelperKt.isPrimary(orionReviewServiceErrorScreenLoadContextMap.eligibleGuests)) {
            builder.addEvent("event140=1");
        }
        builder.addConversionVar(OrionCommonAnalyticsKt.getEVar36(orionReviewServiceErrorScreenLoadContextMap.orionFacilityInfo));
        builder.addConversionVar("eVar104=" + (orionReviewServiceErrorScreenLoadContextMap.eligiblePartySize + orionReviewServiceErrorScreenLoadContextMap.ineligiblePartySize));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewServiceErrorScreenLoadContextMap copy$default(OrionReviewServiceErrorScreenLoadContextMap orionReviewServiceErrorScreenLoadContextMap, Set set, String str, OrionFacilityInfo orionFacilityInfo, String str2, int i, int i2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            set = orionReviewServiceErrorScreenLoadContextMap.eligibleGuests;
        }
        if ((i3 & 2) != 0) {
            str = orionReviewServiceErrorScreenLoadContextMap.productId;
        }
        if ((i3 & 4) != 0) {
            orionFacilityInfo = orionReviewServiceErrorScreenLoadContextMap.orionFacilityInfo;
        }
        if ((i3 & 8) != 0) {
            str2 = orionReviewServiceErrorScreenLoadContextMap.attractionName;
        }
        if ((i3 & 16) != 0) {
            i = orionReviewServiceErrorScreenLoadContextMap.eligiblePartySize;
        }
        if ((i3 & 32) != 0) {
            i2 = orionReviewServiceErrorScreenLoadContextMap.ineligiblePartySize;
        }
        if ((i3 & 64) != 0) {
            str3 = orionReviewServiceErrorScreenLoadContextMap.parkName;
        }
        if ((i3 & 128) != 0) {
            str4 = orionReviewServiceErrorScreenLoadContextMap.bookingWindow;
        }
        if ((i3 & 256) != 0) {
            str5 = orionReviewServiceErrorScreenLoadContextMap.searchWindowDays;
        }
        if ((i3 & 512) != 0) {
            str6 = orionReviewServiceErrorScreenLoadContextMap.searchDate;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        int i4 = i;
        int i5 = i2;
        return orionReviewServiceErrorScreenLoadContextMap.copy(set, str, orionFacilityInfo, str2, i4, i5, str9, str10, str7, str8);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, String.valueOf(this.eligiblePartySize + this.ineligiblePartySize)), TuplesKt.to("location", this.parkName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.eligiblePartySize, (String) null, new Function1() { // from class: c20.k
            public final Object invoke(Object obj) {
                return OrionReviewServiceErrorScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, this.bookingWindow), TuplesKt.to("search.partysize", String.valueOf(this.eligiblePartySize)), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    public final Set<OrionGuestModel> component1() {
        return this.eligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEligiblePartySize() {
        return this.eligiblePartySize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIneligiblePartySize() {
        return this.ineligiblePartySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final OrionReviewServiceErrorScreenLoadContextMap copy(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull String productId, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String attractionName, int eligiblePartySize, int ineligiblePartySize, @NotNull String parkName, @NotNull String bookingWindow, @NotNull String searchWindowDays, @NotNull String searchDate) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        return new OrionReviewServiceErrorScreenLoadContextMap(eligibleGuests, productId, orionFacilityInfo, attractionName, eligiblePartySize, ineligiblePartySize, parkName, bookingWindow, searchWindowDays, searchDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewServiceErrorScreenLoadContextMap)) {
            return false;
        }
        OrionReviewServiceErrorScreenLoadContextMap orionReviewServiceErrorScreenLoadContextMap = (OrionReviewServiceErrorScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.eligibleGuests, orionReviewServiceErrorScreenLoadContextMap.eligibleGuests) && Intrinsics.areEqual(this.productId, orionReviewServiceErrorScreenLoadContextMap.productId) && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewServiceErrorScreenLoadContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.attractionName, orionReviewServiceErrorScreenLoadContextMap.attractionName) && this.eligiblePartySize == orionReviewServiceErrorScreenLoadContextMap.eligiblePartySize && this.ineligiblePartySize == orionReviewServiceErrorScreenLoadContextMap.ineligiblePartySize && Intrinsics.areEqual(this.parkName, orionReviewServiceErrorScreenLoadContextMap.parkName) && Intrinsics.areEqual(this.bookingWindow, orionReviewServiceErrorScreenLoadContextMap.bookingWindow) && Intrinsics.areEqual(this.searchWindowDays, orionReviewServiceErrorScreenLoadContextMap.searchWindowDays) && Intrinsics.areEqual(this.searchDate, orionReviewServiceErrorScreenLoadContextMap.searchDate);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    public final Set<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    public final int getEligiblePartySize() {
        return this.eligiblePartySize;
    }

    public final int getIneligiblePartySize() {
        return this.ineligiblePartySize;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    public int hashCode() {
        return (((((((((((((((((this.eligibleGuests.hashCode() * 31) + this.productId.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + Integer.hashCode(this.eligiblePartySize)) * 31) + Integer.hashCode(this.ineligiblePartySize)) * 31) + this.parkName.hashCode()) * 31) + this.bookingWindow.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + this.searchDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionReviewServiceErrorScreenLoadContextMap(eligibleGuests=" + this.eligibleGuests + ", productId=" + this.productId + ", orionFacilityInfo=" + this.orionFacilityInfo + ", attractionName=" + this.attractionName + ", eligiblePartySize=" + this.eligiblePartySize + ", ineligiblePartySize=" + this.ineligiblePartySize + ", parkName=" + this.parkName + ", bookingWindow=" + this.bookingWindow + ", searchWindowDays=" + this.searchWindowDays + ", searchDate=" + this.searchDate + ")";
    }
}
