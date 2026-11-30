package com.disney.wdpro.profile_ui.identity.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityDisplayName;", "", "moderationStatusDate", "", "proposedDisplayName", "proposedStatus", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModerationStatusDate", "()Ljava/lang/String;", "getProposedDisplayName", "getProposedStatus", "getDisplayName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityDisplayName {

    @Nullable
    private final String displayName;

    @Nullable
    private final String moderationStatusDate;

    @Nullable
    private final String proposedDisplayName;

    @Nullable
    private final String proposedStatus;

    public IdentityDisplayName(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.moderationStatusDate = str;
        this.proposedDisplayName = str2;
        this.proposedStatus = str3;
        this.displayName = str4;
    }

    public static /* synthetic */ IdentityDisplayName copy$default(IdentityDisplayName identityDisplayName, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityDisplayName.moderationStatusDate;
        }
        if ((i & 2) != 0) {
            str2 = identityDisplayName.proposedDisplayName;
        }
        if ((i & 4) != 0) {
            str3 = identityDisplayName.proposedStatus;
        }
        if ((i & 8) != 0) {
            str4 = identityDisplayName.displayName;
        }
        return identityDisplayName.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModerationStatusDate() {
        return this.moderationStatusDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProposedStatus() {
        return this.proposedStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final IdentityDisplayName copy(@Nullable String moderationStatusDate, @Nullable String proposedDisplayName, @Nullable String proposedStatus, @Nullable String displayName) {
        return new IdentityDisplayName(moderationStatusDate, proposedDisplayName, proposedStatus, displayName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityDisplayName)) {
            return false;
        }
        IdentityDisplayName identityDisplayName = (IdentityDisplayName) other;
        return Intrinsics.areEqual(this.moderationStatusDate, identityDisplayName.moderationStatusDate) && Intrinsics.areEqual(this.proposedDisplayName, identityDisplayName.proposedDisplayName) && Intrinsics.areEqual(this.proposedStatus, identityDisplayName.proposedStatus) && Intrinsics.areEqual(this.displayName, identityDisplayName.displayName);
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getModerationStatusDate() {
        return this.moderationStatusDate;
    }

    @Nullable
    public final String getProposedDisplayName() {
        return this.proposedDisplayName;
    }

    @Nullable
    public final String getProposedStatus() {
        return this.proposedStatus;
    }

    public int hashCode() {
        String str = this.moderationStatusDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.proposedDisplayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.proposedStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityDisplayName(moderationStatusDate=" + this.moderationStatusDate + ", proposedDisplayName=" + this.proposedDisplayName + ", proposedStatus=" + this.proposedStatus + ", displayName=" + this.displayName + ")";
    }
}
