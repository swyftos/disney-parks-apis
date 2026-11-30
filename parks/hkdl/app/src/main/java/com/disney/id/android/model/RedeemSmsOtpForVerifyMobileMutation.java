package com.disney.id.android.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileMutation;", "", "input", "Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileInput;", "<init>", "(Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileInput;)V", "getInput", "()Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileInput;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RedeemSmsOtpForVerifyMobileMutation {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String REDEEM_SMS_OTP_FOR_VERIFY_MOBILE_MUTATION = "mutation redeemSmsOtpForVerifyMobile($input: RedeemSmsOtpForVerifyMobileInput!) {\n  redeemSmsOtpForVerifyMobile(input: $input) {\n    accepted\n  }\n}";

    @SerializedName("input")
    private final RedeemSmsOtpForVerifyMobileInput input;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileMutation$Companion;", "", "<init>", "()V", "REDEEM_SMS_OTP_FOR_VERIFY_MOBILE_MUTATION", "", "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/RedeemSmsOtpForVerifyMobileMutation;", "mobileNumber", "countryCode", "internationalPrefix", "", "passcode", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GraphMutation<RedeemSmsOtpForVerifyMobileMutation> build(String mobileNumber, String countryCode, int internationalPrefix, String passcode) {
            Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(passcode, "passcode");
            return new GraphMutation<>(RedeemSmsOtpForVerifyMobileMutation.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE_MUTATION, new RedeemSmsOtpForVerifyMobileMutation(new RedeemSmsOtpForVerifyMobileInput(new MobileWithCountryCodeInput(internationalPrefix, mobileNumber, countryCode), passcode)));
        }

        private Companion() {
        }
    }

    public RedeemSmsOtpForVerifyMobileMutation(RedeemSmsOtpForVerifyMobileInput redeemSmsOtpForVerifyMobileInput) {
        Intrinsics.checkNotNullParameter(redeemSmsOtpForVerifyMobileInput, "input");
        this.input = redeemSmsOtpForVerifyMobileInput;
    }

    public static /* synthetic */ RedeemSmsOtpForVerifyMobileMutation copy$default(RedeemSmsOtpForVerifyMobileMutation redeemSmsOtpForVerifyMobileMutation, RedeemSmsOtpForVerifyMobileInput redeemSmsOtpForVerifyMobileInput, int i, Object obj) {
        if ((i & 1) != 0) {
            redeemSmsOtpForVerifyMobileInput = redeemSmsOtpForVerifyMobileMutation.input;
        }
        return redeemSmsOtpForVerifyMobileMutation.copy(redeemSmsOtpForVerifyMobileInput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RedeemSmsOtpForVerifyMobileInput getInput() {
        return this.input;
    }

    public final RedeemSmsOtpForVerifyMobileMutation copy(RedeemSmsOtpForVerifyMobileInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new RedeemSmsOtpForVerifyMobileMutation(input);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RedeemSmsOtpForVerifyMobileMutation) && Intrinsics.areEqual(this.input, ((RedeemSmsOtpForVerifyMobileMutation) other).input);
    }

    public final RedeemSmsOtpForVerifyMobileInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    public String toString() {
        return "RedeemSmsOtpForVerifyMobileMutation(input=" + this.input + ")";
    }
}
