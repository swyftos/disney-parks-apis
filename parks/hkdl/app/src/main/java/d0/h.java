package d0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import p002c0.f2;
import p002c0.p1;
import z.AnimationState;
import z.a0;
import z.c0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ<\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0017*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019JS\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u001f\u0010\u0019J\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J0\u0010$\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b$\u0010\u0013J\u001a\u0010'\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Ld0/h;", "Lc0/f2;", "Ld0/n;", "snapLayoutInfoProvider", "Lz/a0;", "", "decayAnimationSpec", "Lz/k;", "snapAnimationSpec", "<init>", "(Ld0/n;Lz/a0;Lz/k;)V", "Lc0/p1;", "initialVelocity", "Lkotlin/Function1;", "", "onRemainingScrollOffsetUpdate", "Ld0/a;", "Lz/o;", "i", "(Lc0/p1;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "velocity", "updateRemainingScrollOffset", "Lz/m;", "l", "(Lc0/p1;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialTargetOffset", "Lkotlin/ParameterName;", "name", "delta", "onAnimationStep", "k", "", "j", "(FF)Z", "onRemainingDistanceUpdated", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ld0/n;", "Lz/a0;", "c", "Lz/k;", "Ly1/k;", "d", "Ly1/k;", "getMotionScaleDuration$foundation_release", "()Ly1/k;", "setMotionScaleDuration$foundation_release", "(Ly1/k;)V", "motionScaleDuration", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior\n+ 2 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n472#2,4:477\n472#2,4:481\n472#2,4:485\n472#2,4:489\n1#3:493\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior\n*L\n102#1:477,4\n186#1:481,4\n189#1:485,4\n199#1:489,4\n*E\n"})
public final class h implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n snapLayoutInfoProvider;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a0<Float> decayAnimationSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z.k<Float> snapAnimationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private y1.k motionScaleDuration = androidx.compose.foundation.gestures.p.g();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0}, l = {114}, m = "fling", n = {"onRemainingScrollOffsetUpdate"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f11663j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f11664k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f11666m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f11664k = obj;
            this.f11666m |= Integer.MIN_VALUE;
            return h.this.i(null, 0.0f, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Ld0/a;", "", "Lz/o;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ld0/a;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {134, 150}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior$fling$result$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n1#1,476:1\n51#2,4:477\n51#2,4:481\n472#3,4:485\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior$fling$result$1\n*L\n124#1:477,4\n142#1:481,4\n148#1:485,4\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super d0.a<Float, z.o>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f11667j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11668k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ float f11670m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f11671n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ p1 f11672o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(float f6, Function1<? super Float, Unit> function1, p1 p1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f11670m = f6;
            this.f11671n = function1;
            this.f11672o = p1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Ref.FloatRef floatRef, Function1 function1, float f6) {
            float f7 = floatRef.element - f6;
            floatRef.element = f7;
            function1.invoke(Float.valueOf(f7));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Ref.FloatRef floatRef, Function1 function1, float f6) {
            float f7 = floatRef.element - f6;
            floatRef.element = f7;
            function1.invoke(Float.valueOf(f7));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new b(this.f11670m, this.f11671n, this.f11672o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            final Ref.FloatRef floatRef;
            Object objL;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11668k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                float fB = h.this.snapLayoutInfoProvider.b(this.f11670m, c0.a(h.this.decayAnimationSpec, 0.0f, this.f11670m));
                if (Float.isNaN(fB)) {
                    f0.e.c("calculateApproachOffset returned NaN. Please use a valid value.");
                }
                floatRef = new Ref.FloatRef();
                float fAbs = Math.abs(fB) * Math.signum(this.f11670m);
                floatRef.element = fAbs;
                this.f11671n.invoke(Boxing.boxFloat(fAbs));
                h hVar = h.this;
                p1 p1Var = this.f11672o;
                float f6 = floatRef.element;
                float f7 = this.f11670m;
                final Function1<Float, Unit> function1 = this.f11671n;
                Function1 function2 = new Function1() { // from class: d0.i
                    public final Object invoke(Object obj2) {
                        return h.b.d(floatRef, function1, ((Float) obj2).floatValue());
                    }
                };
                this.f11667j = floatRef;
                this.f11668k = 1;
                objL = hVar.l(p1Var, f6, f7, function2, this);
                if (objL != coroutine_suspended) {
                }
            }
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) this.f11667j;
            ResultKt.throwOnFailure(obj);
            floatRef = floatRef2;
            objL = obj;
            AnimationState animationState = (AnimationState) objL;
            float fA = h.this.snapLayoutInfoProvider.a(((Number) animationState.t()).floatValue());
            if (Float.isNaN(fA)) {
                f0.e.c("calculateSnapOffset returned NaN. Please use a valid value.");
            }
            floatRef.element = fA;
            p1 p1Var2 = this.f11672o;
            AnimationState animationStateG = z.n.g(animationState, 0.0f, 0.0f, 0L, 0L, false, 30, null);
            z.k kVar = h.this.snapAnimationSpec;
            final Function1<Float, Unit> function3 = this.f11671n;
            Function1 function4 = new Function1() { // from class: d0.j
                public final Object invoke(Object obj2) {
                    return h.b.e(floatRef, function3, ((Float) obj2).floatValue());
                }
            };
            this.f11667j = null;
            this.f11668k = 2;
            Object objI = m.i(p1Var2, fA, fA, animationStateG, kVar, function4, this);
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        public final Object invoke(p0 p0Var, Continuation<? super d0.a<Float, z.o>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {100}, m = "performFling", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f11673j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f11675l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f11673j = obj;
            this.f11675l |= Integer.MIN_VALUE;
            return h.this.b(null, 0.0f, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {174}, m = "tryApproach", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f11676j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f11678l;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f11676j = obj;
            this.f11678l |= Integer.MIN_VALUE;
            return h.this.l(null, 0.0f, 0.0f, null, this);
        }
    }

