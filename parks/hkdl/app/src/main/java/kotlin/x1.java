package kotlin;

import e0.j;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import u3.h;
import z.CubicBezierEasing;
import z.b;
import z.g0;
import z.k;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Lz/b;", "Lu3/h;", "target", "Le0/j;", "from", "to", "", "d", "(Lz/b;FLe0/j;Le0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/u2;", "a", "Lz/u2;", "DefaultIncomingSpec", "b", "DefaultOutgoingSpec", "c", "HoveredOutgoingSpec", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u2<h> f9860a = new u2<>(120, 0, g0.d(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u2<h> f9861b = new u2<>(150, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u2<h> f9862c = new u2<>(120, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    public static final Object d(b<h, ?> bVar, float f6, j jVar, j jVar2, Continuation<? super Unit> continuation) {
        k<h> kVarB;
        if (jVar2 != null) {
            kVarB = w1.f9814a.a(jVar2);
        } else {
            kVarB = jVar != null ? w1.f9814a.b(jVar) : null;
        }
        k<h> kVar = kVarB;
        if (kVar != null) {
            Object objF = b.f(bVar, h.e(f6), kVar, null, null, continuation, 12, null);
            return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
        }
        Object objT = bVar.t(h.e(f6), continuation);
        return objT == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objT : Unit.INSTANCE;
    }
}
