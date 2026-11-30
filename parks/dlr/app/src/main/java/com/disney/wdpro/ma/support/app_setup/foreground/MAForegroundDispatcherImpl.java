package com.disney.wdpro.ma.support.app_setup.foreground;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundDispatcherImpl;", "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundDispatcher;", "Landroidx/lifecycle/DefaultLifecycleObserver;", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundTask;", "foregroundTasks", "<init>", "(Ljava/util/Set;)V", MAAnalyticsSList.EMPTY, "initialize", "()V", "Landroidx/lifecycle/e0;", "owner", "onStop", "(Landroidx/lifecycle/e0;)V", "Ljava/util/Set;", "processLifecycleOwner", "Landroidx/lifecycle/e0;", "Lkotlinx/coroutines/p0;", "foregroundTaskScope", "Lkotlinx/coroutines/p0;", "ma-app-setup_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAForegroundDispatcherImpl implements MAForegroundDispatcher, DefaultLifecycleObserver {

    @NotNull
    private final p0 foregroundTaskScope;

    @NotNull
    private final Set<MAForegroundTask> foregroundTasks;

    @NotNull
    private final e0 processLifecycleOwner;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcherImpl$initialize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcherImpl$initialize$1", f = "MAForegroundDispatcher.kt", i = {0}, l = {42}, m = "invokeSuspend", n = {"task"}, s = {"L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAForegroundDispatcherImpl.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = MAForegroundDispatcherImpl.this.foregroundTasks.iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                MAForegroundTask mAForegroundTask = (MAForegroundTask) it.next();
                this.L$0 = it;
                this.L$1 = SpillingKt.nullOutSpilledVariable(mAForegroundTask);
                this.label = 1;
                if (mAForegroundTask.execute(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MAForegroundDispatcherImpl(@NotNull Set<MAForegroundTask> set) {
        Intrinsics.checkNotNullParameter(set, "foregroundTasks");
        this.foregroundTasks = set;
        e0 e0VarA = x0.i.a();
        this.processLifecycleOwner = e0VarA;
        this.foregroundTaskScope = q0.j(q0.a(g1.a()), b3.b((f2) null, 1, (Object) null));
        e0VarA.getLifecycle().a(this);
    }

    @Override // com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcher
    public void initialize() {
        i.d(this.foregroundTaskScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public /* bridge */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public /* bridge */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public /* bridge */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public void onStop(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (q0.i(this.foregroundTaskScope)) {
            q0.f(this.foregroundTaskScope, (CancellationException) null, 1, (Object) null);
        }
    }
}
