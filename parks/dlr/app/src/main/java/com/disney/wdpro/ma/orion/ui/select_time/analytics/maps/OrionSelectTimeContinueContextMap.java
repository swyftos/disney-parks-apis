package com.disney.wdpro.ma.orion.ui.select_time.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeContinueContextMap;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jw\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000bHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeContinueContextMap;", "", "pageDetailName", "", "location", "windowDays", "searchDate", "searchTime", "searchWindow", "oneSourceId", "searchPartySize", "", OrionCommonAnalyticsConstants.KEY_STATUS, "flowName", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageDetailName", "()Ljava/lang/String;", "getLocation", "getWindowDays", "getSearchDate", "getSearchTime", "getSearchWindow", "getOneSourceId", "getSearchPartySize", "()I", "getStatus", "getFlowName", "getProductId", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTimeContinueContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String flowName;

    @NotNull
    private final String location;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchDate;
    private final int searchPartySize;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String status;

    @NotNull
    private final String windowDays;

    public OrionSelectTimeContinueContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, int i, @NotNull String str8, @NotNull String str9, @NotNull String str10) {
        Intrinsics.checkNotNullParameter(str, "pageDetailName");
        Intrinsics.checkNotNullParameter(str2, "location");
        Intrinsics.checkNotNullParameter(str3, "windowDays");
        Intrinsics.checkNotNullParameter(str4, "searchDate");
        Intrinsics.checkNotNullParameter(str5, "searchTime");
        Intrinsics.checkNotNullParameter(str6, "searchWindow");
        Intrinsics.checkNotNullParameter(str7, "oneSourceId");
        Intrinsics.checkNotNullParameter(str8, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(str9, "flowName");
        Intrinsics.checkNotNullParameter(str10, "productId");
        this.pageDetailName = str;
        this.location = str2;
        this.windowDays = str3;
        this.searchDate = str4;
        this.searchTime = str5;
        this.searchWindow = str6;
        this.oneSourceId = str7;
        this.searchPartySize = i;
        this.status = str8;
        this.flowName = str9;
        this.productId = str10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionSelectTimeContinueContextMap orionSelectTimeContinueContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar("eVar101=:" + orionSelectTimeContinueContextMap.searchTime);
        builder.addConversionVar("eVar104=" + orionSelectTimeContinueContextMap.searchPartySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionSelectTimeContinueContextMap copy$default(OrionSelectTimeContinueContextMap orionSelectTimeContinueContextMap, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionSelectTimeContinueContextMap.pageDetailName;
        }
        if ((i2 & 2) != 0) {
            str2 = orionSelectTimeContinueContextMap.location;
        }
        if ((i2 & 4) != 0) {
            str3 = orionSelectTimeContinueContextMap.windowDays;
        }
        if ((i2 & 8) != 0) {
            str4 = orionSelectTimeContinueContextMap.searchDate;
        }
        if ((i2 & 16) != 0) {
            str5 = orionSelectTimeContinueContextMap.searchTime;
        }
        if ((i2 & 32) != 0) {
            str6 = orionSelectTimeContinueContextMap.searchWindow;
        }
        if ((i2 & 64) != 0) {
            str7 = orionSelectTimeContinueContextMap.oneSourceId;
        }
        if ((i2 & 128) != 0) {
            i = orionSelectTimeContinueContextMap.searchPartySize;
        }
        if ((i2 & 256) != 0) {
            str8 = orionSelectTimeContinueContextMap.status;
        }
        if ((i2 & 512) != 0) {
            str9 = orionSelectTimeContinueContextMap.flowName;
        }
        if ((i2 & 1024) != 0) {
            str10 = orionSelectTimeContinueContextMap.productId;
        }
        String str11 = str9;
        String str12 = str10;
        int i3 = i;
        String str13 = str8;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return orionSelectTimeContinueContextMap.copy(str, str2, str17, str4, str16, str14, str15, i3, str13, str11, str12);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to("location", this.location), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", this.windowDays), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_SIZE, String.valueOf(this.searchPartySize)), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.searchPartySize, (String) null, new Function1() { // from class: d20.a
            public final Object invoke(Object obj) {
                return OrionSelectTimeContinueContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.status), TuplesKt.to("flow.name", this.flowName)});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWindowDays() {
        return this.windowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSearchPartySize() {
        return this.searchPartySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final OrionSelectTimeContinueContextMap copy(@NotNull String pageDetailName, @NotNull String location, @NotNull String windowDays, @NotNull String searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String oneSourceId, int searchPartySize, @NotNull String status, @NotNull String flowName, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(windowDays, "windowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return new OrionSelectTimeContinueContextMap(pageDetailName, location, windowDays, searchDate, searchTime, searchWindow, oneSourceId, searchPartySize, status, flowName, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeContinueContextMap)) {
            return false;
        }
        OrionSelectTimeContinueContextMap orionSelectTimeContinueContextMap = (OrionSelectTimeContinueContextMap) other;
        return Intrinsics.areEqual(this.pageDetailName, orionSelectTimeContinueContextMap.pageDetailName) && Intrinsics.areEqual(this.location, orionSelectTimeContinueContextMap.location) && Intrinsics.areEqual(this.windowDays, orionSelectTimeContinueContextMap.windowDays) && Intrinsics.areEqual(this.searchDate, orionSelectTimeContinueContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionSelectTimeContinueContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionSelectTimeContinueContextMap.searchWindow) && Intrinsics.areEqual(this.oneSourceId, orionSelectTimeContinueContextMap.oneSourceId) && this.searchPartySize == orionSelectTimeContinueContextMap.searchPartySize && Intrinsics.areEqual(this.status, orionSelectTimeContinueContextMap.status) && Intrinsics.areEqual(this.flowName, orionSelectTimeContinueContextMap.flowName) && Intrinsics.areEqual(this.productId, orionSelectTimeContinueContextMap.productId);
    }

    @NotNull
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    public final int getSearchPartySize() {
        return this.searchPartySize;
    }

    @NotNull
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getWindowDays() {
        return this.windowDays;
    }

    public int hashCode() {
        return (((((((((((((((((((this.pageDetailName.hashCode() * 31) + this.location.hashCode()) * 31) + this.windowDays.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + Integer.hashCode(this.searchPartySize)) * 31) + this.status.hashCode()) * 31) + this.flowName.hashCode()) * 31) + this.productId.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeContinueContextMap(pageDetailName=" + this.pageDetailName + ", location=" + this.location + ", windowDays=" + this.windowDays + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", oneSourceId=" + this.oneSourceId + ", searchPartySize=" + this.searchPartySize + ", status=" + this.status + ", flowName=" + this.flowName + ", productId=" + this.productId + ")";
    }
}
