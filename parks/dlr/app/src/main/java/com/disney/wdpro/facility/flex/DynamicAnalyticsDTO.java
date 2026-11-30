package com.disney.wdpro.facility.flex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0001\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0003\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "", "action", "", "data", "", "impressionAction", "swipeAction", "state", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getImpressionAction", "getSwipeAction", "getState", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DynamicAnalyticsDTO {

    @Nullable
    private final String action;

    @Nullable
    private final Map<String, String> data;

    @Nullable
    private final String impressionAction;

    @Nullable
    private final String state;

    @Nullable
    private final String swipeAction;

    public DynamicAnalyticsDTO(@JsonProperty("action") @Nullable String str, @JsonProperty("data") @Nullable Map<String, String> map, @JsonProperty("impressionAction") @Nullable String str2, @JsonProperty("swipeAction") @Nullable String str3, @JsonProperty("state") @Nullable String str4) {
        this.action = str;
        this.data = map;
        this.impressionAction = str2;
        this.swipeAction = str3;
        this.state = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicAnalyticsDTO copy$default(DynamicAnalyticsDTO dynamicAnalyticsDTO, String str, Map map, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dynamicAnalyticsDTO.action;
        }
        if ((i & 2) != 0) {
            map = dynamicAnalyticsDTO.data;
        }
        if ((i & 4) != 0) {
            str2 = dynamicAnalyticsDTO.impressionAction;
        }
        if ((i & 8) != 0) {
            str3 = dynamicAnalyticsDTO.swipeAction;
        }
        if ((i & 16) != 0) {
            str4 = dynamicAnalyticsDTO.state;
        }
        String str5 = str4;
        String str6 = str2;
        return dynamicAnalyticsDTO.copy(str, map, str6, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwipeAction() {
        return this.swipeAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final DynamicAnalyticsDTO copy(@JsonProperty("action") @Nullable String action, @JsonProperty("data") @Nullable Map<String, String> data, @JsonProperty("impressionAction") @Nullable String impressionAction, @JsonProperty("swipeAction") @Nullable String swipeAction, @JsonProperty("state") @Nullable String state) {
        return new DynamicAnalyticsDTO(action, data, impressionAction, swipeAction, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicAnalyticsDTO)) {
            return false;
        }
        DynamicAnalyticsDTO dynamicAnalyticsDTO = (DynamicAnalyticsDTO) other;
        return Intrinsics.areEqual(this.action, dynamicAnalyticsDTO.action) && Intrinsics.areEqual(this.data, dynamicAnalyticsDTO.data) && Intrinsics.areEqual(this.impressionAction, dynamicAnalyticsDTO.impressionAction) && Intrinsics.areEqual(this.swipeAction, dynamicAnalyticsDTO.swipeAction) && Intrinsics.areEqual(this.state, dynamicAnalyticsDTO.state);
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
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getSwipeAction() {
        return this.swipeAction;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.data;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.impressionAction;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.swipeAction;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.state;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicAnalyticsDTO(action=" + this.action + ", data=" + this.data + ", impressionAction=" + this.impressionAction + ", swipeAction=" + this.swipeAction + ", state=" + this.state + ")";
    }
}
