package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/uxproxy/StepResult;", C4Constants.LogDomain.DEFAULT, "resultData", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "flowDSL", UXProxyConstants.FlowControl.NEXT_KEY, "canGoBack", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Z)V", "getResultData", "()Ljava/util/Map;", "getFlowDSL", "()Ljava/lang/String;", "getNext", "getCanGoBack", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class StepResult {
    public static final int $stable = 8;
    private final boolean canGoBack;

    @Nullable
    private final String flowDSL;

    @Nullable
    private final String next;

    @Nullable
    private final Map<String, Object> resultData;

    public StepResult(@Nullable Map<String, ? extends Object> map, @Nullable String str, @Nullable String str2, boolean z) {
        this.resultData = map;
        this.flowDSL = str;
        this.next = str2;
        this.canGoBack = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StepResult copy$default(StepResult stepResult, Map map, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            map = stepResult.resultData;
        }
        if ((i & 2) != 0) {
            str = stepResult.flowDSL;
        }
        if ((i & 4) != 0) {
            str2 = stepResult.next;
        }
        if ((i & 8) != 0) {
            z = stepResult.canGoBack;
        }
        return stepResult.copy(map, str, str2, z);
    }

    @Nullable
    public final Map<String, Object> component1() {
        return this.resultData;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFlowDSL() {
        return this.flowDSL;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNext() {
        return this.next;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    @NotNull
    public final StepResult copy(@Nullable Map<String, ? extends Object> resultData, @Nullable String flowDSL, @Nullable String next, boolean canGoBack) {
        return new StepResult(resultData, flowDSL, next, canGoBack);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepResult)) {
            return false;
        }
        StepResult stepResult = (StepResult) other;
        return Intrinsics.areEqual(this.resultData, stepResult.resultData) && Intrinsics.areEqual(this.flowDSL, stepResult.flowDSL) && Intrinsics.areEqual(this.next, stepResult.next) && this.canGoBack == stepResult.canGoBack;
    }

    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    @Nullable
    public final String getFlowDSL() {
        return this.flowDSL;
    }

    @Nullable
    public final String getNext() {
        return this.next;
    }

    @Nullable
    public final Map<String, Object> getResultData() {
        return this.resultData;
    }

    public int hashCode() {
        Map<String, Object> map = this.resultData;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.flowDSL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.next;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.canGoBack);
    }

    @NotNull
    public String toString() {
        return "StepResult(resultData=" + this.resultData + ", flowDSL=" + this.flowDSL + ", next=" + this.next + ", canGoBack=" + this.canGoBack + ")";
    }

    public /* synthetic */ StepResult(Map map, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, str, str2, (i & 8) != 0 ? false : z);
    }
}
