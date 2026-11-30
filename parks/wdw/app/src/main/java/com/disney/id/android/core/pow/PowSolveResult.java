package com.disney.id.android.core.pow;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/pow/PowSolveResult;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "attempts", C4Constants.LogDomain.DEFAULT, "getAttempts", "()J", "Solved", "CannotSolve", "Lcom/disney/id/android/core/pow/PowSolveResult$CannotSolve;", "Lcom/disney/id/android/core/pow/PowSolveResult$Solved;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class PowSolveResult {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/pow/PowSolveResult$CannotSolve;", "Lcom/disney/id/android/core/pow/PowSolveResult;", "attempts", C4Constants.LogDomain.DEFAULT, "<init>", "(J)V", "getAttempts", "()J", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class CannotSolve extends PowSolveResult {
        public static final int $stable = 0;
        private final long attempts;

        public CannotSolve(long j) {
            super(null);
            this.attempts = j;
        }

        public static /* synthetic */ CannotSolve copy$default(CannotSolve cannotSolve, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = cannotSolve.attempts;
            }
            return cannotSolve.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAttempts() {
            return this.attempts;
        }

        @NotNull
        public final CannotSolve copy(long attempts) {
            return new CannotSolve(attempts);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CannotSolve) && this.attempts == ((CannotSolve) other).attempts;
        }

        @Override // com.disney.id.android.core.pow.PowSolveResult
        public long getAttempts() {
            return this.attempts;
        }

        public int hashCode() {
            return Long.hashCode(this.attempts);
        }

        @NotNull
        public String toString() {
            return "CannotSolve(attempts=" + this.attempts + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/pow/PowSolveResult$Solved;", "Lcom/disney/id/android/core/pow/PowSolveResult;", UXProxyConstants.InvisibleChallenge.NONCE_KEY, C4Constants.LogDomain.DEFAULT, "<init>", "(J)V", "getNonce", "()J", "attempts", "getAttempts", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Solved extends PowSolveResult {
        public static final int $stable = 0;
        private final long nonce;

        public Solved(long j) {
            super(null);
            this.nonce = j;
        }

        public static /* synthetic */ Solved copy$default(Solved solved, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = solved.nonce;
            }
            return solved.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getNonce() {
            return this.nonce;
        }

        @NotNull
        public final Solved copy(long nonce) {
            return new Solved(nonce);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Solved) && this.nonce == ((Solved) other).nonce;
        }

        @Override // com.disney.id.android.core.pow.PowSolveResult
        public long getAttempts() {
            return this.nonce + 1;
        }

        public final long getNonce() {
            return this.nonce;
        }

        public int hashCode() {
            return Long.hashCode(this.nonce);
        }

        @NotNull
        public String toString() {
            return "Solved(nonce=" + this.nonce + ")";
        }
    }

    public /* synthetic */ PowSolveResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract long getAttempts();

    private PowSolveResult() {
    }
}
