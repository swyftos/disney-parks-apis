package p001d0;

import a0.a0;
import a0.k;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
import androidx.core.app.NotificationCompat;
import androidx.customview.widget.a;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.j4;
import p008n1.q4;
import p008n1.r2;
import p008n1.v4;
import p008n1.y1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\b\n*\u0001{\b\u0007\u0018\u0000 .*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\b\u0002\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0087@¢\u0006\u0004\b\u0016\u0010\u0017J^\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00182B\u0010 \u001a>\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001a¢\u0006\u0002\b\u001fH\u0086@¢\u0006\u0004\b!\u0010\"J{\u0010%\u001a\u00020\u00122\u0006\u0010\t\u001a\u00028\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182W\u0010 \u001aS\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00020#¢\u0006\u0002\b\u001fH\u0086@¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH\u0000¢\u0006\u0004\b(\u0010)R=\u00102\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\n0*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R=\u00107\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\r0*8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R(\u0010?\u001a\b\u0012\u0004\u0012\u00020\r088\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R<\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0@8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bH\u0010I\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR<\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0K2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0K8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bR\u0010I\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR+\u0010^\u001a\u00028\u00002\u0006\u0010X\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010\u0005R+\u0010b\u001a\u00028\u00002\u0006\u0010X\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010\u0005R\u001b\u0010\t\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010\\R+\u0010j\u001a\u00020\r2\u0006\u0010X\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010f\u001a\u0004\bg\u0010\u000f\"\u0004\bh\u0010iR!\u0010m\u001a\u00020\r8GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b%\u0010d\u0012\u0004\bl\u0010I\u001a\u0004\bk\u0010\u000fR+\u0010q\u001a\u00020\r2\u0006\u0010X\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bn\u0010f\u001a\u0004\bo\u0010\u000f\"\u0004\bp\u0010iR/\u0010u\u001a\u0004\u0018\u00018\u00002\b\u0010X\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010Z\u001a\u0004\bs\u0010\\\"\u0004\bt\u0010\u0005R7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bv\u0010Z\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0014\u0010}\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010|R\u001c\u0010\u0081\u0001\u001a\u00020\n8@X\u0080\u0004¢\u0006\r\u0012\u0005\b\u0080\u0001\u0010I\u001a\u0004\b~\u0010\u007fR\u0013\u0010\u0083\u0001\u001a\u00020\n8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u007f¨\u0006\u0084\u0001"}, d2 = {"Ld0/l;", "T", "", "initialValue", "<init>", "(Ljava/lang/Object;)V", "Ld0/q0;", "anchors", "(Ljava/lang/Object;Ld0/q0;)V", "targetValue", "", "N", "(Ljava/lang/Object;)Z", "", "E", "()F", "newAnchors", "newTarget", "", "O", "(Ld0/q0;Ljava/lang/Object;)V", "velocity", "L", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function3;", "Ld0/b;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "j", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "anchor", "k", "(Ljava/lang/Object;Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "C", "(F)F", "Lkotlin/Function1;", "newValue", "a", "Lkotlin/jvm/functions/Function1;", "p", "()Lkotlin/jvm/functions/Function1;", "setConfirmValueChange$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "confirmValueChange", "totalDistance", "b", "v", "setPositionalThreshold$foundation_release", "positionalThreshold", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "A", "()Lkotlin/jvm/functions/Function0;", "setVelocityThreshold$foundation_release", "(Lkotlin/jvm/functions/Function0;)V", "velocityThreshold", "La0/k;", "value", "d", "La0/k;", "x", "()La0/k;", "setSnapAnimationSpec$foundation_release", "(La0/k;)V", "getSnapAnimationSpec$annotations", "()V", "snapAnimationSpec", "La0/a0;", "e", "La0/a0;", "r", "()La0/a0;", "setDecayAnimationSpec$foundation_release", "(La0/a0;)V", "getDecayAnimationSpec$annotations", "decayAnimationSpec", "Landroidx/compose/foundation/t1;", "f", "Landroidx/compose/foundation/t1;", "dragMutex", "<set-?>", "g", "Ln1/b2;", "q", "()Ljava/lang/Object;", "G", "currentValue", "h", "w", "K", "settledValue", "i", "Ln1/v4;", "y", "Ln1/y1;", "u", "J", "(F)V", "offset", "getProgress", "getProgress$annotations", NotificationCompat.CATEGORY_PROGRESS, "l", "t", "I", "lastVelocity", "m", "s", "H", "dragTarget", "n", "o", "()Ld0/q0;", "F", "(Ld0/q0;)V", "d0/l$e", "Ld0/l$e;", "anchoredDragScope", "z", "()Z", "getUsePreModifierChangeBehavior$foundation_release$annotations", "usePreModifierChangeBehavior", "B", "isAnimationRunning", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 5 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex\n*L\n1#1,1751:1\n85#2:1752\n117#2,2:1753\n85#2:1755\n117#2,2:1756\n85#2:1758\n85#2:1766\n85#2:1770\n117#2,2:1771\n85#2:1773\n117#2,2:1774\n81#3:1759\n114#3,2:1760\n81#3:1767\n114#3,2:1768\n51#4,4:1762\n97#4,4:1776\n188#5,9:1780\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n*L\n849#1:1752\n849#1:1753,2\n858#1:1755\n858#1:1756,2\n865#1:1758\n938#1:1766\n957#1:1770\n957#1:1771,2\n959#1:1773\n959#1:1774,2\n883#1:1759\n883#1:1760,2\n954#1:1767\n954#1:1768,2\n893#1:1762,4\n1027#1:1776,4\n1224#1:1780,9\n*E\n"})
public final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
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
    @NotNull
    private final t1 dragMutex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 currentValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 settledValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 targetValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 offset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 progress;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 lastVelocity;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 dragTarget;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 anchors;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e anchoredDragScope;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {1123}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10786o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l<T> f10787p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function3<p001d0.b, q0<T>, Continuation<? super Unit>, Object> f10788q;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ld0/q0;", "latestAnchors", "", "<anonymous>", "(Ld0/q0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {1124}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<q0<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f10789o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f10790p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function3<p001d0.b, q0<T>, Continuation<? super Unit>, Object> f10791q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ l<T> f10792r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super p001d0.b, ? super q0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, l<T> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10791q = function3;
                this.f10792r = lVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(q0<T> q0Var, Continuation<? super Unit> continuation) {
                return create(q0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10791q, this.f10792r, continuation);
                aVar.f10790p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10789o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    q0 q0Var = (q0) this.f10790p;
                    Function3<p001d0.b, q0<T>, Continuation<? super Unit>, Object> function3 = this.f10791q;
                    e eVar = ((l) this.f10792r).anchoredDragScope;
                    this.f10789o = 1;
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
        b(l<T> lVar, Function3<? super p001d0.b, ? super q0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f10787p = lVar;
            this.f10788q = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q0 c(l lVar) {
            return lVar.o();
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f10787p, this.f10788q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10786o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final l<T> lVar = this.f10787p;
                Function0 function0 = new Function0() { // from class: d0.m
                    public final Object invoke() {
                        return l.b.c(lVar);
                    }
                };
                a aVar = new a(this.f10788q, this.f10787p, null);
                this.f10786o = 1;
                if (androidx.compose.foundation.gestures.a.D(function0, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            T tB = this.f10787p.o().b(this.f10787p.u());
            if (tB != null) {
                if (Math.abs(this.f10787p.u() - this.f10787p.o().c(tB)) < 0.5f && ((Boolean) this.f10787p.p().invoke(tB)).booleanValue()) {
                    this.f10787p.K(tB);
                    this.f10787p.G(tB);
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f10793o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l<T> f10794p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10795q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l<T> lVar, Continuation<? super c> continuation) {
            super(continuation);
            this.f10794p = lVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10793o = obj;
            this.f10795q |= a.INVALID_ID;
            return this.f10794p.k(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {1170}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10796o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l<T> f10797p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ T f10798q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function4<p001d0.b, q0<T>, T, Continuation<? super Unit>, Object> f10799r;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Ld0/q0;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {1172}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Pair<? extends q0<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f10800o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f10801p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function4<p001d0.b, q0<T>, T, Continuation<? super Unit>, Object> f10802q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ l<T> f10803r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super p001d0.b, ? super q0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, l<T> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10802q = function4;
                this.f10803r = lVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Pair<? extends q0<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f10802q, this.f10803r, continuation);
                aVar.f10801p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10800o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f10801p;
                    q0 q0Var = (q0) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<p001d0.b, q0<T>, T, Continuation<? super Unit>, Object> function4 = this.f10802q;
                    e eVar = ((l) this.f10803r).anchoredDragScope;
                    this.f10800o = 1;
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(l<T> lVar, T t5, Function4<? super p001d0.b, ? super q0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super d> continuation) {
            super(1, continuation);
            this.f10797p = lVar;
            this.f10798q = t5;
            this.f10799r = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair c(l lVar) {
            return TuplesKt.to(lVar.o(), lVar.y());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new d(this.f10797p, this.f10798q, this.f10799r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10796o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f10797p.H(this.f10798q);
                final l<T> lVar = this.f10797p;
                Function0 function0 = new Function0() { // from class: d0.n
                    public final Object invoke() {
                        return l.d.c(lVar);
                    }
                };
                a aVar = new a(this.f10799r, this.f10797p, null);
                this.f10796o = 1;
                if (androidx.compose.foundation.gestures.a.D(function0, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) this.f10797p.p().invoke(this.f10798q)).booleanValue()) {
                ((l) this.f10797p).anchoredDragScope.a(this.f10797p.o().c(this.f10798q), this.f10797p.t());
                this.f10797p.K(this.f10798q);
                this.f10797p.G(this.f10798q);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"d0/l$e", "Ld0/b;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "", "isMovingForward", "d", "(Z)V", "c", "Ljava/lang/Object;", "getLeftBound", "()Ljava/lang/Object;", "setLeftBound", "(Ljava/lang/Object;)V", "leftBound", "b", "getRightBound", "setRightBound", "rightBound", "F", "getDistance", "()F", "setDistance", "(F)V", "distance", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e implements p001d0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private T leftBound;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private T rightBound;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float distance = Float.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T> f10807d;

        e(l<T> lVar) {
            this.f10807d = lVar;
        }

        @Override // p001d0.b
        public void a(float newOffset, float lastKnownVelocity) {
            float fU = this.f10807d.u();
            this.f10807d.J(newOffset);
            this.f10807d.I(lastKnownVelocity);
            if (Float.isNaN(fU)) {
                return;
            }
            d(newOffset >= fU);
        }

        public final void c(boolean isMovingForward) {
            if (this.f10807d.u() == this.f10807d.o().c(this.f10807d.q())) {
                T tA = this.f10807d.o().a(this.f10807d.u() + (isMovingForward ? 1.0f : -1.0f), isMovingForward);
                if (tA == null) {
                    tA = this.f10807d.q();
                }
                if (isMovingForward) {
                    this.leftBound = this.f10807d.q();
                    this.rightBound = tA;
                } else {
                    this.leftBound = tA;
                    this.rightBound = this.f10807d.q();
                }
            } else {
                T tA2 = this.f10807d.o().a(this.f10807d.u(), false);
                if (tA2 == null) {
                    tA2 = this.f10807d.q();
                }
                T tA3 = this.f10807d.o().a(this.f10807d.u(), true);
                if (tA3 == null) {
                    tA3 = this.f10807d.q();
                }
                this.leftBound = tA2;
                this.rightBound = tA3;
            }
            q0<T> q0VarO = this.f10807d.o();
            T t5 = this.leftBound;
            Intrinsics.checkNotNull(t5);
            float fC = q0VarO.c(t5);
            q0<T> q0VarO2 = this.f10807d.o();
            T t6 = this.rightBound;
            Intrinsics.checkNotNull(t6);
            this.distance = Math.abs(fC - q0VarO2.c(t6));
        }

        public final void d(boolean isMovingForward) {
            c(isMovingForward);
            if (Math.abs(this.f10807d.u() - this.f10807d.o().c(this.f10807d.q())) >= this.distance / 2.0f) {
                T tQ = isMovingForward ? this.rightBound : this.leftBound;
                if (tQ == null) {
                    tQ = this.f10807d.q();
                }
                if (((Boolean) this.f10807d.p().invoke(tQ)).booleanValue()) {
                    this.f10807d.G(tQ);
                }
            }
        }
    }

    public l(T t5) {
        this.confirmValueChange = new Function1() { // from class: d0.i
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l.n(obj));
            }
        };
        this.dragMutex = new t1();
        this.currentValue = q4.d(t5, null, 2, null);
        this.settledValue = q4.d(t5, null, 2, null);
        this.targetValue = j4.d(new Function0() { // from class: d0.j
            public final Object invoke() {
                return l.M(this.f10765a);
            }
        });
        this.offset = r2.a(Float.NaN);
        this.progress = j4.e(j4.q(), new Function0() { // from class: d0.k
            public final Object invoke() {
                return Float.valueOf(l.D(this.f10769a));
            }
        });
        this.lastVelocity = r2.a(0.0f);
        this.dragTarget = q4.d(null, null, 2, null);
        this.anchors = q4.d(androidx.compose.foundation.gestures.a.C(), null, 2, null);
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
    public final void G(T t5) {
        this.currentValue.setValue(t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(T t5) {
        this.dragTarget.setValue(t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(float f6) {
        this.lastVelocity.n(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(float f6) {
        this.offset.n(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(T t5) {
        this.settledValue.setValue(t5);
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
                p001d0.b.b(eVar, fC, 0.0f, 2, null);
                H(null);
            }
            G(targetValue);
            K(targetValue);
            return zG;
        } finally {
            t1Var.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void P(l lVar, q0 q0Var, Object obj, int i6, Object obj2) {
        if ((i6 & 2) != 0 && (Float.isNaN(lVar.u()) || (obj = q0Var.b(lVar.u())) == null)) {
            obj = lVar.y();
        }
        lVar.O(q0Var, obj);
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

    @NotNull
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
            g0.e.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return u();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(level = DeprecationLevel.WARNING, message = "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages.")
    @Nullable
    public final Object L(float f6, @NotNull Continuation<? super Float> continuation) throws NoWhenBranchMatchedException {
        if (!z()) {
            g0.e.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
        }
        T tQ = q();
        Object objB = androidx.compose.foundation.gestures.a.B(o(), E(), f6, v(), A());
        return ((Boolean) this.confirmValueChange.invoke(objB)).booleanValue() ? androidx.compose.foundation.gestures.a.z(this, objB, f6, null, null, continuation, 12, null) : androidx.compose.foundation.gestures.a.z(this, tQ, f6, null, null, continuation, 12, null);
    }

    public final void O(@NotNull q0<T> newAnchors, T newTarget) {
        if (Intrinsics.areEqual(o(), newAnchors)) {
            return;
        }
        F(newAnchors);
        if (N(newTarget)) {
            return;
        }
        H(newTarget);
    }

    @Nullable
    public final Object j(@NotNull r1 r1Var, @NotNull Function3<? super p001d0.b, ? super q0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        Object objD = this.dragMutex.d(r1Var, new b(this, function3, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object k(T t5, @NotNull r1 r1Var, @NotNull Function4<? super p001d0.b, ? super q0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, @NotNull Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f10795q;
            if ((i6 & a.INVALID_ID) != 0) {
                cVar.f10795q = i6 - a.INVALID_ID;
            } else {
                cVar = new c(this, continuation);
            }
        } else {
            cVar = new c(this, continuation);
        }
        Object obj = cVar.f10793o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f10795q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (o().d(t5)) {
                    t1 t1Var = this.dragMutex;
                    d dVar = new d(this, t5, function4, null);
                    cVar.f10795q = 1;
                    if (t1Var.d(r1Var, dVar, cVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (((Boolean) this.confirmValueChange.invoke(t5)).booleanValue()) {
                    K(t5);
                    G(t5);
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

    @NotNull
    public final q0<T> o() {
        return (q0) this.anchors.getValue();
    }

    @NotNull
    public final Function1<T, Boolean> p() {
        return this.confirmValueChange;
    }

    public final T q() {
        return this.currentValue.getValue();
    }

    @NotNull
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

    @NotNull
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

    @NotNull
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

    public l(T t5, @NotNull q0<T> q0Var) {
        this(t5);
        F(q0Var);
        N(t5);
    }
}
