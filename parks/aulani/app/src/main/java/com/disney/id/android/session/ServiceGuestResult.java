package com.disney.id.android.session;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentitySession.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/session/ServiceGuestResult;", "", "guest", "Lcom/disney/id/android/core/guest/Guest;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/error/InternalSDKError;)V", "getGuest", "()Lcom/disney/id/android/core/guest/Guest;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ServiceGuestResult {
    public static final int $stable = 8;
    private final InternalSDKError error;
    private final Guest guest;

    public static /* synthetic */ ServiceGuestResult copy$default(ServiceGuestResult serviceGuestResult, Guest guest, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = serviceGuestResult.guest;
        }
        if ((i & 2) != 0) {
            internalSDKError = serviceGuestResult.error;
        }
        return serviceGuestResult.copy(guest, internalSDKError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getGuest() {
        return this.guest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    public final ServiceGuestResult copy(Guest guest, InternalSDKError error) {
        return new ServiceGuestResult(guest, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceGuestResult)) {
            return false;
        }
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) other;
        return Intrinsics.areEqual(this.guest, serviceGuestResult.guest) && Intrinsics.areEqual(this.error, serviceGuestResult.error);
    }

    public int hashCode() {
        Guest guest = this.guest;
        int iHashCode = (guest == null ? 0 : guest.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    public String toString() {
        return "ServiceGuestResult(guest=" + this.guest + ", error=" + this.error + ")";
    }

    public ServiceGuestResult(Guest guest, InternalSDKError internalSDKError) {
        this.guest = guest;
        this.error = internalSDKError;
    }

    public /* synthetic */ ServiceGuestResult(Guest guest, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(guest, (i & 2) != 0 ? null : internalSDKError);
    }

    public final InternalSDKError getError() {
        return this.error;
    }

    public final Guest getGuest() {
        return this.guest;
    }
}
