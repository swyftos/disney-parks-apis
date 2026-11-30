package com.disney.wdpro.ma.orion.ui.intro.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.intro.analytics.maps.OrionIntroLandingContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/analytics/maps/OrionIntroLandingContextMap;", "", "productId", "", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "onBoardingStatus", "attractionName", "parkName", "searchDate", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getOnBoardingStatus", "getAttractionName", "getParkName", "getSearchDate", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionIntroLandingContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchDate;

    public OrionIntroLandingContextMap(@NotNull String str, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str3, "attractionName");
        Intrinsics.checkNotNullParameter(str4, "parkName");
        Intrinsics.checkNotNullParameter(str5, "searchDate");
        this.productId = str;
        this.orionFacilityInfo = orionFacilityInfo;
        this.onBoardingStatus = str2;
        this.attractionName = str3;
        this.parkName = str4;
        this.searchDate = str5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionIntroLandingContextMap orionIntroLandingContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar("eVar36=:" + orionIntroLandingContextMap.orionFacilityInfo.getType());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionIntroLandingContextMap copy$default(OrionIntroLandingContextMap orionIntroLandingContextMap, String str, OrionFacilityInfo orionFacilityInfo, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionIntroLandingContextMap.productId;
        }
        if ((i & 2) != 0) {
            orionFacilityInfo = orionIntroLandingContextMap.orionFacilityInfo;
        }
        if ((i & 4) != 0) {
            str2 = orionIntroLandingContextMap.onBoardingStatus;
        }
        if ((i & 8) != 0) {
            str3 = orionIntroLandingContextMap.attractionName;
        }
        if ((i & 16) != 0) {
            str4 = orionIntroLandingContextMap.parkName;
        }
        if ((i & 32) != 0) {
            str5 = orionIntroLandingContextMap.searchDate;
        }
        String str6 = str4;
        String str7 = str5;
        return orionIntroLandingContextMap.copy(str, orionFacilityInfo, str2, str3, str6, str7);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, 0, (String) null, new Function1() { // from class: n10.a
            public final Object invoke(Object obj) {
                return OrionIntroLandingContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final OrionIntroLandingContextMap copy(@NotNull String productId, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String onBoardingStatus, @NotNull String attractionName, @NotNull String parkName, @NotNull String searchDate) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        return new OrionIntroLandingContextMap(productId, orionFacilityInfo, onBoardingStatus, attractionName, parkName, searchDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionIntroLandingContextMap)) {
            return false;
        }
        OrionIntroLandingContextMap orionIntroLandingContextMap = (OrionIntroLandingContextMap) other;
        return Intrinsics.areEqual(this.productId, orionIntroLandingContextMap.productId) && Intrinsics.areEqual(this.orionFacilityInfo, orionIntroLandingContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.onBoardingStatus, orionIntroLandingContextMap.onBoardingStatus) && Intrinsics.areEqual(this.attractionName, orionIntroLandingContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionIntroLandingContextMap.parkName) && Intrinsics.areEqual(this.searchDate, orionIntroLandingContextMap.searchDate);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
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

    public int hashCode() {
        return (((((((((this.productId.hashCode() * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.onBoardingStatus.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.searchDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionIntroLandingContextMap(productId=" + this.productId + ", orionFacilityInfo=" + this.orionFacilityInfo + ", onBoardingStatus=" + this.onBoardingStatus + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", searchDate=" + this.searchDate + ")";
    }
}
