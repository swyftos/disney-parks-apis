package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/z0;", "Lw2/x1;", "Landroidx/compose/ui/Modifier$c;", "Le0/m;", "interactionSource", "<init>", "(Le0/m;)V", "", "O2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P2", "Q2", "()V", "R2", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "Lu3/r;", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "w2", "a", "Le0/m;", "Le0/g;", "b", "Le0/g;", "hoverInteraction", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class z0 extends Modifier.c implements w2.x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private e0.m interactionSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e0.g hoverInteraction;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0}, l = {106}, m = "emitEnter", n = {"interaction"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f4345j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f4346k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f4348m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f4346k = obj;
            this.f4348m |= Integer.MIN_VALUE;
            return z0.this.O2(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {}, l = {114}, m = "emitExit", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f4349j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f4351l;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f4349j = obj;
            this.f4351l |= Integer.MIN_VALUE;
            return z0.this.P2(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4352j;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z0.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4352j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = z0.this;
                this.f4352j = 1;
                if (z0Var.O2(this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", f = "Hoverable.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4354j;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z0.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4354j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = z0.this;
                this.f4354j = 1;
                if (z0Var.P2(this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public z0(e0.m mVar) {
        this.interactionSource = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O2(Continuation<? super Unit> continuation) {
        a aVar;
        e0.g gVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f4348m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f4348m = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f4346k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f4348m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.hoverInteraction == null) {
                e0.g gVar2 = new e0.g();
                e0.m mVar = this.interactionSource;
                aVar.f4345j = gVar2;
                aVar.f4348m = 1;
                if (mVar.b(gVar2, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gVar = gVar2;
            }
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gVar = (e0.g) aVar.f4345j;
        ResultKt.throwOnFailure(obj);
        this.hoverInteraction = gVar;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P2(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f4351l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f4351l = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f4349j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f4351l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            e0.g gVar = this.hoverInteraction;
            if (gVar != null) {
                e0.h hVar = new e0.h(gVar);
                e0.m mVar = this.interactionSource;
                bVar.f4351l = 1;
                if (mVar.b(hVar, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.hoverInteraction = null;
        return Unit.INSTANCE;
    }

    private final void Q2() {
        e0.g gVar = this.hoverInteraction;
        if (gVar != null) {
            this.interactionSource.a(new e0.h(gVar));
            this.hoverInteraction = null;
        }
    }

    public final void R2(e0.m interactionSource) {
        if (Intrinsics.areEqual(this.interactionSource, interactionSource)) {
            return;
        }
        Q2();
        this.interactionSource = interactionSource;
    }

    @Override // w2.x1
    public void U1(q2.o pointerEvent, q2.q pass, long bounds) {
        if (pass == q2.q.Main) {
            int type = pointerEvent.getType();
            q2.s.Companion companion = q2.s.INSTANCE;
            if (q2.s.i(type, companion.a())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(null), 3, (Object) null);
            } else if (q2.s.i(type, companion.b())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(null), 3, (Object) null);
            }
        }
    }

    @Override // w2.x1
    public void w0() {
        Q2();
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        Q2();
    }
}
