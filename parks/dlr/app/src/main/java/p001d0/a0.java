package p001d0;

import a0.AnimationState;
import a0.c2;
import a0.j;
import a0.n;
import androidx.compose.foundation.gestures.p;
import b2.k;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p010z.w;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ld0/a0;", "Ld0/s1;", "La0/a0;", "", "flingDecay", "Lb2/k;", "motionDurationScale", "<init>", "(La0/a0;Lb2/k;)V", "Ld0/q1;", "initialVelocity", "a", "(Ld0/q1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx3/d;", "density", "", "g", "(Lx3/d;)V", "La0/a0;", "b", "Lb2/k;", "", "c", "I", "e", "()I", "f", "(I)V", "lastAnimationCycleCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a0 implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private a0.a0<Float> flingDecay;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k motionDurationScale;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastAnimationCycleCount;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)F"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", i = {0, 0}, l = {981}, m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10531o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10532p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10533q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f10534r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ a0 f10535s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ q1 f10536t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f6, a0 a0Var, q1 q1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10534r = f6;
            this.f10535s = a0Var;
            this.f10536t = q1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(Ref.FloatRef floatRef, q1 q1Var, Ref.FloatRef floatRef2, a0 a0Var, j jVar) {
            float fFloatValue = ((Number) jVar.e()).floatValue() - floatRef.element;
            float fE = q1Var.e(fFloatValue);
            floatRef.element = ((Number) jVar.e()).floatValue();
            floatRef2.element = ((Number) jVar.f()).floatValue();
            if (Math.abs(fFloatValue - fE) > 0.5f) {
                jVar.a();
            }
            a0Var.f(a0Var.getLastAnimationCycleCount() + 1);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10534r, this.f10535s, this.f10536t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            float f6;
            AnimationState animationState;
            Ref.FloatRef floatRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10533q;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Math.abs(this.f10534r) > 1.0f) {
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.element = this.f10534r;
                    final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    AnimationState animationStateC = n.c(0.0f, this.f10534r, 0L, 0L, false, 28, null);
                    try {
                        a0.a0 a0Var = this.f10535s.flingDecay;
                        final q1 q1Var = this.f10536t;
                        final a0 a0Var2 = this.f10535s;
                        Function1 function1 = new Function1() { // from class: d0.z
                            public final Object invoke(Object obj2) {
                                return a0.a.c(floatRef3, q1Var, floatRef2, a0Var2, (j) obj2);
                            }
                        };
                        this.f10531o = floatRef2;
                        this.f10532p = animationStateC;
                        this.f10533q = 1;
                        animationState = animationStateC;
                        try {
                            if (c2.v(animationState, a0Var, false, function1, this, 2, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            floatRef = floatRef2;
                            f6 = floatRef.element;
                        } catch (CancellationException unused) {
                            floatRef = floatRef2;
                            floatRef.element = ((Number) animationState.v()).floatValue();
                        }
                    } catch (CancellationException unused2) {
                        animationState = animationStateC;
                    }
                } else {
                    f6 = this.f10534r;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animationState = (AnimationState) this.f10532p;
                floatRef = (Ref.FloatRef) this.f10531o;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused3) {
                    floatRef.element = ((Number) animationState.v()).floatValue();
                }
                f6 = floatRef.element;
            }
            return Boxing.boxFloat(f6);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Float> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a0(@NotNull a0.a0<Float> a0Var, @NotNull k kVar) {
        this.flingDecay = a0Var;
        this.motionDurationScale = kVar;
    }

    @Override // p001d0.w0
    @Nullable
    public Object a(@NotNull q1 q1Var, float f6, @NotNull Continuation<? super Float> continuation) {
        this.lastAnimationCycleCount = 0;
        return i.g(this.motionDurationScale, new a(f6, this, q1Var, null), continuation);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    public final void f(int i6) {
        this.lastAnimationCycleCount = i6;
    }

    public void g(@NotNull d density) {
        this.flingDecay = w.c(density);
    }

    public /* synthetic */ a0(a0.a0 a0Var, k kVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i6 & 2) != 0 ? p.g() : kVar);
    }
}
