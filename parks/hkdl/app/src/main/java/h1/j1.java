package h1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import z.CubicBezierEasing;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0014"}, d2 = {"Lz/b;", "Lu3/h;", "target", "Le0/j;", "from", "to", "", "d", "(Lz/b;FLe0/j;Le0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/e0;", "a", "Lz/e0;", "OutgoingSpecEasing", "Lz/u2;", "b", "Lz/u2;", "DefaultIncomingSpec", "c", "DefaultOutgoingSpec", "HoveredOutgoingSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z.e0 f16185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z.u2<u3.h> f16186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z.u2<u3.h> f16187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.u2<u3.h> f16188d;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        f16185a = cubicBezierEasing;
        f16186b = new z.u2<>(120, 0, z.g0.d(), 2, null);
        f16187c = new z.u2<>(150, 0, cubicBezierEasing, 2, null);
        f16188d = new z.u2<>(120, 0, cubicBezierEasing, 2, null);
    }

    public static final Object d(z.b<u3.h, ?> bVar, float f6, e0.j jVar, e0.j jVar2, Continuation<? super Unit> continuation) {
        z.k<u3.h> kVarB;
        if (jVar2 != null) {
            kVarB = i1.f16180a.a(jVar2);
        } else {
            kVarB = jVar != null ? i1.f16180a.b(jVar) : null;
        }
        z.k<u3.h> kVar = kVarB;
        if (kVar != null) {
            Object objF = z.b.f(bVar, u3.h.e(f6), kVar, null, null, continuation, 12, null);
            return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
        }
        Object objT = bVar.t(u3.h.e(f6), continuation);
        return objT == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objT : Unit.INSTANCE;
    }
}
