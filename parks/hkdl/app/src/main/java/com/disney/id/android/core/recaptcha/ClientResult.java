package com.disney.id.android.core.recaptcha;

import com.disney.id.android.error.InternalSDKError;
import com.google.android.recaptcha.RecaptchaClient;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/core/recaptcha/ClientResult;", "", "<init>", "()V", "Success", "Failure", "Lcom/disney/id/android/core/recaptcha/ClientResult$Failure;", "Lcom/disney/id/android/core/recaptcha/ClientResult$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
abstract class ClientResult {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/recaptcha/ClientResult$Failure;", "Lcom/disney/id/android/core/recaptcha/ClientResult;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failure extends ClientResult {
        public static final int $stable = 0;
        private final InternalSDKError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(InternalSDKError internalSDKError) {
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InternalSDKError getError() {
            return this.error;
        }

        public final Failure copy(InternalSDKError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
        }

        public final InternalSDKError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.error + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/recaptcha/ClientResult$Success;", "Lcom/disney/id/android/core/recaptcha/ClientResult;", "client", "Lcom/google/android/recaptcha/RecaptchaClient;", "<init>", "(Lcom/google/android/recaptcha/RecaptchaClient;)V", "getClient", "()Lcom/google/android/recaptcha/RecaptchaClient;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Success extends ClientResult {
        public static final int $stable = 8;
        private final RecaptchaClient client;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RecaptchaClient recaptchaClient) {
            super(null);
            Intrinsics.checkNotNullParameter(recaptchaClient, "client");
            this.client = recaptchaClient;
        }

        public static /* synthetic */ Success copy$default(Success success, RecaptchaClient recaptchaClient, int i, Object obj) {
            if ((i & 1) != 0) {
                recaptchaClient = success.client;
            }
            return success.copy(recaptchaClient);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecaptchaClient getClient() {
            return this.client;
        }

        public final Success copy(RecaptchaClient client) {
            Intrinsics.checkNotNullParameter(client, "client");
            return new Success(client);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.client, ((Success) other).client);
        }

        public final RecaptchaClient getClient() {
            return this.client;
        }

        public int hashCode() {
            return this.client.hashCode();
        }

        public String toString() {
            return "Success(client=" + this.client + ")";
        }
    }

    public /* synthetic */ ClientResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ClientResult() {
    }
}
