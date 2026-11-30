package com.disney.id.android.core.guest;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u000fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/core/guest/Activity;", C4Constants.LogDomain.DEFAULT, "dateRequested", C4Constants.LogDomain.DEFAULT, "activityPermissionGuid", "approvalStatus", "swid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDateRequested", "()Ljava/lang/String;", "getActivityPermissionGuid", "getApprovalStatus", "getSwid", "copy", "copy$IdentitySDK_release", "component1", "component2", "component3", "component4", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Activity {
    public static final int $stable = 0;

    @SerializedName("activityPermissionGuid")
    @Nullable
    private final String activityPermissionGuid;

    @SerializedName("approvalStatus")
    @Nullable
    private final String approvalStatus;

    @SerializedName("dateRequested")
    @Nullable
    private final String dateRequested;

    @SerializedName("swid")
    @Nullable
    private final String swid;

    public Activity(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.dateRequested = str;
        this.activityPermissionGuid = str2;
        this.approvalStatus = str3;
        this.swid = str4;
    }

    public static /* synthetic */ Activity copy$default(Activity activity, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activity.dateRequested;
        }
        if ((i & 2) != 0) {
            str2 = activity.activityPermissionGuid;
        }
        if ((i & 4) != 0) {
            str3 = activity.approvalStatus;
        }
        if ((i & 8) != 0) {
            str4 = activity.swid;
        }
        return activity.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDateRequested() {
        return this.dateRequested;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivityPermissionGuid() {
        return this.activityPermissionGuid;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApprovalStatus() {
        return this.approvalStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    public final Activity copy(@Nullable String dateRequested, @Nullable String activityPermissionGuid, @Nullable String approvalStatus, @Nullable String swid) {
        return new Activity(dateRequested, activityPermissionGuid, approvalStatus, swid);
    }

    @NotNull
    public final Activity copy$IdentitySDK_release() {
        return new Activity(this.dateRequested, this.activityPermissionGuid, this.approvalStatus, this.swid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) other;
        return Intrinsics.areEqual(this.dateRequested, activity.dateRequested) && Intrinsics.areEqual(this.activityPermissionGuid, activity.activityPermissionGuid) && Intrinsics.areEqual(this.approvalStatus, activity.approvalStatus) && Intrinsics.areEqual(this.swid, activity.swid);
    }

    @Nullable
    public final String getActivityPermissionGuid() {
        return this.activityPermissionGuid;
    }

    @Nullable
    public final String getApprovalStatus() {
        return this.approvalStatus;
    }

    @Nullable
    public final String getDateRequested() {
        return this.dateRequested;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        String str = this.dateRequested;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activityPermissionGuid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.approvalStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.swid;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Activity(dateRequested=" + this.dateRequested + ", activityPermissionGuid=" + this.activityPermissionGuid + ", approvalStatus=" + this.approvalStatus + ", swid=" + this.swid + ")";
    }
}
