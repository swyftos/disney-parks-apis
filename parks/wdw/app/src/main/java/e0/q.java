package e0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.q1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JW\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Le0/q;", "Le0/b;", "", "La0/o;", "La0/k;", "animationSpec", "<init>", "(La0/k;)V", "Ld0/q1;", "scope", "offset", "velocity", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Le0/a;", "b", "(Ld0/q1;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "La0/k;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q implements b<Float, a0.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0.k<Float> animationSpec;

    public q(@NotNull a0.k<Float> kVar) {
        this.animationSpec = kVar;
    }

    @Override // e0.b
    public /* bridge */ /* synthetic */ Object a(q1 q1Var, Float f6, Float f7, Function1<? super Float, Unit> function1, Continuation continuation) {
        return b(q1Var, f6.floatValue(), f7.floatValue(), function1, continuation);
    }

    @Nullable
    public Object b(@NotNull q1 q1Var, float f6, float f7, @NotNull Function1<? super Float, Unit> function1, @NotNull Continuation<? super a<Float, a0.o>> continuation) {
        Object objI = m.i(q1Var, Math.abs(f6) * Math.signum(f7), f6, a0.n.c(0.0f, f7, 0L, 0L, false, 28, null), this.animationSpec, function1, continuation);
        return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : (a) objI;
    }
}
