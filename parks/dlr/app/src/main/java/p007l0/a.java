package p007l0;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import s2.e;
import x3.y;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f*\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ll0/a;", "Ls2/a;", "Ll0/d1;", "state", "Ld0/j1;", "orientation", "<init>", "(Ll0/d1;Ld0/j1;)V", "Lh2/e;", "", "b", "(J)F", "Lx3/y;", "a", "(JLd0/j1;)J", "available", "Ls2/e;", "source", "P1", "(JI)J", "consumed", "g0", "(JJI)J", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll0/d1;", "getState", "()Ll0/d1;", "Ld0/j1;", "getOrientation", "()Ld0/j1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,592:1\n65#2:593\n69#2:596\n65#2:598\n69#2:601\n65#2:604\n69#2:607\n60#3:594\n70#3:597\n60#3:599\n70#3:602\n60#3:605\n70#3:608\n22#4:595\n22#4:600\n22#4:603\n22#4:606\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection\n*L\n505#1:593\n505#1:596\n510#1:598\n511#1:601\n534#1:604\n534#1:607\n505#1:594\n505#1:597\n510#1:599\n511#1:602\n534#1:605\n534#1:608\n505#1:595\n510#1:600\n511#1:603\n534#1:606\n*E\n"})
final class a implements s2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j1 orientation;

    public a(@NotNull d1 d1Var, @NotNull j1 j1Var) {
        this.state = d1Var;
        this.orientation = j1Var;
    }

    private final float b(long j6) {
        return Float.intBitsToFloat((int) (this.orientation == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
    }

    @Override // s2.a
    @Nullable
    public Object M(long j6, long j7, @NotNull Continuation<? super y> continuation) {
        return y.b(a(j7, this.orientation));
    }

    @Override // s2.a
    public long P1(long available, int source) {
        if (!e.e(source, e.INSTANCE.c()) || Math.abs(this.state.t()) <= 1.0E-6d) {
            return h2.e.INSTANCE.c();
        }
        float fT = this.state.t() * this.state.F();
        float pageSize = ((this.state.y().getPageSize() + this.state.y().getPageSpacing()) * (-Math.signum(this.state.t()))) + fT;
        if (this.state.t() > 0.0f) {
            pageSize = fT;
            fT = pageSize;
        }
        j1 j1Var = this.orientation;
        j1 j1Var2 = j1.Horizontal;
        float fIntBitsToFloat = -this.state.dispatchRawDelta(-RangesKt.coerceIn(Float.intBitsToFloat((int) (j1Var == j1Var2 ? available >> 32 : available & 4294967295L)), fT, pageSize));
        float fIntBitsToFloat2 = this.orientation == j1Var2 ? fIntBitsToFloat : Float.intBitsToFloat((int) (available >> 32));
        if (this.orientation != j1.Vertical) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (available & 4294967295L));
        }
        return h2.e.f(available, fIntBitsToFloat2, fIntBitsToFloat);
    }

    public final long a(long j6, @NotNull j1 j1Var) {
        return j1Var == j1.Vertical ? y.e(j6, 0.0f, 0.0f, 2, null) : y.e(j6, 0.0f, 0.0f, 1, null);
    }

    @Override // s2.a
    public long g0(long consumed, long available, int source) {
        if (!e.e(source, e.INSTANCE.b()) || b(available) == 0.0f) {
            return h2.e.INSTANCE.c();
        }
        throw new CancellationException("Scroll cancelled");
    }
}
