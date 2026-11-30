package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/id/android/uxproxy/RedeemUnauthenticatedOtpPayload;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.EMAIL, C4Constants.LogDomain.DEFAULT, "phone", "Lcom/disney/id/android/uxproxy/PhoneInput;", "mobileE164", "otpCode", "deliveryMethod", UXProxyConstants.Telemetry.REASON_KEY, "<init>", "(Ljava/lang/String;Lcom/disney/id/android/uxproxy/PhoneInput;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhone", "()Lcom/disney/id/android/uxproxy/PhoneInput;", "getMobileE164", "getOtpCode", "getDeliveryMethod", "getReason", IdentityBiometricSupport.LOGIN_VALUE, "getLoginValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemUnauthenticatedOtpPayload {
    public static final int $stable = 0;

    @SerializedName("deliveryMethod")
    @NotNull
    private final String deliveryMethod;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.EMAIL)
    @Nullable
    private final String email;

    @SerializedName("mobileE164")
    @Nullable
    private final String mobileE164;

    @SerializedName("otpCode")
    @NotNull
    private final String otpCode;

    @SerializedName("phone")
    @Nullable
    private final PhoneInput phone;

    @SerializedName(UXProxyConstants.Telemetry.REASON_KEY)
    @NotNull
    private final String reason;

    public RedeemUnauthenticatedOtpPayload(@Nullable String str, @Nullable PhoneInput phoneInput, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str3, "otpCode");
        Intrinsics.checkNotNullParameter(str4, "deliveryMethod");
        Intrinsics.checkNotNullParameter(str5, UXProxyConstants.Telemetry.REASON_KEY);
        this.email = str;
        this.phone = phoneInput;
        this.mobileE164 = str2;
        this.otpCode = str3;
        this.deliveryMethod = str4;
        this.reason = str5;
    }

    public static /* synthetic */ RedeemUnauthenticatedOtpPayload copy$default(RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload, String str, PhoneInput phoneInput, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = redeemUnauthenticatedOtpPayload.email;
        }
        if ((i & 2) != 0) {
            phoneInput = redeemUnauthenticatedOtpPayload.phone;
        }
        if ((i & 4) != 0) {
            str2 = redeemUnauthenticatedOtpPayload.mobileE164;
        }
        if ((i & 8) != 0) {
            str3 = redeemUnauthenticatedOtpPayload.otpCode;
        }
        if ((i & 16) != 0) {
            str4 = redeemUnauthenticatedOtpPayload.deliveryMethod;
        }
        if ((i & 32) != 0) {
            str5 = redeemUnauthenticatedOtpPayload.reason;
        }
        String str6 = str4;
        String str7 = str5;
        return redeemUnauthenticatedOtpPayload.copy(str, phoneInput, str2, str3, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PhoneInput getPhone() {
        return this.phone;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMobileE164() {
        return this.mobileE164;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOtpCode() {
        return this.otpCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final RedeemUnauthenticatedOtpPayload copy(@Nullable String email, @Nullable PhoneInput phone, @Nullable String mobileE164, @NotNull String otpCode, @NotNull String deliveryMethod, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(otpCode, "otpCode");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
        return new RedeemUnauthenticatedOtpPayload(email, phone, mobileE164, otpCode, deliveryMethod, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemUnauthenticatedOtpPayload)) {
            return false;
        }
        RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload = (RedeemUnauthenticatedOtpPayload) other;
        return Intrinsics.areEqual(this.email, redeemUnauthenticatedOtpPayload.email) && Intrinsics.areEqual(this.phone, redeemUnauthenticatedOtpPayload.phone) && Intrinsics.areEqual(this.mobileE164, redeemUnauthenticatedOtpPayload.mobileE164) && Intrinsics.areEqual(this.otpCode, redeemUnauthenticatedOtpPayload.otpCode) && Intrinsics.areEqual(this.deliveryMethod, redeemUnauthenticatedOtpPayload.deliveryMethod) && Intrinsics.areEqual(this.reason, redeemUnauthenticatedOtpPayload.reason);
    }

    @NotNull
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getLoginValue() {
        String str = this.email;
        if (str != null || (str = this.mobileE164) != null) {
            return str;
        }
        PhoneInput phoneInput = this.phone;
        if (phoneInput != null) {
            return phoneInput.getNumber();
        }
        return null;
    }

    @Nullable
    public final String getMobileE164() {
        return this.mobileE164;
    }

    @NotNull
    public final String getOtpCode() {
        return this.otpCode;
    }

    @Nullable
    public final PhoneInput getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PhoneInput phoneInput = this.phone;
        int iHashCode2 = (iHashCode + (phoneInput == null ? 0 : phoneInput.hashCode())) * 31;
        String str2 = this.mobileE164;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.otpCode.hashCode()) * 31) + this.deliveryMethod.hashCode()) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemUnauthenticatedOtpPayload(email=" + this.email + ", phone=" + this.phone + ", mobileE164=" + this.mobileE164 + ", otpCode=" + this.otpCode + ", deliveryMethod=" + this.deliveryMethod + ", reason=" + this.reason + ")";
    }
}
