package com.disney.id.android.uxproxy;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/uxproxy/RedeemAuthenticatedOtpPayload;", "", "otpCode", "", "deliveryMethod", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOtpCode", "()Ljava/lang/String;", "getDeliveryMethod", "getReason", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RedeemAuthenticatedOtpPayload {
    public static final int $stable = 0;

    @SerializedName("deliveryMethod")
    private final String deliveryMethod;

    @SerializedName("otpCode")
    private final String otpCode;

    @SerializedName("reason")
    private final String reason;

    public RedeemAuthenticatedOtpPayload(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "otpCode");
        Intrinsics.checkNotNullParameter(str2, "deliveryMethod");
        Intrinsics.checkNotNullParameter(str3, "reason");
        this.otpCode = str;
        this.deliveryMethod = str2;
        this.reason = str3;
    }

    public static /* synthetic */ RedeemAuthenticatedOtpPayload copy$default(RedeemAuthenticatedOtpPayload redeemAuthenticatedOtpPayload, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = redeemAuthenticatedOtpPayload.otpCode;
        }
        if ((i & 2) != 0) {
            str2 = redeemAuthenticatedOtpPayload.deliveryMethod;
        }
        if ((i & 4) != 0) {
            str3 = redeemAuthenticatedOtpPayload.reason;
        }
        return redeemAuthenticatedOtpPayload.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOtpCode() {
        return this.otpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final RedeemAuthenticatedOtpPayload copy(String otpCode, String deliveryMethod, String reason) {
        Intrinsics.checkNotNullParameter(otpCode, "otpCode");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new RedeemAuthenticatedOtpPayload(otpCode, deliveryMethod, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemAuthenticatedOtpPayload)) {
            return false;
        }
        RedeemAuthenticatedOtpPayload redeemAuthenticatedOtpPayload = (RedeemAuthenticatedOtpPayload) other;
        return Intrinsics.areEqual(this.otpCode, redeemAuthenticatedOtpPayload.otpCode) && Intrinsics.areEqual(this.deliveryMethod, redeemAuthenticatedOtpPayload.deliveryMethod) && Intrinsics.areEqual(this.reason, redeemAuthenticatedOtpPayload.reason);
    }

    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    public final String getOtpCode() {
        return this.otpCode;
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return (((this.otpCode.hashCode() * 31) + this.deliveryMethod.hashCode()) * 31) + this.reason.hashCode();
    }

    public String toString() {
        return "RedeemAuthenticatedOtpPayload(otpCode=" + this.otpCode + ", deliveryMethod=" + this.deliveryMethod + ", reason=" + this.reason + ")";
    }
}
