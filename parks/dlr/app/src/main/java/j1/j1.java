package j1;

import a0.CubicBezierEasing;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0014"}, d2 = {"La0/b;", "Lx3/h;", "target", "Lf0/j;", "from", "to", "", "d", "(La0/b;FLf0/j;Lf0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/e0;", "a", "La0/e0;", "OutgoingSpecEasing", "La0/v2;", "b", "La0/v2;", "DefaultIncomingSpec", "c", "DefaultOutgoingSpec", "HoveredOutgoingSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final a0.e0 f16545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final a0.v2<x3.h> f16546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final a0.v2<x3.h> f16547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final a0.v2<x3.h> f16548d;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        f16545a = cubicBezierEasing;
        f16546b = new a0.v2<>(120, 0, a0.g0.d(), 2, null);
        f16547c = new a0.v2<>(150, 0, cubicBezierEasing, 2, null);
        f16548d = new a0.v2<>(120, 0, cubicBezierEasing, 2, null);
    }

    @Nullable
    public static final Object d(@NotNull a0.b<x3.h, ?> bVar, float f6, @Nullable f0.j jVar, @Nullable f0.j jVar2, @NotNull Continuation<? super Unit> continuation) {
        a0.k<x3.h> kVarB;
        if (jVar2 != null) {
            kVarB = i1.f16540a.a(jVar2);
        } else {
            kVarB = jVar != null ? i1.f16540a.b(jVar) : null;
        }
        a0.k<x3.h> kVar = kVarB;
        if (kVar != null) {
            Object objG = a0.b.g(bVar, x3.h.e(f6), kVar, null, null, continuation, 12, null);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
        Object objU = bVar.u(x3.h.e(f6), continuation);
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }
}
