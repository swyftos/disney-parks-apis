package com.disney.id.android.ui.viewmodel;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.BiometricOutcome;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import oo0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.j0;
import po0.k;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/BiometricResultManager;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/id/android/core/biometrics/BiometricOutcome;", "outcome", C4Constants.LogDomain.DEFAULT, "setOutcome", "(Lcom/disney/id/android/core/biometrics/BiometricOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.RESULT_KEY, "setAuthenticationResult", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitOutcome", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAuthenticationResult", "Lpo0/c0;", "authenticationResult", "Lpo0/c0;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BiometricResultManager {

    @NotNull
    public static final BiometricResultManager INSTANCE = new BiometricResultManager();

    @NotNull
    private static final c0<BiometricOutcome> authenticationResult = j0.b(0, 0, (a) null, 6, (Object) null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.BiometricResultManager$awaitAuthenticationResult$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.BiometricResultManager", f = "BiometricResultManager.kt", i = {}, l = {23}, m = "awaitAuthenticationResult", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BiometricResultManager.this.awaitAuthenticationResult(this);
        }
    }

    private BiometricResultManager() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object awaitAuthenticationResult(@NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwaitOutcome = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitOutcome);
            anonymousClass1.label = 1;
            objAwaitOutcome = awaitOutcome(anonymousClass1);
            if (objAwaitOutcome == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitOutcome);
        }
        return Boxing.boxBoolean(objAwaitOutcome instanceof BiometricOutcome.Succeeded);
    }

    @Nullable
    public final Object awaitOutcome(@NotNull Continuation<? super BiometricOutcome> continuation) {
        return k.B(authenticationResult, continuation);
    }

    @Nullable
    public final Object setAuthenticationResult(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object outcome = setOutcome(z ? BiometricOutcome.Succeeded.INSTANCE : BiometricOutcome.Cancelled.INSTANCE, continuation);
        return outcome == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? outcome : Unit.INSTANCE;
    }

    @Nullable
    public final Object setOutcome(@NotNull BiometricOutcome biometricOutcome, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = authenticationResult.emit(biometricOutcome, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
