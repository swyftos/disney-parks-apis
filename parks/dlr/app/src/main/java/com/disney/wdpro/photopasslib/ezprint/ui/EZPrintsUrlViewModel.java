package com.disney.wdpro.photopasslib.ezprint.ui;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/ezprint/ui/EZPrintsUrlViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManager;", "ezPrintsUrlManager", "Lkotlin/coroutines/CoroutineContext;", "coroutineCtx", "<init>", "(Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManager;Lkotlin/coroutines/CoroutineContext;)V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "result", "", "handleResult", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "Lkotlinx/coroutines/f2;", "initEID", "()Lkotlinx/coroutines/f2;", "retry", "()V", "Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManager;", "Lkotlin/coroutines/CoroutineContext;", "Lzm0/d0;", "_ezPrintsUrlState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "ezPrintsUrlState", "Lkotlinx/coroutines/flow/StateFlow;", "getEzPrintsUrlState", "()Lkotlinx/coroutines/flow/StateFlow;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EZPrintsUrlViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<m<String>> _ezPrintsUrlState;

    @NotNull
    private final CoroutineContext coroutineCtx;

    @NotNull
    private final EZPrintsUrlManager ezPrintsUrlManager;

    @NotNull
    private final StateFlow<m<String>> ezPrintsUrlState;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ezprint.ui.EZPrintsUrlViewModel$initEID$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ezprint.ui.EZPrintsUrlViewModel$initEID$1", f = "EZPrintsUrlViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EZPrintsUrlViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EZPrintsUrlViewModel.this._ezPrintsUrlState.setValue(new m.b((Object) null, 1, (DefaultConstructorMarker) null));
                CoroutineContext coroutineContext = EZPrintsUrlViewModel.this.coroutineCtx;
                EZPrintsUrlViewModel$initEID$1$result$1 eZPrintsUrlViewModel$initEID$1$result$1 = new EZPrintsUrlViewModel$initEID$1$result$1(EZPrintsUrlViewModel.this, null);
                this.label = 1;
                obj = i.g(coroutineContext, eZPrintsUrlViewModel$initEID$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            EZPrintsUrlViewModel.this.handleResult((m) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public EZPrintsUrlViewModel(@NotNull EZPrintsUrlManager eZPrintsUrlManager, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(eZPrintsUrlManager, "ezPrintsUrlManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineCtx");
        this.ezPrintsUrlManager = eZPrintsUrlManager;
        this.coroutineCtx = coroutineContext;
        d0<m<String>> d0VarA = s0.a(new m.b((Object) null, 1, (DefaultConstructorMarker) null));
        this._ezPrintsUrlState = d0VarA;
        this.ezPrintsUrlState = k.c(d0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleResult(m<String> result) throws NoWhenBranchMatchedException {
        m.c bVar;
        d0<m<String>> d0Var = this._ezPrintsUrlState;
        if (result instanceof m.c) {
            bVar = new m.c(((m.c) result).a());
        } else if (result instanceof m.a) {
            Throwable thA = ((m.a) result).a();
            if (thA != null) {
                thA.getMessage();
            }
            bVar = new m.a((Object) null, (Throwable) null, 3, (DefaultConstructorMarker) null);
        } else {
            if (!(result instanceof m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = new m.b((Object) null, 1, (DefaultConstructorMarker) null);
        }
        d0Var.setValue(bVar);
    }

    @NotNull
    public final StateFlow<m<String>> getEzPrintsUrlState() {
        return this.ezPrintsUrlState;
    }

    @NotNull
    public final f2 initEID() {
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void retry() {
        initEID();
    }
}
