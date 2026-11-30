package kotlin;

import a0.CubicBezierEasing;
import a0.b;
import a0.g0;
import a0.k;
import a0.v2;
import f0.j;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"La0/b;", "Lx3/h;", "target", "Lf0/j;", "from", "to", "", "d", "(La0/b;FLf0/j;Lf0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/v2;", "a", "La0/v2;", "DefaultIncomingSpec", "b", "DefaultOutgoingSpec", "c", "HoveredOutgoingSpec", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final v2<h> f9205a = new v2<>(120, 0, g0.d(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final v2<h> f9206b = new v2<>(150, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final v2<h> f9207c = new v2<>(120, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    @Nullable
    public static final Object d(@NotNull b<h, ?> bVar, float f6, @Nullable j jVar, @Nullable j jVar2, @NotNull Continuation<? super Unit> continuation) {
        k<h> kVarB;
        if (jVar2 != null) {
            kVarB = i2.f9142a.a(jVar2);
        } else {
            kVarB = jVar != null ? i2.f9142a.b(jVar) : null;
        }
        k<h> kVar = kVarB;
        if (kVar != null) {
            Object objG = b.g(bVar, h.e(f6), kVar, null, null, continuation, 12, null);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
        Object objU = bVar.u(h.e(f6), continuation);
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }
}
