package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.user.User;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/session/ServiceUserResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.USER, "Lcom/disney/id/android/core/user/User;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/core/user/User;Lcom/disney/id/android/error/InternalSDKError;)V", "getUser", "()Lcom/disney/id/android/core/user/User;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ServiceUserResult {
    public static final int $stable = 8;

    @Nullable
    private final InternalSDKError error;

    @Nullable
    private final User user;

    public ServiceUserResult(@Nullable User user, @Nullable InternalSDKError internalSDKError) {
        this.user = user;
        this.error = internalSDKError;
    }

    public static /* synthetic */ ServiceUserResult copy$default(ServiceUserResult serviceUserResult, User user, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            user = serviceUserResult.user;
        }
        if ((i & 2) != 0) {
            internalSDKError = serviceUserResult.error;
        }
        return serviceUserResult.copy(user, internalSDKError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final ServiceUserResult copy(@Nullable User user, @Nullable InternalSDKError error) {
        return new ServiceUserResult(user, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceUserResult)) {
            return false;
        }
        ServiceUserResult serviceUserResult = (ServiceUserResult) other;
        return Intrinsics.areEqual(this.user, serviceUserResult.user) && Intrinsics.areEqual(this.error, serviceUserResult.error);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        User user = this.user;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ServiceUserResult(user=" + this.user + ", error=" + this.error + ")";
    }

    public /* synthetic */ ServiceUserResult(User user, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(user, (i & 2) != 0 ? null : internalSDKError);
    }
}
