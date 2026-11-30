package androidx.compose.foundation;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/z0;", "Lz2/x1;", "Landroidx/compose/ui/e$c;", "Lf0/m;", "interactionSource", "<init>", "(Lf0/m;)V", "", "O2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P2", "Q2", "()V", "R2", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "Lx3/r;", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "t0", "w2", "a", "Lf0/m;", "Lf0/g;", "b", "Lf0/g;", "hoverInteraction", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class z0 extends androidx.compose.ui.e.c implements z2.x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private f0.m interactionSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.g hoverInteraction;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0}, l = {106}, m = "emitEnter", n = {"interaction"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4538o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f4539p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f4541r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4539p = obj;
            this.f4541r |= androidx.customview.widget.a.INVALID_ID;
            return z0.this.O2(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {}, l = {114}, m = "emitExit", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f4542o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f4544q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4542o = obj;
            this.f4544q |= androidx.customview.widget.a.INVALID_ID;
            return z0.this.P2(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4545o;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z0.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4545o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = z0.this;
                this.f4545o = 1;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4547o;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z0.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4547o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = z0.this;
                this.f4547o = 1;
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

    public z0(@NotNull f0.m mVar) {
        this.interactionSource = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O2(Continuation<? super Unit> continuation) {
        a aVar;
        f0.g gVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f4541r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f4541r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f4539p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f4541r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.hoverInteraction == null) {
                f0.g gVar2 = new f0.g();
                f0.m mVar = this.interactionSource;
                aVar.f4538o = gVar2;
                aVar.f4541r = 1;
                if (mVar.a(gVar2, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gVar = gVar2;
            }
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gVar = (f0.g) aVar.f4538o;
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
            int i6 = bVar.f4544q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f4544q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f4542o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f4544q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            f0.g gVar = this.hoverInteraction;
            if (gVar != null) {
                f0.h hVar = new f0.h(gVar);
                f0.m mVar = this.interactionSource;
                bVar.f4544q = 1;
                if (mVar.a(hVar, bVar) == coroutine_suspended) {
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
        f0.g gVar = this.hoverInteraction;
        if (gVar != null) {
            this.interactionSource.b(new f0.h(gVar));
            this.hoverInteraction = null;
        }
    }

    public final void R2(@NotNull f0.m interactionSource) {
        if (Intrinsics.areEqual(this.interactionSource, interactionSource)) {
            return;
        }
        Q2();
        this.interactionSource = interactionSource;
    }

    @Override // z2.x1
    public void d1(@NotNull t2.o pointerEvent, @NotNull t2.q pass, long bounds) {
        if (pass == t2.q.Main) {
            int type = pointerEvent.getType();
            t2.s.Companion companion = t2.s.INSTANCE;
            if (t2.s.i(type, companion.a())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(null), 3, (Object) null);
            } else if (t2.s.i(type, companion.b())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(null), 3, (Object) null);
            }
        }
    }

    @Override // z2.x1
    public void t0() {
        Q2();
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        Q2();
    }
}
