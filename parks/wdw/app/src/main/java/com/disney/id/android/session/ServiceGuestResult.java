package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.ProfileFieldError;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/session/ServiceGuestResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "fieldErrors", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/error/ProfileFieldError;", "<init>", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/error/InternalSDKError;Ljava/util/List;)V", "getGuest", "()Lcom/disney/id/android/core/guest/Guest;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getFieldErrors", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ServiceGuestResult {
    public static final int $stable = 8;

    @SerializedName("error")
    @Nullable
    private final InternalSDKError error;

    @SerializedName("fieldErrors")
    @NotNull
    private final List<ProfileFieldError> fieldErrors;

    @SerializedName(IdentityBridge.GUEST)
    @Nullable
    private final Guest guest;

    public ServiceGuestResult(@Nullable Guest guest, @Nullable InternalSDKError internalSDKError, @NotNull List<ProfileFieldError> list) {
        Intrinsics.checkNotNullParameter(list, "fieldErrors");
        this.guest = guest;
        this.error = internalSDKError;
        this.fieldErrors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceGuestResult copy$default(ServiceGuestResult serviceGuestResult, Guest guest, InternalSDKError internalSDKError, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = serviceGuestResult.guest;
        }
        if ((i & 2) != 0) {
            internalSDKError = serviceGuestResult.error;
        }
        if ((i & 4) != 0) {
            list = serviceGuestResult.fieldErrors;
        }
        return serviceGuestResult.copy(guest, internalSDKError, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getGuest() {
        return this.guest;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final List<ProfileFieldError> component3() {
        return this.fieldErrors;
    }

    @NotNull
    public final ServiceGuestResult copy(@Nullable Guest guest, @Nullable InternalSDKError error, @NotNull List<ProfileFieldError> fieldErrors) {
        Intrinsics.checkNotNullParameter(fieldErrors, "fieldErrors");
        return new ServiceGuestResult(guest, error, fieldErrors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceGuestResult)) {
            return false;
        }
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) other;
        return Intrinsics.areEqual(this.guest, serviceGuestResult.guest) && Intrinsics.areEqual(this.error, serviceGuestResult.error) && Intrinsics.areEqual(this.fieldErrors, serviceGuestResult.fieldErrors);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final List<ProfileFieldError> getFieldErrors() {
        return this.fieldErrors;
    }

    @Nullable
    public final Guest getGuest() {
        return this.guest;
    }

    public int hashCode() {
        Guest guest = this.guest;
        int iHashCode = (guest == null ? 0 : guest.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return ((iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0)) * 31) + this.fieldErrors.hashCode();
    }

    @NotNull
    public String toString() {
        return "ServiceGuestResult(guest=" + this.guest + ", error=" + this.error + ", fieldErrors=" + this.fieldErrors + ")";
    }

    public /* synthetic */ ServiceGuestResult(Guest guest, InternalSDKError internalSDKError, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(guest, (i & 2) != 0 ? null : internalSDKError, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
