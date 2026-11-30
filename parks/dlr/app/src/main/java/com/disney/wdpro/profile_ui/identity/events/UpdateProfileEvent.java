package com.disney.wdpro.profile_ui.identity.events;

import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/events/UpdateProfileEvent;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "guest", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;)V", "getGuest", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateProfileEvent extends IdentityEvent {

    @NotNull
    private final IdentityGuest guest;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateProfileEvent(@NotNull IdentityGuest identityGuest) {
        super(null);
        Intrinsics.checkNotNullParameter(identityGuest, "guest");
        this.guest = identityGuest;
    }

    public static /* synthetic */ UpdateProfileEvent copy$default(UpdateProfileEvent updateProfileEvent, IdentityGuest identityGuest, int i, Object obj) {
        if ((i & 1) != 0) {
            identityGuest = updateProfileEvent.guest;
        }
        return updateProfileEvent.copy(identityGuest);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentityGuest getGuest() {
        return this.guest;
    }

    @NotNull
    public final UpdateProfileEvent copy(@NotNull IdentityGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return new UpdateProfileEvent(guest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateProfileEvent) && Intrinsics.areEqual(this.guest, ((UpdateProfileEvent) other).guest);
    }

    @NotNull
    public final IdentityGuest getGuest() {
        return this.guest;
    }

    public int hashCode() {
        return this.guest.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateProfileEvent(guest=" + this.guest + ")";
    }
}
