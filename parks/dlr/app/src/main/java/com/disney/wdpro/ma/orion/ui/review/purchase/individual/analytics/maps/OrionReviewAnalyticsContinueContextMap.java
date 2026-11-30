package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsContinueContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030 J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Js\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsContinueContextMap;", "", "productId", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "bookingWindow", "bookingDate", "bookingTime", "searchDate", "searchTime", "searchWindow", "pricePerUnit", "<init>", "(Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getGuests", "()Ljava/util/Set;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getBookingWindow", "getBookingDate", "getBookingTime", "getSearchDate", "getSearchTime", "getSearchWindow", "getPricePerUnit", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewAnalyticsContinueContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewAnalyticsContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsContinueContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1761#2,3:81\n*S KotlinDebug\n*F\n+ 1 OrionReviewAnalyticsContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsContinueContextMap\n*L\n41#1:81,3\n*E\n"})
public final /* data */ class OrionReviewAnalyticsContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String bookingDate;

    @NotNull
    private final String bookingTime;

    @NotNull
    private final String bookingWindow;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    public OrionReviewAnalyticsContinueContextMap(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "bookingWindow");
        Intrinsics.checkNotNullParameter(str3, "bookingDate");
        Intrinsics.checkNotNullParameter(str4, "bookingTime");
        Intrinsics.checkNotNullParameter(str5, "searchDate");
        Intrinsics.checkNotNullParameter(str6, "searchTime");
        Intrinsics.checkNotNullParameter(str7, "searchWindow");
        Intrinsics.checkNotNullParameter(str8, "pricePerUnit");
        this.productId = str;
        this.guests = set;
        this.orionFacilityInfo = orionFacilityInfo;
        this.bookingWindow = str2;
        this.bookingDate = str3;
        this.bookingTime = str4;
        this.searchDate = str5;
        this.searchTime = str6;
        this.searchWindow = str7;
        this.pricePerUnit = str8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewAnalyticsContinueContextMap orionReviewAnalyticsContinueContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event227", "1");
        Set<OrionGuestModel> set = orionReviewAnalyticsContinueContextMap.guests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        if (orionReviewAnalyticsContinueContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionReviewAnalyticsContinueContextMap.pricePerUnit);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionReviewAnalyticsContinueContextMap orionReviewAnalyticsContinueContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar36=:" + orionReviewAnalyticsContinueContextMap.orionFacilityInfo.getType());
        builder.addConversionVar("eVar104=" + orionReviewAnalyticsContinueContextMap.guests.size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewAnalyticsContinueContextMap copy$default(OrionReviewAnalyticsContinueContextMap orionReviewAnalyticsContinueContextMap, String str, Set set, OrionFacilityInfo orionFacilityInfo, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionReviewAnalyticsContinueContextMap.productId;
        }
        if ((i & 2) != 0) {
            set = orionReviewAnalyticsContinueContextMap.guests;
        }
        if ((i & 4) != 0) {
            orionFacilityInfo = orionReviewAnalyticsContinueContextMap.orionFacilityInfo;
        }
        if ((i & 8) != 0) {
            str2 = orionReviewAnalyticsContinueContextMap.bookingWindow;
        }
        if ((i & 16) != 0) {
            str3 = orionReviewAnalyticsContinueContextMap.bookingDate;
        }
        if ((i & 32) != 0) {
            str4 = orionReviewAnalyticsContinueContextMap.bookingTime;
        }
        if ((i & 64) != 0) {
            str5 = orionReviewAnalyticsContinueContextMap.searchDate;
        }
        if ((i & 128) != 0) {
            str6 = orionReviewAnalyticsContinueContextMap.searchTime;
        }
        if ((i & 256) != 0) {
            str7 = orionReviewAnalyticsContinueContextMap.searchWindow;
        }
        if ((i & 512) != 0) {
            str8 = orionReviewAnalyticsContinueContextMap.pricePerUnit;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str3;
        String str14 = str4;
        return orionReviewAnalyticsContinueContextMap.copy(str, set, orionFacilityInfo, str2, str13, str14, str11, str12, str9, str10);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: c20.c
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsContinueContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("search.partysize", String.valueOf(this.guests.size())), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: c20.d
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsContinueContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to("flow.name", "Genie_Expedited_Access"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, this.bookingWindow), TuplesKt.to("booking.date", this.bookingDate), TuplesKt.to("booking.time", this.bookingTime)});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final Set<OrionGuestModel> component2() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBookingTime() {
        return this.bookingTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final OrionReviewAnalyticsContinueContextMap copy(@NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String bookingWindow, @NotNull String bookingDate, @NotNull String bookingTime, @NotNull String searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(bookingTime, "bookingTime");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionReviewAnalyticsContinueContextMap(productId, guests, orionFacilityInfo, bookingWindow, bookingDate, bookingTime, searchDate, searchTime, searchWindow, pricePerUnit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewAnalyticsContinueContextMap)) {
            return false;
        }
        OrionReviewAnalyticsContinueContextMap orionReviewAnalyticsContinueContextMap = (OrionReviewAnalyticsContinueContextMap) other;
        return Intrinsics.areEqual(this.productId, orionReviewAnalyticsContinueContextMap.productId) && Intrinsics.areEqual(this.guests, orionReviewAnalyticsContinueContextMap.guests) && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewAnalyticsContinueContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.bookingWindow, orionReviewAnalyticsContinueContextMap.bookingWindow) && Intrinsics.areEqual(this.bookingDate, orionReviewAnalyticsContinueContextMap.bookingDate) && Intrinsics.areEqual(this.bookingTime, orionReviewAnalyticsContinueContextMap.bookingTime) && Intrinsics.areEqual(this.searchDate, orionReviewAnalyticsContinueContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionReviewAnalyticsContinueContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionReviewAnalyticsContinueContextMap.searchWindow) && Intrinsics.areEqual(this.pricePerUnit, orionReviewAnalyticsContinueContextMap.pricePerUnit);
    }

    @NotNull
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @NotNull
    public final String getBookingTime() {
        return this.bookingTime;
    }

    @NotNull
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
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
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    public int hashCode() {
        return (((((((((((((((((this.productId.hashCode() * 31) + this.guests.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.bookingWindow.hashCode()) * 31) + this.bookingDate.hashCode()) * 31) + this.bookingTime.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.pricePerUnit.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionReviewAnalyticsContinueContextMap(productId=" + this.productId + ", guests=" + this.guests + ", orionFacilityInfo=" + this.orionFacilityInfo + ", bookingWindow=" + this.bookingWindow + ", bookingDate=" + this.bookingDate + ", bookingTime=" + this.bookingTime + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", pricePerUnit=" + this.pricePerUnit + ")";
    }
}
