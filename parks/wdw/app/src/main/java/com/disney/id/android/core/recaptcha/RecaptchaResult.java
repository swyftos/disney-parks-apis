package com.disney.id.android.core.recaptcha;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Success", "Failure", "NotRequired", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult$Failure;", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult$NotRequired;", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class RecaptchaResult {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/recaptcha/RecaptchaResult$Failure;", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Failure extends RecaptchaResult {
        public static final int $stable = 0;

        @NotNull
        private final InternalSDKError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull InternalSDKError internalSDKError) {
            super(null);
            Intrinsics.checkNotNullParameter(internalSDKError, "error");
            this.error = internalSDKError;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, InternalSDKError internalSDKError, int i, Object obj) {
            if ((i & 1) != 0) {
                internalSDKError = failure.error;
            }
            return failure.copy(internalSDKError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InternalSDKError getError() {
            return this.error;
        }

        @NotNull
        public final Failure copy(@NotNull InternalSDKError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
        }

        @NotNull
        public final InternalSDKError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(error=" + this.error + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/recaptcha/RecaptchaResult$NotRequired;", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class NotRequired extends RecaptchaResult {
        public static final int $stable = 0;

        @NotNull
        public static final NotRequired INSTANCE = new NotRequired();

        private NotRequired() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof NotRequired);
        }

        public int hashCode() {
            return 962992759;
        }

        @NotNull
        public String toString() {
            return "NotRequired";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/recaptcha/RecaptchaResult$Success;", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", "recaptchaToken", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getRecaptchaToken", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Success extends RecaptchaResult {
        public static final int $stable = 0;

        @NotNull
        private final String recaptchaToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "recaptchaToken");
            this.recaptchaToken = str;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.recaptchaToken;
            }
            return success.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRecaptchaToken() {
            return this.recaptchaToken;
        }

        @NotNull
        public final Success copy(@NotNull String recaptchaToken) {
            Intrinsics.checkNotNullParameter(recaptchaToken, "recaptchaToken");
            return new Success(recaptchaToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.recaptchaToken, ((Success) other).recaptchaToken);
        }

        @NotNull
        public final String getRecaptchaToken() {
            return this.recaptchaToken;
        }

        public int hashCode() {
            return this.recaptchaToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(recaptchaToken=" + this.recaptchaToken + ")";
        }
    }

    public /* synthetic */ RecaptchaResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RecaptchaResult() {
    }
}
