package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/token/RefreshTokenErrorResponseVariant;", C4Constants.LogDomain.DEFAULT, "error", "Lcom/disney/id/android/core/token/ErrorsResponseVariant;", "<init>", "(Lcom/disney/id/android/core/token/ErrorsResponseVariant;)V", "getError", "()Lcom/disney/id/android/core/token/ErrorsResponseVariant;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RefreshTokenErrorResponseVariant {
    public static final int $stable = 8;

    @SerializedName("error")
    @Nullable
    private final ErrorsResponseVariant error;

    public RefreshTokenErrorResponseVariant(@Nullable ErrorsResponseVariant errorsResponseVariant) {
        this.error = errorsResponseVariant;
    }

    public static /* synthetic */ RefreshTokenErrorResponseVariant copy$default(RefreshTokenErrorResponseVariant refreshTokenErrorResponseVariant, ErrorsResponseVariant errorsResponseVariant, int i, Object obj) {
        if ((i & 1) != 0) {
            errorsResponseVariant = refreshTokenErrorResponseVariant.error;
        }
        return refreshTokenErrorResponseVariant.copy(errorsResponseVariant);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorsResponseVariant getError() {
        return this.error;
    }

    @NotNull
    public final RefreshTokenErrorResponseVariant copy(@Nullable ErrorsResponseVariant error) {
        return new RefreshTokenErrorResponseVariant(error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RefreshTokenErrorResponseVariant) && Intrinsics.areEqual(this.error, ((RefreshTokenErrorResponseVariant) other).error);
    }

    @Nullable
    public final ErrorsResponseVariant getError() {
        return this.error;
    }

    public int hashCode() {
        ErrorsResponseVariant errorsResponseVariant = this.error;
        if (errorsResponseVariant == null) {
            return 0;
        }
        return errorsResponseVariant.hashCode();
    }

    @NotNull
    public String toString() {
        return "RefreshTokenErrorResponseVariant(error=" + this.error + ")";
    }
}
