package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.consenttoken.ConsentToken;
import com.disney.id.android.error.InternalSDKError;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/session/ConsentTokenResult;", C4Constants.LogDomain.DEFAULT, "consentToken", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/core/consenttoken/ConsentToken;Lcom/disney/id/android/error/InternalSDKError;)V", "getConsentToken", "()Lcom/disney/id/android/core/consenttoken/ConsentToken;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ConsentTokenResult {
    public static final int $stable = 0;

    @SerializedName("consentToken")
    @Nullable
    private final ConsentToken consentToken;

    @SerializedName("error")
    @Nullable
    private final InternalSDKError error;

    public ConsentTokenResult(@Nullable ConsentToken consentToken, @Nullable InternalSDKError internalSDKError) {
        this.consentToken = consentToken;
        this.error = internalSDKError;
    }

    public static /* synthetic */ ConsentTokenResult copy$default(ConsentTokenResult consentTokenResult, ConsentToken consentToken, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            consentToken = consentTokenResult.consentToken;
        }
        if ((i & 2) != 0) {
            internalSDKError = consentTokenResult.error;
        }
        return consentTokenResult.copy(consentToken, internalSDKError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConsentToken getConsentToken() {
        return this.consentToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final ConsentTokenResult copy(@Nullable ConsentToken consentToken, @Nullable InternalSDKError error) {
        return new ConsentTokenResult(consentToken, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentTokenResult)) {
            return false;
        }
        ConsentTokenResult consentTokenResult = (ConsentTokenResult) other;
        return Intrinsics.areEqual(this.consentToken, consentTokenResult.consentToken) && Intrinsics.areEqual(this.error, consentTokenResult.error);
    }

    @Nullable
    public final ConsentToken getConsentToken() {
        return this.consentToken;
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    public int hashCode() {
        ConsentToken consentToken = this.consentToken;
        int iHashCode = (consentToken == null ? 0 : consentToken.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConsentTokenResult(consentToken=" + this.consentToken + ", error=" + this.error + ")";
    }

    public /* synthetic */ ConsentTokenResult(ConsentToken consentToken, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(consentToken, (i & 2) != 0 ? null : internalSDKError);
    }
}
