package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/uxproxy/RedeemSmsOtpForVerifyMobilePayload;", C4Constants.LogDomain.DEFAULT, "mobileNumber", C4Constants.LogDomain.DEFAULT, "countryCode", "internationalPrefix", C4Constants.LogDomain.DEFAULT, "otpCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getMobileNumber", "()Ljava/lang/String;", "getCountryCode", "getInternationalPrefix", "()I", "getOtpCode", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemSmsOtpForVerifyMobilePayload {
    public static final int $stable = 0;

    @SerializedName("countryCode")
    @NotNull
    private final String countryCode;

    @SerializedName("internationalPrefix")
    private final int internationalPrefix;

    @SerializedName("mobileNumber")
    @NotNull
    private final String mobileNumber;

    @SerializedName("otpCode")
    @NotNull
    private final String otpCode;

    public RedeemSmsOtpForVerifyMobilePayload(@NotNull String str, @NotNull String str2, int i, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "mobileNumber");
        Intrinsics.checkNotNullParameter(str2, "countryCode");
        Intrinsics.checkNotNullParameter(str3, "otpCode");
        this.mobileNumber = str;
        this.countryCode = str2;
        this.internationalPrefix = i;
        this.otpCode = str3;
    }

    public static /* synthetic */ RedeemSmsOtpForVerifyMobilePayload copy$default(RedeemSmsOtpForVerifyMobilePayload redeemSmsOtpForVerifyMobilePayload, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = redeemSmsOtpForVerifyMobilePayload.mobileNumber;
        }
        if ((i2 & 2) != 0) {
            str2 = redeemSmsOtpForVerifyMobilePayload.countryCode;
        }
        if ((i2 & 4) != 0) {
            i = redeemSmsOtpForVerifyMobilePayload.internationalPrefix;
        }
        if ((i2 & 8) != 0) {
            str3 = redeemSmsOtpForVerifyMobilePayload.otpCode;
        }
        return redeemSmsOtpForVerifyMobilePayload.copy(str, str2, i, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOtpCode() {
        return this.otpCode;
    }

    @NotNull
    public final RedeemSmsOtpForVerifyMobilePayload copy(@NotNull String mobileNumber, @NotNull String countryCode, int internationalPrefix, @NotNull String otpCode) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(otpCode, "otpCode");
        return new RedeemSmsOtpForVerifyMobilePayload(mobileNumber, countryCode, internationalPrefix, otpCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemSmsOtpForVerifyMobilePayload)) {
            return false;
        }
        RedeemSmsOtpForVerifyMobilePayload redeemSmsOtpForVerifyMobilePayload = (RedeemSmsOtpForVerifyMobilePayload) other;
        return Intrinsics.areEqual(this.mobileNumber, redeemSmsOtpForVerifyMobilePayload.mobileNumber) && Intrinsics.areEqual(this.countryCode, redeemSmsOtpForVerifyMobilePayload.countryCode) && this.internationalPrefix == redeemSmsOtpForVerifyMobilePayload.internationalPrefix && Intrinsics.areEqual(this.otpCode, redeemSmsOtpForVerifyMobilePayload.otpCode);
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final int getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @NotNull
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    @NotNull
    public final String getOtpCode() {
        return this.otpCode;
    }

    public int hashCode() {
        return (((((this.mobileNumber.hashCode() * 31) + this.countryCode.hashCode()) * 31) + Integer.hashCode(this.internationalPrefix)) * 31) + this.otpCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemSmsOtpForVerifyMobilePayload(mobileNumber=" + this.mobileNumber + ", countryCode=" + this.countryCode + ", internationalPrefix=" + this.internationalPrefix + ", otpCode=" + this.otpCode + ")";
    }
}
