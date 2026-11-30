package com.disney.id.android.core.pow;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/pow/PowSolver;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "SHA_256", C4Constants.LogDomain.DEFAULT, "BITS_PER_BYTE", C4Constants.LogDomain.DEFAULT, "INT_TO_BYTE_LEADING_ZEROS", "solve", "Lcom/disney/id/android/core/pow/PowSolveResult;", UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY, UXProxyConstants.InvisibleChallenge.DIFFICULTY_KEY, "timeoutMs", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countLeadingZeroBits", "bytes", C4Constants.LogDomain.DEFAULT, "countLeadingZeroBits$IdentitySDK_release", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PowSolver {
    public static final int $stable = 0;
    private static final int BITS_PER_BYTE = 8;

    @NotNull
    public static final PowSolver INSTANCE = new PowSolver();
    private static final int INT_TO_BYTE_LEADING_ZEROS = 24;

    @NotNull
    private static final String SHA_256 = "SHA-256";

    /* JADX INFO: renamed from: com.disney.id.android.core.pow.PowSolver$solve$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/id/android/core/pow/PowSolveResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/id/android/core/pow/PowSolveResult;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.core.pow.PowSolver$solve$2", f = "PowSolver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super PowSolveResult>, Object> {
        final /* synthetic */ String $challenge;
        final /* synthetic */ int $difficulty;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, String str, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.$challenge = str;
            this.$difficulty = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$timeoutMs, this.$challenge, this.$difficulty, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MessageDigest messageDigest = MessageDigest.getInstance(PowSolver.SHA_256);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = 0;
            while (q0.i(p0Var) && System.currentTimeMillis() - jCurrentTimeMillis <= this.$timeoutMs) {
                byte[] bytes = (this.$challenge + j).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                PowSolver powSolver = PowSolver.INSTANCE;
                Intrinsics.checkNotNull(bArrDigest);
                if (powSolver.countLeadingZeroBits$IdentitySDK_release(bArrDigest) >= this.$difficulty) {
                    return new PowSolveResult.Solved(j);
                }
                j++;
            }
            return new PowSolveResult.CannotSolve(j);
        }

        public final Object invoke(p0 p0Var, Continuation<? super PowSolveResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private PowSolver() {
    }

    public final int countLeadingZeroBits$IdentitySDK_release(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i = 0;
        for (byte b : bytes) {
            int i2 = b & 255;
            if (i2 != 0) {
                return i + (Integer.numberOfLeadingZeros(i2) - 24);
            }
            i += 8;
        }
        return i;
    }

    @Nullable
    public final Object solve(@NotNull String str, int i, long j, @NotNull Continuation<? super PowSolveResult> continuation) {
        return i.g(g1.a(), new AnonymousClass2(j, str, i, null), continuation);
    }
}
