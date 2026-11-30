package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.pow.PowSolveResult;
import com.disney.id.android.core.pow.PowSolver;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "solve", "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult;", "envelope", "Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;", "timeoutMs", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "solveEntry", "Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult;", "entry", "Lcom/disney/id/android/uxproxy/ProofOfWorkChallenge;", "(Lcom/disney/id/android/uxproxy/ProofOfWorkChallenge;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "solveSha256Entry", "Companion", "EntryResult", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class InvisibleChallengeSolver {
    public static final int $stable = 0;
    public static final long DEFAULT_TIMEOUT_MS = 20000;
    private static final long MINIMUM_TIMEOUT_MS = 1;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "attempts", C4Constants.LogDomain.DEFAULT, "getAttempts", "()J", "Solved", "Failed", "Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult$Failed;", "Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult$Solved;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static abstract class EntryResult {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult$Failed;", "Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult;", UXProxyConstants.Telemetry.REASON_KEY, "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;", "attempts", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;J)V", "getReason", "()Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;", "getAttempts", "()J", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Failed extends EntryResult {
            public static final int $stable = 0;
            private final long attempts;

            @NotNull
            private final InvisibleChallengeResult.Reason reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(@NotNull InvisibleChallengeResult.Reason reason, long j) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, UXProxyConstants.Telemetry.REASON_KEY);
                this.reason = reason;
                this.attempts = j;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, InvisibleChallengeResult.Reason reason, long j, int i, Object obj) {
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
            public final InvisibleChallengeResult.Reason getReason() {
                return this.reason;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getAttempts() {
                return this.attempts;
            }

            @NotNull
            public final Failed copy(@NotNull InvisibleChallengeResult.Reason reason, long attempts) {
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

            @Override // com.disney.id.android.uxproxy.InvisibleChallengeSolver.EntryResult
            public long getAttempts() {
                return this.attempts;
            }

            @NotNull
            public final InvisibleChallengeResult.Reason getReason() {
                return this.reason;
            }

            public int hashCode() {
                return (this.reason.hashCode() * 31) + Long.hashCode(this.attempts);
            }

            @NotNull
            public String toString() {
                return "Failed(reason=" + this.reason + ", attempts=" + this.attempts + ")";
            }

            public /* synthetic */ Failed(InvisibleChallengeResult.Reason reason, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(reason, (i & 2) != 0 ? 0L : j);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult$Solved;", "Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver$EntryResult;", "solution", "Lcom/google/gson/JsonObject;", "attempts", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/google/gson/JsonObject;J)V", "getSolution", "()Lcom/google/gson/JsonObject;", "getAttempts", "()J", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Solved extends EntryResult {
            public static final int $stable = 8;
            private final long attempts;

            @NotNull
            private final JsonObject solution;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Solved(@NotNull JsonObject jsonObject, long j) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonObject, "solution");
                this.solution = jsonObject;
                this.attempts = j;
            }

            public static /* synthetic */ Solved copy$default(Solved solved, JsonObject jsonObject, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    jsonObject = solved.solution;
                }
                if ((i & 2) != 0) {
                    j = solved.attempts;
                }
                return solved.copy(jsonObject, j);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final JsonObject getSolution() {
                return this.solution;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getAttempts() {
                return this.attempts;
            }

            @NotNull
            public final Solved copy(@NotNull JsonObject solution, long attempts) {
                Intrinsics.checkNotNullParameter(solution, "solution");
                return new Solved(solution, attempts);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Solved)) {
                    return false;
                }
                Solved solved = (Solved) other;
                return Intrinsics.areEqual(this.solution, solved.solution) && this.attempts == solved.attempts;
            }

            @Override // com.disney.id.android.uxproxy.InvisibleChallengeSolver.EntryResult
            public long getAttempts() {
                return this.attempts;
            }

            @NotNull
            public final JsonObject getSolution() {
                return this.solution;
            }

            public int hashCode() {
                return (this.solution.hashCode() * 31) + Long.hashCode(this.attempts);
            }

            @NotNull
            public String toString() {
                return "Solved(solution=" + this.solution + ", attempts=" + this.attempts + ")";
            }

            public /* synthetic */ Solved(JsonObject jsonObject, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(jsonObject, (i & 2) != 0 ? 0L : j);
            }
        }

        public /* synthetic */ EntryResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract long getAttempts();

        private EntryResult() {
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.InvisibleChallengeSolver$solve$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.InvisibleChallengeSolver", f = "InvisibleChallengeSolver.kt", i = {0, 0, 0, 0, 0, 0}, l = {92}, m = "solve", n = {"envelope", "solutions", "entry", "timeoutMs", "perEntryTimeoutMs", "totalAttempts"}, s = {"L$0", "L$1", "L$3", "J$0", "J$1", "J$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvisibleChallengeSolver.this.solve(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.InvisibleChallengeSolver$solveSha256Entry$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.InvisibleChallengeSolver", f = "InvisibleChallengeSolver.kt", i = {0, 0, 0, 0}, l = {144}, m = "solveSha256Entry", n = {"entry", UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY, UXProxyConstants.InvisibleChallenge.DIFFICULTY_KEY, "timeoutMs"}, s = {"L$0", "L$1", "L$2", "J$0"})
    static final class C01681 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01681(Continuation<? super C01681> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvisibleChallengeSolver.this.solveSha256Entry(null, 0L, this);
        }
    }

    public static /* synthetic */ Object solve$default(InvisibleChallengeSolver invisibleChallengeSolver, PowChallengeEnvelope powChallengeEnvelope, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = DEFAULT_TIMEOUT_MS;
        }
        return invisibleChallengeSolver.solve(powChallengeEnvelope, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object solveEntry(ProofOfWorkChallenge proofOfWorkChallenge, long j, Continuation<? super EntryResult> continuation) {
        String algorithm = proofOfWorkChallenge.getAlgorithm();
        if (Intrinsics.areEqual(algorithm, "NONE")) {
            return new EntryResult.Solved(new JsonObject(), 0L, 2, null);
        }
        if (Intrinsics.areEqual(algorithm, UXProxyConstants.InvisibleChallenge.ALGORITHM_SHA256)) {
            return solveSha256Entry(proofOfWorkChallenge, j, continuation);
        }
        return new EntryResult.Failed(InvisibleChallengeResult.Reason.ALGORITHM_NOT_SUPPORTED, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object solveSha256Entry(ProofOfWorkChallenge proofOfWorkChallenge, long j, Continuation<? super EntryResult> continuation) throws NoWhenBranchMatchedException {
        C01681 c01681;
        if (continuation instanceof C01681) {
            c01681 = (C01681) continuation;
            int i = c01681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01681.label = i - Integer.MIN_VALUE;
            } else {
                c01681 = new C01681(continuation);
            }
        } else {
            c01681 = new C01681(continuation);
        }
        C01681 c01682 = c01681;
        Object objSolve = c01682.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01682.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSolve);
            String challenge = proofOfWorkChallenge.getChallenge();
            Integer difficulty = proofOfWorkChallenge.getDifficulty();
            if (challenge == null || difficulty == null) {
                return new EntryResult.Failed(InvisibleChallengeResult.Reason.INVALID_CHALLENGE, 0L, 2, null);
            }
            PowSolver powSolver = PowSolver.INSTANCE;
            int iIntValue = difficulty.intValue();
            c01682.L$0 = SpillingKt.nullOutSpilledVariable(proofOfWorkChallenge);
            c01682.L$1 = SpillingKt.nullOutSpilledVariable(challenge);
            c01682.L$2 = SpillingKt.nullOutSpilledVariable(difficulty);
            c01682.J$0 = j;
            c01682.label = 1;
            objSolve = powSolver.solve(challenge, iIntValue, j, c01682);
            if (objSolve == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSolve);
        }
        PowSolveResult powSolveResult = (PowSolveResult) objSolve;
        if (!(powSolveResult instanceof PowSolveResult.Solved)) {
            if (powSolveResult instanceof PowSolveResult.CannotSolve) {
                return new EntryResult.Failed(InvisibleChallengeResult.Reason.TIMED_OUT, ((PowSolveResult.CannotSolve) powSolveResult).getAttempts());
            }
            throw new NoWhenBranchMatchedException();
        }
        JsonObject jsonObject = new JsonObject();
        PowSolveResult.Solved solved = (PowSolveResult.Solved) powSolveResult;
        jsonObject.addProperty(UXProxyConstants.InvisibleChallenge.NONCE_KEY, String.valueOf(solved.getNonce()));
        return new EntryResult.Solved(jsonObject, solved.getAttempts());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object solve(@org.jetbrains.annotations.NotNull com.disney.id.android.uxproxy.PowChallengeEnvelope r19, long r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.id.android.uxproxy.InvisibleChallengeResult> r22) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.uxproxy.InvisibleChallengeSolver.solve(com.disney.id.android.uxproxy.PowChallengeEnvelope, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
