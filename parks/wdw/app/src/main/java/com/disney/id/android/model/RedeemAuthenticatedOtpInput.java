package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/model/RedeemAuthenticatedOtpInput;", C4Constants.LogDomain.DEFAULT, "passcode", C4Constants.LogDomain.DEFAULT, "deliveryMethod", UXProxyConstants.Telemetry.REASON_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPasscode", "()Ljava/lang/String;", "getDeliveryMethod", "getReason", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemAuthenticatedOtpInput {
    public static final int $stable = 0;

    @SerializedName("deliveryMethod")
    @NotNull
    private final String deliveryMethod;

    @SerializedName("passcode")
    @NotNull
    private final String passcode;

    @SerializedName(UXProxyConstants.Telemetry.REASON_KEY)
    @NotNull
    private final String reason;

    public RedeemAuthenticatedOtpInput(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "passcode");
        Intrinsics.checkNotNullParameter(str2, "deliveryMethod");
        Intrinsics.checkNotNullParameter(str3, UXProxyConstants.Telemetry.REASON_KEY);
        this.passcode = str;
        this.deliveryMethod = str2;
        this.reason = str3;
    }

    public static /* synthetic */ RedeemAuthenticatedOtpInput copy$default(RedeemAuthenticatedOtpInput redeemAuthenticatedOtpInput, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = redeemAuthenticatedOtpInput.passcode;
        }
        if ((i & 2) != 0) {
            str2 = redeemAuthenticatedOtpInput.deliveryMethod;
        }
        if ((i & 4) != 0) {
            str3 = redeemAuthenticatedOtpInput.reason;
        }
        return redeemAuthenticatedOtpInput.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPasscode() {
        return this.passcode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final RedeemAuthenticatedOtpInput copy(@NotNull String passcode, @NotNull String deliveryMethod, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
        return new RedeemAuthenticatedOtpInput(passcode, deliveryMethod, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemAuthenticatedOtpInput)) {
            return false;
        }
        RedeemAuthenticatedOtpInput redeemAuthenticatedOtpInput = (RedeemAuthenticatedOtpInput) other;
        return Intrinsics.areEqual(this.passcode, redeemAuthenticatedOtpInput.passcode) && Intrinsics.areEqual(this.deliveryMethod, redeemAuthenticatedOtpInput.deliveryMethod) && Intrinsics.areEqual(this.reason, redeemAuthenticatedOtpInput.reason);
    }

    @NotNull
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @NotNull
    public final String getPasscode() {
        return this.passcode;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return (((this.passcode.hashCode() * 31) + this.deliveryMethod.hashCode()) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemAuthenticatedOtpInput(passcode=" + this.passcode + ", deliveryMethod=" + this.deliveryMethod + ", reason=" + this.reason + ")";
    }
}
