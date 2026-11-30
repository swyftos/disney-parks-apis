package com.disney.id.android.core.guest;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/core/guest/DisplayName;", "", "displayName", "", "proposedDisplayName", "proposedStatus", "moderatedStatusDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getProposedDisplayName", "getProposedStatus", "getModeratedStatusDate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class DisplayName {
    public static final int $stable = 0;
    private final String displayName;
    private final String moderatedStatusDate;
    private final String proposedDisplayName;
    private final String proposedStatus;

    public static /* synthetic */ DisplayName copy$default(DisplayName displayName, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = displayName.displayName;
        }
        if ((i & 2) != 0) {
            str2 = displayName.proposedDisplayName;
        }
        if ((i & 4) != 0) {
            str3 = displayName.proposedStatus;
        }
        if ((i & 8) != 0) {
            str4 = displayName.moderatedStatusDate;
        }
        return displayName.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProposedStatus() {
        return this.proposedStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModeratedStatusDate() {
        return this.moderatedStatusDate;
    }

    public final DisplayName copy(String displayName, String proposedDisplayName, String proposedStatus, String moderatedStatusDate) {
        return new DisplayName(displayName, proposedDisplayName, proposedStatus, moderatedStatusDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayName)) {
            return false;
        }
        DisplayName displayName = (DisplayName) other;
        return Intrinsics.areEqual(this.displayName, displayName.displayName) && Intrinsics.areEqual(this.proposedDisplayName, displayName.proposedDisplayName) && Intrinsics.areEqual(this.proposedStatus, displayName.proposedStatus) && Intrinsics.areEqual(this.moderatedStatusDate, displayName.moderatedStatusDate);
    }

    public int hashCode() {
        String str = this.displayName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.proposedDisplayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.proposedStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.moderatedStatusDate;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "DisplayName(displayName=" + this.displayName + ", proposedDisplayName=" + this.proposedDisplayName + ", proposedStatus=" + this.proposedStatus + ", moderatedStatusDate=" + this.moderatedStatusDate + ")";
    }

    public DisplayName(String str, String str2, String str3, String str4) {
        this.displayName = str;
        this.proposedDisplayName = str2;
        this.proposedStatus = str3;
        this.moderatedStatusDate = str4;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    public final String getProposedStatus() {
        return this.proposedStatus;
    }

    public final String getModeratedStatusDate() {
        return this.moderatedStatusDate;
    }
}
