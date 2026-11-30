package com.disney.wdpro.facility.flex;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicAnalytics.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003JG\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "", "action", "", "impressionAction", Guest.DATA, "", "swipeAction", "state", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getImpressionAction", "getState", "getSwipeAction", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DynamicAnalytics {
    private final String action;
    private final Map<String, String> data;
    private final String impressionAction;
    private final String state;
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    public final Map<String, String> component3() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwipeAction() {
        return this.swipeAction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final DynamicAnalytics copy(String action, String impressionAction, Map<String, String> data, String swipeAction, String state) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(impressionAction, "impressionAction");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Intrinsics.checkNotNullParameter(swipeAction, "swipeAction");
        Intrinsics.checkNotNullParameter(state, "state");
        return new DynamicAnalytics(action, impressionAction, data, swipeAction, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicAnalytics)) {
            return false;
        }
        DynamicAnalytics dynamicAnalytics = (DynamicAnalytics) other;
        return Intrinsics.areEqual(this.action, dynamicAnalytics.action) && Intrinsics.areEqual(this.impressionAction, dynamicAnalytics.impressionAction) && Intrinsics.areEqual(this.data, dynamicAnalytics.data) && Intrinsics.areEqual(this.swipeAction, dynamicAnalytics.swipeAction) && Intrinsics.areEqual(this.state, dynamicAnalytics.state);
    }

    public int hashCode() {
        return (((((((this.action.hashCode() * 31) + this.impressionAction.hashCode()) * 31) + this.data.hashCode()) * 31) + this.swipeAction.hashCode()) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "DynamicAnalytics(action=" + this.action + ", impressionAction=" + this.impressionAction + ", data=" + this.data + ", swipeAction=" + this.swipeAction + ", state=" + this.state + ')';
    }

    public DynamicAnalytics(String str, String str2, Map<String, String> map, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "action");
        Intrinsics.checkNotNullParameter(str2, "impressionAction");
        Intrinsics.checkNotNullParameter(map, Guest.DATA);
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

    public final String getAction() {
        return this.action;
    }

    public final String getImpressionAction() {
        return this.impressionAction;
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public final String getSwipeAction() {
        return this.swipeAction;
    }

    public final String getState() {
        return this.state;
    }
}
