package p001d0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J0\u0010\b\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Ld0/g2;", "Ld0/w0;", "Ld0/q1;", "", "initialVelocity", "Lkotlin/Function1;", "", "onRemainingDistanceUpdated", "b", "(Ld0/q1;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Ld0/q1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface g2 extends w0 {
    static /* synthetic */ Object c(g2 g2Var, q1 q1Var, float f6, Continuation<? super Float> continuation) {
        return g2Var.b(q1Var, f6, C0304i2.f10764a, continuation);
    }

    @Override // p001d0.w0
    @Nullable
    default Object a(@NotNull q1 q1Var, float f6, @NotNull Continuation<? super Float> continuation) {
        return c(this, q1Var, f6, continuation);
    }

    @Nullable
    Object b(@NotNull q1 q1Var, float f6, @NotNull Function1<? super Float, Unit> function1, @NotNull Continuation<? super Float> continuation);
}
