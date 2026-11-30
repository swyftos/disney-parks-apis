package com.disney.wdpro.profile_ui.identity.events;

import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/events/IdentityFlowEvent;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "registrationPerformed", "", "guest", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "<init>", "(ZLcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;)V", "getRegistrationPerformed", "()Z", "getGuest", "()Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityFlowEvent extends IdentityEvent {

    @NotNull
    private final IdentityGuest guest;
    private final boolean registrationPerformed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentityFlowEvent(boolean z, @NotNull IdentityGuest identityGuest) {
        super(null);
        Intrinsics.checkNotNullParameter(identityGuest, "guest");
        this.registrationPerformed = z;
        this.guest = identityGuest;
    }

    public static /* synthetic */ IdentityFlowEvent copy$default(IdentityFlowEvent identityFlowEvent, boolean z, IdentityGuest identityGuest, int i, Object obj) {
        if ((i & 1) != 0) {
            z = identityFlowEvent.registrationPerformed;
        }
        if ((i & 2) != 0) {
            identityGuest = identityFlowEvent.guest;
        }
        return identityFlowEvent.copy(z, identityGuest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRegistrationPerformed() {
        return this.registrationPerformed;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IdentityGuest getGuest() {
        return this.guest;
    }

    @NotNull
    public final IdentityFlowEvent copy(boolean registrationPerformed, @NotNull IdentityGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return new IdentityFlowEvent(registrationPerformed, guest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityFlowEvent)) {
            return false;
        }
        IdentityFlowEvent identityFlowEvent = (IdentityFlowEvent) other;
        return this.registrationPerformed == identityFlowEvent.registrationPerformed && Intrinsics.areEqual(this.guest, identityFlowEvent.guest);
    }

    @NotNull
    public final IdentityGuest getGuest() {
        return this.guest;
    }

    public final boolean getRegistrationPerformed() {
        return this.registrationPerformed;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.registrationPerformed) * 31) + this.guest.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityFlowEvent(registrationPerformed=" + this.registrationPerformed + ", guest=" + this.guest + ")";
    }
}
