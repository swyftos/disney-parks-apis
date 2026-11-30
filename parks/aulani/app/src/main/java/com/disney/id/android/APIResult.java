package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.error.IdentitySDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Identity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/APIResult;", "T", "", "value", "error", "Lcom/disney/id/android/error/IdentitySDKError;", "<init>", "(Ljava/lang/Object;Lcom/disney/id/android/error/IdentitySDKError;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getError", "()Lcom/disney/id/android/error/IdentitySDKError;", "component1", "component2", "copy", "(Ljava/lang/Object;Lcom/disney/id/android/error/IdentitySDKError;)Lcom/disney/id/android/APIResult;", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class APIResult<T> {
    public static final int $stable = 8;
    private final IdentitySDKError error;
    private final T value;

    /* JADX WARN: Illegal instructions before constructor call */
    public APIResult() {
        IdentitySDKError identitySDKError = null;
        this(identitySDKError, identitySDKError, 3, identitySDKError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ APIResult copy$default(APIResult aPIResult, Object obj, IdentitySDKError identitySDKError, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = aPIResult.value;
        }
        if ((i & 2) != 0) {
            identitySDKError = aPIResult.error;
        }
        return aPIResult.copy(obj, identitySDKError);
    }

    public final T component1() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IdentitySDKError getError() {
        return this.error;
    }

    public final APIResult<T> copy(T value, IdentitySDKError error) {
        return new APIResult<>(value, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIResult)) {
            return false;
        }
        APIResult aPIResult = (APIResult) other;
        return Intrinsics.areEqual(this.value, aPIResult.value) && Intrinsics.areEqual(this.error, aPIResult.error);
    }

    public int hashCode() {
        T t = this.value;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        IdentitySDKError identitySDKError = this.error;
        return iHashCode + (identitySDKError != null ? identitySDKError.hashCode() : 0);
    }

    public String toString() {
        return "APIResult(value=" + this.value + ", error=" + this.error + ")";
    }

    public APIResult(T t, IdentitySDKError identitySDKError) {
        this.value = t;
        this.error = identitySDKError;
    }

    public /* synthetic */ APIResult(Object obj, IdentitySDKError identitySDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : identitySDKError);
    }

    public final T getValue() {
        return this.value;
    }

    public final IdentitySDKError getError() {
        return this.error;
    }
}
