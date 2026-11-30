package com.disney.wdpro.facility.model;

import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001a\b\u0003\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006\u0012\u001a\b\u0003\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006HÆ\u0003J\u001b\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006HÆ\u0003JY\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001a\b\u0003\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00062\u001a\b\u0003\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR#\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facility/model/FeatureMenuAnalytics;", "", "action", "", ResortDetailFragment.LOAD_STATE_METHOD, "data", "", "dataContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getAction", "()Ljava/lang/String;", "getLoadState", "getData", "()Ljava/util/Map;", "getDataContext", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FeatureMenuAnalytics {

    @Nullable
    private final String action;

    @Nullable
    private final Map<String, String> data;

    @Nullable
    private final Map<String, String> dataContext;

    @Nullable
    private final String loadState;

    public FeatureMenuAnalytics(@JsonProperty("moreTabBarAction") @Nullable String str, @JsonProperty("moreScreenPageLoadState") @Nullable String str2, @JsonProperty("moreTabBarActionContextData") @Nullable Map<String, String> map, @JsonProperty("moreScreenPageLoadContextData") @Nullable Map<String, String> map2) {
        this.action = str;
        this.loadState = str2;
        this.data = map;
        this.dataContext = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeatureMenuAnalytics copy$default(FeatureMenuAnalytics featureMenuAnalytics, String str, String str2, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = featureMenuAnalytics.action;
        }
        if ((i & 2) != 0) {
            str2 = featureMenuAnalytics.loadState;
        }
        if ((i & 4) != 0) {
            map = featureMenuAnalytics.data;
        }
        if ((i & 8) != 0) {
            map2 = featureMenuAnalytics.dataContext;
        }
        return featureMenuAnalytics.copy(str, str2, map, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoadState() {
        return this.loadState;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.data;
    }

    @Nullable
    public final Map<String, String> component4() {
        return this.dataContext;
    }

    @NotNull
    public final FeatureMenuAnalytics copy(@JsonProperty("moreTabBarAction") @Nullable String action, @JsonProperty("moreScreenPageLoadState") @Nullable String loadState, @JsonProperty("moreTabBarActionContextData") @Nullable Map<String, String> data, @JsonProperty("moreScreenPageLoadContextData") @Nullable Map<String, String> dataContext) {
        return new FeatureMenuAnalytics(action, loadState, data, dataContext);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureMenuAnalytics)) {
            return false;
        }
        FeatureMenuAnalytics featureMenuAnalytics = (FeatureMenuAnalytics) other;
        return Intrinsics.areEqual(this.action, featureMenuAnalytics.action) && Intrinsics.areEqual(this.loadState, featureMenuAnalytics.loadState) && Intrinsics.areEqual(this.data, featureMenuAnalytics.data) && Intrinsics.areEqual(this.dataContext, featureMenuAnalytics.dataContext);
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final Map<String, String> getData() {
        return this.data;
    }

    @Nullable
    public final Map<String, String> getDataContext() {
        return this.dataContext;
    }

    @Nullable
    public final String getLoadState() {
        return this.loadState;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadState;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.data;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.dataContext;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FeatureMenuAnalytics(action=" + this.action + ", loadState=" + this.loadState + ", data=" + this.data + ", dataContext=" + this.dataContext + ")";
    }

    public /* synthetic */ FeatureMenuAnalytics(String str, String str2, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? MapsKt.emptyMap() : map2);
    }
}
