package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.GuestWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;", C4Constants.LogDomain.DEFAULT, "interactionToken", C4Constants.LogDomain.DEFAULT, "ssoIdToken", "codeVerifier", "redirectUri", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/guest/GuestWrapper;)V", "getInteractionToken", "()Ljava/lang/String;", "getSsoIdToken", "getCodeVerifier", "getRedirectUri", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PendingOIDCCompletion {
    public static final int $stable = 8;

    @NotNull
    private final String codeVerifier;

    @Nullable
    private final GuestWrapper guest;

    @NotNull
    private final String interactionToken;

    @NotNull
    private final String redirectUri;

    @NotNull
    private final String ssoIdToken;

    public PendingOIDCCompletion(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable GuestWrapper guestWrapper) {
        Intrinsics.checkNotNullParameter(str, "interactionToken");
        Intrinsics.checkNotNullParameter(str2, "ssoIdToken");
        Intrinsics.checkNotNullParameter(str3, "codeVerifier");
        Intrinsics.checkNotNullParameter(str4, "redirectUri");
        this.interactionToken = str;
        this.ssoIdToken = str2;
        this.codeVerifier = str3;
        this.redirectUri = str4;
        this.guest = guestWrapper;
    }

    public static /* synthetic */ PendingOIDCCompletion copy$default(PendingOIDCCompletion pendingOIDCCompletion, String str, String str2, String str3, String str4, GuestWrapper guestWrapper, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingOIDCCompletion.interactionToken;
        }
        if ((i & 2) != 0) {
            str2 = pendingOIDCCompletion.ssoIdToken;
        }
        if ((i & 4) != 0) {
            str3 = pendingOIDCCompletion.codeVerifier;
        }
        if ((i & 8) != 0) {
            str4 = pendingOIDCCompletion.redirectUri;
        }
        if ((i & 16) != 0) {
            guestWrapper = pendingOIDCCompletion.guest;
        }
        GuestWrapper guestWrapper2 = guestWrapper;
        String str5 = str3;
        return pendingOIDCCompletion.copy(str, str2, str5, str4, guestWrapper2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInteractionToken() {
        return this.interactionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSsoIdToken() {
        return this.ssoIdToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GuestWrapper getGuest() {
        return this.guest;
    }

    @NotNull
    public final PendingOIDCCompletion copy(@NotNull String interactionToken, @NotNull String ssoIdToken, @NotNull String codeVerifier, @NotNull String redirectUri, @Nullable GuestWrapper guest) {
        Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
        Intrinsics.checkNotNullParameter(ssoIdToken, "ssoIdToken");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new PendingOIDCCompletion(interactionToken, ssoIdToken, codeVerifier, redirectUri, guest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingOIDCCompletion)) {
            return false;
        }
        PendingOIDCCompletion pendingOIDCCompletion = (PendingOIDCCompletion) other;
        return Intrinsics.areEqual(this.interactionToken, pendingOIDCCompletion.interactionToken) && Intrinsics.areEqual(this.ssoIdToken, pendingOIDCCompletion.ssoIdToken) && Intrinsics.areEqual(this.codeVerifier, pendingOIDCCompletion.codeVerifier) && Intrinsics.areEqual(this.redirectUri, pendingOIDCCompletion.redirectUri) && Intrinsics.areEqual(this.guest, pendingOIDCCompletion.guest);
    }

    @NotNull
    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    @Nullable
    public final GuestWrapper getGuest() {
        return this.guest;
    }

    @NotNull
    public final String getInteractionToken() {
        return this.interactionToken;
    }

    @NotNull
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @NotNull
    public final String getSsoIdToken() {
        return this.ssoIdToken;
    }

    public int hashCode() {
        int iHashCode = ((((((this.interactionToken.hashCode() * 31) + this.ssoIdToken.hashCode()) * 31) + this.codeVerifier.hashCode()) * 31) + this.redirectUri.hashCode()) * 31;
        GuestWrapper guestWrapper = this.guest;
        return iHashCode + (guestWrapper == null ? 0 : guestWrapper.hashCode());
    }

    @NotNull
    public String toString() {
        return "PendingOIDCCompletion(interactionToken=" + this.interactionToken + ", ssoIdToken=" + this.ssoIdToken + ", codeVerifier=" + this.codeVerifier + ", redirectUri=" + this.redirectUri + ", guest=" + this.guest + ")";
    }

    public /* synthetic */ PendingOIDCCompletion(String str, String str2, String str3, String str4, GuestWrapper guestWrapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : guestWrapper);
    }
}
