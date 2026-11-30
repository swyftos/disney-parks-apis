package com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps.OrionDiningWalkUpListJoinListPressedContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDateTime;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0012\b\u0081\b\u0018\u0000 62\u00020\u0001:\u00016Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030%J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0010HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003Jy\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001J\u0013\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\bHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0017¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/maps/OrionDiningWalkUpListJoinListPressedContextMap;", "", "attractionName", "", "isPreferred", "", "parkName", "partySize", "", "analyticsSearchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "waitTime", "searchTime", "Ljava/time/LocalDateTime;", "productId", "viewType", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "slist", "isBooked", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;Ljava/lang/String;Z)V", "getAttractionName", "()Ljava/lang/String;", "()Z", "getParkName", "getPartySize", "()I", "getAnalyticsSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getWaitTime", "getSearchTime", "()Ljava/time/LocalDateTime;", "getProductId", "getViewType", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "getSlist", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningWalkUpListJoinListPressedContextMap {

    @NotNull
    private static final String DINE_WALK_UP_PRODUCT_CATEGORY = "DineWalkUp";

    @NotNull
    private final MAAnalyticsSearchData analyticsSearchData;

    @NotNull
    private final String attractionName;
    private final boolean isBooked;
    private final boolean isPreferred;

    @NotNull
    private final String parkName;
    private final int partySize;

    @NotNull
    private final String productId;

    @Nullable
    private final LocalDateTime searchTime;

    @NotNull
    private final String slist;

    @NotNull
    private final AnalyticsViewType viewType;

    @NotNull
    private final String waitTime;
    public static final int $stable = 8;

    public OrionDiningWalkUpListJoinListPressedContextMap(@NotNull String str, boolean z, @NotNull String str2, int i, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @Nullable LocalDateTime localDateTime, @NotNull String str4, @NotNull AnalyticsViewType analyticsViewType, @NotNull String str5, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "analyticsSearchData");
        Intrinsics.checkNotNullParameter(str3, "waitTime");
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(analyticsViewType, "viewType");
        Intrinsics.checkNotNullParameter(str5, "slist");
        this.attractionName = str;
        this.isPreferred = z;
        this.parkName = str2;
        this.partySize = i;
        this.analyticsSearchData = mAAnalyticsSearchData;
        this.waitTime = str3;
        this.searchTime = localDateTime;
        this.productId = str4;
        this.viewType = analyticsViewType;
        this.slist = str5;
        this.isBooked = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event209", "1");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionDiningWalkUpListJoinListPressedContextMap orionDiningWalkUpListJoinListPressedContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=" + (orionDiningWalkUpListJoinListPressedContextMap.isPreferred ? "custom" : OrionDeepLinkConstants.PAM_DEFAULT) + ":dine");
        String str2 = orionDiningWalkUpListJoinListPressedContextMap.waitTime;
        LocalDateTime localDateTime = orionDiningWalkUpListJoinListPressedContextMap.searchTime;
        if (localDateTime == null || (str = localDateTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=Estimated Wait:" + str2 + " Minutes: " + str);
        int i = orionDiningWalkUpListJoinListPressedContextMap.partySize;
        StringBuilder sb = new StringBuilder();
        sb.append("eVar104=");
        sb.append(i);
        builder.addConversionVar(sb.toString());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionDiningWalkUpListJoinListPressedContextMap copy$default(OrionDiningWalkUpListJoinListPressedContextMap orionDiningWalkUpListJoinListPressedContextMap, String str, boolean z, String str2, int i, MAAnalyticsSearchData mAAnalyticsSearchData, String str3, LocalDateTime localDateTime, String str4, AnalyticsViewType analyticsViewType, String str5, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionDiningWalkUpListJoinListPressedContextMap.attractionName;
        }
        if ((i2 & 2) != 0) {
            z = orionDiningWalkUpListJoinListPressedContextMap.isPreferred;
        }
        if ((i2 & 4) != 0) {
            str2 = orionDiningWalkUpListJoinListPressedContextMap.parkName;
        }
        if ((i2 & 8) != 0) {
            i = orionDiningWalkUpListJoinListPressedContextMap.partySize;
        }
        if ((i2 & 16) != 0) {
            mAAnalyticsSearchData = orionDiningWalkUpListJoinListPressedContextMap.analyticsSearchData;
        }
        if ((i2 & 32) != 0) {
            str3 = orionDiningWalkUpListJoinListPressedContextMap.waitTime;
        }
        if ((i2 & 64) != 0) {
            localDateTime = orionDiningWalkUpListJoinListPressedContextMap.searchTime;
        }
        if ((i2 & 128) != 0) {
            str4 = orionDiningWalkUpListJoinListPressedContextMap.productId;
        }
        if ((i2 & 256) != 0) {
            analyticsViewType = orionDiningWalkUpListJoinListPressedContextMap.viewType;
        }
        if ((i2 & 512) != 0) {
            str5 = orionDiningWalkUpListJoinListPressedContextMap.slist;
        }
        if ((i2 & 1024) != 0) {
            z2 = orionDiningWalkUpListJoinListPressedContextMap.isBooked;
        }
        String str6 = str5;
        boolean z3 = z2;
        String str7 = str4;
        AnalyticsViewType analyticsViewType2 = analyticsViewType;
        String str8 = str3;
        LocalDateTime localDateTime2 = localDateTime;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str9 = str2;
        return orionDiningWalkUpListJoinListPressedContextMap.copy(str, z, str9, i, mAAnalyticsSearchData2, str8, localDateTime2, str7, analyticsViewType2, str6, z3);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: i10.e
            public final Object invoke(Object obj) {
                return OrionDiningWalkUpListJoinListPressedContextMap.build$lambda$0((MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, DINE_WALK_UP_PRODUCT_CATEGORY, this.productId, 1, (String) null, new Function1() { // from class: i10.f
            public final Object invoke(Object obj) {
                return OrionDiningWalkUpListJoinListPressedContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.analyticsSearchData.getSearchDate()), TuplesKt.to("search.windowdays", this.analyticsSearchData.getSearchWindowDays()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.analyticsSearchData.getSearchTime()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.waitTime), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_WAIT_TIME, this.waitTime + " Minutes"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.productId), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, "TipBoard"), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist), TuplesKt.to("view.type", this.viewType.getValue())});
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

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsBooked() {
        return this.isBooked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPreferred() {
        return this.isPreferred;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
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
    public final String getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDateTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AnalyticsViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    public final OrionDiningWalkUpListJoinListPressedContextMap copy(@NotNull String attractionName, boolean isPreferred, @NotNull String parkName, int partySize, @NotNull MAAnalyticsSearchData analyticsSearchData, @NotNull String waitTime, @Nullable LocalDateTime searchTime, @NotNull String productId, @NotNull AnalyticsViewType viewType, @NotNull String slist, boolean isBooked) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(analyticsSearchData, "analyticsSearchData");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(slist, "slist");
        return new OrionDiningWalkUpListJoinListPressedContextMap(attractionName, isPreferred, parkName, partySize, analyticsSearchData, waitTime, searchTime, productId, viewType, slist, isBooked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningWalkUpListJoinListPressedContextMap)) {
            return false;
        }
        OrionDiningWalkUpListJoinListPressedContextMap orionDiningWalkUpListJoinListPressedContextMap = (OrionDiningWalkUpListJoinListPressedContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionDiningWalkUpListJoinListPressedContextMap.attractionName) && this.isPreferred == orionDiningWalkUpListJoinListPressedContextMap.isPreferred && Intrinsics.areEqual(this.parkName, orionDiningWalkUpListJoinListPressedContextMap.parkName) && this.partySize == orionDiningWalkUpListJoinListPressedContextMap.partySize && Intrinsics.areEqual(this.analyticsSearchData, orionDiningWalkUpListJoinListPressedContextMap.analyticsSearchData) && Intrinsics.areEqual(this.waitTime, orionDiningWalkUpListJoinListPressedContextMap.waitTime) && Intrinsics.areEqual(this.searchTime, orionDiningWalkUpListJoinListPressedContextMap.searchTime) && Intrinsics.areEqual(this.productId, orionDiningWalkUpListJoinListPressedContextMap.productId) && this.viewType == orionDiningWalkUpListJoinListPressedContextMap.viewType && Intrinsics.areEqual(this.slist, orionDiningWalkUpListJoinListPressedContextMap.slist) && this.isBooked == orionDiningWalkUpListJoinListPressedContextMap.isBooked;
    }

    @NotNull
    public final MAAnalyticsSearchData getAnalyticsSearchData() {
        return this.analyticsSearchData;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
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

    @Nullable
    public final LocalDateTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    public final AnalyticsViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.attractionName.hashCode() * 31) + Boolean.hashCode(this.isPreferred)) * 31) + this.parkName.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.analyticsSearchData.hashCode()) * 31) + this.waitTime.hashCode()) * 31;
        LocalDateTime localDateTime = this.searchTime;
        return ((((((((iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + this.productId.hashCode()) * 31) + this.viewType.hashCode()) * 31) + this.slist.hashCode()) * 31) + Boolean.hashCode(this.isBooked);
    }

    public final boolean isBooked() {
        return this.isBooked;
    }

    public final boolean isPreferred() {
        return this.isPreferred;
    }

    @NotNull
    public String toString() {
        return "OrionDiningWalkUpListJoinListPressedContextMap(attractionName=" + this.attractionName + ", isPreferred=" + this.isPreferred + ", parkName=" + this.parkName + ", partySize=" + this.partySize + ", analyticsSearchData=" + this.analyticsSearchData + ", waitTime=" + this.waitTime + ", searchTime=" + this.searchTime + ", productId=" + this.productId + ", viewType=" + this.viewType + ", slist=" + this.slist + ", isBooked=" + this.isBooked + ")";
    }
}
