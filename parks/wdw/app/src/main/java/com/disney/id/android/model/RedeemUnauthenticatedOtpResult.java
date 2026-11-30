package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/model/RedeemUnauthenticatedOtpResult;", C4Constants.LogDomain.DEFAULT, "idToken", C4Constants.LogDomain.DEFAULT, UXProxyConstants.SemanticAction.EXPIRES_IN_KEY, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "getIdToken", "()Ljava/lang/String;", "getExpiresIn", "()I", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemUnauthenticatedOtpResult {
    public static final int $stable = 0;

    @SerializedName(UXProxyConstants.SemanticAction.EXPIRES_IN_KEY)
    private final int expiresIn;

    @SerializedName("idToken")
    @NotNull
    private final String idToken;

    public RedeemUnauthenticatedOtpResult(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "idToken");
        this.idToken = str;
        this.expiresIn = i;
    }

    public static /* synthetic */ RedeemUnauthenticatedOtpResult copy$default(RedeemUnauthenticatedOtpResult redeemUnauthenticatedOtpResult, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = redeemUnauthenticatedOtpResult.idToken;
        }
        if ((i2 & 2) != 0) {
            i = redeemUnauthenticatedOtpResult.expiresIn;
        }
        return redeemUnauthenticatedOtpResult.copy(str, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    public final RedeemUnauthenticatedOtpResult copy(@NotNull String idToken, int expiresIn) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        return new RedeemUnauthenticatedOtpResult(idToken, expiresIn);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemUnauthenticatedOtpResult)) {
            return false;
        }
        RedeemUnauthenticatedOtpResult redeemUnauthenticatedOtpResult = (RedeemUnauthenticatedOtpResult) other;
        return Intrinsics.areEqual(this.idToken, redeemUnauthenticatedOtpResult.idToken) && this.expiresIn == redeemUnauthenticatedOtpResult.expiresIn;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    public final String getIdToken() {
        return this.idToken;
    }

    public int hashCode() {
        return (this.idToken.hashCode() * 31) + Integer.hashCode(this.expiresIn);
    }

    @NotNull
    public String toString() {
        return "RedeemUnauthenticatedOtpResult(idToken=" + this.idToken + ", expiresIn=" + this.expiresIn + ")";
    }
}
