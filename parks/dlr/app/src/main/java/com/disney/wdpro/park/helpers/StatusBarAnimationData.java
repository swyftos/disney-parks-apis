package com.disney.wdpro.park.helpers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.helpers.q, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/helpers/q;", "", "", "backgroundColor", "", "statusBarVisibility", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "I", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StatusBarAnimationData {
    public static final int $stable = 0;

    @NotNull
    private final String backgroundColor;
    private final int statusBarVisibility;

    public StatusBarAnimationData(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "backgroundColor");
        this.backgroundColor = str;
        this.statusBarVisibility = i;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getStatusBarVisibility() {
        return this.statusBarVisibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusBarAnimationData)) {
            return false;
        }
        StatusBarAnimationData statusBarAnimationData = (StatusBarAnimationData) other;
        return Intrinsics.areEqual(this.backgroundColor, statusBarAnimationData.backgroundColor) && this.statusBarVisibility == statusBarAnimationData.statusBarVisibility;
    }

    public int hashCode() {
        return (this.backgroundColor.hashCode() * 31) + Integer.hashCode(this.statusBarVisibility);
    }

    @NotNull
    public String toString() {
        return "StatusBarAnimationData(backgroundColor=" + this.backgroundColor + ", statusBarVisibility=" + this.statusBarVisibility + ")";
    }
}
