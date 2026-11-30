package com.disney.wdpro.ma.orion.ui.select_time.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeScreenLoadContextMap;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\tHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeScreenLoadContextMap;", "", "pageDetailName", "", "location", "windowDays", "searchDate", "store", "searchPartySize", "", "searchResults", OrionCommonAnalyticsConstants.KEY_STATUS, "flowName", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageDetailName", "()Ljava/lang/String;", "getLocation", "getWindowDays", "getSearchDate", "getStore", "getSearchPartySize", "()I", "getSearchResults", "getStatus", "getFlowName", "getProductId", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTimeScreenLoadContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String flowName;

    @NotNull
    private final String location;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchDate;
    private final int searchPartySize;

    @NotNull
    private final String searchResults;

    @NotNull
    private final String status;

    @NotNull
    private final String store;

    @NotNull
    private final String windowDays;

    public OrionSelectTimeScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(str, "pageDetailName");
        Intrinsics.checkNotNullParameter(str2, "location");
        Intrinsics.checkNotNullParameter(str3, "windowDays");
        Intrinsics.checkNotNullParameter(str4, "searchDate");
        Intrinsics.checkNotNullParameter(str5, "store");
        Intrinsics.checkNotNullParameter(str6, "searchResults");
        Intrinsics.checkNotNullParameter(str7, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(str8, "flowName");
        Intrinsics.checkNotNullParameter(str9, "productId");
        this.pageDetailName = str;
        this.location = str2;
        this.windowDays = str3;
        this.searchDate = str4;
        this.store = str5;
        this.searchPartySize = i;
        this.searchResults = str6;
        this.status = str7;
        this.flowName = str8;
        this.productId = str9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionSelectTimeScreenLoadContextMap orionSelectTimeScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar("eVar104=" + orionSelectTimeScreenLoadContextMap.searchPartySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionSelectTimeScreenLoadContextMap copy$default(OrionSelectTimeScreenLoadContextMap orionSelectTimeScreenLoadContextMap, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionSelectTimeScreenLoadContextMap.pageDetailName;
        }
        if ((i2 & 2) != 0) {
            str2 = orionSelectTimeScreenLoadContextMap.location;
        }
        if ((i2 & 4) != 0) {
            str3 = orionSelectTimeScreenLoadContextMap.windowDays;
        }
        if ((i2 & 8) != 0) {
            str4 = orionSelectTimeScreenLoadContextMap.searchDate;
        }
        if ((i2 & 16) != 0) {
            str5 = orionSelectTimeScreenLoadContextMap.store;
        }
        if ((i2 & 32) != 0) {
            i = orionSelectTimeScreenLoadContextMap.searchPartySize;
        }
        if ((i2 & 64) != 0) {
            str6 = orionSelectTimeScreenLoadContextMap.searchResults;
        }
        if ((i2 & 128) != 0) {
            str7 = orionSelectTimeScreenLoadContextMap.status;
        }
        if ((i2 & 256) != 0) {
            str8 = orionSelectTimeScreenLoadContextMap.flowName;
        }
        if ((i2 & 512) != 0) {
            str9 = orionSelectTimeScreenLoadContextMap.productId;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        int i3 = i;
        return orionSelectTimeScreenLoadContextMap.copy(str, str2, str3, str4, str14, i3, str12, str13, str10, str11);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to("location", this.location), TuplesKt.to("search.windowdays", this.windowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_SIZE, String.valueOf(this.searchPartySize)), TuplesKt.to("search.results", this.searchResults), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.status), TuplesKt.to("flow.name", this.flowName), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.searchPartySize, (String) null, new Function1() { // from class: d20.b
            public final Object invoke(Object obj) {
                return OrionSelectTimeScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString())});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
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
    public final String getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSearchPartySize() {
        return this.searchPartySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    @NotNull
    public final OrionSelectTimeScreenLoadContextMap copy(@NotNull String pageDetailName, @NotNull String location, @NotNull String windowDays, @NotNull String searchDate, @NotNull String store, int searchPartySize, @NotNull String searchResults, @NotNull String status, @NotNull String flowName, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(windowDays, "windowDays");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        return new OrionSelectTimeScreenLoadContextMap(pageDetailName, location, windowDays, searchDate, store, searchPartySize, searchResults, status, flowName, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeScreenLoadContextMap)) {
            return false;
        }
        OrionSelectTimeScreenLoadContextMap orionSelectTimeScreenLoadContextMap = (OrionSelectTimeScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.pageDetailName, orionSelectTimeScreenLoadContextMap.pageDetailName) && Intrinsics.areEqual(this.location, orionSelectTimeScreenLoadContextMap.location) && Intrinsics.areEqual(this.windowDays, orionSelectTimeScreenLoadContextMap.windowDays) && Intrinsics.areEqual(this.searchDate, orionSelectTimeScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.store, orionSelectTimeScreenLoadContextMap.store) && this.searchPartySize == orionSelectTimeScreenLoadContextMap.searchPartySize && Intrinsics.areEqual(this.searchResults, orionSelectTimeScreenLoadContextMap.searchResults) && Intrinsics.areEqual(this.status, orionSelectTimeScreenLoadContextMap.status) && Intrinsics.areEqual(this.flowName, orionSelectTimeScreenLoadContextMap.flowName) && Intrinsics.areEqual(this.productId, orionSelectTimeScreenLoadContextMap.productId);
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
    public final String getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getStore() {
        return this.store;
    }

    @NotNull
    public final String getWindowDays() {
        return this.windowDays;
    }

    public int hashCode() {
        return (((((((((((((((((this.pageDetailName.hashCode() * 31) + this.location.hashCode()) * 31) + this.windowDays.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.store.hashCode()) * 31) + Integer.hashCode(this.searchPartySize)) * 31) + this.searchResults.hashCode()) * 31) + this.status.hashCode()) * 31) + this.flowName.hashCode()) * 31) + this.productId.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeScreenLoadContextMap(pageDetailName=" + this.pageDetailName + ", location=" + this.location + ", windowDays=" + this.windowDays + ", searchDate=" + this.searchDate + ", store=" + this.store + ", searchPartySize=" + this.searchPartySize + ", searchResults=" + this.searchResults + ", status=" + this.status + ", flowName=" + this.flowName + ", productId=" + this.productId + ")";
    }
}
