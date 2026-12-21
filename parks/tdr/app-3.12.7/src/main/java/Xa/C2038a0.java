package Xa;

import p039cb.C2484g;
import p039cb.C2485h;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Xa.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "LXa/Z;", "", "mode", "Lza/G;", "a", "(LXa/Z;I)V", "LCa/e;", "delegate", "", "undispatched", "d", "(LXa/Z;LCa/e;Z)V", "e", "(LXa/Z;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2038a0 {
    public static final <T> void a(Z<? super T> z10, int i10) {
        Ca.e<? super T> eVarC = z10.c();
        boolean z11 = i10 == 4;
        if (z11 || !(eVarC instanceof C2484g) || b(i10) != b(z10.resumeMode)) {
            d(z10, eVarC, z11);
            return;
        }
        C2484g c2484g = (C2484g) eVarC;
        K k10 = c2484g.dispatcher;
        Ca.i context = c2484g.getContext();
        if (C2485h.d(k10, context)) {
            C2485h.c(k10, context, z10);
        } else {
            e(z10);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final <T> void d(Z<? super T> z10, Ca.e<? super T> eVar, boolean z11) {
        Object objE;
        Object objG = z10.g();
        Throwable thD = z10.d(objG);
        if (thD != null) {
            p337za.r.Companion companion = p337za.r.INSTANCE;
            objE = p337za.s.a(thD);
        } else {
            p337za.r.Companion companion2 = p337za.r.INSTANCE;
            objE = z10.e(objG);
        }
        Object objB = p337za.r.b(objE);
        if (!z11) {
            eVar.resumeWith(objB);
            return;
        }
        C4448t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C2484g c2484g = (C2484g) eVar;
        Ca.e<T> eVar2 = c2484g.continuation;
        Object obj = c2484g.countOrElement;
        Ca.i context = eVar2.getContext();
        Object objI = p039cb.I.i(context, obj);
        Y0<?> y0M = objI != p039cb.I.f23262a ? I.m(eVar2, context, objI) : null;
        try {
            c2484g.continuation.resumeWith(objB);
            p337za.G g10 = p337za.G.f62060a;
        } finally {
            if (y0M == null || y0M.T0()) {
                p039cb.I.f(context, objI);
            }
        }
    }

    private static final void e(Z<?> z10) {
        AbstractC2054i0 abstractC2054i0B = U0.f13386a.b();
        if (abstractC2054i0B.g1()) {
            abstractC2054i0B.c1(z10);
            return;
        }
        abstractC2054i0B.e1(true);
        try {
            d(z10, z10.c(), true);
            do {
            } while (abstractC2054i0B.j1());
        } catch (Throwable th) {
            try {
                z10.f(th);
            } finally {
                abstractC2054i0B.Z0(true);
            }
        }
    }
}
