package com.disney.wdpro.dash.util;

import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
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
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.j0;

/* JADX INFO: loaded from: classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dash/util/a;", "", "Lkotlinx/coroutines/l0;", com.disney.wdpro.commons.di.c.IO_DISPATCHER, "<init>", "(Lkotlinx/coroutines/l0;)V", "Lkotlinx/coroutines/f2;", "b", "()Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Lpo0/c0;", "Lcom/disney/wdpro/dash/util/c;", "_sharedNotifier", "Lpo0/c0;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final c0<c> _sharedNotifier;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.dash.util.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.util.CBAuthNotifier$onLogOut$1", f = "CBAuthNotifier.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0028a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C0028a(Continuation<? super C0028a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0028a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = a.this._sharedNotifier;
                i iVar = i.INSTANCE;
                this.label = 1;
                if (c0Var.emit(iVar, this) == coroutine_suspended) {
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

    @Inject
    public a(@Named(com.disney.wdpro.commons.di.c.IO_DISPATCHER) @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, com.disney.wdpro.commons.di.c.IO_DISPATCHER);
        this.ioDispatcher = l0Var;
        this.coroutineScope = q0.a(b3.b((f2) null, 1, (Object) null).plus(l0Var));
        this._sharedNotifier = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
    }

    @NotNull
    public final f2 b() {
        return kotlinx.coroutines.i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new C0028a(null), 3, (Object) null);
    }
}
