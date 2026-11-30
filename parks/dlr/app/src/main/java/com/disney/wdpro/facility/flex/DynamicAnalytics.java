package com.disney.wdpro.facility.flex;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "", "action", "", "impressionAction", "data", "", "swipeAction", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getImpressionAction", "getData", "()Ljava/util/Map;", "getSwipeAction", "getState", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DynamicAnalytics {

    @NotNull
    private final String action;

    @NotNull
    private final Map<String, String> data;

    @NotNull
    private final String impressionAction;

    @NotNull
    private final String state;

    @NotNull
    private final String swipeAction;

    public DynamicAnalytics() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicAnalytics copy$default(DynamicAnalytics dynamicAnalytics, String str, String str2, Map map, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dynamicAnalytics.action;
        }
        if ((i & 2) != 0) {
            str2 = dynamicAnalytics.impressionAction;
        }
        if ((i & 4) != 0) {
            map = dynamicAnalytics.data;
        }
        if ((i & 8) != 0) {
            str3 = dynamicAnalytics.swipeAction;
        }
        if ((i & 16) != 0) {
            str4 = dynamicAnalytics.state;
        }
        String str5 = str4;
        Map map2 = map;
        return dynamicAnalytics.copy(str, str2, map2, str3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwipeAction() {
        return this.swipeAction;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final DynamicAnalytics copy(@NotNull String action, @NotNull String impressionAction, @NotNull Map<String, String> data, @NotNull String swipeAction, @NotNull String state) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(impressionAction, "impressionAction");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(swipeAction, "swipeAction");
        Intrinsics.checkNotNullParameter(state, "state");
        return new DynamicAnalytics(action, impressionAction, data, swipeAction, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicAnalytics)) {
            return false;
        }
        DynamicAnalytics dynamicAnalytics = (DynamicAnalytics) other;
        return Intrinsics.areEqual(this.action, dynamicAnalytics.action) && Intrinsics.areEqual(this.impressionAction, dynamicAnalytics.impressionAction) && Intrinsics.areEqual(this.data, dynamicAnalytics.data) && Intrinsics.areEqual(this.swipeAction, dynamicAnalytics.swipeAction) && Intrinsics.areEqual(this.state, dynamicAnalytics.state);
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final Map<String, String> getData() {
        return this.data;
    }

    @NotNull
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final String getSwipeAction() {
        return this.swipeAction;
    }

    public int hashCode() {
        return (((((((this.action.hashCode() * 31) + this.impressionAction.hashCode()) * 31) + this.data.hashCode()) * 31) + this.swipeAction.hashCode()) * 31) + this.state.hashCode();
    }

    @NotNull
    public String toString() {
        return "DynamicAnalytics(action=" + this.action + ", impressionAction=" + this.impressionAction + ", data=" + this.data + ", swipeAction=" + this.swipeAction + ", state=" + this.state + ")";
    }

    public DynamicAnalytics(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "action");
        Intrinsics.checkNotNullParameter(str2, "impressionAction");
        Intrinsics.checkNotNullParameter(map, "data");
        Intrinsics.checkNotNullParameter(str3, "swipeAction");
        Intrinsics.checkNotNullParameter(str4, "state");
        this.action = str;
        this.impressionAction = str2;
        this.data = map;
        this.swipeAction = str3;
        this.state = str4;
    }

    public /* synthetic */ DynamicAnalytics(String str, String str2, Map map, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }
}
