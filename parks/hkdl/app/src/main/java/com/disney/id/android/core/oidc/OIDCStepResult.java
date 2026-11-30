package com.disney.id.android.core.oidc;

import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCStepResult;", "", "<init>", "()V", "Continue", "Failure", "Lcom/disney/id/android/core/oidc/OIDCStepResult$Continue;", "Lcom/disney/id/android/core/oidc/OIDCStepResult$Failure;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OIDCStepResult {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCStepResult$Continue;", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", "output", "Lcom/disney/id/android/core/oidc/OIDCContext;", "<init>", "(Lcom/disney/id/android/core/oidc/OIDCContext;)V", "getOutput", "()Lcom/disney/id/android/core/oidc/OIDCContext;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Continue extends OIDCStepResult {
        public static final int $stable = 0;
        private final OIDCContext output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Continue(OIDCContext oIDCContext) {
            super(null);
            Intrinsics.checkNotNullParameter(oIDCContext, "output");
            this.output = oIDCContext;
        }

        public static /* synthetic */ Continue copy$default(Continue r0, OIDCContext oIDCContext, int i, Object obj) {
            if ((i & 1) != 0) {
                oIDCContext = r0.output;
            }
            return r0.copy(oIDCContext);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OIDCContext getOutput() {
            return this.output;
        }

        public final Continue copy(OIDCContext output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new Continue(output);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Continue) && Intrinsics.areEqual(this.output, ((Continue) other).output);
        }

        public final OIDCContext getOutput() {
            return this.output;
        }

        public int hashCode() {
            return this.output.hashCode();
        }

        public String toString() {
            return "Continue(output=" + this.output + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCStepResult$Failure;", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failure extends OIDCStepResult {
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

    public /* synthetic */ OIDCStepResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OIDCStepResult() {
    }
}