    public h(n nVar, a0<Float> a0Var, z.k<Float> kVar) {
        this.snapLayoutInfoProvider = nVar;
        this.decayAnimationSpec = a0Var;
        this.snapAnimationSpec = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(p1 p1Var, float f6, Function1<? super Float, Unit> function1, Continuation<? super d0.a<Float, z.o>> continuation) {
        a aVar;
        Function1<? super Float, Unit> function2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f11666m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f11666m = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.f11664k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f11666m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objG);
            y1.k kVar = this.motionScaleDuration;
            b bVar = new b(f6, function1, p1Var, null);
            aVar.f11663j = function1;
            aVar.f11666m = 1;
            objG = kotlinx.coroutines.i.g(kVar, bVar, aVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function2 = (Function1) aVar.f11663j;
            ResultKt.throwOnFailure(objG);
        }
        d0.a aVar2 = (d0.a) objG;
        function2.invoke(Boxing.boxFloat(0.0f));
        return aVar2;
    }

    private final boolean j(float offset, float velocity) {
        return Math.abs(c0.a(this.decayAnimationSpec, 0.0f, velocity)) >= Math.abs(offset);
    }

    private final Object k(p1 p1Var, float f6, float f7, Function1<? super Float, Unit> function1, Continuation<? super d0.a<Float, z.o>> continuation) {
        return m.k(p1Var, f6, f7, j(f6, f7) ? new d0.c(this.decayAnimationSpec) : new q(this.snapAnimationSpec), function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object l(p1 p1Var, float f6, float f7, Function1<? super Float, Unit> function1, Continuation<? super AnimationState<Float, z.o>> continuation) {
        d dVar;
        h hVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f11678l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f11678l = i6 - Integer.MIN_VALUE;
                hVar = this;
            } else {
                hVar = this;
                dVar = hVar.new d(continuation);
            }
        } else {
            hVar = this;
            dVar = hVar.new d(continuation);
        }
        d dVar2 = dVar;
        Object objK = dVar2.f11676j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar2.f11678l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objK);
            if (Math.abs(f6) == 0.0f || Math.abs(f7) == 0.0f) {
                return z.n.c(f6, f7, 0L, 0L, false, 28, null);
            }
            dVar2.f11678l = 1;
            objK = hVar.k(p1Var, f6, f7, function1, dVar2);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objK);
        }
        return ((d0.a) objK).c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p002c0.f2
    public Object b(p1 p1Var, float f6, Function1<? super Float, Unit> function1, Continuation<? super Float> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f11675l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f11675l = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objI = cVar.f11673j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f11675l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objI);
            cVar.f11675l = 1;
            objI = i(p1Var, f6, function1, cVar);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objI);
        }
        d0.a aVar = (d0.a) objI;
        return Boxing.boxFloat(((Number) aVar.a()).floatValue() != 0.0f ? ((Number) aVar.b().t()).floatValue() : 0.0f);
    }

    public boolean equals(Object other) {
        if (other instanceof h) {
            h hVar = (h) other;
            if (Intrinsics.areEqual(hVar.snapAnimationSpec, this.snapAnimationSpec) && Intrinsics.areEqual(hVar.decayAnimationSpec, this.decayAnimationSpec) && Intrinsics.areEqual(hVar.snapLayoutInfoProvider, this.snapLayoutInfoProvider)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.snapAnimationSpec.hashCode() * 31) + this.decayAnimationSpec.hashCode()) * 31) + this.snapLayoutInfoProvider.hashCode();
    }
}
