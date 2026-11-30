package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/RedeemUnauthenticatedOtpMutation;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/RedeemUnauthenticatedOtpInput;", "<init>", "(Lcom/disney/id/android/model/RedeemUnauthenticatedOtpInput;)V", "getInput", "()Lcom/disney/id/android/model/RedeemUnauthenticatedOtpInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedeemUnauthenticatedOtpMutation {

    @NotNull
    private static final String REDEEM_UNAUTHENTICATED_OTP_MUTATION = "mutation redeemUnauthenticatedOtp($input: RedeemUnauthenticatedOtpInput!) {\n  redeemUnauthenticatedOtp(input: $input) {\n    idToken\n    expiresIn\n  }\n}";

    @SerializedName("input")
    @NotNull
    private final RedeemUnauthenticatedOtpInput input;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/model/RedeemUnauthenticatedOtpMutation$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REDEEM_UNAUTHENTICATED_OTP_MUTATION", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphMutation;", "Lcom/disney/id/android/model/RedeemUnauthenticatedOtpMutation;", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "Lcom/disney/id/android/model/RedeemUnauthenticatedOtpPhoneInput;", "mobileE164", "passcode", "deliveryMethod", UXProxyConstants.Telemetry.REASON_KEY, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphMutation<RedeemUnauthenticatedOtpMutation> build(@Nullable String email, @Nullable RedeemUnauthenticatedOtpPhoneInput phone, @Nullable String mobileE164, @NotNull String passcode, @NotNull String deliveryMethod, @NotNull String reason) {
            Map mapMapOf;
            Intrinsics.checkNotNullParameter(passcode, "passcode");
            Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
            Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
            if (email != null) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to(SensitiveDataObfuscator.SharedKeys.EMAIL, email));
            } else if (phone != null) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to("mobile", phone));
            } else {
                mapMapOf = mobileE164 != null ? MapsKt.mapOf(TuplesKt.to("mobileE164", mobileE164)) : MapsKt.mapOf(TuplesKt.to(SensitiveDataObfuscator.SharedKeys.EMAIL, C4Constants.LogDomain.DEFAULT));
            }
            return new GraphMutation<>(RedeemUnauthenticatedOtpMutation.REDEEM_UNAUTHENTICATED_OTP_MUTATION, new RedeemUnauthenticatedOtpMutation(new RedeemUnauthenticatedOtpInput(mapMapOf, passcode, deliveryMethod, reason)));
        }

        private Companion() {
        }
    }

    public RedeemUnauthenticatedOtpMutation(@NotNull RedeemUnauthenticatedOtpInput redeemUnauthenticatedOtpInput) {
        Intrinsics.checkNotNullParameter(redeemUnauthenticatedOtpInput, "input");
        this.input = redeemUnauthenticatedOtpInput;
    }

    public static /* synthetic */ RedeemUnauthenticatedOtpMutation copy$default(RedeemUnauthenticatedOtpMutation redeemUnauthenticatedOtpMutation, RedeemUnauthenticatedOtpInput redeemUnauthenticatedOtpInput, int i, Object obj) {
        if ((i & 1) != 0) {
            redeemUnauthenticatedOtpInput = redeemUnauthenticatedOtpMutation.input;
        }
        return redeemUnauthenticatedOtpMutation.copy(redeemUnauthenticatedOtpInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RedeemUnauthenticatedOtpInput getInput() {
        return this.input;
    }

    @NotNull
    public final RedeemUnauthenticatedOtpMutation copy(@NotNull RedeemUnauthenticatedOtpInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new RedeemUnauthenticatedOtpMutation(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RedeemUnauthenticatedOtpMutation) && Intrinsics.areEqual(this.input, ((RedeemUnauthenticatedOtpMutation) other).input);
    }

    @NotNull
    public final RedeemUnauthenticatedOtpInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "RedeemUnauthenticatedOtpMutation(input=" + this.input + ")";
    }
}
