package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030#J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/maps/OrionSelectionConfirmedScreenLoadContextMap;", "", "attractionName", "", "parkName", "oneSourceId", "guestsSize", "bookingData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "minutesWindow", "confirmationNumber", "bookingTime", "currentDayToBookingDaysDuration", "clickedContent", "changeDetail", "events", "products", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getOneSourceId", "getGuestsSize", "getBookingData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getMinutesWindow", "getConfirmationNumber", "getBookingTime", "getCurrentDayToBookingDaysDuration", "getClickedContent", "getChangeDetail", "getEvents", "getProducts", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectionConfirmedScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final MAAnalyticsSearchData bookingData;

    @NotNull
    private final String bookingTime;

    @NotNull
    private final String changeDetail;

    @NotNull
    private final String clickedContent;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final String currentDayToBookingDaysDuration;

    @NotNull
    private final String events;

    @NotNull
    private final String guestsSize;

    @NotNull
    private final String minutesWindow;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String parkName;

    @NotNull
    private final String products;

    public OrionSelectionConfirmedScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "oneSourceId");
        Intrinsics.checkNotNullParameter(str4, "guestsSize");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "bookingData");
        Intrinsics.checkNotNullParameter(str5, "minutesWindow");
        Intrinsics.checkNotNullParameter(str6, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str7, "bookingTime");
        Intrinsics.checkNotNullParameter(str8, "currentDayToBookingDaysDuration");
        Intrinsics.checkNotNullParameter(str9, "clickedContent");
        Intrinsics.checkNotNullParameter(str10, "changeDetail");
        Intrinsics.checkNotNullParameter(str11, "events");
        Intrinsics.checkNotNullParameter(str12, "products");
        this.attractionName = str;
        this.parkName = str2;
        this.oneSourceId = str3;
        this.guestsSize = str4;
        this.bookingData = mAAnalyticsSearchData;
        this.minutesWindow = str5;
        this.confirmationNumber = str6;
        this.bookingTime = str7;
        this.currentDayToBookingDaysDuration = str8;
        this.clickedContent = str9;
        this.changeDetail = str10;
        this.events = str11;
        this.products = str12;
    }

    public static /* synthetic */ OrionSelectionConfirmedScreenLoadContextMap copy$default(OrionSelectionConfirmedScreenLoadContextMap orionSelectionConfirmedScreenLoadContextMap, String str, String str2, String str3, String str4, MAAnalyticsSearchData mAAnalyticsSearchData, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionSelectionConfirmedScreenLoadContextMap.attractionName;
        }
        return orionSelectionConfirmedScreenLoadContextMap.copy(str, (i & 2) != 0 ? orionSelectionConfirmedScreenLoadContextMap.parkName : str2, (i & 4) != 0 ? orionSelectionConfirmedScreenLoadContextMap.oneSourceId : str3, (i & 8) != 0 ? orionSelectionConfirmedScreenLoadContextMap.guestsSize : str4, (i & 16) != 0 ? orionSelectionConfirmedScreenLoadContextMap.bookingData : mAAnalyticsSearchData, (i & 32) != 0 ? orionSelectionConfirmedScreenLoadContextMap.minutesWindow : str5, (i & 64) != 0 ? orionSelectionConfirmedScreenLoadContextMap.confirmationNumber : str6, (i & 128) != 0 ? orionSelectionConfirmedScreenLoadContextMap.bookingTime : str7, (i & 256) != 0 ? orionSelectionConfirmedScreenLoadContextMap.currentDayToBookingDaysDuration : str8, (i & 512) != 0 ? orionSelectionConfirmedScreenLoadContextMap.clickedContent : str9, (i & 1024) != 0 ? orionSelectionConfirmedScreenLoadContextMap.changeDetail : str10, (i & 2048) != 0 ? orionSelectionConfirmedScreenLoadContextMap.events : str11, (i & 4096) != 0 ? orionSelectionConfirmedScreenLoadContextMap.products : str12);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, this.clickedContent), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("change.detail", this.changeDetail), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, this.currentDayToBookingDaysDuration), TuplesKt.to("booking.date", this.bookingData.getSearchDate()), TuplesKt.to("booking.time", this.bookingTime), TuplesKt.to("booking.minuteswindow", this.minutesWindow), TuplesKt.to("location", this.parkName), TuplesKt.to("search.partysize", this.guestsSize), TuplesKt.to("&&products", this.products), TuplesKt.to("confirmation", this.confirmationNumber), TuplesKt.to("flow.name", "Genie_Plus_Modification")});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getClickedContent() {
        return this.clickedContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getChangeDetail() {
        return this.changeDetail;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProducts() {
        return this.products;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestsSize() {
        return this.guestsSize;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAnalyticsSearchData getBookingData() {
        return this.bookingData;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinutesWindow() {
        return this.minutesWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBookingTime() {
        return this.bookingTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCurrentDayToBookingDaysDuration() {
        return this.currentDayToBookingDaysDuration;
    }

    @NotNull
    public final OrionSelectionConfirmedScreenLoadContextMap copy(@NotNull String attractionName, @NotNull String parkName, @NotNull String oneSourceId, @NotNull String guestsSize, @NotNull MAAnalyticsSearchData bookingData, @NotNull String minutesWindow, @NotNull String confirmationNumber, @NotNull String bookingTime, @NotNull String currentDayToBookingDaysDuration, @NotNull String clickedContent, @NotNull String changeDetail, @NotNull String events, @NotNull String products) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guestsSize, "guestsSize");
        Intrinsics.checkNotNullParameter(bookingData, "bookingData");
        Intrinsics.checkNotNullParameter(minutesWindow, "minutesWindow");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(bookingTime, "bookingTime");
        Intrinsics.checkNotNullParameter(currentDayToBookingDaysDuration, "currentDayToBookingDaysDuration");
        Intrinsics.checkNotNullParameter(clickedContent, "clickedContent");
        Intrinsics.checkNotNullParameter(changeDetail, "changeDetail");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(products, "products");
        return new OrionSelectionConfirmedScreenLoadContextMap(attractionName, parkName, oneSourceId, guestsSize, bookingData, minutesWindow, confirmationNumber, bookingTime, currentDayToBookingDaysDuration, clickedContent, changeDetail, events, products);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectionConfirmedScreenLoadContextMap)) {
            return false;
        }
        OrionSelectionConfirmedScreenLoadContextMap orionSelectionConfirmedScreenLoadContextMap = (OrionSelectionConfirmedScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionSelectionConfirmedScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionSelectionConfirmedScreenLoadContextMap.parkName) && Intrinsics.areEqual(this.oneSourceId, orionSelectionConfirmedScreenLoadContextMap.oneSourceId) && Intrinsics.areEqual(this.guestsSize, orionSelectionConfirmedScreenLoadContextMap.guestsSize) && Intrinsics.areEqual(this.bookingData, orionSelectionConfirmedScreenLoadContextMap.bookingData) && Intrinsics.areEqual(this.minutesWindow, orionSelectionConfirmedScreenLoadContextMap.minutesWindow) && Intrinsics.areEqual(this.confirmationNumber, orionSelectionConfirmedScreenLoadContextMap.confirmationNumber) && Intrinsics.areEqual(this.bookingTime, orionSelectionConfirmedScreenLoadContextMap.bookingTime) && Intrinsics.areEqual(this.currentDayToBookingDaysDuration, orionSelectionConfirmedScreenLoadContextMap.currentDayToBookingDaysDuration) && Intrinsics.areEqual(this.clickedContent, orionSelectionConfirmedScreenLoadContextMap.clickedContent) && Intrinsics.areEqual(this.changeDetail, orionSelectionConfirmedScreenLoadContextMap.changeDetail) && Intrinsics.areEqual(this.events, orionSelectionConfirmedScreenLoadContextMap.events) && Intrinsics.areEqual(this.products, orionSelectionConfirmedScreenLoadContextMap.products);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final MAAnalyticsSearchData getBookingData() {
        return this.bookingData;
    }

    @NotNull
    public final String getBookingTime() {
        return this.bookingTime;
    }

    @NotNull
    public final String getChangeDetail() {
        return this.changeDetail;
    }

    @NotNull
    public final String getClickedContent() {
        return this.clickedContent;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String getCurrentDayToBookingDaysDuration() {
        return this.currentDayToBookingDaysDuration;
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getGuestsSize() {
        return this.guestsSize;
    }

    @NotNull
    public final String getMinutesWindow() {
        return this.minutesWindow;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getProducts() {
        return this.products;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.attractionName.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.guestsSize.hashCode()) * 31) + this.bookingData.hashCode()) * 31) + this.minutesWindow.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.bookingTime.hashCode()) * 31) + this.currentDayToBookingDaysDuration.hashCode()) * 31) + this.clickedContent.hashCode()) * 31) + this.changeDetail.hashCode()) * 31) + this.events.hashCode()) * 31) + this.products.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectionConfirmedScreenLoadContextMap(attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", oneSourceId=" + this.oneSourceId + ", guestsSize=" + this.guestsSize + ", bookingData=" + this.bookingData + ", minutesWindow=" + this.minutesWindow + ", confirmationNumber=" + this.confirmationNumber + ", bookingTime=" + this.bookingTime + ", currentDayToBookingDaysDuration=" + this.currentDayToBookingDaysDuration + ", clickedContent=" + this.clickedContent + ", changeDetail=" + this.changeDetail + ", events=" + this.events + ", products=" + this.products + ")";
    }
}
