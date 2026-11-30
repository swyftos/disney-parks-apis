package j1;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\b\u0001\u0018\u0000 h*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00018By\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010!\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010&J^\u0010/\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020'2B\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u00020)¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b/\u00100J{\u00102\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2W\u0010.\u001aS\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u000201¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005¢\u0006\u0004\b7\u00106R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n8\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010?R5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\bC\u0010;R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR+\u0010\u0014\u001a\u00028\u00002\u0006\u0010N\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001b\u0010\u001a\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010RR\u001b\u0010Y\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b/\u0010V\u001a\u0004\bX\u0010RR+\u0010\u0013\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010Z\u001a\u0004\b[\u0010\u001e\"\u0004\b\\\u0010]R\u001b\u0010`\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010V\u001a\u0004\b_\u0010\u001eR+\u0010d\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010\u001e\"\u0004\bc\u0010]R/\u0010g\u001a\u0004\u0018\u00018\u00002\b\u0010N\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010P\u001a\u0004\be\u0010R\"\u0004\bf\u0010TR7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010P\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010lR\u0011\u0010p\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lj1/x;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "La0/k;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "m", "(FLjava/lang/Object;F)Ljava/lang/Object;", "n", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "K", "(Ljava/lang/Object;)Z", "C", "()F", "Lj1/e1;", "newAnchors", "newTarget", "", "M", "(Lj1/e1;Ljava/lang/Object;)V", "I", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function3;", "Lj1/s;", "anchors", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "A", "(F)F", "o", "a", "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material3", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material3", "()Lkotlin/jvm/functions/Function0;", "c", "q", "d", "s", "Lj1/o1;", "e", "Lj1/o1;", "dragMutex", "Ld0/v0;", "f", "Ld0/v0;", "v", "()Ld0/v0;", "draggableState", "<set-?>", "g", "Ln1/b2;", "t", "()Ljava/lang/Object;", "E", "(Ljava/lang/Object;)V", "h", "Ln1/v4;", "y", "r", "closestValue", "Ln1/y1;", "x", "H", "(F)V", "k", "getProgress", NotificationCompat.CATEGORY_PROGRESS, "l", "w", "G", "lastVelocity", "u", "F", "dragTarget", "p", "()Lj1/e1;", "D", "(Lj1/e1;)V", "Lj1/s;", "anchoredDragScope", "z", "()Z", "isAnimationRunning", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,868:1\n85#2:869\n117#2,2:870\n85#2:872\n85#2:873\n85#2:877\n85#2:881\n117#2,2:882\n85#2:884\n117#2,2:885\n81#3:874\n114#3,2:875\n81#3:878\n114#3,2:879\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n*L\n287#1:869\n287#1:870,2\n295#1:872\n310#1:873\n355#1:877\n374#1:881\n374#1:882,2\n376#1:884\n376#1:885,2\n328#1:874\n328#1:875,2\n371#1:878\n371#1:879,2\n*E\n"})
public final class x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Float> velocityThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<a0.k<Float>> animationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<T, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 currentValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o1 dragMutex = new o1();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p001d0.v0 draggableState = new g(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 targetValue = j4.d(new Function0() { // from class: j1.t
        public final Object invoke() {
            return x.J(this.f16765a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 closestValue = j4.d(new Function0() { // from class: j1.u
        public final Object invoke() {
            return x.l(this.f16776a);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.y1 offset = p008n1.r2.a(Float.NaN);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 progress = j4.e(j4.q(), new Function0() { // from class: j1.v
        public final Object invoke() {
            return Float.valueOf(x.B(this.f16779a));
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.y1 lastVelocity = p008n1.r2.a(0.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 dragTarget = q4.d(null, null, 2, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 anchors = q4.d(androidx.compose.material3.internal.b.f(), null, 2, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s anchoredDragScope = new f(this);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {517}, m = "anchoredDrag", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f16808o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ x<T> f16809p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f16810q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x<T> xVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f16809p = xVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16808o = obj;
            this.f16810q |= androidx.customview.widget.a.INVALID_ID;
            return this.f16809p.i(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f16811o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ x<T> f16812p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function3<s, e1<T>, Continuation<? super Unit>, Object> f16813q;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lj1/e1;", "latestAnchors", "", "<anonymous>", "(Lj1/e1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {519}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<e1<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f16814o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f16815p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function3<s, e1<T>, Continuation<? super Unit>, Object> f16816q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ x<T> f16817r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super s, ? super e1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, x<T> xVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16816q = function3;
                this.f16817r = xVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(e1<T> e1Var, Continuation<? super Unit> continuation) {
                return create(e1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16816q, this.f16817r, continuation);
                aVar.f16815p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16814o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    e1 e1Var = (e1) this.f16815p;
                    Function3<s, e1<T>, Continuation<? super Unit>, Object> function3 = this.f16816q;
                    s sVar = ((x) this.f16817r).anchoredDragScope;
                    this.f16814o = 1;
                    if (function3.invoke(sVar, e1Var, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(x<T> xVar, Function3<? super s, ? super e1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f16812p = xVar;
            this.f16813q = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e1 c(x xVar) {
            return xVar.p();
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f16812p, this.f16813q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16811o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final x<T> xVar = this.f16812p;
                Function0 function0 = new Function0() { // from class: j1.y
                    public final Object invoke() {
                        return x.c.c(xVar);
                    }
                };
                a aVar = new a(this.f16813q, this.f16812p, null);
                this.f16811o = 1;
                if (androidx.compose.material3.internal.b.g(function0, aVar, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {564}, m = "anchoredDrag", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f16818o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ x<T> f16819p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f16820q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(x<T> xVar, Continuation<? super d> continuation) {
            super(continuation);
            this.f16819p = xVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16818o = obj;
            this.f16820q |= androidx.customview.widget.a.INVALID_ID;
            return this.f16819p.j(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f16821o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ x<T> f16822p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ T f16823q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function4<s, e1<T>, T, Continuation<? super Unit>, Object> f16824r;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Lj1/e1;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {568}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Pair<? extends e1<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f16825o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f16826p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function4<s, e1<T>, T, Continuation<? super Unit>, Object> f16827q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ x<T> f16828r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super s, ? super e1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, x<T> xVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16827q = function4;
                this.f16828r = xVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Pair<? extends e1<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16827q, this.f16828r, continuation);
                aVar.f16826p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16825o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f16826p;
                    e1 e1Var = (e1) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<s, e1<T>, T, Continuation<? super Unit>, Object> function4 = this.f16827q;
                    s sVar = ((x) this.f16828r).anchoredDragScope;
                    this.f16825o = 1;
                    if (function4.invoke(sVar, e1Var, objComponent2, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(x<T> xVar, T t5, Function4<? super s, ? super e1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f16822p = xVar;
            this.f16823q = t5;
            this.f16824r = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair c(x xVar) {
            return TuplesKt.to(xVar.p(), xVar.y());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f16822p, this.f16823q, this.f16824r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16821o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f16822p.F(this.f16823q);
                final x<T> xVar = this.f16822p;
                Function0 function0 = new Function0() { // from class: j1.z
                    public final Object invoke() {
                        return x.e.c(xVar);
                    }
                };
                a aVar = new a(this.f16824r, this.f16822p, null);
                this.f16821o = 1;
                if (androidx.compose.material3.internal.b.g(function0, aVar, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"j1/x$f", "Lj1/s;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x<T> f16829a;

        f(x<T> xVar) {
            this.f16829a = xVar;
        }

        @Override // j1.s
        public void a(float newOffset, float lastKnownVelocity) {
            this.f16829a.H(newOffset);
            this.f16829a.G(lastKnownVelocity);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002\u0000\r\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"j1/x$g", "Ld0/v0;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function2;", "Ld0/p0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j1/x$g$b", "a", "Lj1/x$g$b;", "dragScope", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g implements p001d0.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b dragScope;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x<T> f16831b;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lj1/s;", "Lj1/e1;", "it", "", "<anonymous>", "(Lj1/s;Lj1/e1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState$draggableState$1$drag$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
        static final class a extends SuspendLambda implements Function3<s, e1<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f16832o;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function2<p001d0.p0, Continuation<? super Unit>, Object> f16834q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super p001d0.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f16834q = function2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, e1<T> e1Var, Continuation<? super Unit> continuation) {
                return g.this.new a(this.f16834q, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16832o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = g.this.dragScope;
                    Function2<p001d0.p0, Continuation<? super Unit>, Object> function2 = this.f16834q;
                    this.f16832o = 1;
                    if (function2.invoke(bVar, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"j1/x$g$b", "Ld0/p0;", "", "pixels", "", "a", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState$draggableState$1$dragScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
        public static final class b implements p001d0.p0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x<T> f16835a;

            b(x<T> xVar) {
                this.f16835a = xVar;
            }

            @Override // p001d0.p0
            public void a(float pixels) {
                s.b(((x) this.f16835a).anchoredDragScope, this.f16835a.A(pixels), 0.0f, 2, null);
            }
        }

        g(x<T> xVar) {
            this.f16831b = xVar;
            this.dragScope = new b(xVar);
        }

        @Override // p001d0.v0
        public Object b(androidx.compose.foundation.r1 r1Var, Function2<? super p001d0.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            Object objI = this.f16831b.i(r1Var, new a(function2, null), continuation);
            return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(T t5, @NotNull Function1<? super Float, Float> function1, @NotNull Function0<Float> function0, @NotNull Function0<? extends a0.k<Float>> function2, @NotNull Function1<? super T, Boolean> function3) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = function2;
        this.confirmValueChange = function3;
        this.currentValue = q4.d(t5, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float B(x xVar) {
        float fC = xVar.p().c(xVar.t());
        float fC2 = xVar.p().c(xVar.r()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fC3 = (xVar.C() - fC) / fC2;
        if (fC3 < 1.0E-6f) {
            return 0.0f;
        }
        if (fC3 > 0.999999f) {
            return 1.0f;
        }
        return fC3;
    }

    private final void D(e1<T> e1Var) {
        this.anchors.setValue(e1Var);
    }

    private final void E(T t5) {
        this.currentValue.setValue(t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(T t5) {
        this.dragTarget.setValue(t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(float f6) {
        this.lastVelocity.n(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(float f6) {
        this.offset.n(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object J(x xVar) {
        Object objU = xVar.u();
        if (objU != null) {
            return objU;
        }
        float fX = xVar.x();
        return !Float.isNaN(fX) ? xVar.m(fX, xVar.t(), 0.0f) : xVar.t();
    }

    private final boolean K(final T targetValue) {
        return this.dragMutex.e(new Function0() { // from class: j1.w
            public final Object invoke() {
                return x.L(this.f16781a, targetValue);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit L(x xVar, Object obj) {
        s sVar = xVar.anchoredDragScope;
        float fC = xVar.p().c(obj);
        if (!Float.isNaN(fC)) {
            s.b(sVar, fC, 0.0f, 2, null);
            xVar.F(null);
        }
        xVar.E(obj);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object k(x xVar, Object obj, androidx.compose.foundation.r1 r1Var, Function4 function4, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            r1Var = androidx.compose.foundation.r1.Default;
        }
        return xVar.j(obj, r1Var, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object l(x xVar) {
        Object objU = xVar.u();
        if (objU != null) {
            return objU;
        }
        float fX = xVar.x();
        return !Float.isNaN(fX) ? xVar.n(fX, xVar.t()) : xVar.t();
    }

    private final T m(float offset, T currentValue, float velocity) {
        e1<T> e1VarP = p();
        float fC = e1VarP.c(currentValue);
        float fFloatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (fC != offset && !Float.isNaN(fC)) {
            if (fC < offset) {
                if (velocity >= fFloatValue) {
                    T tA = e1VarP.a(offset, true);
                    Intrinsics.checkNotNull(tA);
                    return tA;
                }
                T tA2 = e1VarP.a(offset, true);
                Intrinsics.checkNotNull(tA2);
                if (offset >= Math.abs(fC + Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(e1VarP.c(tA2) - fC)))).floatValue()))) {
                    return tA2;
                }
            } else {
                if (velocity <= (-fFloatValue)) {
                    T tA3 = e1VarP.a(offset, false);
                    Intrinsics.checkNotNull(tA3);
                    return tA3;
                }
                T tA4 = e1VarP.a(offset, false);
                Intrinsics.checkNotNull(tA4);
                float fAbs = Math.abs(fC - Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(fC - e1VarP.c(tA4))))).floatValue()));
                if (offset >= 0.0f ? offset <= fAbs : Math.abs(offset) >= fAbs) {
                    return tA4;
                }
            }
        }
        return currentValue;
    }

    private final T n(float offset, T currentValue) {
        e1<T> e1VarP = p();
        float fC = e1VarP.c(currentValue);
        if (fC != offset && !Float.isNaN(fC)) {
            if (fC < offset) {
                T tA = e1VarP.a(offset, true);
                if (tA != null) {
                    return tA;
                }
            } else {
                T tA2 = e1VarP.a(offset, false);
                if (tA2 != null) {
                    return tA2;
                }
            }
        }
        return currentValue;
    }

    private final T u() {
        return this.dragTarget.getValue();
    }

    public final float A(float delta) {
        return RangesKt.coerceIn((Float.isNaN(x()) ? 0.0f : x()) + delta, p().e(), p().f());
    }

    public final float C() {
        if (Float.isNaN(x())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return x();
    }

    @Nullable
    public final Object I(float f6, @NotNull Continuation<? super Unit> continuation) {
        T t5 = t();
        T tM = m(C(), t5, f6);
        if (((Boolean) this.confirmValueChange.invoke(tM)).booleanValue()) {
            Object objD = androidx.compose.material3.internal.b.d(this, tM, f6, continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
        Object objD2 = androidx.compose.material3.internal.b.d(this, t5, f6, continuation);
        return objD2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD2 : Unit.INSTANCE;
    }

    public final void M(@NotNull e1<T> newAnchors, T newTarget) {
        if (Intrinsics.areEqual(p(), newAnchors)) {
            return;
        }
        D(newAnchors);
        if (K(newTarget)) {
            return;
        }
        F(newTarget);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object i(@NotNull androidx.compose.foundation.r1 r1Var, @NotNull Function3<? super s, ? super e1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f16810q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f16810q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        Object obj = bVar.f16808o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f16810q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                o1 o1Var = this.dragMutex;
                c cVar = new c(this, function3, null);
                bVar.f16810q = 1;
                if (o1Var.d(r1Var, cVar, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            T tB = p().b(x());
            if (tB != null && Math.abs(x() - p().c(tB)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB)).booleanValue()) {
                E(tB);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            T tB2 = p().b(x());
            if (tB2 != null && Math.abs(x() - p().c(tB2)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB2)).booleanValue()) {
                E(tB2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object j(T t5, @NotNull androidx.compose.foundation.r1 r1Var, @NotNull Function4<? super s, ? super e1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, @NotNull Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f16820q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar.f16820q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.f16818o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f16820q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (p().d(t5)) {
                    o1 o1Var = this.dragMutex;
                    e eVar = new e(this, t5, function4, null);
                    dVar.f16820q = 1;
                    if (o1Var.d(r1Var, eVar, dVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    E(t5);
                }
                return Unit.INSTANCE;
            }
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            F(null);
            T tB = p().b(x());
            if (tB != null && Math.abs(x() - p().c(tB)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB)).booleanValue()) {
                E(tB);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            F(null);
            T tB2 = p().b(x());
            if (tB2 != null && Math.abs(x() - p().c(tB2)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB2)).booleanValue()) {
                E(tB2);
            }
            throw th;
        }
    }

    public final float o(float delta) {
        float fA = A(delta);
        float fX = Float.isNaN(x()) ? 0.0f : x();
        H(fA);
        return fA - fX;
    }

    @NotNull
    public final e1<T> p() {
        return (e1) this.anchors.getValue();
    }

    @NotNull
    public final Function0<a0.k<Float>> q() {
        return this.animationSpec;
    }

    public final T r() {
        return (T) this.closestValue.getValue();
    }

    @NotNull
    public final Function1<T, Boolean> s() {
        return this.confirmValueChange;
    }

    public final T t() {
        return this.currentValue.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final p001d0.v0 getDraggableState() {
        return this.draggableState;
    }

    public final float w() {
        return this.lastVelocity.a();
    }

    public final float x() {
        return this.offset.a();
    }

    public final T y() {
        return (T) this.targetValue.getValue();
    }

    public final boolean z() {
        return u() != null;
    }
}
