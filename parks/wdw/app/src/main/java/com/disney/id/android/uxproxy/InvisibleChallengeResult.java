package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeResult;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "attempts", C4Constants.LogDomain.DEFAULT, "getAttempts", "()J", "Solved", "Failed", "Reason", "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Failed;", "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Solved;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class InvisibleChallengeResult {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Failed;", "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult;", UXProxyConstants.Telemetry.REASON_KEY, "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;", "attempts", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;J)V", "getReason", "()Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;", "getAttempts", "()J", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Failed extends InvisibleChallengeResult {
        public static final int $stable = 0;
        private final long attempts;

        @NotNull
        private final Reason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull Reason reason, long j) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
            this.reason = reason;
            this.attempts = j;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, Reason reason, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                reason = failed.reason;
            }
            if ((i & 2) != 0) {
                j = failed.attempts;
            }
            return failed.copy(reason, j);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Reason getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAttempts() {
            return this.attempts;
        }

        @NotNull
        public final Failed copy(@NotNull Reason reason, long attempts) {
            Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
            return new Failed(reason, attempts);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.reason == failed.reason && this.attempts == failed.attempts;
        }

        @Override // com.disney.id.android.uxproxy.InvisibleChallengeResult
        public long getAttempts() {
            return this.attempts;
        }

        @NotNull
        public final Reason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + Long.hashCode(this.attempts);
        }

        @NotNull
        public String toString() {
            return "Failed(reason=" + this.reason + ", attempts=" + this.attempts + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "TIMED_OUT", "ALGORITHM_NOT_SUPPORTED", "INVALID_CHALLENGE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum Reason {
        TIMED_OUT,
        ALGORITHM_NOT_SUPPORTED,
        INVALID_CHALLENGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Solved;", "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult;", "encodedResponse", C4Constants.LogDomain.DEFAULT, "attempts", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;J)V", "getEncodedResponse", "()Ljava/lang/String;", "getAttempts", "()J", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Solved extends InvisibleChallengeResult {
        public static final int $stable = 0;
        private final long attempts;

        @NotNull
        private final String encodedResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Solved(@NotNull String str, long j) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "encodedResponse");
            this.encodedResponse = str;
            this.attempts = j;
        }

        public static /* synthetic */ Solved copy$default(Solved solved, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = solved.encodedResponse;
            }
            if ((i & 2) != 0) {
                j = solved.attempts;
            }
            return solved.copy(str, j);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEncodedResponse() {
            return this.encodedResponse;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAttempts() {
            return this.attempts;
        }

        @NotNull
        public final Solved copy(@NotNull String encodedResponse, long attempts) {
            Intrinsics.checkNotNullParameter(encodedResponse, "encodedResponse");
            return new Solved(encodedResponse, attempts);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Solved)) {
                return false;
            }
            Solved solved = (Solved) other;
            return Intrinsics.areEqual(this.encodedResponse, solved.encodedResponse) && this.attempts == solved.attempts;
        }

        @Override // com.disney.id.android.uxproxy.InvisibleChallengeResult
        public long getAttempts() {
            return this.attempts;
        }

        @NotNull
        public final String getEncodedResponse() {
            return this.encodedResponse;
        }

        public int hashCode() {
            return (this.encodedResponse.hashCode() * 31) + Long.hashCode(this.attempts);
        }

        @NotNull
        public String toString() {
            return "Solved(encodedResponse=" + this.encodedResponse + ", attempts=" + this.attempts + ")";
        }
    }

    public /* synthetic */ InvisibleChallengeResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract long getAttempts();

    private InvisibleChallengeResult() {
    }
}
