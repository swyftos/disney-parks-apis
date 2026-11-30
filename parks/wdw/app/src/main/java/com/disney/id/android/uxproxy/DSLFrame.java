package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/uxproxy/DSLFrame;", C4Constants.LogDomain.DEFAULT, "flowDSL", C4Constants.LogDomain.DEFAULT, "canGoBack", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.DEPTH_KEY, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ZI)V", "getFlowDSL", "()Ljava/lang/String;", "getCanGoBack", "()Z", "getDepth", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DSLFrame {
    public static final int $stable = 0;
    private final boolean canGoBack;
    private final int depth;

    @NotNull
    private final String flowDSL;

    public DSLFrame(@NotNull String str, boolean z, int i) {
        Intrinsics.checkNotNullParameter(str, "flowDSL");
        this.flowDSL = str;
        this.canGoBack = z;
        this.depth = i;
    }

    public static /* synthetic */ DSLFrame copy$default(DSLFrame dSLFrame, String str, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dSLFrame.flowDSL;
        }
        if ((i2 & 2) != 0) {
            z = dSLFrame.canGoBack;
        }
        if ((i2 & 4) != 0) {
            i = dSLFrame.depth;
        }
        return dSLFrame.copy(str, z, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlowDSL() {
        return this.flowDSL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    @NotNull
    public final DSLFrame copy(@NotNull String flowDSL, boolean canGoBack, int depth) {
        Intrinsics.checkNotNullParameter(flowDSL, "flowDSL");
        return new DSLFrame(flowDSL, canGoBack, depth);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DSLFrame)) {
            return false;
        }
        DSLFrame dSLFrame = (DSLFrame) other;
        return Intrinsics.areEqual(this.flowDSL, dSLFrame.flowDSL) && this.canGoBack == dSLFrame.canGoBack && this.depth == dSLFrame.depth;
    }

    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    public final int getDepth() {
        return this.depth;
    }

    @NotNull
    public final String getFlowDSL() {
        return this.flowDSL;
    }

    public int hashCode() {
        return (((this.flowDSL.hashCode() * 31) + Boolean.hashCode(this.canGoBack)) * 31) + Integer.hashCode(this.depth);
    }

    @NotNull
    public String toString() {
        return "DSLFrame(flowDSL=" + this.flowDSL + ", canGoBack=" + this.canGoBack + ", depth=" + this.depth + ")";
    }
}
