package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.m;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import p002c0.C0334u0;
import p002c0.j1;
import p002c0.l0;
import q2.PointerInputChange;
import q2.j0;
import q2.t0;
import q2.v0;
import u3.y;
import u3.z;
import w2.x1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b!\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJO\u0010%\u001a\u00020\u000e2=\u0010$\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\"\u0012\u0006\u0012\u0004\u0018\u00010#0\u001dH¦@¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010*J\u000f\u0010.\u001a\u00020\u0005H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010\u0010J'\u00107\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b9\u0010\u0010J\r\u0010:\u001a\u00020\u000e¢\u0006\u0004\b:\u0010\u0010JO\u0010<\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010;\u001a\u00020\u0005¢\u0006\u0004\b<\u0010=R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R<\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR$\u0010\u0007\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u00058\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010/R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010@\u001a\u0004\u0018\u00010\b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010BR\u001e\u0010R\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010FR\u0016\u0010[\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Landroidx/compose/foundation/gestures/m;", "Lw2/m;", "Lw2/x1;", "Lkotlin/Function1;", "Lq2/a0;", "", "canDrag", "enabled", "Le0/m;", "interactionSource", "Lc0/j1;", "orientationLock", "<init>", "(Lkotlin/jvm/functions/Function1;ZLe0/m;Lc0/j1;)V", "", "p3", "()V", "Lq2/v0;", "i3", "()Lq2/v0;", "Landroidx/compose/foundation/gestures/g$c;", "event", "m3", "(Landroidx/compose/foundation/gestures/g$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/g$d;", "n3", "(Landroidx/compose/foundation/gestures/g$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/g$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "f3", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le2/e;", "startedPosition", "j3", "(J)V", "Lu3/y;", "velocity", "k3", "o3", "()Z", "w2", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "Lu3/r;", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "e3", "shouldResetPointerInputHandling", "q3", "(Lkotlin/jvm/functions/Function1;ZLe0/m;Lc0/j1;Z)V", "c", "Lc0/j1;", "value", "d", "Lkotlin/jvm/functions/Function1;", "g3", "()Lkotlin/jvm/functions/Function1;", "e", "Z", "h3", "f", "Le0/m;", "getInteractionSource", "()Le0/m;", "g", "_canDrag", "Lkn0/g;", "Landroidx/compose/foundation/gestures/g;", "h", "Lkn0/g;", "channel", "Le0/b;", "i", "Le0/b;", "dragInteraction", "j", "isListeningForEvents", "k", "J", "nodeOffset", "l", "Lq2/v0;", "pointerInputNode", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,671:1\n1#2:672\n*E\n"})
public abstract class m extends w2.m implements x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j1 orientationLock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function1<? super PointerInputChange, Boolean> canDrag;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private e0.m interactionSource;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private kn0.g<g> channel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private e0.b dragInteraction;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isListeningForEvents;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private v0 pointerInputNode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Function1<PointerInputChange, Boolean> _canDrag = new Function1() { // from class: c0.o0
        public final Object invoke(Object obj) {
            return Boolean.valueOf(m.T2(this.f10417a, (PointerInputChange) obj));
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long nodeOffset = e2.e.INSTANCE.c();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.m$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1", f = "Draggable.kt", i = {0}, l = {543}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
        static final class C0036a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f3089j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f3090k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ j0 f3091l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ m f3092m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ Function3<PointerInputChange, PointerInputChange, e2.e, Unit> f3093n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ Function1<PointerInputChange, Unit> f3094o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f3095p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function0<Boolean> f3096q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function2<PointerInputChange, e2.e, Unit> f3097r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0036a(j0 j0Var, m mVar, Function3<? super PointerInputChange, ? super PointerInputChange, ? super e2.e, Unit> function3, Function1<? super PointerInputChange, Unit> function1, Function0<Unit> function0, Function0<Boolean> function2, Function2<? super PointerInputChange, ? super e2.e, Unit> function4, Continuation<? super C0036a> continuation) {
                super(2, continuation);
                this.f3091l = j0Var;
                this.f3092m = mVar;
                this.f3093n = function3;
                this.f3094o = function1;
                this.f3095p = function0;
                this.f3096q = function2;
                this.f3097r = function4;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0036a c0036a = new C0036a(this.f3091l, this.f3092m, this.f3093n, this.f3094o, this.f3095p, this.f3096q, this.f3097r, continuation);
                c0036a.f3090k = obj;
                return c0036a;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x0054  */
            /* JADX WARN: Code duplicated, block: B:29:0x0066  */
            public final Object invokeSuspend(Object obj) {
                p0 p0Var;
                C0036a c0036a;
                CancellationException cancellationException;
                kn0.g gVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f3089j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p0Var = (p0) this.f3090k;
                    try {
                        j0 j0Var = this.f3091l;
                        j1 j1Var = this.f3092m.orientationLock;
                        Function3<PointerInputChange, PointerInputChange, e2.e, Unit> function3 = this.f3093n;
                        Function1<PointerInputChange, Unit> function1 = this.f3094o;
                        Function0<Unit> function0 = this.f3095p;
                        Function0<Boolean> function2 = this.f3096q;
                        Function2<PointerInputChange, e2.e, Unit> function4 = this.f3097r;
                        this.f3090k = p0Var;
                        this.f3089j = 1;
                        c0036a = this;
                        try {
                            if (l0.n(j0Var, j1Var, function3, function1, function0, function2, function4, c0036a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (CancellationException e7) {
                            e = e7;
                            cancellationException = e;
                            gVar = c0036a.f3092m.channel;
                            if (gVar != null) {
                                kn0.k.b(gVar.d(g.a.f3064a));
                            }
                            if (!q0.i(p0Var)) {
                                throw cancellationException;
                            }
                        }
                    } catch (CancellationException e8) {
                        e = e8;
                        c0036a = this;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p0Var = (p0) this.f3090k;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (CancellationException e9) {
                        cancellationException = e9;
                        c0036a = this;
                        gVar = c0036a.f3092m.channel;
                        if (gVar != null) {
                            kn0.k.b(gVar.d(g.a.f3064a));
                        }
                        if (!q0.i(p0Var)) {
                            throw cancellationException;
                        }
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(m mVar, r2.d dVar, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, e2.e eVar) {
            mVar.nodeOffset = e2.e.INSTANCE.c();
            if (((Boolean) mVar.g3().invoke(pointerInputChange)).booleanValue()) {
                if (!mVar.isListeningForEvents) {
                    if (mVar.channel == null) {
                        mVar.channel = kn0.j.b(Integer.MAX_VALUE, (kn0.a) null, (Function1) null, 6, (Object) null);
                    }
                    mVar.p3();
                }
                r2.e.c(dVar, pointerInputChange);
                long jP = e2.e.p(pointerInputChange2.getPosition(), eVar.getPackedValue());
                kn0.g gVar = mVar.channel;
                if (gVar != null) {
                    kn0.k.b(gVar.d(new g.c(jP, null)));
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(r2.d dVar, j0 j0Var, m mVar, PointerInputChange pointerInputChange) {
            r2.e.c(dVar, pointerInputChange);
            float fH = j0Var.getViewConfiguration().h();
            long jB = dVar.b(z.a(fH, fH));
            dVar.e();
            kn0.g gVar = mVar.channel;
            if (gVar != null) {
                kn0.k.b(gVar.d(new g.d(C0334u0.n(jB), null)));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(m mVar) {
            kn0.g gVar = mVar.channel;
            if (gVar != null) {
                kn0.k.b(gVar.d(g.a.f3064a));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(m mVar) {
            return !mVar.getStartDragImmediately();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit j(m mVar, Ref.LongRef longRef, r2.d dVar, PointerInputChange pointerInputChange, e2.e eVar) {
            if (androidx.compose.foundation.j0.isAdjustPointerInputChangeOffsetForVelocityTrackerEnabled) {
                long jG = u2.s.g(w2.k.n(mVar));
                if (!e2.e.j(jG, longRef.element)) {
                    mVar.nodeOffset = e2.e.q(mVar.nodeOffset, e2.e.p(jG, longRef.element));
                }
                longRef.element = jG;
            }
            r2.e.d(dVar, pointerInputChange, mVar.nodeOffset);
            kn0.g gVar = mVar.channel;
            if (gVar != null) {
                kn0.k.b(gVar.d(new g.b(eVar.getPackedValue(), null)));
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(final j0 j0Var, Continuation<? super Unit> continuation) {
            final r2.d dVar = new r2.d();
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = androidx.compose.foundation.j0.isAdjustPointerInputChangeOffsetForVelocityTrackerEnabled ? u2.s.g(w2.k.n(m.this)) : e2.e.INSTANCE.c();
            final m mVar = m.this;
            Function3 function3 = new Function3() { // from class: androidx.compose.foundation.gestures.h
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.a.f(mVar, dVar, (PointerInputChange) obj, (PointerInputChange) obj2, (e2.e) obj3);
                }
            };
            final m mVar2 = m.this;
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.i
                public final Object invoke(Object obj) {
                    return m.a.g(dVar, j0Var, mVar2, (PointerInputChange) obj);
                }
            };
            final m mVar3 = m.this;
            Function0 function0 = new Function0() { // from class: androidx.compose.foundation.gestures.j
                public final Object invoke() {
                    return m.a.h(mVar3);
                }
            };
            final m mVar4 = m.this;
            Function0 function2 = new Function0() { // from class: androidx.compose.foundation.gestures.k
                public final Object invoke() {
                    return Boolean.valueOf(m.a.i(mVar4));
                }
            };
            final m mVar5 = m.this;
            Object objG = q0.g(new C0036a(j0Var, m.this, function3, function1, function0, function2, new Function2() { // from class: androidx.compose.foundation.gestures.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.a.j(mVar5, longRef, dVar, (PointerInputChange) obj, (e2.e) obj2);
                }
            }, null), continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {}, l = {583}, m = "processDragCancel", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f3098j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f3100l;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3098j = obj;
            this.f3100l |= Integer.MIN_VALUE;
            return m.this.l3(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0, 1, 1}, l = {565, 568}, m = "processDragStart", n = {"event", "event", "interaction"}, s = {"L$0", "L$0", "L$1"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3101j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f3102k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f3103l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f3105n;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3103l = obj;
            this.f3105n |= Integer.MIN_VALUE;
            return m.this.m3(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0}, l = {575}, m = "processDragStop", n = {"event"}, s = {"L$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f3107k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f3109m;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3107k = obj;
            this.f3109m |= Integer.MIN_VALUE;
            return m.this.n3(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {436, 438, 440, 447, 449, 452}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3110j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f3111k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f3112l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private /* synthetic */ Object f3113m;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/g$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "processDelta", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", i = {0}, l = {443}, m = "invokeSuspend", n = {"processDelta"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function2<Function1<? super g.b, ? extends Unit>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f3115j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f3116k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f3117l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<g> f3118m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ m f3119n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.ObjectRef<g> objectRef, m mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f3118m = objectRef;
                this.f3119n = mVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Function1<? super g.b, Unit> function1, Continuation<? super Unit> continuation) {
                return create(function1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f3118m, this.f3119n, continuation);
                aVar.f3117l = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            public final Object invokeSuspend(Object obj) {
                Function1 function1;
                Object obj2;
                g gVar;
                Ref.ObjectRef<g> objectRef;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f3116k;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    function1 = (Function1) this.f3117l;
                    obj2 = this.f3118m.element;
                    if (!(obj2 instanceof g.d) || (obj2 instanceof g.a)) {
                        return Unit.INSTANCE;
                    }
                    gVar = null;
                    g.b bVar = obj2 instanceof g.b ? (g.b) obj2 : null;
                    if (bVar != null) {
                        function1.invoke(bVar);
                    }
                    objectRef = this.f3118m;
                    kn0.g gVar2 = this.f3119n.channel;
                    if (gVar2 != null) {
                        this.f3117l = function1;
                        this.f3115j = objectRef;
                        this.f3116k = 1;
                        obj = gVar2.m(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    objectRef.element = gVar;
                    obj2 = this.f3118m.element;
                    if (obj2 instanceof g.d) {
                    }
                    return Unit.INSTANCE;
                }
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.f3115j;
                function1 = (Function1) this.f3117l;
                ResultKt.throwOnFailure(obj);
                gVar = (g) obj;
                objectRef.element = gVar;
                obj2 = this.f3118m.element;
                if (obj2 instanceof g.d) {
                }
                return Unit.INSTANCE;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = m.this.new e(continuation);
            eVar.f3113m = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034 A[PHI: r1 r3
  0x0034: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0034: PHI (r3v8 kotlinx.coroutines.p0) = (r3v5 kotlinx.coroutines.p0), (r3v11 kotlinx.coroutines.p0) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x005e A[PHI: r4
  0x005e: PHI (r4v7 kotlinx.coroutines.p0) = 
  (r4v0 kotlinx.coroutines.p0)
  (r4v3 kotlinx.coroutines.p0)
  (r4v3 kotlinx.coroutines.p0)
  (r4v3 kotlinx.coroutines.p0)
  (r4v5 kotlinx.coroutines.p0)
  (r4v8 kotlinx.coroutines.p0)
 binds: [B:18:0x0056, B:45:0x00dc, B:47:0x00eb, B:41:0x00d5, B:30:0x008e, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x0064  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:26:0x0082  */
        /* JADX WARN: Code duplicated, block: B:31:0x0090  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00da A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00de A[Catch: CancellationException -> 0x00d8, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d5 -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00dc -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00eb -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fb -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.m.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public m(Function1<? super PointerInputChange, Boolean> function1, boolean z6, e0.m mVar, j1 j1Var) {
        this.orientationLock = j1Var;
        this.canDrag = function1;
        this.enabled = z6;
        this.interactionSource = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(m mVar, PointerInputChange pointerInputChange) {
        return ((Boolean) mVar.canDrag.invoke(pointerInputChange)).booleanValue();
    }

    private final v0 i3() {
        return t0.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l3(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f3100l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f3100l = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f3098j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f3100l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            e0.b bVar2 = this.dragInteraction;
            if (bVar2 != null) {
                e0.m mVar = this.interactionSource;
                if (mVar != null) {
                    e0.a aVar = new e0.a(bVar2);
                    bVar.f3100l = 1;
                    if (mVar.b(aVar, bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            k3(y.INSTANCE.a());
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.dragInteraction = null;
        k3(y.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m3(g.c cVar, Continuation<? super Unit> continuation) {
        c cVar2;
        e0.m mVar;
        e0.b bVar;
        g.c cVar3;
        e0.b bVar2;
        if (continuation instanceof c) {
            cVar2 = (c) continuation;
            int i6 = cVar2.f3105n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar2.f3105n = i6 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(continuation);
            }
        } else {
            cVar2 = new c(continuation);
        }
        Object obj = cVar2.f3103l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar2.f3105n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            e0.b bVar3 = this.dragInteraction;
            if (bVar3 != null && (mVar = this.interactionSource) != null) {
                e0.a aVar = new e0.a(bVar3);
                cVar2.f3101j = cVar;
                cVar2.f3105n = 1;
                if (mVar.b(aVar, cVar2) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            this.dragInteraction = bVar;
            j3(cVar.getStartPoint());
            return Unit.INSTANCE;
        }
        if (i7 == 1) {
            cVar = (g.c) cVar2.f3101j;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (e0.b) cVar2.f3102k;
            cVar3 = (g.c) cVar2.f3101j;
            ResultKt.throwOnFailure(obj);
        }
        bVar = bVar2;
        cVar = cVar3;
        this.dragInteraction = bVar;
        j3(cVar.getStartPoint());
        return Unit.INSTANCE;
        bVar = new e0.b();
        e0.m mVar2 = this.interactionSource;
        if (mVar2 != null) {
            cVar2.f3101j = cVar;
            cVar2.f3102k = bVar;
            cVar2.f3105n = 2;
            if (mVar2.b(bVar, cVar2) != coroutine_suspended) {
                cVar3 = cVar;
                bVar2 = bVar;
                bVar = bVar2;
                cVar = cVar3;
            }
            return coroutine_suspended;
        }
        this.dragInteraction = bVar;
        j3(cVar.getStartPoint());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n3(g.d dVar, Continuation<? super Unit> continuation) {
        d dVar2;
        if (continuation instanceof d) {
            dVar2 = (d) continuation;
            int i6 = dVar2.f3109m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar2.f3109m = i6 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(continuation);
            }
        } else {
            dVar2 = new d(continuation);
        }
        Object obj = dVar2.f3107k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar2.f3109m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            e0.b bVar = this.dragInteraction;
            if (bVar != null) {
                e0.m mVar = this.interactionSource;
                if (mVar != null) {
                    e0.c cVar = new e0.c(bVar);
                    dVar2.f3106j = dVar;
                    dVar2.f3109m = 1;
                    if (mVar.b(cVar, dVar2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            k3(dVar.getVelocity());
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (g.d) dVar2.f3106j;
        ResultKt.throwOnFailure(obj);
        this.dragInteraction = null;
        k3(dVar.getVelocity());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p3() {
        this.isListeningForEvents = true;
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new e(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r3(m mVar, Function1 function1, boolean z6, e0.m mVar2, j1 j1Var, boolean z7, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i6 & 1) != 0) {
            function1 = mVar.canDrag;
        }
        if ((i6 & 2) != 0) {
            z6 = mVar.enabled;
        }
        if ((i6 & 4) != 0) {
            mVar2 = mVar.interactionSource;
        }
        if ((i6 & 8) != 0) {
            j1Var = mVar.orientationLock;
        }
        if ((i6 & 16) != 0) {
            z7 = false;
        }
        boolean z8 = z7;
        e0.m mVar3 = mVar2;
        Function1 function2 = function1;
        mVar.q3(function2, z6, mVar3, j1Var, z8);
    }

    @Override // w2.x1
    public void U1(q2.o pointerEvent, q2.q pass, long bounds) {
        if (this.enabled && this.pointerInputNode == null) {
            this.pointerInputNode = (v0) M2(i3());
        }
        v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.U1(pointerEvent, pass, bounds);
        }
    }

    public final void e3() {
        e0.b bVar = this.dragInteraction;
        if (bVar != null) {
            e0.m mVar = this.interactionSource;
            if (mVar != null) {
                mVar.a(new e0.a(bVar));
            }
            this.dragInteraction = null;
        }
    }

    public abstract Object f3(Function2<? super Function1<? super g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);

    protected final Function1<PointerInputChange, Boolean> g3() {
        return this.canDrag;
    }

    /* JADX INFO: renamed from: h3, reason: from getter */
    protected final boolean getEnabled() {
        return this.enabled;
    }

    public abstract void j3(long startedPosition);

    public abstract void k3(long velocity);

    /* JADX INFO: renamed from: o3 */
    public abstract boolean getStartDragImmediately();

    public final void q3(Function1<? super PointerInputChange, Boolean> canDrag, boolean enabled, e0.m interactionSource, j1 orientationLock, boolean shouldResetPointerInputHandling) {
        v0 v0Var;
        this.canDrag = canDrag;
        boolean z6 = true;
        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (!enabled) {
                e3();
                v0 v0Var2 = this.pointerInputNode;
                if (v0Var2 != null) {
                    P2(v0Var2);
                }
                this.pointerInputNode = null;
            }
            shouldResetPointerInputHandling = true;
        }
        if (!Intrinsics.areEqual(this.interactionSource, interactionSource)) {
            e3();
            this.interactionSource = interactionSource;
        }
        if (this.orientationLock != orientationLock) {
            this.orientationLock = orientationLock;
        } else {
            z6 = shouldResetPointerInputHandling;
        }
        if (!z6 || (v0Var = this.pointerInputNode) == null) {
            return;
        }
        v0Var.x1();
    }

    @Override // w2.x1
    public void w0() {
        v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.w0();
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        this.isListeningForEvents = false;
        e3();
        this.nodeOffset = e2.e.INSTANCE.c();
    }
}
