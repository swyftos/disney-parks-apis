package androidx.compose.foundation;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001PB3\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u001b\u0010!\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\r*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00107\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010$R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u0004\u0018\u00010G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Landroidx/compose/foundation/t0;", "Lz2/m;", "Lz2/c2;", "Lz2/v;", "Lz2/h;", "Lz2/k1;", "Lz2/k2;", "Lf0/m;", "interactionSource", "Landroidx/compose/ui/focus/s;", "focusability", "Lkotlin/Function1;", "", "", "onFocusChange", "<init>", "(Lf0/m;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lg2/q;", "previousState", "currentState", "b3", "(Lg2/q;Lg2/q;)V", "Lx2/p0;", "d3", "()Lx2/p0;", "a3", "()V", "isFocused", "W2", "(Z)V", "V2", "Lf0/j;", "interaction", "X2", "(Lf0/m;Lf0/j;)V", "c3", "()Z", "f3", "(Lf0/m;)V", "Lg3/g0;", "C0", "(Lg3/g0;)V", "x2", "p1", "Lx2/r;", "coordinates", "x", "(Lx2/r;)V", "c", "Lf0/m;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Z", "q2", "shouldAutoInvalidate", "Lf0/d;", "f", "Lf0/d;", "focusedInteraction", "Lx2/p0$a;", "g", "Lx2/p0$a;", "pinnedHandle", "h", "Lx2/r;", "globalLayoutCoordinates", "Landroidx/compose/ui/focus/o;", "i", "Landroidx/compose/ui/focus/o;", "focusTargetNode", "Landroidx/compose/foundation/u0;", "Z2", "()Landroidx/compose/foundation/u0;", "focusedBoundsObserver", "", "V0", "()Ljava/lang/Object;", "traverseKey", "j", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t0 extends z2.m implements z2.c2, z2.v, z2.h, z2.k1, z2.k2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final a f4343j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f4344k = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.m interactionSource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function1<Boolean, Unit> onFocusChange;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.d focusedInteraction;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.p0.a pinnedHandle;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.r globalLayoutCoordinates;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.focus.o focusTargetNode;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/t0$a;", "", "<init>", "()V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Boolean> {
        b(Object obj) {
            super(0, obj, t0.class, "requestFocus", "requestFocus()Z", 0);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((t0) ((CallableReference) this).receiver).c3());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.FocusableNode$emitWithFallback$1", f = "Focusable.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4352o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.m f4353p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.j f4354q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.i1 f4355r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f0.m mVar, f0.j jVar, kotlinx.coroutines.i1 i1Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4353p = mVar;
            this.f4354q = jVar;
            this.f4355r = i1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f4353p, this.f4354q, this.f4355r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4352o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = this.f4353p;
                f0.j jVar = this.f4354q;
                this.f4352o = 1;
                if (mVar.a(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            kotlinx.coroutines.i1 i1Var = this.f4355r;
            if (i1Var != null) {
                i1Var.dispose();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends FunctionReferenceImpl implements Function2<g2.q, g2.q, Unit> {
        d(Object obj) {
            super(2, obj, t0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(g2.q qVar, g2.q qVar2) throws KotlinNothingValueException {
            ((t0) ((CallableReference) this).receiver).b3(qVar, qVar2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws KotlinNothingValueException {
            a((g2.q) obj, (g2.q) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.FocusableNode$onFocusStateChange$1", f = "Focusable.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4356o;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t0.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4356o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                t0 t0Var = t0.this;
                this.f4356o = 1;
                if (d3.b.b(t0Var, null, this, 1, null) == coroutine_suspended) {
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

    public /* synthetic */ t0(f0.m mVar, int i6, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, i6, function1);
    }

    private final void V2() {
        f0.d dVar;
        f0.m mVar = this.interactionSource;
        if (mVar != null && (dVar = this.focusedInteraction) != null) {
            mVar.b(new f0.e(dVar));
        }
        this.focusedInteraction = null;
    }

    private final void W2(boolean isFocused) {
        f0.m mVar = this.interactionSource;
        if (mVar != null) {
            if (!isFocused) {
                f0.d dVar = this.focusedInteraction;
                if (dVar != null) {
                    X2(mVar, new f0.e(dVar));
                    this.focusedInteraction = null;
                    return;
                }
                return;
            }
            f0.d dVar2 = this.focusedInteraction;
            if (dVar2 != null) {
                X2(mVar, new f0.e(dVar2));
                this.focusedInteraction = null;
            }
            f0.d dVar3 = new f0.d();
            X2(mVar, dVar3);
            this.focusedInteraction = dVar3;
        }
    }

    private final void X2(final f0.m mVar, final f0.j jVar) {
        if (!getIsAttached()) {
            mVar.b(jVar);
        } else {
            kotlinx.coroutines.f2 f2Var = l2().getCoroutineContext().get(kotlinx.coroutines.f2.f0);
            kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(mVar, jVar, f2Var != null ? f2Var.invokeOnCompletion(new Function1() { // from class: androidx.compose.foundation.r0
                public final Object invoke(Object obj) {
                    return t0.Y2(mVar, jVar, (Throwable) obj);
                }
            }) : null, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(f0.m mVar, f0.j jVar, Throwable th) {
        mVar.b(jVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final u0 Z2() throws KotlinNothingValueException {
        if (getIsAttached()) {
            z2.k2 k2VarA = z2.l2.a(this, u0.INSTANCE);
            if (k2VarA instanceof u0) {
                return (u0) k2VarA;
            }
        }
        return null;
    }

    private final void a3() {
        u0 u0VarZ2;
        x2.r rVar = this.globalLayoutCoordinates;
        if (rVar != null) {
            Intrinsics.checkNotNull(rVar);
            if (!rVar.t() || (u0VarZ2 = Z2()) == null) {
                return;
            }
            u0VarZ2.M2(this.globalLayoutCoordinates);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void b3(g2.q previousState, g2.q currentState) throws KotlinNothingValueException {
        boolean zIsFocused;
        if (getIsAttached() && (zIsFocused = currentState.isFocused()) != previousState.isFocused()) {
            Function1<Boolean, Unit> function1 = this.onFocusChange;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zIsFocused));
            }
            if (zIsFocused) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(null), 3, (Object) null);
                x2.p0 p0VarD3 = d3();
                this.pinnedHandle = p0VarD3 != null ? p0VarD3.a() : null;
                a3();
            } else {
                x2.p0.a aVar = this.pinnedHandle;
                if (aVar != null) {
                    aVar.release();
                }
                this.pinnedHandle = null;
                u0 u0VarZ2 = Z2();
                if (u0VarZ2 != null) {
                    u0VarZ2.M2(null);
                }
            }
            z2.d2.b(this);
            W2(zIsFocused);
        }
    }

    private final x2.p0 d3() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        z2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.s0
            public final Object invoke() {
                return t0.e3(objectRef, this);
            }
        });
        return (x2.p0) objectRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(Ref.ObjectRef objectRef, t0 t0Var) {
        objectRef.element = z2.i.a(t0Var, x2.q0.a());
        return Unit.INSTANCE;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
        p002g3.d0.i0(g0Var, this.focusTargetNode.Z0().isFocused());
        p002g3.d0.U(g0Var, null, new b(this), 1, null);
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: V0 */
    public Object getTraverseKey() {
        return f4343j;
    }

    public final boolean c3() {
        return androidx.compose.ui.focus.o.a0(this.focusTargetNode, 0, 1, null);
    }

    public final void f3(@Nullable f0.m interactionSource) {
        if (Intrinsics.areEqual(this.interactionSource, interactionSource)) {
            return;
        }
        V2();
        this.interactionSource = interactionSource;
    }

    @Override // z2.k1
    public void p1() {
        x2.p0 p0VarD3 = d3();
        if (this.focusTargetNode.Z0().isFocused()) {
            x2.p0.a aVar = this.pinnedHandle;
            if (aVar != null) {
                aVar.release();
            }
            this.pinnedHandle = p0VarD3 != null ? p0VarD3.a() : null;
        }
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // z2.v
    public void x(@NotNull x2.r coordinates) throws KotlinNothingValueException {
        this.globalLayoutCoordinates = coordinates;
        if (this.focusTargetNode.Z0().isFocused()) {
            if (coordinates.t()) {
                a3();
                return;
            }
            u0 u0VarZ2 = Z2();
            if (u0VarZ2 != null) {
                u0VarZ2.M2(null);
            }
        }
    }

    @Override // androidx.compose.ui.e.c
    public void x2() {
        x2.p0.a aVar = this.pinnedHandle;
        if (aVar != null) {
            aVar.release();
        }
        this.pinnedHandle = null;
    }

    public /* synthetic */ t0(f0.m mVar, int i6, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, (i7 & 2) != 0 ? androidx.compose.ui.focus.s.INSTANCE.a() : i6, (i7 & 4) != 0 ? null : function1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private t0(f0.m mVar, int i6, Function1<? super Boolean, Unit> function1) {
        this.interactionSource = mVar;
        this.onFocusChange = function1;
        this.focusTargetNode = (androidx.compose.ui.focus.o) M2(androidx.compose.ui.focus.p.a(i6, new d(this)));
    }
}
