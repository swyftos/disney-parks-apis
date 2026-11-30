package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/GuestResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;", UXProxyConstants.FlowControl.ACCOUNT_CREATED_KEY, C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/guest/Guest;Z)V", "getGuest", "()Lcom/disney/id/android/core/guest/Guest;", "getAccountCreated", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GuestResult {
    public static final int $stable = 8;

    @SerializedName(UXProxyConstants.FlowControl.ACCOUNT_CREATED_KEY)
    private final boolean accountCreated;

    @SerializedName(IdentityBridge.GUEST)
    @NotNull
    private final Guest guest;

    public GuestResult(@NotNull Guest guest, boolean z) {
        Intrinsics.checkNotNullParameter(guest, IdentityBridge.GUEST);
        this.guest = guest;
        this.accountCreated = z;
    }

    public static /* synthetic */ GuestResult copy$default(GuestResult guestResult, Guest guest, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = guestResult.guest;
        }
        if ((i & 2) != 0) {
            z = guestResult.accountCreated;
        }
        return guestResult.copy(guest, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getGuest() {
        return this.guest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAccountCreated() {
        return this.accountCreated;
    }

    @NotNull
    public final GuestResult copy(@NotNull Guest guest, boolean accountCreated) {
        Intrinsics.checkNotNullParameter(guest, IdentityBridge.GUEST);
        return new GuestResult(guest, accountCreated);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestResult)) {
            return false;
        }
        GuestResult guestResult = (GuestResult) other;
        return Intrinsics.areEqual(this.guest, guestResult.guest) && this.accountCreated == guestResult.accountCreated;
    }

    public final boolean getAccountCreated() {
        return this.accountCreated;
    }

    @NotNull
    public final Guest getGuest() {
        return this.guest;
    }

    public int hashCode() {
        return (this.guest.hashCode() * 31) + Boolean.hashCode(this.accountCreated);
    }

    @NotNull
    public String toString() {
        return "GuestResult(guest=" + this.guest + ", accountCreated=" + this.accountCreated + ")";
    }
}
