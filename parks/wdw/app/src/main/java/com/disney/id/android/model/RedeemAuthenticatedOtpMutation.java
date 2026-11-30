package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/RedeemAuthenticatedOtpMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/RedeemAuthenticatedOtpInput;", "<init>", "(Lcom/disney/id/android/model/RedeemAuthenticatedOtpInput;)V", "getInput", "()Lcom/disney/id/android/model/RedeemAuthenticatedOtpInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemAuthenticatedOtpMutation {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String REDEEM_AUTHENTICATED_OTP_MUTATION = "mutation redeemAuthenticatedOtp($input: RedeemAuthenticatedOtpInput!) {\n  redeemAuthenticatedOtp(input: $input) {\n    tokens {\n      access_token\n      expires_in\n      refresh_token\n      refresh_expires_in\n      id_token\n      token_type\n      issued_token_type\n      scope\n      profile {\n        sub\n        aud\n        iss\n        exp\n        iat\n        sid\n      }\n    }\n  }\n}";

    @SerializedName("input")
    @NotNull
    private final RedeemAuthenticatedOtpInput input;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/id/android/model/RedeemAuthenticatedOtpMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REDEEM_AUTHENTICATED_OTP_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/RedeemAuthenticatedOtpMutation;", "passcode", "deliveryMethod", UXProxyConstants.Telemetry.REASON_KEY, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphMutation<RedeemAuthenticatedOtpMutation> build(@NotNull String passcode, @NotNull String deliveryMethod, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(passcode, "passcode");
            Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
            Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
            return new GraphMutation<>(RedeemAuthenticatedOtpMutation.REDEEM_AUTHENTICATED_OTP_MUTATION, new RedeemAuthenticatedOtpMutation(new RedeemAuthenticatedOtpInput(passcode, deliveryMethod, reason)));
        }

        private Companion() {
        }
    }

    public RedeemAuthenticatedOtpMutation(@NotNull RedeemAuthenticatedOtpInput redeemAuthenticatedOtpInput) {
        Intrinsics.checkNotNullParameter(redeemAuthenticatedOtpInput, "input");
        this.input = redeemAuthenticatedOtpInput;
    }

    public static /* synthetic */ RedeemAuthenticatedOtpMutation copy$default(RedeemAuthenticatedOtpMutation redeemAuthenticatedOtpMutation, RedeemAuthenticatedOtpInput redeemAuthenticatedOtpInput, int i, Object obj) {
        if ((i & 1) != 0) {
            redeemAuthenticatedOtpInput = redeemAuthenticatedOtpMutation.input;
        }
        return redeemAuthenticatedOtpMutation.copy(redeemAuthenticatedOtpInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RedeemAuthenticatedOtpInput getInput() {
        return this.input;
    }

    @NotNull
    public final RedeemAuthenticatedOtpMutation copy(@NotNull RedeemAuthenticatedOtpInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new RedeemAuthenticatedOtpMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RedeemAuthenticatedOtpMutation) && Intrinsics.areEqual(this.input, ((RedeemAuthenticatedOtpMutation) other).input);
    }

    @NotNull
    public final RedeemAuthenticatedOtpInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemAuthenticatedOtpMutation(input=" + this.input + ")";
    }
}
