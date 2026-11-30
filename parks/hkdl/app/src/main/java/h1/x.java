package h1;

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
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\b\u0001\u0018\u0000 h*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00018By\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010!\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010&J^\u0010/\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020'2B\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u00020)¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b/\u00100J{\u00102\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2W\u0010.\u001aS\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u000201¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005¢\u0006\u0004\b7\u00106R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n8\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010?R5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\bC\u0010;R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR+\u0010\u0014\u001a\u00028\u00002\u0006\u0010N\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001b\u0010\u001a\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010RR\u001b\u0010Y\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b/\u0010V\u001a\u0004\bX\u0010RR+\u0010\u0013\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010Z\u001a\u0004\b[\u0010\u001e\"\u0004\b\\\u0010]R\u001b\u0010`\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010V\u001a\u0004\b_\u0010\u001eR+\u0010d\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010\u001e\"\u0004\bc\u0010]R/\u0010g\u001a\u0004\u0018\u00018\u00002\b\u0010N\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010P\u001a\u0004\be\u0010R\"\u0004\bf\u0010TR7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010P\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010lR\u0011\u0010p\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lh1/x;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Lz/k;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "m", "(FLjava/lang/Object;F)Ljava/lang/Object;", "n", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "K", "(Ljava/lang/Object;)Z", "C", "()F", "Lh1/e1;", "newAnchors", "newTarget", "", "M", "(Lh1/e1;Ljava/lang/Object;)V", "I", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function3;", "Lh1/s;", "anchors", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "A", "(F)F", "o", "a", "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material3", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material3", "()Lkotlin/jvm/functions/Function0;", "c", "q", "d", "s", "Lh1/o1;", "e", "Lh1/o1;", "dragMutex", "Lc0/v0;", "f", "Lc0/v0;", "v", "()Lc0/v0;", "draggableState", "<set-?>", "g", "Lk1/o1;", "t", "()Ljava/lang/Object;", "E", "(Ljava/lang/Object;)V", "h", "Lk1/n3;", "y", "r", "closestValue", "Lk1/l1;", "x", "H", "(F)V", "k", "getProgress", "progress", "l", "w", "G", "lastVelocity", "u", "F", "dragTarget", "p", "()Lh1/e1;", "D", "(Lh1/e1;)V", "Lh1/s;", "anchoredDragScope", "z", "()Z", "isAnimationRunning", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,868:1\n85#2:869\n117#2,2:870\n85#2:872\n85#2:873\n85#2:877\n85#2:881\n117#2,2:882\n85#2:884\n117#2,2:885\n81#3:874\n114#3,2:875\n81#3:878\n114#3,2:879\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n*L\n287#1:869\n287#1:870,2\n295#1:872\n310#1:873\n355#1:877\n374#1:881\n374#1:882,2\n376#1:884\n376#1:885,2\n328#1:874\n328#1:875,2\n371#1:878\n371#1:879,2\n*E\n"})
public final class x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function0<Float> velocityThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Function0<z.k<Float>> animationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<T, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 currentValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o1 dragMutex = new o1();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p002c0.v0 draggableState = new g(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final n3 targetValue = androidx.compose.runtime.d0.e(new Function0() { // from class: h1.t
        public final Object invoke() {
            return x.J(this.f16404a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final n3 closestValue = androidx.compose.runtime.d0.e(new Function0() { // from class: h1.u
        public final Object invoke() {
            return x.l(this.f16415a);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p008k1.l1 offset = p008k1.c2.a(Float.NaN);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final n3 progress = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: h1.v
        public final Object invoke() {
            return Float.valueOf(x.B(this.f16418a));
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final p008k1.l1 lastVelocity = p008k1.c2.a(0.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 dragTarget = androidx.compose.runtime.k0.d(null, null, 2, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 anchors = androidx.compose.runtime.k0.d(androidx.compose.material3.internal.b.f(), null, 2, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final s anchoredDragScope = new f(this);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {517}, m = "anchoredDrag", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f16447j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ x<T> f16448k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f16449l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x<T> xVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f16448k = xVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f16447j = obj;
            this.f16449l |= Integer.MIN_VALUE;
            return this.f16448k.i(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16450j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ x<T> f16451k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<s, e1<T>, Continuation<? super Unit>, Object> f16452l;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lh1/e1;", "latestAnchors", "", "<anonymous>", "(Lh1/e1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {519}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<e1<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f16453j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f16454k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function3<s, e1<T>, Continuation<? super Unit>, Object> f16455l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ x<T> f16456m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super s, ? super e1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, x<T> xVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16455l = function3;
                this.f16456m = xVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(e1<T> e1Var, Continuation<? super Unit> continuation) {
                return create(e1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16455l, this.f16456m, continuation);
                aVar.f16454k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16453j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    e1 e1Var = (e1) this.f16454k;
                    Function3<s, e1<T>, Continuation<? super Unit>, Object> function3 = this.f16455l;
                    s sVar = ((x) this.f16456m).anchoredDragScope;
                    this.f16453j = 1;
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
            this.f16451k = xVar;
            this.f16452l = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e1 c(x xVar) {
            return xVar.p();
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f16451k, this.f16452l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16450j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final x<T> xVar = this.f16451k;
                Function0 function0 = new Function0() { // from class: h1.y
                    public final Object invoke() {
                        return x.c.c(xVar);
                    }
                };
                a aVar = new a(this.f16452l, this.f16451k, null);
                this.f16450j = 1;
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f16457j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ x<T> f16458k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f16459l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(x<T> xVar, Continuation<? super d> continuation) {
            super(continuation);
            this.f16458k = xVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f16457j = obj;
            this.f16459l |= Integer.MIN_VALUE;
            return this.f16458k.j(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16460j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ x<T> f16461k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ T f16462l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function4<s, e1<T>, T, Continuation<? super Unit>, Object> f16463m;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Lh1/e1;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {568}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Pair<? extends e1<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f16464j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f16465k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function4<s, e1<T>, T, Continuation<? super Unit>, Object> f16466l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ x<T> f16467m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super s, ? super e1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, x<T> xVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16466l = function4;
                this.f16467m = xVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16466l, this.f16467m, continuation);
                aVar.f16465k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16464j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f16465k;
                    e1 e1Var = (e1) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<s, e1<T>, T, Continuation<? super Unit>, Object> function4 = this.f16466l;
                    s sVar = ((x) this.f16467m).anchoredDragScope;
                    this.f16464j = 1;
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

            public final Object invoke(Pair<? extends e1<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(x<T> xVar, T t6, Function4<? super s, ? super e1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f16461k = xVar;
            this.f16462l = t6;
            this.f16463m = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair c(x xVar) {
            return TuplesKt.to(xVar.p(), xVar.y());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f16461k, this.f16462l, this.f16463m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16460j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f16461k.F(this.f16462l);
                final x<T> xVar = this.f16461k;
                Function0 function0 = new Function0() { // from class: h1.z
                    public final Object invoke() {
                        return x.e.c(xVar);
                    }
                };
                a aVar = new a(this.f16463m, this.f16461k, null);
                this.f16460j = 1;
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

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"h1/x$f", "Lh1/s;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x<T> f16468a;

        f(x<T> xVar) {
            this.f16468a = xVar;
        }

        @Override // h1.s
        public void a(float newOffset, float lastKnownVelocity) {
            this.f16468a.H(newOffset);
            this.f16468a.G(lastKnownVelocity);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\u0000\r\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"h1/x$g", "Lc0/v0;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function2;", "Lc0/p0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h1/x$g$b", "Lh1/x$g$b;", "dragScope", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g implements p002c0.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b dragScope;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x<T> f16470b;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lh1/s;", "Lh1/e1;", "it", "", "<anonymous>", "(Lh1/s;Lh1/e1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState$draggableState$1$drag$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
        static final class a extends SuspendLambda implements Function3<s, e1<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f16471j;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<p002c0.p0, Continuation<? super Unit>, Object> f16473l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super p002c0.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f16473l = function2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, e1<T> e1Var, Continuation<? super Unit> continuation) {
                return g.this.new a(this.f16473l, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16471j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = g.this.dragScope;
                    Function2<p002c0.p0, Continuation<? super Unit>, Object> function2 = this.f16473l;
                    this.f16471j = 1;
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

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"h1/x$g$b", "Lc0/p0;", "", "pixels", "", "a", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState$draggableState$1$dragScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
        public static final class b implements p002c0.p0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x<T> f16474a;

            b(x<T> xVar) {
                this.f16474a = xVar;
            }

            @Override // p002c0.p0
            public void a(float pixels) {
                s.b(((x) this.f16474a).anchoredDragScope, this.f16474a.A(pixels), 0.0f, 2, null);
            }
        }

        g(x<T> xVar) {
            this.f16470b = xVar;
            this.dragScope = new b(xVar);
        }

        @Override // p002c0.v0
        public Object a(androidx.compose.foundation.r1 r1Var, Function2<? super p002c0.p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            Object objI = this.f16470b.i(r1Var, new a(function2, null), continuation);
            return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(T t6, Function1<? super Float, Float> function1, Function0<Float> function0, Function0<? extends z.k<Float>> function2, Function1<? super T, Boolean> function3) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = function2;
        this.confirmValueChange = function3;
        this.currentValue = androidx.compose.runtime.k0.d(t6, null, 2, null);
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

    private final void E(T t6) {
        this.currentValue.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(T t6) {
        this.dragTarget.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(float f6) {
        this.lastVelocity.o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(float f6) {
        this.offset.o(f6);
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
        return this.dragMutex.e(new Function0() { // from class: h1.w
            public final Object invoke() {
                return x.L(this.f16420a, targetValue);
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

    public final Object I(float f6, Continuation<? super Unit> continuation) {
        T t6 = t();
        T tM = m(C(), t6, f6);
        if (((Boolean) this.confirmValueChange.invoke(tM)).booleanValue()) {
            Object objD = androidx.compose.material3.internal.b.d(this, tM, f6, continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
        Object objD2 = androidx.compose.material3.internal.b.d(this, t6, f6, continuation);
        return objD2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD2 : Unit.INSTANCE;
    }

    public final void M(e1<T> newAnchors, T newTarget) {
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
    public final Object i(androidx.compose.foundation.r1 r1Var, Function3<? super s, ? super e1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f16449l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f16449l = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        Object obj = bVar.f16447j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f16449l;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                o1 o1Var = this.dragMutex;
                c cVar = new c(this, function3, null);
                bVar.f16449l = 1;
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
    public final Object j(T t6, androidx.compose.foundation.r1 r1Var, Function4<? super s, ? super e1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f16459l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f16459l = i6 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.f16457j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f16459l;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (p().d(t6)) {
                    o1 o1Var = this.dragMutex;
                    e eVar = new e(this, t6, function4, null);
                    dVar.f16459l = 1;
                    if (o1Var.d(r1Var, eVar, dVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    E(t6);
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

    public final e1<T> p() {
        return (e1) this.anchors.getValue();
    }

    public final Function0<z.k<Float>> q() {
        return this.animationSpec;
    }

    public final T r() {
        return (T) this.closestValue.getValue();
    }

    public final Function1<T, Boolean> s() {
        return this.confirmValueChange;
    }

    public final T t() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final p002c0.v0 getDraggableState() {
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
