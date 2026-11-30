package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceFacilityPressedContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.LocalTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010$\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030-J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¢\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020\tHÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceFacilityPressedContextMap;", "", "attractionName", "", "productString", "isAvailable", "", "isBooked", MooPath.PATH_PLACE_ORDER, "", "section", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "price", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "slistType", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", "viewType", "partySize", "waitTime", "moduleTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getAttractionName", "()Ljava/lang/String;", "getProductString", "()Z", "getOrder", "()I", "getSection", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getPrice", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getSlistType", "()Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", "getViewType", "getPartySize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWaitTime", "getModuleTitle", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceFacilityPressedContextMap;", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceFacilityPressedContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final OrionFacilityInfo facilityInfo;
    private final boolean isAvailable;
    private final boolean isBooked;

    @Nullable
    private final String moduleTitle;
    private final int order;

    @Nullable
    private final Integer partySize;

    @NotNull
    private final String price;

    @NotNull
    private final String productString;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String section;

    @NotNull
    private final MAAnalyticsSList.Companion.Type slistType;

    @Nullable
    private final String viewType;

    @Nullable
    private final String waitTime;

    public OrionExperienceFacilityPressedContextMap(@NotNull String str, @NotNull String str2, boolean z, boolean z2, int i, @NotNull String str3, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull MAAnalyticsSList.Companion.Type type, @Nullable String str5, @Nullable Integer num, @Nullable String str6, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "productString");
        Intrinsics.checkNotNullParameter(str3, "section");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str4, "price");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(type, "slistType");
        this.attractionName = str;
        this.productString = str2;
        this.isAvailable = z;
        this.isBooked = z2;
        this.order = i;
        this.section = str3;
        this.searchData = mAAnalyticsSearchData;
        this.price = str4;
        this.facilityInfo = orionFacilityInfo;
        this.slistType = type;
        this.viewType = str5;
        this.partySize = num;
        this.waitTime = str6;
        this.moduleTitle = str7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionExperienceFacilityPressedContextMap orionExperienceFacilityPressedContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionExperienceFacilityPressedContextMap.isAvailable) {
            builder.addEvent("event209", "1");
        } else {
            builder.addEvent("event210", "1");
        }
        if (orionExperienceFacilityPressedContextMap.isBooked) {
            builder.addEvent("event227", "1");
        }
        if (orionExperienceFacilityPressedContextMap.price.length() > 0) {
            builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orionExperienceFacilityPressedContextMap.price));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> build() throws NoWhenBranchMatchedException {
        String str;
        MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: d10.a
            public final Object invoke(Object obj) {
                return OrionExperienceFacilityPressedContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        MAAnalyticsSList.Builder builderMustDo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(this.order).suborder(1).section(this.section).mustDo(this.facilityInfo.isPreferred());
        boolean z = this.isBooked;
        if (z) {
            str = "Purchased";
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderType = builderMustDo.booked(str).oneSourceId(this.facilityInfo.getId()).type(this.slistType);
        String str2 = this.moduleTitle;
        if (str2 == null) {
            str2 = "";
        }
        MAAnalyticsSList.Builder builderModuleTitle = builderType.moduleTitle(str2);
        Integer num = this.partySize;
        if (num != null) {
            builderModuleTitle.partyMakeup(String.valueOf(num.intValue()));
        }
        if (this.searchData.getSearchTime().length() > 0) {
            LocalTime localTime = LocalTime.parse(this.searchData.getSearchTime(), DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
            builderModuleTitle.searchTime(localTime);
        }
        String str3 = this.waitTime;
        if (str3 != null) {
            builderModuleTitle.waitTime(str3);
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", mAAnalyticsEventStringCreate.toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, builderModuleTitle.build().toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityInfo.getId()), TuplesKt.to("view.type", AnalyticsViewType.AVAILABLE.getValue()), TuplesKt.to("flow.name", "Genie_TipBoard")});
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
    public final MAAnalyticsSList.Companion.Type getSlistType() {
        return this.slistType;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getPartySize() {
        return this.partySize;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBooked() {
        return this.isBooked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final OrionExperienceFacilityPressedContextMap copy(@NotNull String attractionName, @NotNull String productString, boolean isAvailable, boolean isBooked, int order, @NotNull String section, @NotNull MAAnalyticsSearchData searchData, @NotNull String price, @NotNull OrionFacilityInfo facilityInfo, @NotNull MAAnalyticsSList.Companion.Type slistType, @Nullable String viewType, @Nullable Integer partySize, @Nullable String waitTime, @Nullable String moduleTitle) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(slistType, "slistType");
        return new OrionExperienceFacilityPressedContextMap(attractionName, productString, isAvailable, isBooked, order, section, searchData, price, facilityInfo, slistType, viewType, partySize, waitTime, moduleTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceFacilityPressedContextMap)) {
            return false;
        }
        OrionExperienceFacilityPressedContextMap orionExperienceFacilityPressedContextMap = (OrionExperienceFacilityPressedContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionExperienceFacilityPressedContextMap.attractionName) && Intrinsics.areEqual(this.productString, orionExperienceFacilityPressedContextMap.productString) && this.isAvailable == orionExperienceFacilityPressedContextMap.isAvailable && this.isBooked == orionExperienceFacilityPressedContextMap.isBooked && this.order == orionExperienceFacilityPressedContextMap.order && Intrinsics.areEqual(this.section, orionExperienceFacilityPressedContextMap.section) && Intrinsics.areEqual(this.searchData, orionExperienceFacilityPressedContextMap.searchData) && Intrinsics.areEqual(this.price, orionExperienceFacilityPressedContextMap.price) && Intrinsics.areEqual(this.facilityInfo, orionExperienceFacilityPressedContextMap.facilityInfo) && this.slistType == orionExperienceFacilityPressedContextMap.slistType && Intrinsics.areEqual(this.viewType, orionExperienceFacilityPressedContextMap.viewType) && Intrinsics.areEqual(this.partySize, orionExperienceFacilityPressedContextMap.partySize) && Intrinsics.areEqual(this.waitTime, orionExperienceFacilityPressedContextMap.waitTime) && Intrinsics.areEqual(this.moduleTitle, orionExperienceFacilityPressedContextMap.moduleTitle);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    public final int getOrder() {
        return this.order;
    }

    @Nullable
    public final Integer getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    @NotNull
    public final MAAnalyticsSList.Companion.Type getSlistType() {
        return this.slistType;
    }

    @Nullable
    public final String getViewType() {
        return this.viewType;
    }

    @Nullable
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.attractionName.hashCode() * 31) + this.productString.hashCode()) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isBooked)) * 31) + Integer.hashCode(this.order)) * 31) + this.section.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.price.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.slistType.hashCode()) * 31;
        String str = this.viewType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.partySize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.waitTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.moduleTitle;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isBooked() {
        return this.isBooked;
    }

    @NotNull
    public String toString() {
        return "OrionExperienceFacilityPressedContextMap(attractionName=" + this.attractionName + ", productString=" + this.productString + ", isAvailable=" + this.isAvailable + ", isBooked=" + this.isBooked + ", order=" + this.order + ", section=" + this.section + ", searchData=" + this.searchData + ", price=" + this.price + ", facilityInfo=" + this.facilityInfo + ", slistType=" + this.slistType + ", viewType=" + this.viewType + ", partySize=" + this.partySize + ", waitTime=" + this.waitTime + ", moduleTitle=" + this.moduleTitle + ")";
    }

    public /* synthetic */ OrionExperienceFacilityPressedContextMap(String str, String str2, boolean z, boolean z2, int i, String str3, MAAnalyticsSearchData mAAnalyticsSearchData, String str4, OrionFacilityInfo orionFacilityInfo, MAAnalyticsSList.Companion.Type type, String str5, Integer num, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2, i, str3, mAAnalyticsSearchData, str4, orionFacilityInfo, type, (i2 & 1024) != 0 ? null : str5, num, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? null : str7);
    }
}
