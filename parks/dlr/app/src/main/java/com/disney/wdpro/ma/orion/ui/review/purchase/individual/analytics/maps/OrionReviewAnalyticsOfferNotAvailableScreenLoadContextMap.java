package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010$\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030*J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0014HÆ\u0003J\u008b\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u00109\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010(¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap;", "", "productId", "", "eligiblePartySize", "", "ineligiblePartySize", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "message", "title", "parkName", "attractionName", "searchDate", "Ljava/time/LocalDate;", "searchTime", "Ljava/time/LocalTime;", "searchWindow", "searchWindowDays", "isPrimaryIncluded", "", "<init>", "(Ljava/lang/String;IILcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Z)V", "getProductId", "()Ljava/lang/String;", "getEligiblePartySize", "()I", "getIneligiblePartySize", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getMessage", "getTitle", "getParkName", "getAttractionName", "getSearchDate", "()Ljava/time/LocalDate;", "getSearchTime", "()Ljava/time/LocalTime;", "getSearchWindow", "getSearchWindowDays", "()Z", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;
    private final int eligiblePartySize;
    private final int ineligiblePartySize;
    private final boolean isPrimaryIncluded;

    @NotNull
    private final String message;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productId;

    @NotNull
    private final LocalDate searchDate;

    @NotNull
    private final LocalTime searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String searchWindowDays;

    @NotNull
    private final String title;

    public OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap(@NotNull String str, int i, int i2, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull String str6, @NotNull String str7, boolean z) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(str4, "parkName");
        Intrinsics.checkNotNullParameter(str5, "attractionName");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        Intrinsics.checkNotNullParameter(localTime, "searchTime");
        Intrinsics.checkNotNullParameter(str6, "searchWindow");
        Intrinsics.checkNotNullParameter(str7, "searchWindowDays");
        this.productId = str;
        this.eligiblePartySize = i;
        this.ineligiblePartySize = i2;
        this.orionFacilityInfo = orionFacilityInfo;
        this.message = str2;
        this.title = str3;
        this.parkName = str4;
        this.attractionName = str5;
        this.searchDate = localDate;
        this.searchTime = localTime;
        this.searchWindow = str6;
        this.searchWindowDays = str7;
        this.isPrimaryIncluded = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.isPrimaryIncluded) {
            builder.addEvent("event140=1");
        }
        builder.addConversionVar(OrionCommonAnalyticsKt.getEVar36(orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.orionFacilityInfo));
        builder.addConversionVar("eVar104=" + orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.eligiblePartySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap copy$default(OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap, String str, int i, int i2, OrionFacilityInfo orionFacilityInfo, String str2, String str3, String str4, String str5, LocalDate localDate, LocalTime localTime, String str6, String str7, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.productId;
        }
        return orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.copy(str, (i3 & 2) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.eligiblePartySize : i, (i3 & 4) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.ineligiblePartySize : i2, (i3 & 8) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.orionFacilityInfo : orionFacilityInfo, (i3 & 16) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.message : str2, (i3 & 32) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.title : str3, (i3 & 64) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.parkName : str4, (i3 & 128) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.attractionName : str5, (i3 & 256) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchDate : localDate, (i3 & 512) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchTime : localTime, (i3 & 1024) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchWindow : str6, (i3 & 2048) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchWindowDays : str7, (i3 & 4096) != 0 ? orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.isPrimaryIncluded : z);
    }

    @NotNull
    public final Map<String, String> build() {
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.eligiblePartySize, (String) null, new Function1() { // from class: c20.e
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        Pair pair = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, String.valueOf(this.eligiblePartySize + this.ineligiblePartySize));
        Pair pair2 = TuplesKt.to("search.partysize", String.valueOf(this.eligiblePartySize));
        Pair pair3 = TuplesKt.to("location", this.parkName);
        Pair pair4 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, "0");
        Pair pair5 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName);
        Pair pair6 = TuplesKt.to("&&products", string);
        Pair pair7 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId());
        LocalDate localDate = this.searchDate;
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        return MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("search.date", localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern())), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern())), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("alert.title", this.title), TuplesKt.to("alert.message", "Product Unavailable:" + this.eligiblePartySize), TuplesKt.to("conflict.message", this.message), TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsPrimaryIncluded() {
        return this.isPrimaryIncluded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEligiblePartySize() {
        return this.eligiblePartySize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIneligiblePartySize() {
        return this.ineligiblePartySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap copy(@NotNull String productId, int eligiblePartySize, int ineligiblePartySize, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String message, @NotNull String title, @NotNull String parkName, @NotNull String attractionName, @NotNull LocalDate searchDate, @NotNull LocalTime searchTime, @NotNull String searchWindow, @NotNull String searchWindowDays, boolean isPrimaryIncluded) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        return new OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap(productId, eligiblePartySize, ineligiblePartySize, orionFacilityInfo, message, title, parkName, attractionName, searchDate, searchTime, searchWindow, searchWindowDays, isPrimaryIncluded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap)) {
            return false;
        }
        OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap = (OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.productId, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.productId) && this.eligiblePartySize == orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.eligiblePartySize && this.ineligiblePartySize == orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.ineligiblePartySize && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.message, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.message) && Intrinsics.areEqual(this.title, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.title) && Intrinsics.areEqual(this.parkName, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.parkName) && Intrinsics.areEqual(this.attractionName, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.searchDate, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchWindow) && Intrinsics.areEqual(this.searchWindowDays, orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.searchWindowDays) && this.isPrimaryIncluded == orionReviewAnalyticsOfferNotAvailableScreenLoadContextMap.isPrimaryIncluded;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    public final int getEligiblePartySize() {
        return this.eligiblePartySize;
    }

    public final int getIneligiblePartySize() {
        return this.ineligiblePartySize;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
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
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.productId.hashCode() * 31) + Integer.hashCode(this.eligiblePartySize)) * 31) + Integer.hashCode(this.ineligiblePartySize)) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + Boolean.hashCode(this.isPrimaryIncluded);
    }

    public final boolean isPrimaryIncluded() {
        return this.isPrimaryIncluded;
    }

    @NotNull
    public String toString() {
        return "OrionReviewAnalyticsOfferNotAvailableScreenLoadContextMap(productId=" + this.productId + ", eligiblePartySize=" + this.eligiblePartySize + ", ineligiblePartySize=" + this.ineligiblePartySize + ", orionFacilityInfo=" + this.orionFacilityInfo + ", message=" + this.message + ", title=" + this.title + ", parkName=" + this.parkName + ", attractionName=" + this.attractionName + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", searchWindowDays=" + this.searchWindowDays + ", isPrimaryIncluded=" + this.isPrimaryIncluded + ")";
    }
}
