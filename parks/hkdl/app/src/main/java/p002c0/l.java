package p002c0;

import androidx.compose.foundation.gestures.a;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import p008k1.c2;
import p008k1.l1;
import p008k1.n3;
import p008k1.o1;
import z.a0;
import z.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\b\n*\u0001w\b\u0007\u0018\u0000 **\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0087@¢\u0006\u0004\b\u0011\u0010\u0012J^\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u00132B\u0010\u001c\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0015¢\u0006\u0002\b\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ{\u0010!\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00028\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132W\u0010\u001c\u001aS\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b( \u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f¢\u0006\u0002\b\u001bH\u0086@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0000¢\u0006\u0004\b$\u0010%R=\u0010.\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R=\u00103\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\r0&8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+\"\u0004\b2\u0010-R(\u0010;\u001a\b\u0012\u0004\u0012\u00020\r048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R<\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\b>\u0010?\u0012\u0004\bD\u0010E\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR<\u0010O\u001a\b\u0012\u0004\u0012\u00020\r0G2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0G8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\bH\u0010I\u0012\u0004\bN\u0010E\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR+\u0010Z\u001a\u00028\u00002\u0006\u0010T\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010\u0005R+\u0010^\u001a\u00028\u00002\u0006\u0010T\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010\u0005R\u001b\u0010\t\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010XR+\u0010f\u001a\u00020\r2\u0006\u0010T\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010b\u001a\u0004\bc\u0010\u000f\"\u0004\bd\u0010eR!\u0010i\u001a\u00020\r8GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b!\u0010`\u0012\u0004\bh\u0010E\u001a\u0004\bg\u0010\u000fR+\u0010m\u001a\u00020\r2\u0006\u0010T\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010b\u001a\u0004\bk\u0010\u000f\"\u0004\bl\u0010eR/\u0010q\u001a\u0004\u0018\u00018\u00002\b\u0010T\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bn\u0010V\u001a\u0004\bo\u0010X\"\u0004\bp\u0010\u0005R7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010V\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0014\u0010y\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010xR\u001a\u0010}\u001a\u00020\n8@X\u0080\u0004¢\u0006\f\u0012\u0004\b|\u0010E\u001a\u0004\bz\u0010{R\u0011\u0010\u007f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b~\u0010{¨\u0006\u0080\u0001"}, d2 = {"Lc0/l;", "T", "", "initialValue", "<init>", "(Ljava/lang/Object;)V", "Lc0/q0;", "anchors", "(Ljava/lang/Object;Lc0/q0;)V", "targetValue", "", "N", "(Ljava/lang/Object;)Z", "", "E", "()F", "velocity", "L", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function3;", "Lc0/b;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "j", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "anchor", "k", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "C", "(F)F", "Lkotlin/Function1;", "newValue", "a", "Lkotlin/jvm/functions/Function1;", "p", "()Lkotlin/jvm/functions/Function1;", "setConfirmValueChange$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "confirmValueChange", "totalDistance", "b", "v", "setPositionalThreshold$foundation_release", "positionalThreshold", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "A", "()Lkotlin/jvm/functions/Function0;", "setVelocityThreshold$foundation_release", "(Lkotlin/jvm/functions/Function0;)V", "velocityThreshold", "Lz/k;", "value", "d", "Lz/k;", "x", "()Lz/k;", "setSnapAnimationSpec$foundation_release", "(Lz/k;)V", "getSnapAnimationSpec$annotations", "()V", "snapAnimationSpec", "Lz/a0;", "e", "Lz/a0;", "r", "()Lz/a0;", "setDecayAnimationSpec$foundation_release", "(Lz/a0;)V", "getDecayAnimationSpec$annotations", "decayAnimationSpec", "Landroidx/compose/foundation/t1;", "f", "Landroidx/compose/foundation/t1;", "dragMutex", "<set-?>", "g", "Lk1/o1;", "q", "()Ljava/lang/Object;", "G", "currentValue", "h", "w", "K", "settledValue", "i", "Lk1/n3;", "y", "Lk1/l1;", "u", "J", "(F)V", "offset", "getProgress", "getProgress$annotations", "progress", "l", "t", "I", "lastVelocity", "m", "s", "H", "dragTarget", "n", "o", "()Lc0/q0;", "F", "(Lc0/q0;)V", "c0/l$e", "Lc0/l$e;", "anchoredDragScope", "z", "()Z", "getUsePreModifierChangeBehavior$foundation_release$annotations", "usePreModifierChangeBehavior", "B", "isAnimationRunning", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 5 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex\n*L\n1#1,1751:1\n85#2:1752\n117#2,2:1753\n85#2:1755\n117#2,2:1756\n85#2:1758\n85#2:1766\n85#2:1770\n117#2,2:1771\n85#2:1773\n117#2,2:1774\n81#3:1759\n114#3,2:1760\n81#3:1767\n114#3,2:1768\n51#4,4:1762\n97#4,4:1776\n188#5,9:1780\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n*L\n849#1:1752\n849#1:1753,2\n858#1:1755\n858#1:1756,2\n865#1:1758\n938#1:1766\n957#1:1770\n957#1:1771,2\n959#1:1773\n959#1:1774,2\n883#1:1759\n883#1:1760,2\n954#1:1767\n954#1:1768,2\n893#1:1762,4\n1027#1:1776,4\n1224#1:1780,9\n*E\n"})
public final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function1<? super T, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Function1<? super Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Function0<Float> velocityThreshold;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public k<Float> snapAnimationSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a0<Float> decayAnimationSpec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t1 dragMutex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o1 currentValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final o1 settledValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final n3 targetValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l1 offset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final n3 progress;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l1 lastVelocity;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final o1 dragTarget;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final o1 anchors;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final e anchoredDragScope;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {1123}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ l<T> f10294k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<p002c0.b, q0<T>, Continuation<? super Unit>, Object> f10295l;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lc0/q0;", "latestAnchors", "", "<anonymous>", "(Lc0/q0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {1124}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<q0<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10296j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f10297k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function3<p002c0.b, q0<T>, Continuation<? super Unit>, Object> f10298l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ l<T> f10299m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super p002c0.b, ? super q0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, l<T> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10298l = function3;
                this.f10299m = lVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(q0<T> q0Var, Continuation<? super Unit> continuation) {
                return create(q0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10298l, this.f10299m, continuation);
                aVar.f10297k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10296j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    q0 q0Var = (q0) this.f10297k;
                    Function3<p002c0.b, q0<T>, Continuation<? super Unit>, Object> function3 = this.f10298l;
                    e eVar = ((l) this.f10299m).anchoredDragScope;
                    this.f10296j = 1;
                    if (function3.invoke(eVar, q0Var, this) == coroutine_suspended) {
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
        b(l<T> lVar, Function3<? super p002c0.b, ? super q0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f10294k = lVar;
            this.f10295l = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q0 c(l lVar) {
            return lVar.o();
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f10294k, this.f10295l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10293j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final l<T> lVar = this.f10294k;
                Function0 function0 = new Function0() { // from class: c0.m
                    public final Object invoke() {
                        return l.b.c(lVar);
                    }
                };
                a aVar = new a(this.f10295l, this.f10294k, null);
                this.f10293j = 1;
                if (androidx.compose.foundation.gestures.a.B(function0, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            T tB = this.f10294k.o().b(this.f10294k.u());
            if (tB != null) {
                if (Math.abs(this.f10294k.u() - this.f10294k.o().c(tB)) < 0.5f && ((Boolean) this.f10294k.p().invoke(tB)).booleanValue()) {
                    this.f10294k.K(tB);
                    this.f10294k.G(tB);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {1168}, m = "anchoredDrag", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f10300j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ l<T> f10301k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10302l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l<T> lVar, Continuation<? super c> continuation) {
            super(continuation);
            this.f10301k = lVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10300j = obj;
            this.f10302l |= Integer.MIN_VALUE;
            return this.f10301k.k(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {1170}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10303j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ l<T> f10304k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ T f10305l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function4<p002c0.b, q0<T>, T, Continuation<? super Unit>, Object> f10306m;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Lc0/q0;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {1172}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Pair<? extends q0<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10307j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f10308k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function4<p002c0.b, q0<T>, T, Continuation<? super Unit>, Object> f10309l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ l<T> f10310m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super p002c0.b, ? super q0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, l<T> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10309l = function4;
                this.f10310m = lVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10309l, this.f10310m, continuation);
                aVar.f10308k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10307j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f10308k;
                    q0 q0Var = (q0) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<p002c0.b, q0<T>, T, Continuation<? super Unit>, Object> function4 = this.f10309l;
                    e eVar = ((l) this.f10310m).anchoredDragScope;
                    this.f10307j = 1;
                    if (function4.invoke(eVar, q0Var, objComponent2, this) == coroutine_suspended) {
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

            public final Object invoke(Pair<? extends q0<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(l<T> lVar, T t6, Function4<? super p002c0.b, ? super q0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super d> continuation) {
            super(1, continuation);
            this.f10304k = lVar;
            this.f10305l = t6;
            this.f10306m = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair c(l lVar) {
            return TuplesKt.to(lVar.o(), lVar.y());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new d(this.f10304k, this.f10305l, this.f10306m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10303j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f10304k.H(this.f10305l);
                final l<T> lVar = this.f10304k;
                Function0 function0 = new Function0() { // from class: c0.n
                    public final Object invoke() {
                        return l.d.c(lVar);
                    }
                };
                a aVar = new a(this.f10306m, this.f10304k, null);
                this.f10303j = 1;
                if (androidx.compose.foundation.gestures.a.B(function0, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) this.f10304k.p().invoke(this.f10305l)).booleanValue()) {
                ((l) this.f10304k).anchoredDragScope.a(this.f10304k.o().c(this.f10305l), this.f10304k.t());
                this.f10304k.K(this.f10305l);
                this.f10304k.G(this.f10305l);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"c0/l$e", "Lc0/b;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "", "isMovingForward", "d", "(Z)V", "c", "Ljava/lang/Object;", "getLeftBound", "()Ljava/lang/Object;", "setLeftBound", "(Ljava/lang/Object;)V", "leftBound", "b", "getRightBound", "setRightBound", "rightBound", "F", "getDistance", "()F", "setDistance", "(F)V", "distance", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e implements p002c0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private T leftBound;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private T rightBound;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float distance = Float.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T> f10314d;

        e(l<T> lVar) {
            this.f10314d = lVar;
        }

        @Override // p002c0.b
        public void a(float newOffset, float lastKnownVelocity) {
            float fU = this.f10314d.u();
            this.f10314d.J(newOffset);
            this.f10314d.I(lastKnownVelocity);
            if (Float.isNaN(fU)) {
                return;
            }
            d(newOffset >= fU);
        }

        public final void c(boolean isMovingForward) {
            if (this.f10314d.u() == this.f10314d.o().c(this.f10314d.q())) {
                T tA = this.f10314d.o().a(this.f10314d.u() + (isMovingForward ? 1.0f : -1.0f), isMovingForward);
                if (tA == null) {
                    tA = this.f10314d.q();
                }
                if (isMovingForward) {
                    this.leftBound = this.f10314d.q();
                    this.rightBound = tA;
                } else {
                    this.leftBound = tA;
                    this.rightBound = this.f10314d.q();
                }
            } else {
                T tA2 = this.f10314d.o().a(this.f10314d.u(), false);
                if (tA2 == null) {
                    tA2 = this.f10314d.q();
                }
                T tA3 = this.f10314d.o().a(this.f10314d.u(), true);
                if (tA3 == null) {
                    tA3 = this.f10314d.q();
                }
                this.leftBound = tA2;
                this.rightBound = tA3;
            }
            q0<T> q0VarO = this.f10314d.o();
            T t6 = this.leftBound;
            Intrinsics.checkNotNull(t6);
            float fC = q0VarO.c(t6);
            q0<T> q0VarO2 = this.f10314d.o();
            T t7 = this.rightBound;
            Intrinsics.checkNotNull(t7);
            this.distance = Math.abs(fC - q0VarO2.c(t7));
        }

        public final void d(boolean isMovingForward) {
            c(isMovingForward);
            if (Math.abs(this.f10314d.u() - this.f10314d.o().c(this.f10314d.q())) >= this.distance / 2.0f) {
                T tQ = isMovingForward ? this.rightBound : this.leftBound;
                if (tQ == null) {
                    tQ = this.f10314d.q();
                }
                if (((Boolean) this.f10314d.p().invoke(tQ)).booleanValue()) {
                    this.f10314d.G(tQ);
                }
            }
        }
    }

    public l(T t6) {
        this.confirmValueChange = new Function1() { // from class: c0.i
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l.n(obj));
            }
        };
        this.dragMutex = new t1();
        this.currentValue = k0.d(t6, null, 2, null);
        this.settledValue = k0.d(t6, null, 2, null);
        this.targetValue = d0.e(new Function0() { // from class: c0.j
            public final Object invoke() {
                return l.M(this.f10271a);
            }
        });
        this.offset = c2.a(Float.NaN);
        this.progress = d0.d(d0.q(), new Function0() { // from class: c0.k
            public final Object invoke() {
                return Float.valueOf(l.D(this.f10273a));
            }
        });
        this.lastVelocity = c2.a(0.0f);
        this.dragTarget = k0.d(null, null, 2, null);
        this.anchors = k0.d(a.A(), null, 2, null);
        this.anchoredDragScope = new e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float D(l lVar) {
        float fC = lVar.o().c(lVar.w());
        float fC2 = lVar.o().c(lVar.y()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fE = (lVar.E() - fC) / fC2;
        if (fE < 1.0E-6f) {
            return 0.0f;
        }
        if (fE > 0.999999f) {
            return 1.0f;
        }
        return fE;
    }

    private final void F(q0<T> q0Var) {
        this.anchors.setValue(q0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(T t6) {
        this.currentValue.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(T t6) {
        this.dragTarget.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(float f6) {
        this.lastVelocity.o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(float f6) {
        this.offset.o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(T t6) {
        this.settledValue.setValue(t6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object M(l lVar) {
        T tB;
        Object objS = lVar.s();
        if (objS == null) {
            return (Float.isNaN(lVar.u()) || (tB = lVar.o().b(lVar.u())) == null) ? lVar.q() : tB;
        }
        return objS;
    }

    private final boolean N(T targetValue) {
        t1 t1Var = this.dragMutex;
        boolean zG = t1Var.g();
        if (!zG) {
            return zG;
        }
        try {
            e eVar = this.anchoredDragScope;
            float fC = o().c(targetValue);
            if (!Float.isNaN(fC)) {
                p002c0.b.b(eVar, fC, 0.0f, 2, null);
                H(null);
            }
            G(targetValue);
            K(targetValue);
            return zG;
        } finally {
            t1Var.i();
        }
    }

    public static /* synthetic */ Object l(l lVar, r1 r1Var, Function3 function3, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            r1Var = r1.Default;
        }
        return lVar.j(r1Var, function3, continuation);
    }

    public static /* synthetic */ Object m(l lVar, Object obj, r1 r1Var, Function4 function4, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            r1Var = r1.Default;
        }
        return lVar.k(obj, r1Var, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(Object obj) {
        return true;
    }

    private final T s() {
        return this.dragTarget.getValue();
    }

    public final Function0<Float> A() {
        Function0<Float> function0 = this.velocityThreshold;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityThreshold");
        return null;
    }

    public final boolean B() {
        return s() != null;
    }

    public final float C(float delta) {
        return RangesKt.coerceIn((Float.isNaN(u()) ? 0.0f : u()) + delta, o().f(), o().e());
    }

    public final float E() {
        if (Float.isNaN(u())) {
            f0.e.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return u();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(level = DeprecationLevel.WARNING, message = "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages.")
    public final Object L(float f6, Continuation<? super Float> continuation) throws NoWhenBranchMatchedException {
        if (!z()) {
            f0.e.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
        }
        T tQ = q();
        Object objZ = a.z(o(), E(), f6, v(), A());
        return ((Boolean) this.confirmValueChange.invoke(objZ)).booleanValue() ? a.x(this, objZ, f6, null, null, continuation, 12, null) : a.x(this, tQ, f6, null, null, continuation, 12, null);
    }

    public final Object j(r1 r1Var, Function3<? super p002c0.b, ? super q0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        Object objD = this.dragMutex.d(r1Var, new b(this, function3, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(T t6, r1 r1Var, Function4<? super p002c0.b, ? super q0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f10302l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f10302l = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        } else {
            cVar = new c(this, continuation);
        }
        Object obj = cVar.f10300j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f10302l;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (o().d(t6)) {
                    t1 t1Var = this.dragMutex;
                    d dVar = new d(this, t6, function4, null);
                    cVar.f10302l = 1;
                    if (t1Var.d(r1Var, dVar, cVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (((Boolean) this.confirmValueChange.invoke(t6)).booleanValue()) {
                    K(t6);
                    G(t6);
                }
                return Unit.INSTANCE;
            }
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            H(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            H(null);
            throw th;
        }
    }

    public final q0<T> o() {
        return (q0) this.anchors.getValue();
    }

    public final Function1<T, Boolean> p() {
        return this.confirmValueChange;
    }

    public final T q() {
        return this.currentValue.getValue();
    }

    public final a0<Float> r() {
        a0<Float> a0Var = this.decayAnimationSpec;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("decayAnimationSpec");
        return null;
    }

    public final float t() {
        return this.lastVelocity.a();
    }

    public final float u() {
        return this.offset.a();
    }

    public final Function1<Float, Float> v() {
        Function1 function1 = this.positionalThreshold;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("positionalThreshold");
        return null;
    }

    public final T w() {
        return this.settledValue.getValue();
    }

    public final k<Float> x() {
        k<Float> kVar = this.snapAnimationSpec;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snapAnimationSpec");
        return null;
    }

    public final T y() {
        return (T) this.targetValue.getValue();
    }

    public final boolean z() {
        return (this.positionalThreshold == null || this.velocityThreshold == null || this.snapAnimationSpec == null || this.decayAnimationSpec == null) ? false : true;
    }

    public l(T t6, q0<T> q0Var) {
        this(t6);
        F(q0Var);
        N(t6);
    }
}
