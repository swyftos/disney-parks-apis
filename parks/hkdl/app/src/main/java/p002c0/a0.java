package p002c0;

import androidx.compose.foundation.gestures.p;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import p010y.w;
import u3.d;
import y1.k;
import z.AnimationState;
import z.b2;
import z.j;
import z.n;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lc0/a0;", "Lc0/r1;", "Lz/a0;", "", "flingDecay", "Ly1/k;", "motionDurationScale", "<init>", "(Lz/a0;Ly1/k;)V", "Lc0/p1;", "initialVelocity", "a", "(Lc0/p1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu3/d;", "density", "", "g", "(Lu3/d;)V", "Lz/a0;", "b", "Ly1/k;", "", "c", "I", "e", "()I", "f", "(I)V", "lastAnimationCycleCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a0 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private z.a0<Float> flingDecay;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k motionDurationScale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastAnimationCycleCount;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)F"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", i = {0, 0}, l = {981}, m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10036j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10037k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10038l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ float f10039m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ a0 f10040n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ p1 f10041o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f6, a0 a0Var, p1 p1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10039m = f6;
            this.f10040n = a0Var;
            this.f10041o = p1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(Ref.FloatRef floatRef, p1 p1Var, Ref.FloatRef floatRef2, a0 a0Var, j jVar) {
            float fFloatValue = ((Number) jVar.e()).floatValue() - floatRef.element;
            float fE = p1Var.e(fFloatValue);
            floatRef.element = ((Number) jVar.e()).floatValue();
            floatRef2.element = ((Number) jVar.f()).floatValue();
            if (Math.abs(fFloatValue - fE) > 0.5f) {
                jVar.a();
            }
            a0Var.f(a0Var.getLastAnimationCycleCount() + 1);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10039m, this.f10040n, this.f10041o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            float f6;
            AnimationState animationState;
            Ref.FloatRef floatRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10038l;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Math.abs(this.f10039m) > 1.0f) {
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.element = this.f10039m;
                    final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    AnimationState animationStateC = n.c(0.0f, this.f10039m, 0L, 0L, false, 28, null);
                    try {
                        z.a0 a0Var = this.f10040n.flingDecay;
                        final p1 p1Var = this.f10041o;
                        final a0 a0Var2 = this.f10040n;
                        Function1 function1 = new Function1() { // from class: c0.z
                            public final Object invoke(Object obj2) {
                                return a0.a.c(floatRef3, p1Var, floatRef2, a0Var2, (j) obj2);
                            }
                        };
                        this.f10036j = floatRef2;
                        this.f10037k = animationStateC;
                        this.f10038l = 1;
                        animationState = animationStateC;
                        try {
                            if (b2.v(animationState, a0Var, false, function1, this, 2, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            floatRef = floatRef2;
                            f6 = floatRef.element;
                        } catch (CancellationException unused) {
                            floatRef = floatRef2;
                            floatRef.element = ((Number) animationState.t()).floatValue();
                        }
                    } catch (CancellationException unused2) {
                        animationState = animationStateC;
                    }
                } else {
                    f6 = this.f10039m;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animationState = (AnimationState) this.f10037k;
                floatRef = (Ref.FloatRef) this.f10036j;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused3) {
                    floatRef.element = ((Number) animationState.t()).floatValue();
                }
                f6 = floatRef.element;
            }
            return Boxing.boxFloat(f6);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Float> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a0(z.a0<Float> a0Var, k kVar) {
        this.flingDecay = a0Var;
        this.motionDurationScale = kVar;
    }

    @Override // p002c0.w0
    public Object a(p1 p1Var, float f6, Continuation<? super Float> continuation) {
        this.lastAnimationCycleCount = 0;
        return i.g(this.motionDurationScale, new a(f6, this, p1Var, null), continuation);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    public final void f(int i6) {
        this.lastAnimationCycleCount = i6;
    }

    public void g(d density) {
        this.flingDecay = w.c(density);
    }

    public /* synthetic */ a0(z.a0 a0Var, k kVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i6 & 2) != 0 ? p.g() : kVar);
    }
}
