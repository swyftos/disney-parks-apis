package androidx.compose.foundation.gestures;

import androidx.compose.foundation.r1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.C0305u0;
import p001d0.j1;
import p001d0.v0;
import t2.PointerInputChange;
import x3.y;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012<\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017\u0012<\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010!JO\u0010'\u001a\u00020\u00152=\u0010&\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160#H\u0096@¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001fH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-JÏ\u0001\u0010.\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062<\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00172<\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00172\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u001eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104RL\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106RL\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104¨\u00069"}, d2 = {"Landroidx/compose/foundation/gestures/o;", "Landroidx/compose/foundation/gestures/m;", "Ld0/v0;", "state", "Lkotlin/Function1;", "Lt2/a0;", "", "canDrag", "Ld0/j1;", "orientation", "enabled", "Lf0/m;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lkotlinx/coroutines/p0;", "Lh2/e;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "", "velocity", "onDragStopped", "reverseDirection", "<init>", "(Ld0/v0;Lkotlin/jvm/functions/Function1;Ld0/j1;ZLf0/m;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "Lx3/y;", "x3", "(J)J", "y3", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/g$b;", "dragDelta", "forEachDelta", "f3", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j3", "(J)V", "k3", "o3", "()Z", "z3", "m", "Ld0/v0;", "n", "Ld0/j1;", "o", "Z", "p", "Lkotlin/jvm/functions/Function3;", "q", "r", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o extends m {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private v0 state;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j1 orientation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean startDragImmediately;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function3<? super p0, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> onDragStarted;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function3<? super p0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> onDragStopped;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/p0;", "", "<anonymous>", "(Ld0/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p001d0.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3310o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3311p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super g.b, Unit>, Continuation<? super Unit>, Object> f3312q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ o f3313r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2<? super Function1<? super g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, o oVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3312q = function2;
            this.f3313r = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(p001d0.p0 p0Var, o oVar, g.b bVar) {
            p0Var.a(C0305u0.l(oVar.y3(bVar.getDelta()), oVar.orientation));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p001d0.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3312q, this.f3313r, continuation);
            aVar.f3311p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3310o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final p001d0.p0 p0Var = (p001d0.p0) this.f3311p;
                Function2<Function1<? super g.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f3312q;
                final o oVar = this.f3313r;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.n
                    public final Object invoke(Object obj2) {
                        return o.a.d(p0Var, oVar, (g.b) obj2);
                    }
                };
                this.f3310o = 1;
                if (function2.invoke(function1, this) == coroutine_suspended) {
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
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", f = "Draggable.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3314o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3315p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f3317r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f3317r = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = o.this.new b(this.f3317r, continuation);
            bVar.f3315p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3314o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f3315p;
                Function3 function3 = o.this.onDragStarted;
                h2.e eVarD = h2.e.d(this.f3317r);
                this.f3314o = 1;
                if (function3.invoke(p0Var, eVarD, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", f = "Draggable.kt", i = {}, l = {319}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3318o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3319p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f3321r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j6, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f3321r = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = o.this.new c(this.f3321r, continuation);
            cVar.f3319p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3318o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f3319p;
                Function3 function3 = o.this.onDragStopped;
                Float fBoxFloat = Boxing.boxFloat(C0305u0.m(o.this.x3(this.f3321r), o.this.orientation));
                this.f3318o = 1;
                if (function3.invoke(p0Var, fBoxFloat, this) == coroutine_suspended) {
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

    public o(@NotNull v0 v0Var, @NotNull Function1<? super PointerInputChange, Boolean> function1, @NotNull j1 j1Var, boolean z5, @Nullable f0.m mVar, boolean z6, @NotNull Function3<? super p0, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Function3<? super p0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function4, boolean z7) {
        super(function1, z5, mVar, j1Var);
        this.state = v0Var;
        this.orientation = j1Var;
        this.startDragImmediately = z6;
        this.onDragStarted = function3;
        this.onDragStopped = function4;
        this.reverseDirection = z7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long x3(long j6) {
        return y.m(j6, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y3(long j6) {
        return h2.e.r(j6, this.reverseDirection ? -1.0f : 1.0f);
    }

    @Override // androidx.compose.foundation.gestures.m
    @Nullable
    public Object f3(@NotNull Function2<? super Function1<? super g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objB = this.state.b(r1.UserInput, new a(function2, this, null), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.m
    public void j3(long startedPosition) {
        if (!getIsAttached() || Intrinsics.areEqual(this.onDragStarted, C0305u0.f10940a)) {
            return;
        }
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, r0.UNDISPATCHED, new b(startedPosition, null), 1, (Object) null);
    }

    @Override // androidx.compose.foundation.gestures.m
    public void k3(long velocity) {
        if (!getIsAttached() || Intrinsics.areEqual(this.onDragStopped, C0305u0.f10941b)) {
            return;
        }
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, r0.UNDISPATCHED, new c(velocity, null), 1, (Object) null);
    }

    @Override // androidx.compose.foundation.gestures.m
    /* JADX INFO: renamed from: o3, reason: from getter */
    public boolean getStartDragImmediately() {
        return this.startDragImmediately;
    }

    public final void z3(@NotNull v0 state, @NotNull Function1<? super PointerInputChange, Boolean> canDrag, @NotNull j1 orientation, boolean enabled, @Nullable f0.m interactionSource, boolean startDragImmediately, @NotNull Function3<? super p0, ? super h2.e, ? super Continuation<? super Unit>, ? extends Object> onDragStarted, @NotNull Function3<? super p0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> onDragStopped, boolean reverseDirection) {
        boolean z5;
        boolean z6 = true;
        if (Intrinsics.areEqual(this.state, state)) {
            z5 = false;
        } else {
            this.state = state;
            z5 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z5 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z6 = z5;
        }
        this.onDragStarted = onDragStarted;
        this.onDragStopped = onDragStopped;
        this.startDragImmediately = startDragImmediately;
        q3(canDrag, enabled, interactionSource, orientation, z6);
    }
}
