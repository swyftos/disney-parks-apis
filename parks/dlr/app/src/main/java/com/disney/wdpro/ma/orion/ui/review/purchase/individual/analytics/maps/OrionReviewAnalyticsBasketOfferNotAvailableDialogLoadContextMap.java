package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.LocalTime;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\"J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap;", "", "productId", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "message", "title", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "pricePerUnit", "searchTime", "Ljava/time/LocalTime;", "searchWindow", "<init>", "(Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getGuests", "()Ljava/util/Set;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getMessage", "getTitle", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getPricePerUnit", "getSearchTime", "()Ljava/time/LocalTime;", "getSearchWindow", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1761#2,3:79\n*S KotlinDebug\n*F\n+ 1 OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap\n*L\n41#1:79,3\n*E\n"})
public final /* data */ class OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String message;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String productId;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @Nullable
    private final LocalTime searchTime;

    @Nullable
    private final String searchWindow;

    @NotNull
    private final String title;

    public OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap(@NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull String str3, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str4, @Nullable LocalTime localTime, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str4, "pricePerUnit");
        this.productId = str;
        this.guests = set;
        this.orionFacilityInfo = orionFacilityInfo;
        this.message = str2;
        this.title = str3;
        this.searchData = mAAnalyticsSearchData;
        this.pricePerUnit = str4;
        this.searchTime = localTime;
        this.searchWindow = str5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event276", orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.pricePerUnit);
        Set<OrionGuestModel> set = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.guests;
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
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar36=:" + orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.orionFacilityInfo.getType());
        builder.addConversionVar("eVar104=" + orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.guests.size());
        LocalTime localTime = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap copy$default(OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap, String str, Set set, OrionFacilityInfo orionFacilityInfo, String str2, String str3, MAAnalyticsSearchData mAAnalyticsSearchData, String str4, LocalTime localTime, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.productId;
        }
        if ((i & 2) != 0) {
            set = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.guests;
        }
        if ((i & 4) != 0) {
            orionFacilityInfo = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.orionFacilityInfo;
        }
        if ((i & 8) != 0) {
            str2 = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.message;
        }
        if ((i & 16) != 0) {
            str3 = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.title;
        }
        if ((i & 32) != 0) {
            mAAnalyticsSearchData = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchData;
        }
        if ((i & 64) != 0) {
            str4 = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.pricePerUnit;
        }
        if ((i & 128) != 0) {
            localTime = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchTime;
        }
        if ((i & 256) != 0) {
            str5 = orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchWindow;
        }
        LocalTime localTime2 = localTime;
        String str6 = str5;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str7 = str4;
        String str8 = str3;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        return orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.copy(str, set, orionFacilityInfo2, str2, str8, mAAnalyticsSearchData2, str7, localTime2, str6);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: c20.a
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: c20.b
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("alert.title", this.title), TuplesKt.to("alert.message", "OFFER_NOT_AVAILABLE:" + this.guests.size()), TuplesKt.to("conflict.message", this.message), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("flow.name", "Genie_Expedited_Access"), TuplesKt.to("&&products", string), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId())});
        String str = this.searchWindow;
        if (str != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, str);
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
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
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap copy(@NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String message, @NotNull String title, @NotNull MAAnalyticsSearchData searchData, @NotNull String pricePerUnit, @Nullable LocalTime searchTime, @Nullable String searchWindow) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap(productId, guests, orionFacilityInfo, message, title, searchData, pricePerUnit, searchTime, searchWindow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap)) {
            return false;
        }
        OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap = (OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap) other;
        return Intrinsics.areEqual(this.productId, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.productId) && Intrinsics.areEqual(this.guests, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.guests) && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.message, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.message) && Intrinsics.areEqual(this.title, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.title) && Intrinsics.areEqual(this.searchData, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchData) && Intrinsics.areEqual(this.pricePerUnit, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.pricePerUnit) && Intrinsics.areEqual(this.searchTime, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap.searchWindow);
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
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
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @Nullable
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @Nullable
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.productId.hashCode() * 31) + this.guests.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.pricePerUnit.hashCode()) * 31;
        LocalTime localTime = this.searchTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        String str = this.searchWindow;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionReviewAnalyticsBasketOfferNotAvailableDialogLoadContextMap(productId=" + this.productId + ", guests=" + this.guests + ", orionFacilityInfo=" + this.orionFacilityInfo + ", message=" + this.message + ", title=" + this.title + ", searchData=" + this.searchData + ", pricePerUnit=" + this.pricePerUnit + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ")";
    }
}
