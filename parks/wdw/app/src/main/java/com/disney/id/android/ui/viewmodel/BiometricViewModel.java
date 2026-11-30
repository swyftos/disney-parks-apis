package com.disney.id.android.ui.viewmodel;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.BiometricOutcome;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import z5.a;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/BiometricViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "Lkotlinx/coroutines/f2;", "onAuthenticationSuccess", "()Lkotlinx/coroutines/f2;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.ERROR_CODE_KEY, "onAuthenticationFailure", "(I)Lkotlinx/coroutines/f2;", "Factory", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BiometricViewModel extends r1 {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/BiometricViewModel$Factory;", "Landroidx/lifecycle/u1$c;", "<init>", "()V", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Factory implements u1.c {
        public static final int $stable = 0;

        @NotNull
        public <T extends r1> T create(@NotNull Class<T> cls, @NotNull a aVar) {
            return (T) super.create(cls, aVar);
        }

        @NotNull
        public <T extends r1> T create(@NotNull KClass<T> kClass, @NotNull a aVar) {
            return (T) super.create(kClass, aVar);
        }

        @NotNull
        public <T extends r1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new BiometricViewModel();
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.BiometricViewModel$onAuthenticationFailure$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.BiometricViewModel$onAuthenticationFailure$1", f = "BiometricViewModel.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $errorCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$errorCode = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$errorCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BiometricResultManager biometricResultManager = BiometricResultManager.INSTANCE;
                BiometricOutcome biometricOutcomeFromErrorCode = BiometricOutcome.INSTANCE.fromErrorCode(this.$errorCode);
                this.label = 1;
                if (biometricResultManager.setOutcome(biometricOutcomeFromErrorCode, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.BiometricViewModel$onAuthenticationSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.BiometricViewModel$onAuthenticationSuccess$1", f = "BiometricViewModel.kt", i = {}, l = {13}, m = "invokeSuspend", n = {}, s = {})
    static final class C01661 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01661(Continuation<? super C01661> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01661(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BiometricResultManager biometricResultManager = BiometricResultManager.INSTANCE;
                this.label = 1;
                if (biometricResultManager.setAuthenticationResult(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public final f2 onAuthenticationFailure(int errorCode) {
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(errorCode, null), 3, (Object) null);
    }

    @NotNull
    public final f2 onAuthenticationSuccess() {
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01661(null), 3, (Object) null);
    }
}
