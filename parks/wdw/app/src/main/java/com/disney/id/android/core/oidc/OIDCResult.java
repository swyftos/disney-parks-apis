package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", "token", "Lcom/disney/id/android/core/token/Token;", "session", C4Constants.LogDomain.DEFAULT, "ssoIdToken", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/core/guest/GuestWrapper;Lcom/disney/id/android/core/token/Token;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/error/InternalSDKError;)V", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "getToken", "()Lcom/disney/id/android/core/token/Token;", "getSession", "()Ljava/lang/String;", "getSsoIdToken", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OIDCResult {
    public static final int $stable = 8;

    @Nullable
    private final InternalSDKError error;

    @Nullable
    private final GuestWrapper guest;

    @Nullable
    private final String session;

    @Nullable
    private final String ssoIdToken;

    @Nullable
    private final Token token;

    public OIDCResult() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ OIDCResult copy$default(OIDCResult oIDCResult, GuestWrapper guestWrapper, Token token, String str, String str2, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            guestWrapper = oIDCResult.guest;
        }
        if ((i & 2) != 0) {
            token = oIDCResult.token;
        }
        if ((i & 4) != 0) {
            str = oIDCResult.session;
        }
        if ((i & 8) != 0) {
            str2 = oIDCResult.ssoIdToken;
        }
        if ((i & 16) != 0) {
            internalSDKError = oIDCResult.error;
        }
        InternalSDKError internalSDKError2 = internalSDKError;
        String str3 = str;
        return oIDCResult.copy(guestWrapper, token, str3, str2, internalSDKError2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GuestWrapper getGuest() {
        return this.guest;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Token getToken() {
        return this.token;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSession() {
        return this.session;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSsoIdToken() {
        return this.ssoIdToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final OIDCResult copy(@Nullable GuestWrapper guest, @Nullable Token token, @Nullable String session, @Nullable String ssoIdToken, @Nullable InternalSDKError error) {
        return new OIDCResult(guest, token, session, ssoIdToken, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OIDCResult)) {
            return false;
        }
        OIDCResult oIDCResult = (OIDCResult) other;
        return Intrinsics.areEqual(this.guest, oIDCResult.guest) && Intrinsics.areEqual(this.token, oIDCResult.token) && Intrinsics.areEqual(this.session, oIDCResult.session) && Intrinsics.areEqual(this.ssoIdToken, oIDCResult.ssoIdToken) && Intrinsics.areEqual(this.error, oIDCResult.error);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final GuestWrapper getGuest() {
        return this.guest;
    }

    @Nullable
    public final String getSession() {
        return this.session;
    }

    @Nullable
    public final String getSsoIdToken() {
        return this.ssoIdToken;
    }

    @Nullable
    public final Token getToken() {
        return this.token;
    }

    public int hashCode() {
        GuestWrapper guestWrapper = this.guest;
        int iHashCode = (guestWrapper == null ? 0 : guestWrapper.hashCode()) * 31;
        Token token = this.token;
        int iHashCode2 = (iHashCode + (token == null ? 0 : token.hashCode())) * 31;
        String str = this.session;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ssoIdToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode4 + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OIDCResult(guest=" + this.guest + ", token=" + this.token + ", session=" + this.session + ", ssoIdToken=" + this.ssoIdToken + ", error=" + this.error + ")";
    }

    public OIDCResult(@Nullable GuestWrapper guestWrapper, @Nullable Token token, @Nullable String str, @Nullable String str2, @Nullable InternalSDKError internalSDKError) {
        this.guest = guestWrapper;
        this.token = token;
        this.session = str;
        this.ssoIdToken = str2;
        this.error = internalSDKError;
    }

    public /* synthetic */ OIDCResult(GuestWrapper guestWrapper, Token token, String str, String str2, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : guestWrapper, (i & 2) != 0 ? null : token, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : internalSDKError);
    }
}
