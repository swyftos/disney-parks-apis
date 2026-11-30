package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileInput;", C4Constants.LogDomain.DEFAULT, "mobileWithCountryCode", "Lcom/disney/id/android/model/MobileWithCountryCodeInput;", "passcode", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/model/MobileWithCountryCodeInput;Ljava/lang/String;)V", "getMobileWithCountryCode", "()Lcom/disney/id/android/model/MobileWithCountryCodeInput;", "getPasscode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemSmsOtpForVerifyMobileInput {
    public static final int $stable = 0;

    @SerializedName("mobileWithCountryCode")
    @NotNull
    private final MobileWithCountryCodeInput mobileWithCountryCode;

    @SerializedName("passcode")
    @NotNull
    private final String passcode;

    public RedeemSmsOtpForVerifyMobileInput(@NotNull MobileWithCountryCodeInput mobileWithCountryCodeInput, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mobileWithCountryCodeInput, "mobileWithCountryCode");
        Intrinsics.checkNotNullParameter(str, "passcode");
        this.mobileWithCountryCode = mobileWithCountryCodeInput;
        this.passcode = str;
    }

    public static /* synthetic */ RedeemSmsOtpForVerifyMobileInput copy$default(RedeemSmsOtpForVerifyMobileInput redeemSmsOtpForVerifyMobileInput, MobileWithCountryCodeInput mobileWithCountryCodeInput, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            mobileWithCountryCodeInput = redeemSmsOtpForVerifyMobileInput.mobileWithCountryCode;
        }
        if ((i & 2) != 0) {
            str = redeemSmsOtpForVerifyMobileInput.passcode;
        }
        return redeemSmsOtpForVerifyMobileInput.copy(mobileWithCountryCodeInput, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MobileWithCountryCodeInput getMobileWithCountryCode() {
        return this.mobileWithCountryCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPasscode() {
        return this.passcode;
    }

    @NotNull
    public final RedeemSmsOtpForVerifyMobileInput copy(@NotNull MobileWithCountryCodeInput mobileWithCountryCode, @NotNull String passcode) {
        Intrinsics.checkNotNullParameter(mobileWithCountryCode, "mobileWithCountryCode");
        Intrinsics.checkNotNullParameter(passcode, "passcode");
        return new RedeemSmsOtpForVerifyMobileInput(mobileWithCountryCode, passcode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemSmsOtpForVerifyMobileInput)) {
            return false;
        }
        RedeemSmsOtpForVerifyMobileInput redeemSmsOtpForVerifyMobileInput = (RedeemSmsOtpForVerifyMobileInput) other;
        return Intrinsics.areEqual(this.mobileWithCountryCode, redeemSmsOtpForVerifyMobileInput.mobileWithCountryCode) && Intrinsics.areEqual(this.passcode, redeemSmsOtpForVerifyMobileInput.passcode);
    }

    @NotNull
    public final MobileWithCountryCodeInput getMobileWithCountryCode() {
        return this.mobileWithCountryCode;
    }

    @NotNull
    public final String getPasscode() {
        return this.passcode;
    }

    public int hashCode() {
        return (this.mobileWithCountryCode.hashCode() * 31) + this.passcode.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemSmsOtpForVerifyMobileInput(mobileWithCountryCode=" + this.mobileWithCountryCode + ", passcode=" + this.passcode + ")";
    }
}
