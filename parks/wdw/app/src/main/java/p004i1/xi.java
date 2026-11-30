package p004i1;

import a0.a1;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014¨\u0006 "}, d2 = {"Li1/xi;", "Li1/wi;", "", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/t1;", "mutatorMutex", "<init>", "(ZZLandroidx/compose/foundation/t1;)V", "Landroidx/compose/foundation/r1;", "mutatePriority", "", "c", "(Landroidx/compose/foundation/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismiss", "()V", "onDispose", "a", "Z", "e", "()Z", "b", "Landroidx/compose/foundation/t1;", "La0/a1;", "La0/a1;", "()La0/a1;", "transition", "Lkotlinx/coroutines/n;", "d", "Lkotlinx/coroutines/n;", "job", "isVisible", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class xi implements wi {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isPersistent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t1 mutatorMutex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a1<Boolean> transition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private n<? super Unit> job;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TooltipStateImpl$show$2", f = "Tooltip.kt", i = {}, l = {1184, 1186}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15156o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f15158q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ r1 f15159r;

        /* JADX INFO: renamed from: i1.xi$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.TooltipStateImpl$show$2$1", f = "Tooltip.kt", i = {}, l = {1186}, m = "invokeSuspend", n = {}, s = {})
        static final class C0191a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f15160o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> f15161p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0191a(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C0191a> continuation) {
                super(2, continuation);
                this.f15161p = function1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0191a(this.f15161p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15160o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.f15161p;
                    this.f15160o = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1<? super Continuation<? super Unit>, ? extends Object> function1, r1 r1Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f15158q = function1;
            this.f15159r = r1Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return xi.this.new a(this.f15158q, this.f15159r, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        
            if (kotlinx.coroutines.m3.c(1500, r5, r4) == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f15156o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto Le
                if (r1 != r2) goto L14
            Le:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L12
                goto L45
            L12:
                r5 = move-exception
                goto L53
            L14:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1c:
                kotlin.ResultKt.throwOnFailure(r5)
                i1.xi r5 = p004i1.xi.this     // Catch: java.lang.Throwable -> L12
                boolean r5 = r5.getIsPersistent()     // Catch: java.lang.Throwable -> L12
                if (r5 == 0) goto L32
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.f15158q     // Catch: java.lang.Throwable -> L12
                r4.f15156o = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r5 = r5.invoke(r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L45
                goto L44
            L32:
                i1.xi$a$a r5 = new i1.xi$a$a     // Catch: java.lang.Throwable -> L12
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.f15158q     // Catch: java.lang.Throwable -> L12
                r3 = 0
                r5.<init>(r1, r3)     // Catch: java.lang.Throwable -> L12
                r4.f15156o = r2     // Catch: java.lang.Throwable -> L12
                r1 = 1500(0x5dc, double:7.41E-321)
                java.lang.Object r5 = kotlinx.coroutines.m3.c(r1, r5, r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                androidx.compose.foundation.r1 r5 = r4.f15159r
                androidx.compose.foundation.r1 r0 = androidx.compose.foundation.r1.PreventUserInput
                if (r5 == r0) goto L50
                i1.xi r4 = p004i1.xi.this
                r4.dismiss()
            L50:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L53:
                androidx.compose.foundation.r1 r0 = r4.f15159r
                androidx.compose.foundation.r1 r1 = androidx.compose.foundation.r1.PreventUserInput
                if (r0 == r1) goto L5e
                i1.xi r4 = p004i1.xi.this
                r4.dismiss()
            L5e:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: i1.xi.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1", f = "Tooltip.kt", i = {}, l = {1655}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipStateImpl$show$cancellableShow$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1654:1\n318#2,11:1655\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipStateImpl$show$cancellableShow$1\n*L\n1173#1:1655,11\n*E\n"})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f15162o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f15163p;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return xi.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15163p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                xi xiVar = xi.this;
                this.f15162o = xiVar;
                this.f15163p = 1;
                p pVar = new p(IntrinsicsKt.intercepted(this), 1);
                pVar.C();
                xiVar.a().h(Boxing.boxBoolean(true));
                xiVar.job = pVar;
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (objU == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public xi(boolean z5, boolean z6, @NotNull t1 t1Var) {
        this.isPersistent = z6;
        this.mutatorMutex = t1Var;
        this.transition = new a1<>(Boolean.valueOf(z5));
    }

    @Override // p004i1.wi
    @NotNull
    public a1<Boolean> a() {
        return this.transition;
    }

    @Override // p004i1.wi
    @Nullable
    public Object c(@NotNull r1 r1Var, @NotNull Continuation<? super Unit> continuation) {
        Object objD = this.mutatorMutex.d(r1Var, new a(new b(null), r1Var, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    @Override // p004i1.wi
    public void dismiss() {
        n<? super Unit> nVar;
        a().h(Boolean.FALSE);
        if (!getIsPersistent() || (nVar = this.job) == null) {
            return;
        }
        n.a.a(nVar, (Throwable) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getIsPersistent() {
        return this.isPersistent;
    }

    @Override // p004i1.wi
    public boolean isVisible() {
        return a().a().booleanValue() || a().b().booleanValue();
    }

    @Override // p004i1.wi
    public void onDispose() {
        n<? super Unit> nVar = this.job;
        if (nVar != null) {
            n.a.a(nVar, (Throwable) null, 1, (Object) null);
        }
    }
}
