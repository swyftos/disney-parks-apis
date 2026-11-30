package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u0095\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u0010HÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001a¨\u0006@"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceEAPurchasePressedContextMap;", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "", "attractionName", "parkName", "currentDate", "Ljava/time/LocalDate;", "searchDate", "searchTime", "Ljava/time/LocalTime;", "searchWindow", "viewType", "partySize", "", "price", "slist", "productString", "events", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "()Ljava/lang/String;", "getAttractionName", "getParkName", "getCurrentDate", "()Ljava/time/LocalDate;", "getSearchDate", "getSearchTime", "()Ljava/time/LocalTime;", "getSearchWindow", "getViewType", "getPartySize", "()I", "getPrice", "getSlist", "getProductString", "getEvents", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceEAPurchasePressedContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final LocalDate currentDate;

    @NotNull
    private final String events;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

    @NotNull
    private final String parkName;
    private final int partySize;

    @NotNull
    private final String price;

    @NotNull
    private final String productId;

    @NotNull
    private final String productString;

    @NotNull
    private final LocalDate searchDate;

    @NotNull
    private final LocalTime searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String slist;

    @NotNull
    private final String viewType;

    public OrionExperienceEAPurchasePressedContextMap(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull LocalTime localTime, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "attractionName");
        Intrinsics.checkNotNullParameter(str3, "parkName");
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        Intrinsics.checkNotNullParameter(localDate2, "searchDate");
        Intrinsics.checkNotNullParameter(localTime, "searchTime");
        Intrinsics.checkNotNullParameter(str4, "searchWindow");
        Intrinsics.checkNotNullParameter(str5, "viewType");
        Intrinsics.checkNotNullParameter(str6, "price");
        Intrinsics.checkNotNullParameter(str7, "slist");
        Intrinsics.checkNotNullParameter(str8, "productString");
        Intrinsics.checkNotNullParameter(str9, "events");
        this.facilityInfo = orionFacilityInfo;
        this.productId = str;
        this.attractionName = str2;
        this.parkName = str3;
        this.currentDate = localDate;
        this.searchDate = localDate2;
        this.searchTime = localTime;
        this.searchWindow = str4;
        this.viewType = str5;
        this.partySize = i;
        this.price = str6;
        this.slist = str7;
        this.productString = str8;
        this.events = str9;
    }

    @NotNull
    public final Map<String, String> build() {
        Pair pair = TuplesKt.to("link.category", "TipBoard");
        Pair pair2 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName);
        Pair pair3 = TuplesKt.to("location", this.parkName);
        LocalDate localDate = this.searchDate;
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("search.date", localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern())), TuplesKt.to("search.windowdays", String.valueOf(Period.between(this.currentDate, this.searchDate).getDays())), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern())), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityInfo.getId()), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, "TipBoard"), TuplesKt.to("view.type", this.viewType), TuplesKt.to("&&products", this.productString), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist)});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    @NotNull
    public final OrionExperienceEAPurchasePressedContextMap copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String productId, @NotNull String attractionName, @NotNull String parkName, @NotNull LocalDate currentDate, @NotNull LocalDate searchDate, @NotNull LocalTime searchTime, @NotNull String searchWindow, @NotNull String viewType, int partySize, @NotNull String price, @NotNull String slist, @NotNull String productString, @NotNull String events) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(slist, "slist");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionExperienceEAPurchasePressedContextMap(facilityInfo, productId, attractionName, parkName, currentDate, searchDate, searchTime, searchWindow, viewType, partySize, price, slist, productString, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceEAPurchasePressedContextMap)) {
            return false;
        }
        OrionExperienceEAPurchasePressedContextMap orionExperienceEAPurchasePressedContextMap = (OrionExperienceEAPurchasePressedContextMap) other;
        return Intrinsics.areEqual(this.facilityInfo, orionExperienceEAPurchasePressedContextMap.facilityInfo) && Intrinsics.areEqual(this.productId, orionExperienceEAPurchasePressedContextMap.productId) && Intrinsics.areEqual(this.attractionName, orionExperienceEAPurchasePressedContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionExperienceEAPurchasePressedContextMap.parkName) && Intrinsics.areEqual(this.currentDate, orionExperienceEAPurchasePressedContextMap.currentDate) && Intrinsics.areEqual(this.searchDate, orionExperienceEAPurchasePressedContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionExperienceEAPurchasePressedContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionExperienceEAPurchasePressedContextMap.searchWindow) && Intrinsics.areEqual(this.viewType, orionExperienceEAPurchasePressedContextMap.viewType) && this.partySize == orionExperienceEAPurchasePressedContextMap.partySize && Intrinsics.areEqual(this.price, orionExperienceEAPurchasePressedContextMap.price) && Intrinsics.areEqual(this.slist, orionExperienceEAPurchasePressedContextMap.slist) && Intrinsics.areEqual(this.productString, orionExperienceEAPurchasePressedContextMap.productString) && Intrinsics.areEqual(this.events, orionExperienceEAPurchasePressedContextMap.events);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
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
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    public final String getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.facilityInfo.hashCode() * 31) + this.productId.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.currentDate.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.viewType.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.price.hashCode()) * 31) + this.slist.hashCode()) * 31) + this.productString.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionExperienceEAPurchasePressedContextMap(facilityInfo=" + this.facilityInfo + ", productId=" + this.productId + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", currentDate=" + this.currentDate + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", viewType=" + this.viewType + ", partySize=" + this.partySize + ", price=" + this.price + ", slist=" + this.slist + ", productString=" + this.productString + ", events=" + this.events + ")";
    }
}
