package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.a;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p002c0.j1;
import p002c0.q0;
import p002c0.w0;
import q2.PointerInputChange;
import z.AnimationState;
import z.a0;
import z.b2;
import z.c0;
import z.j0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001ac\u0010\u000f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\b\b\u0000\u0010\u0000*\u00020\u00112\u001d\u0010\u0016\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015¢\u0006\u0004\b\u0018\u0010\u0019\u001aT\u0010\"\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0006\u0010\u001f\u001a\u00028\u00002\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0 H\u0082@¢\u0006\u0004\b\"\u0010#\u001a8\u0010&\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010$\u001a\u00028\u00002\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0 H\u0086@¢\u0006\u0004\b&\u0010'\u001aP\u0010*\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010$\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0 2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0(H\u0086@¢\u0006\u0004\b*\u0010+\u001a`\u00103\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u001a0\u00122\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a01H\u0002¢\u0006\u0004\b3\u00104\u001a\u001b\u00106\u001a\u00020\u001a*\u00020\u001a2\u0006\u00105\u001a\u00020\u001aH\u0002¢\u0006\u0004\b6\u00107\u001aH\u0010=\u001a\u00020\u0014\"\u0004\b\u0000\u001082\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u0000012\"\u0010<\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140;\u0012\u0006\u0012\u0004\u0018\u00010\u00110:H\u0082@¢\u0006\u0004\b=\u0010>\u001a\u001b\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\b@\u0010A\u001a\\\u0010E\u001a\u00020D\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010C\u001a\u00020B2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u001a0\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0 H\u0000¢\u0006\u0004\bE\u0010F\u001aT\u0010H\u001a\u00020G\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u001a0\u00122\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a01H\u0002¢\u0006\u0004\bH\u0010I\" \u0010M\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L\" \u0010P\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u001a0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010L\"\u001a\u0010V\u001a\u00020Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001a0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Z"}, d2 = {"T", "Landroidx/compose/ui/Modifier;", "Lc0/l;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "reverseDirection", "Lc0/j1;", "orientation", "enabled", "Le0/m;", "interactionSource", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Lc0/w0;", "flingBehavior", "p", "(Landroidx/compose/ui/Modifier;Lc0/l;ZLc0/j1;ZLe0/m;Landroidx/compose/foundation/OverscrollEffect;Lc0/w0;)Landroidx/compose/ui/Modifier;", "", "Lkotlin/Function1;", "Lc0/r0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lc0/q0;", "g", "(Lkotlin/jvm/functions/Function1;)Lc0/q0;", "", "velocity", "Lc0/b;", "anchoredDragScope", "anchors", "latestTarget", "Lz/k;", "snapAnimationSpec", "t", "(Lc0/l;FLc0/b;Lc0/q0;Ljava/lang/Object;Lz/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "animationSpec", "u", "(Lc0/l;Ljava/lang/Object;Lz/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/a0;", "decayAnimationSpec", "w", "(Lc0/l;Ljava/lang/Object;FLz/k;Lz/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentOffset", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "z", "(Lc0/q0;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "target", "y", "(FF)F", "I", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "B", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/f;", "A", "()Landroidx/compose/foundation/gestures/f;", "Lu3/d;", "density", "Lc0/f2;", "r", "(Lc0/l;Lu3/d;Lkotlin/jvm/functions/Function1;Lz/k;)Lc0/f2;", "Ld0/n;", "f", "(Lc0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ld0/n;", "Lq2/a0;", "a", "Lkotlin/jvm/functions/Function1;", "AlwaysDrag", "", "b", "GetOrNan", "Lu3/h;", "c", "F", "getAnchoredDraggableMinFlingVelocity", "()F", "AnchoredDraggableMinFlingVelocity", "d", "Lz/a0;", "NoOpDecayAnimationSpec", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1751:1\n1747#1,4:1753\n1#2:1752\n113#3:1757\n113#3:1758\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1311#1:1753,4\n1695#1:1757\n1652#1:1758\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1<PointerInputChange, Boolean> f2979a = new Function1() { // from class: c0.f
        public final Object invoke(Object obj) {
            return Boolean.valueOf(a.e((PointerInputChange) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1<Integer, Float> f2980b = new Function1() { // from class: c0.g
        public final Object invoke(Object obj) {
            return Float.valueOf(a.h(((Integer) obj).intValue()));
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f2981c = u3.h.h(125);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a0<Float> f2982d = c0.d(new b());

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/foundation/gestures/a$a", "Ld0/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0033a implements d0.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p002c0.l<T> f2983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Float> f2984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f2985c;

        /* JADX WARN: Multi-variable type inference failed */
        C0033a(p002c0.l<T> lVar, Function1<? super Float, Float> function1, Function0<Float> function0) {
            this.f2983a = lVar;
            this.f2984b = function1;
            this.f2985c = function0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // d0.n
        public float a(float velocity) throws NoWhenBranchMatchedException {
            float fE = this.f2983a.E();
            return this.f2983a.o().c(a.z(this.f2983a.o(), fE, velocity, this.f2984b, this.f2985c)) - fE;
        }

        @Override // d0.n
        public float b(float velocity, float decayOffset) {
            return 0.0f;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/foundation/gestures/a$b", "Lz/j0;", "", "playTimeNanos", "", "initialValue", "initialVelocity", "e", "(JFF)F", "c", "(FF)J", "b", "d", "(FF)F", "a", "F", "()F", "absVelocityThreshold", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float absVelocityThreshold;

        b() {
        }

        @Override // z.j0
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getAbsVelocityThreshold() {
            return this.absVelocityThreshold;
        }

        @Override // z.j0
        public float b(long playTimeNanos, float initialValue, float initialVelocity) {
            return 0.0f;
        }

        @Override // z.j0
        public long c(float initialValue, float initialVelocity) {
            return 0L;
        }

        @Override // z.j0
        public float d(float initialValue, float initialVelocity) {
            return 0.0f;
        }

        @Override // z.j0
        public float e(long playTimeNanos, float initialValue, float initialVelocity) {
            return 0.0f;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lc0/b;", "Lc0/q0;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", i = {}, l = {1342}, m = "invokeSuspend", n = {}, s = {})
    static final class c<T> extends SuspendLambda implements Function4<p002c0.b, q0<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2987j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f2988k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f2989l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f2990m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ p002c0.l<T> f2991n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z.k<Float> f2992o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p002c0.l<T> lVar, z.k<Float> kVar, Continuation<? super c> continuation) {
            super(4, continuation);
            this.f2991n = lVar;
            this.f2992o = kVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p002c0.b bVar, q0<T> q0Var, T t6, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f2991n, this.f2992o, continuation);
            cVar.f2988k = bVar;
            cVar.f2989l = q0Var;
            cVar.f2990m = t6;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2987j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p002c0.b bVar = (p002c0.b) this.f2988k;
                q0 q0Var = (q0) this.f2989l;
                Object obj2 = this.f2990m;
                p002c0.l<T> lVar = this.f2991n;
                float fT = lVar.t();
                z.k<Float> kVar = this.f2992o;
                this.f2988k = null;
                this.f2989l = null;
                this.f2987j = 1;
                if (a.t(lVar, fT, bVar, q0Var, obj2, kVar, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {0, 0}, l = {1378}, m = "animateToWithDecay", n = {"remainingVelocity", "velocity"}, s = {"L$0", "F$0"})
    static final class d<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f2993j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f2994k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f2995l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f2996m;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f2995l = obj;
            this.f2996m |= Integer.MIN_VALUE;
            return a.w(null, null, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lc0/b;", "Lc0/q0;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", i = {}, l = {1389, 1407, 1431}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n+ 2 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1#1,1751:1\n1747#2,4:1752\n1747#2,4:1756\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n*L\n1394#1:1752,4\n1406#1:1756,4\n*E\n"})
    static final class e<T> extends SuspendLambda implements Function4<p002c0.b, q0<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2997j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f2998k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f2999l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f3000m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ p002c0.l<T> f3001n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ float f3002o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z.k<Float> f3003p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f3004q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ a0<Float> f3005r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p002c0.l<T> lVar, float f6, z.k<Float> kVar, Ref.FloatRef floatRef, a0<Float> a0Var, Continuation<? super e> continuation) {
            super(4, continuation);
            this.f3001n = lVar;
            this.f3002o = f6;
            this.f3003p = kVar;
            this.f3004q = floatRef;
            this.f3005r = a0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(float f6, Ref.FloatRef floatRef, p002c0.b bVar, Ref.FloatRef floatRef2, z.j jVar) {
            if ((((Number) jVar.e()).floatValue() >= f6 || floatRef.element <= f6) && (((Number) jVar.e()).floatValue() <= f6 || floatRef.element >= f6)) {
                bVar.a(((Number) jVar.e()).floatValue(), ((Number) jVar.f()).floatValue());
                floatRef2.element = ((Number) jVar.f()).floatValue();
                floatRef.element = ((Number) jVar.e()).floatValue();
            } else {
                float fY = a.y(((Number) jVar.e()).floatValue(), f6);
                bVar.a(fY, ((Number) jVar.f()).floatValue());
                floatRef2.element = Float.isNaN(((Number) jVar.f()).floatValue()) ? 0.0f : ((Number) jVar.f()).floatValue();
                floatRef.element = fY;
                jVar.a();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p002c0.b bVar, q0<T> q0Var, T t6, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f3001n, this.f3002o, this.f3003p, this.f3004q, this.f3005r, continuation);
            eVar.f2998k = bVar;
            eVar.f2999l = q0Var;
            eVar.f3000m = t6;
            return eVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
        
            if (z.b2.v(r1, r1, false, r3, r24, 2, null) == r7) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d4, code lost:
        
            if (androidx.compose.foundation.gestures.a.t(r0, r11, r0, r4, r5, r5, r24) == r7) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ec, code lost:
        
            if (androidx.compose.foundation.gestures.a.t(r0, r12, r0, r4, r5, r5, r24) == r7) goto L44;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2997j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final p002c0.b bVar = (p002c0.b) this.f2998k;
                q0 q0Var = (q0) this.f2999l;
                Object obj2 = this.f3000m;
                final float fC = q0Var.c(obj2);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fU = Float.isNaN(this.f3001n.u()) ? 0.0f : this.f3001n.u();
                    floatRef.element = fU;
                    if (fU != fC) {
                        float f6 = this.f3002o;
                        if ((fC - fU) * f6 < 0.0f || f6 == 0.0f) {
                            p002c0.l<T> lVar = this.f3001n;
                            z.k<Float> kVar = this.f3003p;
                            this.f2998k = null;
                            this.f2999l = null;
                            this.f2997j = 1;
                        } else {
                            float fA = c0.a(this.f3005r, fU, f6);
                            float f7 = this.f3002o;
                            if (f7 > 0.0f) {
                                if (fA < fC) {
                                    p002c0.l<T> lVar2 = this.f3001n;
                                    z.k<Float> kVar2 = this.f3003p;
                                    this.f2998k = null;
                                    this.f2999l = null;
                                    this.f2997j = 3;
                                }
                                AnimationState animationStateC = z.n.c(floatRef.element, f7, 0L, 0L, false, 28, null);
                                a0<Float> a0Var = this.f3005r;
                                final Ref.FloatRef floatRef2 = this.f3004q;
                                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.b
                                    public final Object invoke(Object obj3) {
                                        return a.e.d(fC, floatRef, bVar, floatRef2, (z.j) obj3);
                                    }
                                };
                                this.f2998k = null;
                                this.f2999l = null;
                                this.f2997j = 2;
                            } else {
                                if (fA > fC) {
                                    p002c0.l<T> lVar3 = this.f3001n;
                                    z.k<Float> kVar3 = this.f3003p;
                                    this.f2998k = null;
                                    this.f2999l = null;
                                    this.f2997j = 3;
                                }
                                AnimationState animationStateC2 = z.n.c(floatRef.element, f7, 0L, 0L, false, 28, null);
                                a0<Float> a0Var2 = this.f3005r;
                                final Ref.FloatRef floatRef3 = this.f3004q;
                                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.gestures.b
                                    public final Object invoke(Object obj3) {
                                        return a.e.d(fC, floatRef, bVar, floatRef3, (z.j) obj3);
                                    }
                                };
                                this.f2998k = null;
                                this.f2999l = null;
                                this.f2997j = 2;
                            }
                        }
                        return coroutine_suspended;
                    }
                }
            } else if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
                this.f3004q.element = 0.0f;
            } else if (i6 == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f3004q.element = 0.0f;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {1542}, m = "restartable", n = {}, s = {})
    static final class f<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f3006j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f3007k;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3006j = obj;
            this.f3007k |= Integer.MIN_VALUE;
            return a.B(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {1544}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3008j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f3009k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function0<I> f3010l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f3011m;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0034a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f3012a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f3013b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f3014c;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {1551}, m = "invokeSuspend", n = {}, s = {})
            static final class C0035a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f3015j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f3016k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ I f3017l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ p0 f3018m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0035a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i6, p0 p0Var, Continuation<? super C0035a> continuation) {
                    super(2, continuation);
                    this.f3016k = function2;
                    this.f3017l = i6;
                    this.f3018m = p0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0035a(this.f3016k, this.f3017l, this.f3018m, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f3015j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f3016k;
                        I i7 = this.f3017l;
                        this.f3015j = 1;
                        if (function2.invoke(i7, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    kotlinx.coroutines.q0.d(this.f3018m, new p002c0.a());
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a$b */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {1547}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                Object f3019j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                Object f3020k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                /* synthetic */ Object f3021l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ C0034a<T> f3022m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                int f3023n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0034a<? super T> c0034a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f3022m = c0034a;
                }

                public final Object invokeSuspend(Object obj) {
                    this.f3021l = obj;
                    this.f3023n |= Integer.MIN_VALUE;
                    return this.f3022m.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0034a(Ref.ObjectRef<f2> objectRef, p0 p0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f3012a = objectRef;
                this.f3013b = p0Var;
                this.f3014c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(I i6, Continuation<? super Unit> continuation) {
                b bVar;
                Object obj;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i7 = bVar.f3023n;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        bVar.f3023n = i7 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj2 = bVar.f3021l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i8 = bVar.f3023n;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    f2 f2Var = (f2) this.f3012a.element;
                    if (f2Var != null) {
                        f2Var.cancel(new p002c0.a());
                        bVar.f3019j = i6;
                        bVar.f3020k = f2Var;
                        bVar.f3023n = 1;
                        if (f2Var.join(bVar) == coroutine_suspended) {
                            obj = i6;
                            obj = i6;
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.f3019j;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj3;
                }
                obj = i6;
                obj = i6;
                obj = i6;
                Ref.ObjectRef<f2> objectRef = this.f3012a;
                p0 p0Var = this.f3013b;
                objectRef.element = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new C0035a(this.f3014c, obj, p0Var, null), 1, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f3010l = function0;
            this.f3011m = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f3010l, this.f3011m, continuation);
            gVar.f3009k = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3008j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f3009k;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ln0.i iVarP = d0.p(this.f3010l);
                C0034a c0034a = new C0034a(objectRef, p0Var, this.f3011m);
                this.f3008j = 1;
                if (iVarP.collect(c0034a, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> androidx.compose.foundation.gestures.f<T> A() {
        return new androidx.compose.foundation.gestures.f<>(CollectionsKt.emptyList(), new float[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object B(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i6 = fVar.f3007k;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                fVar.f3007k = i6 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.f3006j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = fVar.f3007k;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = new g(function0, function2, null);
                fVar.f3007k = 1;
                if (kotlinx.coroutines.q0.g(gVar, fVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (p002c0.a unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(PointerInputChange pointerInputChange) {
        return true;
    }

    private static final <T> d0.n f(p002c0.l<T> lVar, Function1<? super Float, Float> function1, Function0<Float> function0) {
        return new C0033a(lVar, function1, function0);
    }

    public static final <T> q0<T> g(Function1<? super p002c0.r0<T>, Unit> function1) {
        p002c0.r0 r0Var = new p002c0.r0();
        function1.invoke(r0Var);
        return new androidx.compose.foundation.gestures.f(r0Var.b(), r0Var.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(int i6) {
        return Float.NaN;
    }

    public static final <T> Modifier p(Modifier modifier, p002c0.l<T> lVar, boolean z6, j1 j1Var, boolean z7, e0.m mVar, OverscrollEffect overscrollEffect, w0 w0Var) {
        return modifier.then(new AnchoredDraggableElement(lVar, j1Var, z7, Boolean.valueOf(z6), mVar, null, overscrollEffect, w0Var, 32, null));
    }

    public static /* synthetic */ Modifier q(Modifier modifier, p002c0.l lVar, boolean z6, j1 j1Var, boolean z7, e0.m mVar, OverscrollEffect overscrollEffect, w0 w0Var, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z7 = true;
        }
        return p(modifier, lVar, z6, j1Var, z7, (i6 & 16) != 0 ? null : mVar, (i6 & 32) != 0 ? null : overscrollEffect, (i6 & 64) != 0 ? null : w0Var);
    }

    public static final <T> p002c0.f2 r(p002c0.l<T> lVar, final u3.d dVar, Function1<? super Float, Float> function1, z.k<Float> kVar) {
        return d0.m.p(f(lVar, function1, new Function0() { // from class: c0.h
            public final Object invoke() {
                return Float.valueOf(a.s(dVar));
            }
        }), f2982d, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float s(u3.d dVar) {
        return dVar.V1(u3.h.h(125));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object t(p002c0.l<T> lVar, float f6, final p002c0.b bVar, q0<T> q0Var, T t6, z.k<Float> kVar, Continuation<? super Unit> continuation) {
        Object objJ;
        float fC = q0Var.c(t6);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = Float.isNaN(lVar.u()) ? 0.0f : lVar.u();
        if (!Float.isNaN(fC)) {
            float f7 = floatRef.element;
            if (f7 != fC && (objJ = b2.j(f7, fC, f6, kVar, new Function2() { // from class: c0.e
                public final Object invoke(Object obj, Object obj2) {
                    return a.v(bVar, floatRef, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objJ;
            }
        }
        return Unit.INSTANCE;
    }

    public static final <T> Object u(p002c0.l<T> lVar, T t6, z.k<Float> kVar, Continuation<? super Unit> continuation) {
        Object objM = p002c0.l.m(lVar, t6, null, new c(lVar, kVar, null), continuation, 2, null);
        return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(p002c0.b bVar, Ref.FloatRef floatRef, float f6, float f7) {
        bVar.a(f6, f7);
        floatRef.element = f6;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final <T> Object w(p002c0.l<T> lVar, T t6, float f6, z.k<Float> kVar, a0<Float> a0Var, Continuation<? super Float> continuation) {
        d dVar;
        float f7;
        Ref.FloatRef floatRef;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f2996m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f2996m = i6 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f2995l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar2.f2996m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = f6;
            e eVar = new e(lVar, f6, kVar, floatRef2, a0Var, null);
            dVar2.f2994k = floatRef2;
            dVar2.f2993j = f6;
            dVar2.f2996m = 1;
            if (p002c0.l.m(lVar, t6, null, eVar, dVar2, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            f7 = f6;
            floatRef = floatRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f7 = dVar2.f2993j;
            floatRef = (Ref.FloatRef) dVar2.f2994k;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(f7 - floatRef.element);
    }

    public static /* synthetic */ Object x(p002c0.l lVar, Object obj, float f6, z.k kVar, a0 a0Var, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 4) != 0) {
            kVar = lVar.z() ? lVar.x() : p002c0.d.f10101a.f();
        }
        z.k kVar2 = kVar;
        if ((i6 & 8) != 0) {
            a0Var = lVar.z() ? lVar.r() : p002c0.d.f10101a.d();
        }
        return w(lVar, obj, f6, kVar2, a0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float y(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        return f7 > 0.0f ? RangesKt.coerceAtMost(f6, f7) : RangesKt.coerceAtLeast(f6, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[RETURN] */
    public static final <T> T z(q0<T> q0Var, float f6, float f7, Function1<? super Float, Float> function1, Function0<Float> function0) throws NoWhenBranchMatchedException {
        if (Float.isNaN(f6)) {
            throw new IllegalArgumentException("The offset provided to computeTarget must not be NaN.");
        }
        boolean z6 = Math.abs(f7) > 0.0f;
        boolean z7 = z6 && f7 > 0.0f;
        if (!z6) {
            T tB = q0Var.b(f6);
            Intrinsics.checkNotNull(tB);
            return tB;
        }
        if (Math.abs(f7) >= Math.abs(((Number) function0.invoke()).floatValue())) {
            T tA = q0Var.a(f6, z7);
            Intrinsics.checkNotNull(tA);
            return tA;
        }
        T tA2 = q0Var.a(f6, false);
        Intrinsics.checkNotNull(tA2);
        float fC = q0Var.c(tA2);
        T tA3 = q0Var.a(f6, true);
        Intrinsics.checkNotNull(tA3);
        float fC2 = q0Var.c(tA3);
        float fAbs = Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(fC - fC2)))).floatValue());
        if (!z7) {
            fC = fC2;
        }
        boolean z8 = Math.abs(fC - f6) >= fAbs;
        if (z8) {
            if (z7) {
                return tA3;
            }
            return tA2;
        }
        if (z8) {
            throw new NoWhenBranchMatchedException();
        }
        if (z7) {
            return tA2;
        }
        return tA3;
    }
}
