package com.disney.wdpro.friendsservices.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;", StringUtils.EMPTY, "profile", "Lcom/disney/wdpro/friendsservices/model/InvitedGuestProfile;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/InvitedGuestProfile;)V", "getProfile", "()Lcom/disney/wdpro/friendsservices/model/InvitedGuestProfile;", "setProfile", "component1", "copy", "equals", StringUtils.EMPTY, "other", "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InvitedManagedGuest {

    @Nullable
    private InvitedGuestProfile profile;

    /* JADX WARN: Illegal instructions before constructor call */
    public InvitedManagedGuest() {
        InvitedGuestProfile invitedGuestProfile = null;
        this(invitedGuestProfile, 1, invitedGuestProfile);
    }

    public static /* synthetic */ InvitedManagedGuest copy$default(InvitedManagedGuest invitedManagedGuest, InvitedGuestProfile invitedGuestProfile, int i, Object obj) {
        if ((i & 1) != 0) {
            invitedGuestProfile = invitedManagedGuest.profile;
        }
        return invitedManagedGuest.copy(invitedGuestProfile);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InvitedGuestProfile getProfile() {
        return this.profile;
    }

    @NotNull
    public final InvitedManagedGuest copy(@Nullable InvitedGuestProfile profile) {
        return new InvitedManagedGuest(profile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InvitedManagedGuest) && Intrinsics.areEqual(this.profile, ((InvitedManagedGuest) other).profile);
    }

    @Nullable
    public final InvitedGuestProfile getProfile() {
        return this.profile;
    }

    public int hashCode() {
        InvitedGuestProfile invitedGuestProfile = this.profile;
        if (invitedGuestProfile == null) {
            return 0;
        }
        return invitedGuestProfile.hashCode();
    }

    public final void setProfile(@Nullable InvitedGuestProfile invitedGuestProfile) {
        this.profile = invitedGuestProfile;
    }

    @NotNull
    public String toString() {
        return "InvitedManagedGuest(profile=" + this.profile + ")";
    }

    public InvitedManagedGuest(@Nullable InvitedGuestProfile invitedGuestProfile) {
        this.profile = invitedGuestProfile;
    }

    public /* synthetic */ InvitedManagedGuest(InvitedGuestProfile invitedGuestProfile, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : invitedGuestProfile);
    }
}
