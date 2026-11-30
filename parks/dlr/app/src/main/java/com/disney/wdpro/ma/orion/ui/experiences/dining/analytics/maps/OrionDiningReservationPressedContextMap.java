package com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps.OrionDiningReservationPressedContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0011\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001/BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003Jo\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\bHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/maps/OrionDiningReservationPressedContextMap;", "", "attractionName", "", "parkName", "isPreferred", "", "partySize", "", "analyticsSearchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "productId", "nextAvailableTime", "searchWindow", "isBooked", "slist", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAttractionName", "()Ljava/lang/String;", "getParkName", "()Z", "getPartySize", "()I", "getAnalyticsSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getProductId", "getNextAvailableTime", "getSearchWindow", "getSlist", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningReservationPressedContextMap {

    @NotNull
    private static final String DINE_PRODUCT_CATEGORY = "dine";

    @NotNull
    private final MAAnalyticsSearchData analyticsSearchData;

    @NotNull
    private final String attractionName;
    private final boolean isBooked;
    private final boolean isPreferred;

    @Nullable
    private final String nextAvailableTime;

    @NotNull
    private final String parkName;
    private final int partySize;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String slist;
    public static final int $stable = 8;

    public OrionDiningReservationPressedContextMap(@NotNull String str, @NotNull String str2, boolean z, int i, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @Nullable String str4, @NotNull String str5, boolean z2, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "analyticsSearchData");
        Intrinsics.checkNotNullParameter(str3, "productId");
        Intrinsics.checkNotNullParameter(str5, "searchWindow");
        Intrinsics.checkNotNullParameter(str6, "slist");
        this.attractionName = str;
        this.parkName = str2;
        this.isPreferred = z;
        this.partySize = i;
        this.analyticsSearchData = mAAnalyticsSearchData;
        this.productId = str3;
        this.nextAvailableTime = str4;
        this.searchWindow = str5;
        this.isBooked = z2;
        this.slist = str6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionDiningReservationPressedContextMap orionDiningReservationPressedContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event209", "1");
        if (orionDiningReservationPressedContextMap.isBooked) {
            builder.addEvent("event227", "1");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionDiningReservationPressedContextMap orionDiningReservationPressedContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=" + (orionDiningReservationPressedContextMap.isPreferred ? "custom" : OrionDeepLinkConstants.PAM_DEFAULT) + ":dine");
        String str = orionDiningReservationPressedContextMap.nextAvailableTime;
        if (str == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        builder.addConversionVar("eVar104=" + orionDiningReservationPressedContextMap.partySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionDiningReservationPressedContextMap copy$default(OrionDiningReservationPressedContextMap orionDiningReservationPressedContextMap, String str, String str2, boolean z, int i, MAAnalyticsSearchData mAAnalyticsSearchData, String str3, String str4, String str5, boolean z2, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionDiningReservationPressedContextMap.attractionName;
        }
        if ((i2 & 2) != 0) {
            str2 = orionDiningReservationPressedContextMap.parkName;
        }
        if ((i2 & 4) != 0) {
            z = orionDiningReservationPressedContextMap.isPreferred;
        }
        if ((i2 & 8) != 0) {
            i = orionDiningReservationPressedContextMap.partySize;
        }
        if ((i2 & 16) != 0) {
            mAAnalyticsSearchData = orionDiningReservationPressedContextMap.analyticsSearchData;
        }
        if ((i2 & 32) != 0) {
            str3 = orionDiningReservationPressedContextMap.productId;
        }
        if ((i2 & 64) != 0) {
            str4 = orionDiningReservationPressedContextMap.nextAvailableTime;
        }
        if ((i2 & 128) != 0) {
            str5 = orionDiningReservationPressedContextMap.searchWindow;
        }
        if ((i2 & 256) != 0) {
            z2 = orionDiningReservationPressedContextMap.isBooked;
        }
        if ((i2 & 512) != 0) {
            str6 = orionDiningReservationPressedContextMap.slist;
        }
        boolean z3 = z2;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str10 = str3;
        return orionDiningReservationPressedContextMap.copy(str, str2, z, i, mAAnalyticsSearchData2, str10, str8, str9, z3, str7);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> build() throws NoWhenBranchMatchedException {
        AnalyticsViewType analyticsViewType;
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: i10.c
            public final Object invoke(Object obj) {
                return OrionDiningReservationPressedContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, DINE_PRODUCT_CATEGORY, this.productId, 1, (String) null, new Function1() { // from class: i10.d
            public final Object invoke(Object obj) {
                return OrionDiningReservationPressedContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        Pair pair = TuplesKt.to("link.category", "TipBoard");
        Pair pair2 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName);
        Pair pair3 = TuplesKt.to("location", this.parkName);
        Pair pair4 = TuplesKt.to("search.date", this.analyticsSearchData.getSearchDate());
        Pair pair5 = TuplesKt.to("search.windowdays", this.analyticsSearchData.getSearchWindowDays());
        Pair pair6 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.analyticsSearchData.getSearchTime());
        Pair pair7 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow);
        Pair pair8 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.productId);
        Pair pair9 = TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, "TipBoard");
        Pair pair10 = TuplesKt.to("&&products", string);
        Pair pair11 = TuplesKt.to("flow.name", "Genie_TipBoard");
        Pair pair12 = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist);
        boolean z = this.isBooked;
        if (z) {
            analyticsViewType = AnalyticsViewType.RESERVATION;
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            analyticsViewType = AnalyticsViewType.AVAILABLE;
        }
        String lowerCase = analyticsViewType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, TuplesKt.to("view.type", lowerCase)});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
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
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPreferred() {
        return this.isPreferred;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAnalyticsSearchData getAnalyticsSearchData() {
        return this.analyticsSearchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsBooked() {
        return this.isBooked;
    }

    @NotNull
    public final OrionDiningReservationPressedContextMap copy(@NotNull String attractionName, @NotNull String parkName, boolean isPreferred, int partySize, @NotNull MAAnalyticsSearchData analyticsSearchData, @NotNull String productId, @Nullable String nextAvailableTime, @NotNull String searchWindow, boolean isBooked, @NotNull String slist) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(analyticsSearchData, "analyticsSearchData");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(slist, "slist");
        return new OrionDiningReservationPressedContextMap(attractionName, parkName, isPreferred, partySize, analyticsSearchData, productId, nextAvailableTime, searchWindow, isBooked, slist);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningReservationPressedContextMap)) {
            return false;
        }
        OrionDiningReservationPressedContextMap orionDiningReservationPressedContextMap = (OrionDiningReservationPressedContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionDiningReservationPressedContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionDiningReservationPressedContextMap.parkName) && this.isPreferred == orionDiningReservationPressedContextMap.isPreferred && this.partySize == orionDiningReservationPressedContextMap.partySize && Intrinsics.areEqual(this.analyticsSearchData, orionDiningReservationPressedContextMap.analyticsSearchData) && Intrinsics.areEqual(this.productId, orionDiningReservationPressedContextMap.productId) && Intrinsics.areEqual(this.nextAvailableTime, orionDiningReservationPressedContextMap.nextAvailableTime) && Intrinsics.areEqual(this.searchWindow, orionDiningReservationPressedContextMap.searchWindow) && this.isBooked == orionDiningReservationPressedContextMap.isBooked && Intrinsics.areEqual(this.slist, orionDiningReservationPressedContextMap.slist);
    }

    @NotNull
    public final MAAnalyticsSearchData getAnalyticsSearchData() {
        return this.analyticsSearchData;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @Nullable
    public final String getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getSlist() {
        return this.slist;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.attractionName.hashCode() * 31) + this.parkName.hashCode()) * 31) + Boolean.hashCode(this.isPreferred)) * 31) + Integer.hashCode(this.partySize)) * 31) + this.analyticsSearchData.hashCode()) * 31) + this.productId.hashCode()) * 31;
        String str = this.nextAvailableTime;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.searchWindow.hashCode()) * 31) + Boolean.hashCode(this.isBooked)) * 31) + this.slist.hashCode();
    }

    public final boolean isBooked() {
        return this.isBooked;
    }

    public final boolean isPreferred() {
        return this.isPreferred;
    }

    @NotNull
    public String toString() {
        return "OrionDiningReservationPressedContextMap(attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", isPreferred=" + this.isPreferred + ", partySize=" + this.partySize + ", analyticsSearchData=" + this.analyticsSearchData + ", productId=" + this.productId + ", nextAvailableTime=" + this.nextAvailableTime + ", searchWindow=" + this.searchWindow + ", isBooked=" + this.isBooked + ", slist=" + this.slist + ")";
    }
}
