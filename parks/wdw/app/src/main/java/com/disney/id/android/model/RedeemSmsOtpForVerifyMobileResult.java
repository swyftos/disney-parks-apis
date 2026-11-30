package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileResult;", C4Constants.LogDomain.DEFAULT, "accepted", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "getAccepted", "()Z", "component1", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemSmsOtpForVerifyMobileResult {
    public static final int $stable = 0;

    @SerializedName("accepted")
    private final boolean accepted;

    public RedeemSmsOtpForVerifyMobileResult(boolean z) {
        this.accepted = z;
    }

    public static /* synthetic */ RedeemSmsOtpForVerifyMobileResult copy$default(RedeemSmsOtpForVerifyMobileResult redeemSmsOtpForVerifyMobileResult, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = redeemSmsOtpForVerifyMobileResult.accepted;
        }
        return redeemSmsOtpForVerifyMobileResult.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAccepted() {
        return this.accepted;
    }

    @NotNull
    public final RedeemSmsOtpForVerifyMobileResult copy(boolean accepted) {
        return new RedeemSmsOtpForVerifyMobileResult(accepted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RedeemSmsOtpForVerifyMobileResult) && this.accepted == ((RedeemSmsOtpForVerifyMobileResult) other).accepted;
    }

    public final boolean getAccepted() {
        return this.accepted;
    }

    public int hashCode() {
        return Boolean.hashCode(this.accepted);
    }

    @NotNull
    public String toString() {
        return "RedeemSmsOtpForVerifyMobileResult(accepted=" + this.accepted + ")";
    }
}
