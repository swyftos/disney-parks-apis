package com.disney.wdpro.park.dashboard.module.onboarding.client;

import android.content.Context;
import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import com.disney.wdpro.support.permissions.a0;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/client/e;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/a0;)V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()Z", "c", "", "b", "()I", com.disney.wdpro.park.analytics.a.ON_PROPERTY, "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "fetchStatus", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/disney/wdpro/support/permissions/a0;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements ClientCardSource {
    public static final int BACKGROUND_PERMISSION = 2;
    public static final int FOREGROUND_PERMISSION = 1;
    public static final int NO_PERMISSION = 0;

    @NotNull
    private final Context context;

    @NotNull
    private final a0 permissionsUtil;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.client.LocationSource$fetchStatus$2", f = "LocationSource.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super ClientCardSource.EnrollmentStatus>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = e.this;
                this.label = 1;
                obj = eVar.e(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (((Boolean) obj).booleanValue() && e.this.d() && e.this.c()) ? ClientCardSource.EnrollmentStatus.COMPLETED : ClientCardSource.EnrollmentStatus.INCOMPLETE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c<TResult> implements OnCompleteListener {
        final /* synthetic */ Continuation<Boolean> $continuation;

        /* JADX WARN: Multi-variable type inference failed */
        c(Continuation<? super Boolean> continuation) {
            this.$continuation = continuation;
        }

        public final void onComplete(Task<LocationSettingsResponse> task) {
            Intrinsics.checkNotNullParameter(task, "locationSettingsResponse");
            Continuation<Boolean> continuation = this.$continuation;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(Boolean.valueOf(task.isSuccessful())));
        }
    }

    @Inject
    public e(@NotNull Context context, @NotNull a0 a0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a0Var, "permissionsUtil");
        this.context = context;
        this.permissionsUtil = a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e(Continuation<? super Boolean> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        this.permissionsUtil.h(this.context).addOnCompleteListener(new c(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final int b() {
        if (d() && c()) {
            return 2;
        }
        return d() ? 1 : 0;
    }

    public final boolean c() {
        return this.permissionsUtil.l(this.context, jm.f.BACKGROUND_LOCATION);
    }

    public final boolean d() {
        return this.permissionsUtil.l(this.context, jm.f.LOCATION) || this.permissionsUtil.l(this.context, jm.f.LOCATION_COURSE);
    }

    @Nullable
    public Object fetchStatus(boolean z, @NotNull Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
        return q0.g(new b(null), continuation);
    }
}
