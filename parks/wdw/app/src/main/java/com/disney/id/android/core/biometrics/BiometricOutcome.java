package com.disney.id.android.core.biometrics;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00072\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricOutcome;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Succeeded", "Cancelled", "Failed", "Companion", "Lcom/disney/id/android/core/biometrics/BiometricOutcome$Cancelled;", "Lcom/disney/id/android/core/biometrics/BiometricOutcome$Failed;", "Lcom/disney/id/android/core/biometrics/BiometricOutcome$Succeeded;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class BiometricOutcome {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String REASON_ERROR_PREFIX = "biometricError";

    @NotNull
    public static final String REASON_LOCKOUT = "lockout";

    @NotNull
    public static final String REASON_NOT_AVAILABLE = "notAvailable";

    @NotNull
    public static final String REASON_NOT_ENROLLED = "notEnrolled";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricOutcome$Cancelled;", "Lcom/disney/id/android/core/biometrics/BiometricOutcome;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Cancelled extends BiometricOutcome {
        public static final int $stable = 0;

        @NotNull
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Cancelled);
        }

        public int hashCode() {
            return 1394241958;
        }

        @NotNull
        public String toString() {
            return "Cancelled";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricOutcome$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REASON_LOCKOUT", C4Constants.LogDomain.DEFAULT, "REASON_NOT_ENROLLED", "REASON_NOT_AVAILABLE", "REASON_ERROR_PREFIX", "fromErrorCode", "Lcom/disney/id/android/core/biometrics/BiometricOutcome;", UXProxyConstants.Telemetry.ERROR_CODE_KEY, C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BiometricOutcome fromErrorCode(int errorCode) {
            if (errorCode != 1) {
                if (errorCode != 7) {
                    switch (errorCode) {
                        case 9:
                            break;
                        case 10:
                        case 13:
                            return Cancelled.INSTANCE;
                        case 11:
                            return new Failed(BiometricOutcome.REASON_NOT_ENROLLED);
                        case 12:
                            break;
                        default:
                            return new Failed(BiometricOutcome.REASON_ERROR_PREFIX + errorCode);
                    }
                }
                return new Failed(BiometricOutcome.REASON_LOCKOUT);
            }
            return new Failed(BiometricOutcome.REASON_NOT_AVAILABLE);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricOutcome$Failed;", "Lcom/disney/id/android/core/biometrics/BiometricOutcome;", UXProxyConstants.Telemetry.REASON_KEY, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Failed extends BiometricOutcome {
        public static final int $stable = 0;

        @NotNull
        private final String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, UXProxyConstants.Telemetry.REASON_KEY);
            this.reason = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.reason;
            }
            return failed.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final Failed copy(@NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
            return new Failed(reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.reason, ((Failed) other).reason);
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failed(reason=" + this.reason + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricOutcome$Succeeded;", "Lcom/disney/id/android/core/biometrics/BiometricOutcome;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Succeeded extends BiometricOutcome {
        public static final int $stable = 0;

        @NotNull
        public static final Succeeded INSTANCE = new Succeeded();

        private Succeeded() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Succeeded);
        }

        public int hashCode() {
            return 1863387830;
        }

        @NotNull
        public String toString() {
            return "Succeeded";
        }
    }

    public /* synthetic */ BiometricOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BiometricOutcome() {
    }
}
