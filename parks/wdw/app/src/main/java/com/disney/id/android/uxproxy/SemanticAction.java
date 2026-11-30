package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ExchangeCredentialsForToken", "ExecuteInvisibleChallenge", "FinishAuthorize", "PerformRecaptchaChallenge", "Register", "RedeemAuthenticatedOtp", "RedeemUnauthenticatedOtp", "RedeemSmsOtpForVerifyMobile", "UpdatePassword", "Lcom/disney/id/android/uxproxy/SemanticAction$ExchangeCredentialsForToken;", "Lcom/disney/id/android/uxproxy/SemanticAction$ExecuteInvisibleChallenge;", "Lcom/disney/id/android/uxproxy/SemanticAction$FinishAuthorize;", "Lcom/disney/id/android/uxproxy/SemanticAction$PerformRecaptchaChallenge;", "Lcom/disney/id/android/uxproxy/SemanticAction$RedeemAuthenticatedOtp;", "Lcom/disney/id/android/uxproxy/SemanticAction$RedeemSmsOtpForVerifyMobile;", "Lcom/disney/id/android/uxproxy/SemanticAction$RedeemUnauthenticatedOtp;", "Lcom/disney/id/android/uxproxy/SemanticAction$Register;", "Lcom/disney/id/android/uxproxy/SemanticAction$UpdatePassword;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class SemanticAction {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$ExchangeCredentialsForToken;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;", "<init>", "(Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ExchangeCredentialsForToken extends SemanticAction {
        public static final int $stable = 8;

        @NotNull
        private final ExchangeCredentialsPayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExchangeCredentialsForToken(@NotNull ExchangeCredentialsPayload exchangeCredentialsPayload) {
            super(null);
            Intrinsics.checkNotNullParameter(exchangeCredentialsPayload, "payload");
            this.payload = exchangeCredentialsPayload;
        }

        public static /* synthetic */ ExchangeCredentialsForToken copy$default(ExchangeCredentialsForToken exchangeCredentialsForToken, ExchangeCredentialsPayload exchangeCredentialsPayload, int i, Object obj) {
            if ((i & 1) != 0) {
                exchangeCredentialsPayload = exchangeCredentialsForToken.payload;
            }
            return exchangeCredentialsForToken.copy(exchangeCredentialsPayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeCredentialsPayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final ExchangeCredentialsForToken copy(@NotNull ExchangeCredentialsPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new ExchangeCredentialsForToken(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExchangeCredentialsForToken) && Intrinsics.areEqual(this.payload, ((ExchangeCredentialsForToken) other).payload);
        }

        @NotNull
        public final ExchangeCredentialsPayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExchangeCredentialsForToken(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$ExecuteInvisibleChallenge;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;", "<init>", "(Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ExecuteInvisibleChallenge extends SemanticAction {
        public static final int $stable = 8;

        @NotNull
        private final InvisibleChallengePayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExecuteInvisibleChallenge(@NotNull InvisibleChallengePayload invisibleChallengePayload) {
            super(null);
            Intrinsics.checkNotNullParameter(invisibleChallengePayload, "payload");
            this.payload = invisibleChallengePayload;
        }

        public static /* synthetic */ ExecuteInvisibleChallenge copy$default(ExecuteInvisibleChallenge executeInvisibleChallenge, InvisibleChallengePayload invisibleChallengePayload, int i, Object obj) {
            if ((i & 1) != 0) {
                invisibleChallengePayload = executeInvisibleChallenge.payload;
            }
            return executeInvisibleChallenge.copy(invisibleChallengePayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InvisibleChallengePayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final ExecuteInvisibleChallenge copy(@NotNull InvisibleChallengePayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new ExecuteInvisibleChallenge(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExecuteInvisibleChallenge) && Intrinsics.areEqual(this.payload, ((ExecuteInvisibleChallenge) other).payload);
        }

        @NotNull
        public final InvisibleChallengePayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExecuteInvisibleChallenge(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$FinishAuthorize;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class FinishAuthorize extends SemanticAction {
        public static final int $stable = 0;

        @NotNull
        public static final FinishAuthorize INSTANCE = new FinishAuthorize();

        private FinishAuthorize() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof FinishAuthorize);
        }

        public int hashCode() {
            return 504750892;
        }

        @NotNull
        public String toString() {
            return "FinishAuthorize";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$PerformRecaptchaChallenge;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/PerformRecaptchaChallengePayload;", "<init>", "(Lcom/disney/id/android/uxproxy/PerformRecaptchaChallengePayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/PerformRecaptchaChallengePayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class PerformRecaptchaChallenge extends SemanticAction {
        public static final int $stable = 0;

        @NotNull
        private final PerformRecaptchaChallengePayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PerformRecaptchaChallenge(@NotNull PerformRecaptchaChallengePayload performRecaptchaChallengePayload) {
            super(null);
            Intrinsics.checkNotNullParameter(performRecaptchaChallengePayload, "payload");
            this.payload = performRecaptchaChallengePayload;
        }

        public static /* synthetic */ PerformRecaptchaChallenge copy$default(PerformRecaptchaChallenge performRecaptchaChallenge, PerformRecaptchaChallengePayload performRecaptchaChallengePayload, int i, Object obj) {
            if ((i & 1) != 0) {
                performRecaptchaChallengePayload = performRecaptchaChallenge.payload;
            }
            return performRecaptchaChallenge.copy(performRecaptchaChallengePayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PerformRecaptchaChallengePayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final PerformRecaptchaChallenge copy(@NotNull PerformRecaptchaChallengePayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new PerformRecaptchaChallenge(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PerformRecaptchaChallenge) && Intrinsics.areEqual(this.payload, ((PerformRecaptchaChallenge) other).payload);
        }

        @NotNull
        public final PerformRecaptchaChallengePayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "PerformRecaptchaChallenge(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$RedeemAuthenticatedOtp;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/RedeemAuthenticatedOtpPayload;", "<init>", "(Lcom/disney/id/android/uxproxy/RedeemAuthenticatedOtpPayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/RedeemAuthenticatedOtpPayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class RedeemAuthenticatedOtp extends SemanticAction {
        public static final int $stable = 0;

        @NotNull
        private final RedeemAuthenticatedOtpPayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RedeemAuthenticatedOtp(@NotNull RedeemAuthenticatedOtpPayload redeemAuthenticatedOtpPayload) {
            super(null);
            Intrinsics.checkNotNullParameter(redeemAuthenticatedOtpPayload, "payload");
            this.payload = redeemAuthenticatedOtpPayload;
        }

        public static /* synthetic */ RedeemAuthenticatedOtp copy$default(RedeemAuthenticatedOtp redeemAuthenticatedOtp, RedeemAuthenticatedOtpPayload redeemAuthenticatedOtpPayload, int i, Object obj) {
            if ((i & 1) != 0) {
                redeemAuthenticatedOtpPayload = redeemAuthenticatedOtp.payload;
            }
            return redeemAuthenticatedOtp.copy(redeemAuthenticatedOtpPayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RedeemAuthenticatedOtpPayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final RedeemAuthenticatedOtp copy(@NotNull RedeemAuthenticatedOtpPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new RedeemAuthenticatedOtp(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RedeemAuthenticatedOtp) && Intrinsics.areEqual(this.payload, ((RedeemAuthenticatedOtp) other).payload);
        }

        @NotNull
        public final RedeemAuthenticatedOtpPayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedeemAuthenticatedOtp(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$RedeemSmsOtpForVerifyMobile;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/RedeemSmsOtpForVerifyMobilePayload;", "<init>", "(Lcom/disney/id/android/uxproxy/RedeemSmsOtpForVerifyMobilePayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/RedeemSmsOtpForVerifyMobilePayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class RedeemSmsOtpForVerifyMobile extends SemanticAction {
        public static final int $stable = 0;

        @NotNull
        private final RedeemSmsOtpForVerifyMobilePayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RedeemSmsOtpForVerifyMobile(@NotNull RedeemSmsOtpForVerifyMobilePayload redeemSmsOtpForVerifyMobilePayload) {
            super(null);
            Intrinsics.checkNotNullParameter(redeemSmsOtpForVerifyMobilePayload, "payload");
            this.payload = redeemSmsOtpForVerifyMobilePayload;
        }

        public static /* synthetic */ RedeemSmsOtpForVerifyMobile copy$default(RedeemSmsOtpForVerifyMobile redeemSmsOtpForVerifyMobile, RedeemSmsOtpForVerifyMobilePayload redeemSmsOtpForVerifyMobilePayload, int i, Object obj) {
            if ((i & 1) != 0) {
                redeemSmsOtpForVerifyMobilePayload = redeemSmsOtpForVerifyMobile.payload;
            }
            return redeemSmsOtpForVerifyMobile.copy(redeemSmsOtpForVerifyMobilePayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RedeemSmsOtpForVerifyMobilePayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final RedeemSmsOtpForVerifyMobile copy(@NotNull RedeemSmsOtpForVerifyMobilePayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new RedeemSmsOtpForVerifyMobile(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RedeemSmsOtpForVerifyMobile) && Intrinsics.areEqual(this.payload, ((RedeemSmsOtpForVerifyMobile) other).payload);
        }

        @NotNull
        public final RedeemSmsOtpForVerifyMobilePayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedeemSmsOtpForVerifyMobile(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$RedeemUnauthenticatedOtp;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/RedeemUnauthenticatedOtpPayload;", "<init>", "(Lcom/disney/id/android/uxproxy/RedeemUnauthenticatedOtpPayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/RedeemUnauthenticatedOtpPayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class RedeemUnauthenticatedOtp extends SemanticAction {
        public static final int $stable = 0;

        @NotNull
        private final RedeemUnauthenticatedOtpPayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RedeemUnauthenticatedOtp(@NotNull RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload) {
            super(null);
            Intrinsics.checkNotNullParameter(redeemUnauthenticatedOtpPayload, "payload");
            this.payload = redeemUnauthenticatedOtpPayload;
        }

        public static /* synthetic */ RedeemUnauthenticatedOtp copy$default(RedeemUnauthenticatedOtp redeemUnauthenticatedOtp, RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload, int i, Object obj) {
            if ((i & 1) != 0) {
                redeemUnauthenticatedOtpPayload = redeemUnauthenticatedOtp.payload;
            }
            return redeemUnauthenticatedOtp.copy(redeemUnauthenticatedOtpPayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RedeemUnauthenticatedOtpPayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final RedeemUnauthenticatedOtp copy(@NotNull RedeemUnauthenticatedOtpPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new RedeemUnauthenticatedOtp(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RedeemUnauthenticatedOtp) && Intrinsics.areEqual(this.payload, ((RedeemUnauthenticatedOtp) other).payload);
        }

        @NotNull
        public final RedeemUnauthenticatedOtpPayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedeemUnauthenticatedOtp(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$Register;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/RegisterPayload;", "<init>", "(Lcom/disney/id/android/uxproxy/RegisterPayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/RegisterPayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Register extends SemanticAction {
        public static final int $stable = 8;

        @NotNull
        private final RegisterPayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Register(@NotNull RegisterPayload registerPayload) {
            super(null);
            Intrinsics.checkNotNullParameter(registerPayload, "payload");
            this.payload = registerPayload;
        }

        public static /* synthetic */ Register copy$default(Register register, RegisterPayload registerPayload, int i, Object obj) {
            if ((i & 1) != 0) {
                registerPayload = register.payload;
            }
            return register.copy(registerPayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RegisterPayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final Register copy(@NotNull RegisterPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new Register(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Register) && Intrinsics.areEqual(this.payload, ((Register) other).payload);
        }

        @NotNull
        public final RegisterPayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "Register(payload=" + this.payload + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticAction$UpdatePassword;", "Lcom/disney/id/android/uxproxy/SemanticAction;", "payload", "Lcom/disney/id/android/uxproxy/UpdatePasswordPayload;", "<init>", "(Lcom/disney/id/android/uxproxy/UpdatePasswordPayload;)V", "getPayload", "()Lcom/disney/id/android/uxproxy/UpdatePasswordPayload;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class UpdatePassword extends SemanticAction {
        public static final int $stable = 0;

        @NotNull
        private final UpdatePasswordPayload payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatePassword(@NotNull UpdatePasswordPayload updatePasswordPayload) {
            super(null);
            Intrinsics.checkNotNullParameter(updatePasswordPayload, "payload");
            this.payload = updatePasswordPayload;
        }

        public static /* synthetic */ UpdatePassword copy$default(UpdatePassword updatePassword, UpdatePasswordPayload updatePasswordPayload, int i, Object obj) {
            if ((i & 1) != 0) {
                updatePasswordPayload = updatePassword.payload;
            }
            return updatePassword.copy(updatePasswordPayload);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UpdatePasswordPayload getPayload() {
            return this.payload;
        }

        @NotNull
        public final UpdatePassword copy(@NotNull UpdatePasswordPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new UpdatePassword(payload);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatePassword) && Intrinsics.areEqual(this.payload, ((UpdatePassword) other).payload);
        }

        @NotNull
        public final UpdatePasswordPayload getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdatePassword(payload=" + this.payload + ")";
        }
    }

    public /* synthetic */ SemanticAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SemanticAction() {
    }
}
