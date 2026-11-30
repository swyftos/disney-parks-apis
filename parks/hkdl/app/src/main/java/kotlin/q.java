package kotlin;

import androidx.compose.foundation.r1;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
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
import p002c0.p0;
import p002c0.v0;
import p008k1.c2;
import p008k1.l1;
import p008k1.n3;
import p008k1.o1;
import z.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\b\u0001\u0018\u0000 A*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00017Bs\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010!\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010&J^\u0010/\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020'2B\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u00020)¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b/\u00100J{\u00102\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2W\u0010.\u001aS\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u000201¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u00106R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u00108\u001a\u0004\bD\u0010:R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010N\u001a\u00020I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR+\u0010\u0014\u001a\u00028\u00002\u0006\u0010O\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010\u001a\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010SR\u001b\u0010Z\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b/\u0010W\u001a\u0004\bY\u0010SR+\u0010\u0013\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010[\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010^R\u001b\u0010a\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010W\u001a\u0004\b`\u0010\u001eR+\u0010e\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010[\u001a\u0004\bc\u0010\u001e\"\u0004\bd\u0010^R/\u0010h\u001a\u0004\u0018\u00018\u00002\b\u0010O\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010Q\u001a\u0004\bf\u0010S\"\u0004\bg\u0010UR7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010Q\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010mR\u0011\u0010q\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lb1/q;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Lz/k;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lz/k;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "m", "(FLjava/lang/Object;F)Ljava/lang/Object;", "n", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "J", "(Ljava/lang/Object;)Z", "B", "()F", "Lb1/x0;", "newAnchors", "newTarget", "", "L", "(Lb1/x0;Ljava/lang/Object;)V", "H", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function3;", "Lb1/j;", "anchors", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "z", "(F)F", "a", "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material", "()Lkotlin/jvm/functions/Function0;", "c", "Lz/k;", "p", "()Lz/k;", "d", "r", "Lb1/p2;", "e", "Lb1/p2;", "dragMutex", "Lc0/v0;", "f", "Lc0/v0;", "u", "()Lc0/v0;", "draggableState", "<set-?>", "g", "Lk1/o1;", "s", "()Ljava/lang/Object;", "D", "(Ljava/lang/Object;)V", "h", "Lk1/n3;", "x", "q", "closestValue", "Lk1/l1;", "w", "G", "(F)V", "k", "getProgress", "progress", "l", "v", "F", "lastVelocity", "t", "E", "dragTarget", "o", "()Lb1/x0;", "C", "(Lb1/x0;)V", "Lb1/j;", "anchoredDragScope", "y", "()Z", "isAnimationRunning", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,875:1\n85#2:876\n117#2,2:877\n85#2:879\n85#2:880\n85#2:884\n85#2:888\n117#2,2:889\n85#2:891\n117#2,2:892\n81#3:881\n114#3,2:882\n81#3:885\n114#3,2:886\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState\n*L\n293#1:876\n293#1:877,2\n301#1:879\n316#1:880\n361#1:884\n380#1:888\n380#1:889,2\n382#1:891\n382#1:892,2\n334#1:881\n334#1:882,2\n377#1:885\n377#1:886,2\n*E\n"})
public final class q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function0<Float> velocityThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k<Float> animationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<T, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o1 currentValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p2 dragMutex = new p2();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final v0 draggableState = new g(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final n3 targetValue = d0.e(new Function0() { // from class: b1.m
        public final Object invoke() {
            return q.I(this.f9386a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final n3 closestValue = d0.e(new Function0() { // from class: b1.n
        public final Object invoke() {
            return q.l(this.f9419a);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l1 offset = c2.a(Float.NaN);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final n3 progress = d0.d(d0.q(), new Function0() { // from class: b1.o
        public final Object invoke() {
            return Float.valueOf(q.A(this.f9452a));
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l1 lastVelocity = c2.a(0.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final o1 dragTarget = k0.d(null, null, 2, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final o1 anchors = k0.d(k.h(), null, 2, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final j anchoredDragScope = new f(this);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {523}, m = "anchoredDrag", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f9569j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ q<T> f9570k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f9571l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q<T> qVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f9570k = qVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f9569j = obj;
            this.f9571l |= Integer.MIN_VALUE;
            return this.f9570k.i(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {524}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9572j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ q<T> f9573k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<j, x0<T>, Continuation<? super Unit>, Object> f9574l;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lb1/x0;", "latestAnchors", "", "<anonymous>", "(Lb1/x0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {525}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<x0<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9575j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f9576k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function3<j, x0<T>, Continuation<? super Unit>, Object> f9577l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ q<T> f9578m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super j, ? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, q<T> qVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9577l = function3;
                this.f9578m = qVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(x0<T> x0Var, Continuation<? super Unit> continuation) {
                return create(x0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f9577l, this.f9578m, continuation);
                aVar.f9576k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f9575j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    x0 x0Var = (x0) this.f9576k;
                    Function3<j, x0<T>, Continuation<? super Unit>, Object> function3 = this.f9577l;
                    j jVar = ((q) this.f9578m).anchoredDragScope;
                    this.f9575j = 1;
                    if (function3.invoke(jVar, x0Var, this) == coroutine_suspended) {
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
        c(q<T> qVar, Function3<? super j, ? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f9573k = qVar;
            this.f9574l = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x0 c(q qVar) {
            return qVar.o();
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f9573k, this.f9574l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9572j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final q<T> qVar = this.f9573k;
                Function0 function0 = new Function0() { // from class: b1.r
                    public final Object invoke() {
                        return q.c.c(qVar);
                    }
                };
                a aVar = new a(this.f9574l, this.f9573k, null);
                this.f9572j = 1;
                if (k.i(function0, aVar, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {570}, m = "anchoredDrag", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f9579j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ q<T> f9580k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f9581l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(q<T> qVar, Continuation<? super d> continuation) {
            super(continuation);
            this.f9580k = qVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f9579j = obj;
            this.f9581l |= Integer.MIN_VALUE;
            return this.f9580k.j(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9582j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ q<T> f9583k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ T f9584l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function4<j, x0<T>, T, Continuation<? super Unit>, Object> f9585m;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Lb1/x0;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {574}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Pair<? extends x0<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9586j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f9587k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function4<j, x0<T>, T, Continuation<? super Unit>, Object> f9588l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ q<T> f9589m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super j, ? super x0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, q<T> qVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9588l = function4;
                this.f9589m = qVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f9588l, this.f9589m, continuation);
                aVar.f9587k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f9586j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f9587k;
                    x0 x0Var = (x0) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<j, x0<T>, T, Continuation<? super Unit>, Object> function4 = this.f9588l;
                    j jVar = ((q) this.f9589m).anchoredDragScope;
                    this.f9586j = 1;
                    if (function4.invoke(jVar, x0Var, objComponent2, this) == coroutine_suspended) {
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

            public final Object invoke(Pair<? extends x0<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(q<T> qVar, T t6, Function4<? super j, ? super x0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f9583k = qVar;
            this.f9584l = t6;
            this.f9585m = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair c(q qVar) {
            return TuplesKt.to(qVar.o(), qVar.x());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f9583k, this.f9584l, this.f9585m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9582j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f9583k.E(this.f9584l);
                final q<T> qVar = this.f9583k;
                Function0 function0 = new Function0() { // from class: b1.s
                    public final Object invoke() {
                        return q.e.c(qVar);
                    }
                };
                a aVar = new a(this.f9585m, this.f9583k, null);
                this.f9582j = 1;
                if (k.i(function0, aVar, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"b1/q$f", "Lb1/j;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q<T> f9590a;

        f(q<T> qVar) {
            this.f9590a = qVar;
        }

        @Override // kotlin.j
        public void a(float newOffset, float lastKnownVelocity) {
            this.f9590a.G(newOffset);
            this.f9590a.F(lastKnownVelocity);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\u0000\r\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"b1/q$g", "Lc0/v0;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function2;", "Lc0/p0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b1/q$g$b", "Lb1/q$g$b;", "dragScope", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b dragScope;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q<T> f9592b;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lb1/j;", "Lb1/x0;", "it", "", "<anonymous>", "(Lb1/j;Lb1/x0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState$draggableState$1$drag$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,875:1\n1#2:876\n*E\n"})
        static final class a extends SuspendLambda implements Function3<j, x0<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f9593j;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<p0, Continuation<? super Unit>, Object> f9595l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f9595l = function2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(j jVar, x0<T> x0Var, Continuation<? super Unit> continuation) {
                return g.this.new a(this.f9595l, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f9593j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = g.this.dragScope;
                    Function2<p0, Continuation<? super Unit>, Object> function2 = this.f9595l;
                    this.f9593j = 1;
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

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"b1/q$g$b", "Lc0/p0;", "", "pixels", "", "a", "(F)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState$draggableState$1$dragScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,875:1\n1#2:876\n*E\n"})
        public static final class b implements p0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q<T> f9596a;

            b(q<T> qVar) {
                this.f9596a = qVar;
            }

            @Override // p002c0.p0
            public void a(float pixels) {
                j.b(((q) this.f9596a).anchoredDragScope, this.f9596a.z(pixels), 0.0f, 2, null);
            }
        }

        g(q<T> qVar) {
            this.f9592b = qVar;
            this.dragScope = new b(qVar);
        }

        @Override // p002c0.v0
        public Object a(r1 r1Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            Object objI = this.f9592b.i(r1Var, new a(function2, null), continuation);
            return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(T t6, Function1<? super Float, Float> function1, Function0<Float> function0, k<Float> kVar, Function1<? super T, Boolean> function2) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = kVar;
        this.confirmValueChange = function2;
        this.currentValue = k0.d(t6, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float A(q qVar) {
        float fC = qVar.o().c(qVar.s());
        float fC2 = qVar.o().c(qVar.q()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fB = (qVar.B() - fC) / fC2;
        if (fB < 1.0E-6f) {
            return 0.0f;
        }
        if (fB > 0.999999f) {
            return 1.0f;
        }
        return fB;
    }

    private final void C(x0<T> x0Var) {
        this.anchors.setValue(x0Var);
    }

    private final void D(T t6) {
        this.currentValue.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(T t6) {
        this.dragTarget.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(float f6) {
        this.lastVelocity.o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(float f6) {
        this.offset.o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object I(q qVar) {
        Object objT = qVar.t();
        if (objT != null) {
            return objT;
        }
        float fW = qVar.w();
        return !Float.isNaN(fW) ? qVar.m(fW, qVar.s(), 0.0f) : qVar.s();
    }

    private final boolean J(final T targetValue) {
        return this.dragMutex.e(new Function0() { // from class: b1.p
            public final Object invoke() {
                return q.K(this.f9525a, targetValue);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit K(q qVar, Object obj) {
        j jVar = qVar.anchoredDragScope;
        float fC = qVar.o().c(obj);
        if (!Float.isNaN(fC)) {
            j.b(jVar, fC, 0.0f, 2, null);
            qVar.E(null);
        }
        qVar.D(obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void M(q qVar, x0 x0Var, Object obj, int i6, Object obj2) {
        if ((i6 & 2) != 0 && (Float.isNaN(qVar.w()) || (obj = x0Var.b(qVar.w())) == null)) {
            obj = qVar.x();
        }
        qVar.L(x0Var, obj);
    }

    public static /* synthetic */ Object k(q qVar, Object obj, r1 r1Var, Function4 function4, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            r1Var = r1.Default;
        }
        return qVar.j(obj, r1Var, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object l(q qVar) {
        Object objT = qVar.t();
        if (objT != null) {
            return objT;
        }
        float fW = qVar.w();
        return !Float.isNaN(fW) ? qVar.n(fW, qVar.s()) : qVar.s();
    }

    private final T m(float offset, T currentValue, float velocity) {
        x0<T> x0VarO = o();
        float fC = x0VarO.c(currentValue);
        float fFloatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (fC != offset && !Float.isNaN(fC)) {
            if (fC < offset) {
                if (velocity >= fFloatValue) {
                    T tA = x0VarO.a(offset, true);
                    Intrinsics.checkNotNull(tA);
                    return tA;
                }
                T tA2 = x0VarO.a(offset, true);
                Intrinsics.checkNotNull(tA2);
                if (offset >= Math.abs(fC + Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(x0VarO.c(tA2) - fC)))).floatValue()))) {
                    return tA2;
                }
            } else {
                if (velocity <= (-fFloatValue)) {
                    T tA3 = x0VarO.a(offset, false);
                    Intrinsics.checkNotNull(tA3);
                    return tA3;
                }
                T tA4 = x0VarO.a(offset, false);
                Intrinsics.checkNotNull(tA4);
                float fAbs = Math.abs(fC - Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(fC - x0VarO.c(tA4))))).floatValue()));
                if (offset >= 0.0f ? offset <= fAbs : Math.abs(offset) >= fAbs) {
                    return tA4;
                }
            }
        }
        return currentValue;
    }

    private final T n(float offset, T currentValue) {
        x0<T> x0VarO = o();
        float fC = x0VarO.c(currentValue);
        if (fC != offset && !Float.isNaN(fC)) {
            if (fC < offset) {
                T tA = x0VarO.a(offset, true);
                if (tA != null) {
                    return tA;
                }
            } else {
                T tA2 = x0VarO.a(offset, false);
                if (tA2 != null) {
                    return tA2;
                }
            }
        }
        return currentValue;
    }

    private final T t() {
        return this.dragTarget.getValue();
    }

    public final float B() {
        if (Float.isNaN(w())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return w();
    }

    public final Object H(float f6, Continuation<? super Unit> continuation) {
        T tS = s();
        T tM = m(B(), tS, f6);
        if (((Boolean) this.confirmValueChange.invoke(tM)).booleanValue()) {
            Object objF = k.f(this, tM, f6, continuation);
            return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
        }
        Object objF2 = k.f(this, tS, f6, continuation);
        return objF2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF2 : Unit.INSTANCE;
    }

    public final void L(x0<T> newAnchors, T newTarget) {
        if (Intrinsics.areEqual(o(), newAnchors)) {
            return;
        }
        C(newAnchors);
        if (J(newTarget)) {
            return;
        }
        E(newTarget);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(r1 r1Var, Function3<? super j, ? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f9571l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f9571l = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        Object obj = bVar.f9569j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f9571l;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                p2 p2Var = this.dragMutex;
                c cVar = new c(this, function3, null);
                bVar.f9571l = 1;
                if (p2Var.d(r1Var, cVar, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            T tB = o().b(w());
            if (tB != null && Math.abs(w() - o().c(tB)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB)).booleanValue()) {
                D(tB);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            T tB2 = o().b(w());
            if (tB2 != null && Math.abs(w() - o().c(tB2)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB2)).booleanValue()) {
                D(tB2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(T t6, r1 r1Var, Function4<? super j, ? super x0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f9581l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f9581l = i6 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.f9579j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f9581l;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (o().d(t6)) {
                    p2 p2Var = this.dragMutex;
                    e eVar = new e(this, t6, function4, null);
                    dVar.f9581l = 1;
                    if (p2Var.d(r1Var, eVar, dVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    D(t6);
                }
                return Unit.INSTANCE;
            }
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            E(null);
            T tB = o().b(w());
            if (tB != null && Math.abs(w() - o().c(tB)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB)).booleanValue()) {
                D(tB);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            E(null);
            T tB2 = o().b(w());
            if (tB2 != null && Math.abs(w() - o().c(tB2)) <= 0.5f && ((Boolean) this.confirmValueChange.invoke(tB2)).booleanValue()) {
                D(tB2);
            }
            throw th;
        }
    }

    public final x0<T> o() {
        return (x0) this.anchors.getValue();
    }

    public final k<Float> p() {
        return this.animationSpec;
    }

    public final T q() {
        return (T) this.closestValue.getValue();
    }

    public final Function1<T, Boolean> r() {
        return this.confirmValueChange;
    }

    public final T s() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final v0 getDraggableState() {
        return this.draggableState;
    }

    public final float v() {
        return this.lastVelocity.a();
    }

    public final float w() {
        return this.offset.a();
    }

    public final T x() {
        return (T) this.targetValue.getValue();
    }

    public final boolean y() {
        return t() != null;
    }

    public final float z(float delta) {
        return RangesKt.coerceIn((Float.isNaN(w()) ? 0.0f : w()) + delta, o().e(), o().f());
    }
}
