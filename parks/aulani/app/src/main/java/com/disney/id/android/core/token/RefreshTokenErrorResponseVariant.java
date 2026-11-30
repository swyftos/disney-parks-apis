package com.disney.id.android.core.token;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RefreshTokenErrorHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/token/RefreshTokenErrorResponseVariant;", "", "error", "Lcom/disney/id/android/core/token/ErrorsResponseVariant;", "<init>", "(Lcom/disney/id/android/core/token/ErrorsResponseVariant;)V", "getError", "()Lcom/disney/id/android/core/token/ErrorsResponseVariant;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class RefreshTokenErrorResponseVariant {
    public static final int $stable = 8;
    private final ErrorsResponseVariant error;

    public static /* synthetic */ RefreshTokenErrorResponseVariant copy$default(RefreshTokenErrorResponseVariant refreshTokenErrorResponseVariant, ErrorsResponseVariant errorsResponseVariant, int i, Object obj) {
        if ((i & 1) != 0) {
            errorsResponseVariant = refreshTokenErrorResponseVariant.error;
        }
        return refreshTokenErrorResponseVariant.copy(errorsResponseVariant);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorsResponseVariant getError() {
        return this.error;
    }

    public final RefreshTokenErrorResponseVariant copy(ErrorsResponseVariant error) {
        return new RefreshTokenErrorResponseVariant(error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RefreshTokenErrorResponseVariant) && Intrinsics.areEqual(this.error, ((RefreshTokenErrorResponseVariant) other).error);
    }

    public int hashCode() {
        ErrorsResponseVariant errorsResponseVariant = this.error;
        if (errorsResponseVariant == null) {
            return 0;
        }
        return errorsResponseVariant.hashCode();
    }

    public String toString() {
        return "RefreshTokenErrorResponseVariant(error=" + this.error + ")";
    }

    public RefreshTokenErrorResponseVariant(ErrorsResponseVariant errorsResponseVariant) {
        this.error = errorsResponseVariant;
    }

    public final ErrorsResponseVariant getError() {
        return this.error;
    }
}
