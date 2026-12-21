package com.disney.id.android;

import androidx.annotation.Keep;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/DisplayName;", "", "displayName", "", "proposedDisplayName", "proposedStatus", "moderatedStatusDate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getModeratedStatusDate", "getProposedDisplayName", "getProposedStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class DisplayName {
    private final String displayName;
    private final String moderatedStatusDate;
    private final String proposedDisplayName;
    private final String proposedStatus;

    public DisplayName(String str, String str2, String str3, String str4) {
        this.displayName = str;
        this.proposedDisplayName = str2;
        this.proposedStatus = str3;
        this.moderatedStatusDate = str4;
    }

    public static /* synthetic */ DisplayName copy$default(DisplayName displayName, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = displayName.displayName;
        }
        if ((i10 & 2) != 0) {
            str2 = displayName.proposedDisplayName;
        }
        if ((i10 & 4) != 0) {
            str3 = displayName.proposedStatus;
        }
        if ((i10 & 8) != 0) {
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
        return C4448t.a(this.displayName, displayName.displayName) && C4448t.a(this.proposedDisplayName, displayName.proposedDisplayName) && C4448t.a(this.proposedStatus, displayName.proposedStatus) && C4448t.a(this.moderatedStatusDate, displayName.moderatedStatusDate);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getModeratedStatusDate() {
        return this.moderatedStatusDate;
    }

    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    public final String getProposedStatus() {
        return this.proposedStatus;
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
}
