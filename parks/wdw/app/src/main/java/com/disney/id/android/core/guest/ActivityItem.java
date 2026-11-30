package com.disney.id.android.core.guest;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\rJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/core/guest/ActivityItem;", C4Constants.LogDomain.DEFAULT, "activityCode", C4Constants.LogDomain.DEFAULT, "activityList", "Lcom/disney/id/android/core/guest/Activity;", "<init>", "(Ljava/lang/String;Lcom/disney/id/android/core/guest/Activity;)V", "getActivityCode", "()Ljava/lang/String;", "getActivityList", "()Lcom/disney/id/android/core/guest/Activity;", "copy", "copy$IdentitySDK_release", "component1", "component2", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ActivityItem {
    public static final int $stable = 0;

    @SerializedName("activityCode")
    @Nullable
    private final String activityCode;

    @SerializedName("activityList")
    @Nullable
    private final Activity activityList;

    public ActivityItem(@Nullable String str, @Nullable Activity activity) {
        this.activityCode = str;
        this.activityList = activity;
    }

    public static /* synthetic */ ActivityItem copy$default(ActivityItem activityItem, String str, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activityItem.activityCode;
        }
        if ((i & 2) != 0) {
            activity = activityItem.activityList;
        }
        return activityItem.copy(str, activity);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivityCode() {
        return this.activityCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Activity getActivityList() {
        return this.activityList;
    }

    @NotNull
    public final ActivityItem copy(@Nullable String activityCode, @Nullable Activity activityList) {
        return new ActivityItem(activityCode, activityList);
    }

    @NotNull
    public final ActivityItem copy$IdentitySDK_release() {
        String str = this.activityCode;
        Activity activity = this.activityList;
        return new ActivityItem(str, activity != null ? activity.copy$IdentitySDK_release() : null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityItem)) {
            return false;
        }
        ActivityItem activityItem = (ActivityItem) other;
        return Intrinsics.areEqual(this.activityCode, activityItem.activityCode) && Intrinsics.areEqual(this.activityList, activityItem.activityList);
    }

    @Nullable
    public final String getActivityCode() {
        return this.activityCode;
    }

    @Nullable
    public final Activity getActivityList() {
        return this.activityList;
    }

    public int hashCode() {
        String str = this.activityCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Activity activity = this.activityList;
        return iHashCode + (activity != null ? activity.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityItem(activityCode=" + this.activityCode + ", activityList=" + this.activityList + ")";
    }
}
