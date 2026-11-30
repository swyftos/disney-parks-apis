package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p001d0.q0;
import p001d0.q1;
import p001d0.w0;
import x3.t;
import x3.y;
import x3.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BW\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010\"\u001a\u00020\u0019*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\u0019*\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010#J\u0013\u0010%\u001a\u00020 *\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010\u0015JO\u00103\u001a\u00020\u00132=\u00102\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00130+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001300\u0012\u0006\u0012\u0004\u0018\u0001010*H\u0096@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u001dH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020 H\u0016¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010:J]\u0010;\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b;\u0010\u0012R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010AR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010K\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bG\u0010F\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u0018R\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010:¨\u0006R"}, d2 = {"Landroidx/compose/foundation/gestures/e;", "T", "Landroidx/compose/foundation/gestures/m;", "Ld0/l;", "state", "Ld0/j1;", "orientation", "", "enabled", "reverseDirection", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "startDragImmediately", "Ld0/w0;", "flingBehavior", "<init>", "(Ld0/l;Ld0/j1;ZLjava/lang/Boolean;Lf0/m;Landroidx/compose/foundation/OverscrollEffect;Ljava/lang/Boolean;Ld0/w0;)V", "", "M3", "()V", "newFlingBehavior", "N3", "(Ld0/w0;)V", "", "velocity", "B3", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh2/e;", "J3", "(F)J", "Lx3/y;", "K3", "H3", "(J)F", "I3", "E3", "(J)J", "F3", "v2", "E", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/g$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "f3", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "j3", "(J)V", "k3", "o3", "()Z", "L3", "m", "Ld0/l;", "n", "Ld0/j1;", "o", "Ljava/lang/Boolean;", "p", "Landroidx/compose/foundation/OverscrollEffect;", "q", "r", "Ld0/w0;", "s", "C3", "()Ld0/w0;", "G3", "resolvedFlingBehavior", "Lx3/d;", "t", "Lx3/d;", "density", "D3", "isReverseDirection", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1751:1\n1#2:1752\n30#3:1753\n53#4,3:1754\n70#4:1758\n60#4:1761\n69#5:1757\n65#5:1760\n22#6:1759\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n*L\n518#1:1753\n518#1:1754,3\n531#1:1758\n531#1:1761\n531#1:1757\n531#1:1760\n531#1:1759\n*E\n"})
final class e<T> extends m {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p001d0.l<T> state;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j1 orientation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Boolean reverseDirection;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Boolean startDragImmediately;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private w0 flingBehavior;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public w0 resolvedFlingBehavior;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x3.d density;

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Ld0/b;", "Ld0/q0;", "it", "", "<anonymous>", "(Ld0/b;Ld0/q0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<p001d0.b, q0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3222o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3223p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super g.b, Unit>, Continuation<? super Unit>, Object> f3224q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ e<T> f3225r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2<? super Function1<? super g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, e<T> eVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f3224q = function2;
            this.f3225r = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(final e eVar, final p001d0.b bVar, g.b bVar2) {
            float fI3 = eVar.I3(eVar.F3(bVar2.getDelta()));
            if (eVar.overscrollEffect == null) {
                p001d0.b.b(bVar, eVar.state.C(fI3), 0.0f, 2, null);
            } else {
                OverscrollEffect overscrollEffect = eVar.overscrollEffect;
                Intrinsics.checkNotNull(overscrollEffect);
                h2.e.d(overscrollEffect.mo8applyToScrollRhakbz0(eVar.J3(fI3), s2.e.INSTANCE.c(), new Function1() { // from class: androidx.compose.foundation.gestures.d
                    public final Object invoke(Object obj) {
                        return e.a.f(eVar, bVar, (h2.e) obj);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h2.e f(e eVar, p001d0.b bVar, h2.e eVar2) {
            float fC = eVar.state.C(eVar.I3(eVar2.getPackedValue()));
            long jJ3 = eVar.J3(fC - eVar.state.E());
            p001d0.b.b(bVar, fC, 0.0f, 2, null);
            return h2.e.d(jJ3);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p001d0.b bVar, q0<T> q0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f3224q, this.f3225r, continuation);
            aVar.f3223p = bVar;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3222o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final p001d0.b bVar = (p001d0.b) this.f3223p;
                Function2<Function1<? super g.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f3224q;
                final e<T> eVar = this.f3225r;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.c
                    public final Object invoke(Object obj2) {
                        return e.a.e(eVar, bVar, (g.b) obj2);
                    }
                };
                this.f3222o = 1;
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode", f = "AnchoredDraggable.kt", i = {1}, l = {456, 459}, m = "fling", n = {"leftoverVelocity"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f3226o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f3227p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e<T> f3228q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f3229r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e<T> eVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f3228q = eVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f3227p = obj;
            this.f3229r |= androidx.customview.widget.a.INVALID_ID;
            return this.f3228q.B3(0.0f, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Ld0/b;", "Ld0/q0;", "it", "", "<anonymous>", "(Ld0/b;Ld0/q0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2", f = "AnchoredDraggable.kt", i = {}, l = {470}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function3<p001d0.b, q0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3230o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3231p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e<T> f3232q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f3233r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ float f3234s;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/e$c$a", "Ld0/q1;", "", "pixels", "e", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements q1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e<T> f3235a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p001d0.b f3236b;

            a(e<T> eVar, p001d0.b bVar) {
                this.f3235a = eVar;
                this.f3236b = bVar;
            }

            @Override // p001d0.q1
            public float e(float pixels) {
                float fC = ((e) this.f3235a).state.C(pixels);
                float fU = fC - ((e) this.f3235a).state.u();
                p001d0.b.b(this.f3236b, fC, 0.0f, 2, null);
                return fU;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e<T> eVar, Ref.FloatRef floatRef, float f6, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f3232q = eVar;
            this.f3233r = floatRef;
            this.f3234s = f6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p001d0.b bVar, q0<T> q0Var, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f3232q, this.f3233r, this.f3234s, continuation);
            cVar.f3231p = bVar;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Ref.FloatRef floatRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3230o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.f3232q, (p001d0.b) this.f3231p);
                w0 w0VarC3 = this.f3232q.C3();
                Ref.FloatRef floatRef2 = this.f3233r;
                float f6 = this.f3234s;
                this.f3231p = floatRef2;
                this.f3230o = 1;
                obj = w0VarC3.a(aVar, f6, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                floatRef = floatRef2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                floatRef = (Ref.FloatRef) this.f3231p;
                ResultKt.throwOnFailure(obj);
            }
            floatRef.element = ((Number) obj).floatValue();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", f = "AnchoredDraggable.kt", i = {}, l = {435, 437}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3237o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ e<T> f3238p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f3239q;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/y;", "availableVelocity", "<anonymous>", "(Lx3/y;)Lx3/y;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", f = "AnchoredDraggable.kt", i = {0}, l = {439}, m = "invokeSuspend", n = {"availableVelocity"}, s = {"J$0"})
        static final class a extends SuspendLambda implements Function2<y, Continuation<? super y>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f3240o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ long f3241p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ e<T> f3242q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e<T> eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f3242q = eVar;
            }

            public final Object a(long j6, Continuation<? super y> continuation) {
                return create(y.b(j6), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f3242q, continuation);
                aVar.f3241p = ((y) obj).getPackedValue();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((y) obj).getPackedValue(), (Continuation) obj2);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                long jK3;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f3240o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j6 = this.f3241p;
                    e<T> eVar = this.f3242q;
                    float fH3 = eVar.H3(j6);
                    this.f3241p = j6;
                    this.f3240o = 1;
                    obj = eVar.B3(fH3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jK3 = j6;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jK3 = this.f3241p;
                    ResultKt.throwOnFailure(obj);
                }
                float fFloatValue = ((Number) obj).floatValue();
                float fE = ((e) this.f3242q).state.E();
                float f6 = ((e) this.f3242q).state.o().f();
                if (fE >= ((e) this.f3242q).state.o().e() || fE <= f6) {
                    jK3 = this.f3242q.K3(fFloatValue);
                }
                return y.b(jK3);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e<T> eVar, long j6, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f3238p = eVar;
            this.f3239q = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f3238p, this.f3239q, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        
            if (r1.B3(r8, r7) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r1.mo7applyToFlingBMRW4eQ(r3, r8, r7) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3237o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e<T> eVar = this.f3238p;
                float fH3 = eVar.H3(eVar.E3(this.f3239q));
                if (((e) this.f3238p).overscrollEffect == null) {
                    e<T> eVar2 = this.f3238p;
                    this.f3237o = 1;
                } else {
                    OverscrollEffect overscrollEffect = ((e) this.f3238p).overscrollEffect;
                    Intrinsics.checkNotNull(overscrollEffect);
                    long jK3 = this.f3238p.K3(fH3);
                    a aVar = new a(this.f3238p, null);
                    this.f3237o = 2;
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull p001d0.l<T> lVar, @NotNull j1 j1Var, boolean z5, @Nullable Boolean bool, @Nullable f0.m mVar, @Nullable OverscrollEffect overscrollEffect, @Nullable Boolean bool2, @Nullable w0 w0Var) {
        super(androidx.compose.foundation.gestures.a.f3161a, z5, mVar, j1Var);
        this.state = lVar;
        this.orientation = j1Var;
        this.reverseDirection = bool;
        this.overscrollEffect = overscrollEffect;
        this.startDragImmediately = bool2;
        this.flingBehavior = w0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object B3(float f6, Continuation<? super Float> continuation) throws NoWhenBranchMatchedException {
        b bVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f3229r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f3229r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.f3227p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar2.f3229r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.state.z()) {
                p001d0.l<T> lVar = this.state;
                bVar2.f3229r = 1;
                Object objL = lVar.L(f6, bVar2);
                if (objL != coroutine_suspended) {
                    return objL;
                }
            } else {
                Ref.FloatRef floatRef2 = new Ref.FloatRef();
                floatRef2.element = f6;
                p001d0.l<T> lVar2 = this.state;
                c cVar = new c(this, floatRef2, f6, null);
                bVar2.f3226o = floatRef2;
                bVar2.f3229r = 2;
                if (p001d0.l.l(lVar2, null, cVar, bVar2, 1, null) != coroutine_suspended) {
                    floatRef = floatRef2;
                }
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i7 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        floatRef = (Ref.FloatRef) bVar2.f3226o;
        ResultKt.throwOnFailure(obj);
        return Boxing.boxFloat(floatRef.element);
    }

    private final boolean D3() {
        Boolean bool = this.reverseDirection;
        if (bool == null) {
            return z2.k.o(this) == t.Rtl && this.orientation == j1.Horizontal;
        }
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long E3(long j6) {
        return y.m(j6, D3() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long F3(long j6) {
        return h2.e.r(j6, D3() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float H3(long j6) {
        return this.orientation == j1.Vertical ? y.i(j6) : y.h(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float I3(long j6) {
        return Float.intBitsToFloat((int) (this.orientation == j1.Vertical ? j6 & 4294967295L : j6 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long J3(float f6) {
        j1 j1Var = this.orientation;
        float f7 = j1Var == j1.Horizontal ? f6 : 0.0f;
        if (j1Var != j1.Vertical) {
            f6 = 0.0f;
        }
        return h2.e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long K3(float f6) {
        j1 j1Var = this.orientation;
        float f7 = j1Var == j1.Horizontal ? f6 : 0.0f;
        if (j1Var != j1.Vertical) {
            f6 = 0.0f;
        }
        return z.a(f7, f6);
    }

    private final void M3() {
        x3.d dVarL = z2.k.l(this);
        x3.d dVar = this.density;
        if (dVar == null || !Intrinsics.areEqual(dVar, dVarL)) {
            this.density = dVarL;
            N3(this.flingBehavior);
        }
    }

    private final void N3(w0 newFlingBehavior) {
        if (newFlingBehavior == null) {
            p001d0.d dVar = p001d0.d.f10561a;
            a0.k<Float> kVarF = dVar.f();
            Function1<Float, Float> function1E = dVar.e();
            x3.d dVarL = z2.k.l(this);
            this.density = dVarL;
            newFlingBehavior = androidx.compose.foundation.gestures.a.t(this.state, dVarL, function1E, kVarF);
        }
        G3(newFlingBehavior);
    }

    @NotNull
    public final w0 C3() {
        w0 w0Var = this.resolvedFlingBehavior;
        if (w0Var != null) {
            return w0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolvedFlingBehavior");
        return null;
    }

    @Override // z2.j, z2.x1
    public void E() {
        t0();
        if (getIsAttached()) {
            M3();
        }
    }

    public final void G3(@NotNull w0 w0Var) {
        this.resolvedFlingBehavior = w0Var;
    }

    public final void L3(@NotNull p001d0.l<T> state, @NotNull j1 orientation, boolean enabled, @Nullable Boolean reverseDirection, @Nullable f0.m interactionSource, @Nullable OverscrollEffect overscrollEffect, @Nullable Boolean startDragImmediately, @Nullable w0 flingBehavior) {
        boolean z5;
        boolean z6;
        this.flingBehavior = flingBehavior;
        if (Intrinsics.areEqual(this.state, state)) {
            z5 = false;
        } else {
            this.state = state;
            N3(flingBehavior);
            z5 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z5 = true;
        }
        if (Intrinsics.areEqual(this.reverseDirection, reverseDirection)) {
            z6 = z5;
        } else {
            this.reverseDirection = reverseDirection;
            z6 = true;
        }
        this.startDragImmediately = startDragImmediately;
        this.overscrollEffect = overscrollEffect;
        m.r3(this, null, enabled, interactionSource, orientation, z6, 1, null);
    }

    @Override // androidx.compose.foundation.gestures.m
    @Nullable
    public Object f3(@NotNull Function2<? super Function1<? super g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objL = p001d0.l.l(this.state, null, new a(function2, this, null), continuation, 1, null);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.m
    public void j3(long startedPosition) {
    }

    @Override // androidx.compose.foundation.gestures.m
    public void k3(long velocity) {
        if (getIsAttached()) {
            kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new d(this, velocity, null), 3, (Object) null);
        }
    }

    @Override // androidx.compose.foundation.gestures.m
    /* JADX INFO: renamed from: o3 */
    public boolean getStartDragImmediately() {
        Boolean bool = this.startDragImmediately;
        return bool != null ? bool.booleanValue() : this.state.B();
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        N3(this.flingBehavior);
    }
}
