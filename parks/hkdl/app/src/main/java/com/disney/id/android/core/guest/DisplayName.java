package com.disney.id.android.core.guest;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/core/guest/DisplayName;", "", "namespace", "", "displayName", "proposedDisplayName", "proposedStatus", "moderationStatusDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNamespace", "()Ljava/lang/String;", "getDisplayName", "getProposedDisplayName", "getProposedStatus", "getModerationStatusDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DisplayName {
    public static final int $stable = 0;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("moderationStatusDate")
    private final String moderationStatusDate;

    @SerializedName("namespace")
    private final String namespace;

    @SerializedName("proposedDisplayName")
    private final String proposedDisplayName;

    @SerializedName("proposedStatus")
    private final String proposedStatus;

    public DisplayName(String str, String str2, String str3, String str4, String str5) {
        this.namespace = str;
        this.displayName = str2;
        this.proposedDisplayName = str3;
        this.proposedStatus = str4;
        this.moderationStatusDate = str5;
    }

    public static /* synthetic */ DisplayName copy$default(DisplayName displayName, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = displayName.namespace;
        }
        if ((i & 2) != 0) {
            str2 = displayName.displayName;
        }
        if ((i & 4) != 0) {
            str3 = displayName.proposedDisplayName;
        }
        if ((i & 8) != 0) {
            str4 = displayName.proposedStatus;
        }
        if ((i & 16) != 0) {
            str5 = displayName.moderationStatusDate;
        }
        String str6 = str5;
        String str7 = str3;
        return displayName.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNamespace() {
        return this.namespace;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProposedStatus() {
        return this.proposedStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModerationStatusDate() {
        return this.moderationStatusDate;
    }

    public final DisplayName copy(String namespace, String displayName, String proposedDisplayName, String proposedStatus, String moderationStatusDate) {
        return new DisplayName(namespace, displayName, proposedDisplayName, proposedStatus, moderationStatusDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayName)) {
            return false;
        }
        DisplayName displayName = (DisplayName) other;
        return Intrinsics.areEqual(this.namespace, displayName.namespace) && Intrinsics.areEqual(this.displayName, displayName.displayName) && Intrinsics.areEqual(this.proposedDisplayName, displayName.proposedDisplayName) && Intrinsics.areEqual(this.proposedStatus, displayName.proposedStatus) && Intrinsics.areEqual(this.moderationStatusDate, displayName.moderationStatusDate);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getModerationStatusDate() {
        return this.moderationStatusDate;
    }

    public final String getNamespace() {
        return this.namespace;
    }

    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    public final String getProposedStatus() {
        return this.proposedStatus;
    }

    public int hashCode() {
        String str = this.namespace;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.proposedDisplayName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.proposedStatus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.moderationStatusDate;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "DisplayName(namespace=" + this.namespace + ", displayName=" + this.displayName + ", proposedDisplayName=" + this.proposedDisplayName + ", proposedStatus=" + this.proposedStatus + ", moderationStatusDate=" + this.moderationStatusDate + ")";
    }
}
