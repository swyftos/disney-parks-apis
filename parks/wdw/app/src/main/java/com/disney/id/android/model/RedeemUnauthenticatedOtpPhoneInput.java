package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/model/RedeemUnauthenticatedOtpPhoneInput;", C4Constants.LogDomain.DEFAULT, "internationalPrefix", C4Constants.LogDomain.DEFAULT, "number", C4Constants.LogDomain.DEFAULT, "countryCode", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getInternationalPrefix", "()I", "getNumber", "()Ljava/lang/String;", "getCountryCode", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemUnauthenticatedOtpPhoneInput {
    public static final int $stable = 0;

    @SerializedName("countryCode")
    @NotNull
    private final String countryCode;

    @SerializedName("internationalPrefix")
    private final int internationalPrefix;

    @SerializedName("number")
    @NotNull
    private final String number;

    public RedeemUnauthenticatedOtpPhoneInput(int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "number");
        Intrinsics.checkNotNullParameter(str2, "countryCode");
        this.internationalPrefix = i;
        this.number = str;
        this.countryCode = str2;
    }

    public static /* synthetic */ RedeemUnauthenticatedOtpPhoneInput copy$default(RedeemUnauthenticatedOtpPhoneInput redeemUnauthenticatedOtpPhoneInput, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = redeemUnauthenticatedOtpPhoneInput.internationalPrefix;
        }
        if ((i2 & 2) != 0) {
            str = redeemUnauthenticatedOtpPhoneInput.number;
        }
        if ((i2 & 4) != 0) {
            str2 = redeemUnauthenticatedOtpPhoneInput.countryCode;
        }
        return redeemUnauthenticatedOtpPhoneInput.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final RedeemUnauthenticatedOtpPhoneInput copy(int internationalPrefix, @NotNull String number, @NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new RedeemUnauthenticatedOtpPhoneInput(internationalPrefix, number, countryCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemUnauthenticatedOtpPhoneInput)) {
            return false;
        }
        RedeemUnauthenticatedOtpPhoneInput redeemUnauthenticatedOtpPhoneInput = (RedeemUnauthenticatedOtpPhoneInput) other;
        return this.internationalPrefix == redeemUnauthenticatedOtpPhoneInput.internationalPrefix && Intrinsics.areEqual(this.number, redeemUnauthenticatedOtpPhoneInput.number) && Intrinsics.areEqual(this.countryCode, redeemUnauthenticatedOtpPhoneInput.countryCode);
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final int getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.internationalPrefix) * 31) + this.number.hashCode()) * 31) + this.countryCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemUnauthenticatedOtpPhoneInput(internationalPrefix=" + this.internationalPrefix + ", number=" + this.number + ", countryCode=" + this.countryCode + ")";
    }
}
