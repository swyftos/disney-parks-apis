package p039cb;

import Ca.e;
import Ca.i;
import Xa.AbstractC2054i0;
import Xa.D;
import Xa.I;
import Xa.InterfaceC2085y0;
import Xa.K;
import Xa.U0;
import Xa.Y0;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.DispatchException;
import p144kotlin.Metadata;
import p337za.G;
import p337za.r;
import p337za.s;

/* JADX INFO: renamed from: cb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0010\u001a\u00020\u0006\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u0017"}, d2 = {"LXa/K;", "LCa/i;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runnable", "Lza/G;", "c", "(LXa/K;LCa/i;Ljava/lang/Runnable;)V", "", "d", "(LXa/K;LCa/i;)Z", "T", "LCa/e;", "Lza/r;", "result", "b", "(LCa/e;Ljava/lang/Object;)V", "Lcb/B;", "a", "Lcb/B;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2485h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final B f23282a = new B("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f23283b = new B("REUSABLE_CLAIMED");

    public static final <T> void b(e<? super T> eVar, Object obj) throws DispatchException {
        if (!(eVar instanceof C2484g)) {
            eVar.resumeWith(obj);
            return;
        }
        C2484g c2484g = (C2484g) eVar;
        Object objB = D.b(obj);
        if (d(c2484g.dispatcher, c2484g.getContext())) {
            c2484g._state = objB;
            c2484g.resumeMode = 1;
            c(c2484g.dispatcher, c2484g.getContext(), c2484g);
            return;
        }
        AbstractC2054i0 abstractC2054i0B = U0.f13386a.b();
        if (abstractC2054i0B.g1()) {
            c2484g._state = objB;
            c2484g.resumeMode = 1;
            abstractC2054i0B.c1(c2484g);
            return;
        }
        abstractC2054i0B.e1(true);
        try {
            InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) c2484g.getContext().get(InterfaceC2085y0.INSTANCE);
            if (interfaceC2085y0 == null || interfaceC2085y0.a()) {
                e<T> eVar2 = c2484g.continuation;
                Object obj2 = c2484g.countOrElement;
                i context = eVar2.getContext();
                Object objI = I.i(context, obj2);
                Y0<?> y0M = objI != I.f23262a ? I.m(eVar2, context, objI) : null;
                try {
                    c2484g.continuation.resumeWith(obj);
                    G g10 = G.f62060a;
                    if (y0M == null || y0M.T0()) {
                        I.f(context, objI);
                    }
                } catch (Throwable th) {
                    if (y0M == null || y0M.T0()) {
                        I.f(context, objI);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionD = interfaceC2085y0.D();
                c2484g.b(objB, cancellationExceptionD);
                r.Companion companion = r.INSTANCE;
                c2484g.resumeWith(r.b(s.a(cancellationExceptionD)));
            }
            while (abstractC2054i0B.j1()) {
            }
        } catch (Throwable th2) {
            try {
                c2484g.f(th2);
            } finally {
                abstractC2054i0B.Z0(true);
            }
        }
    }

    public static final void c(K k10, i iVar, Runnable runnable) throws DispatchException {
        try {
            k10.V0(iVar, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, k10, iVar);
        }
    }

    public static final boolean d(K k10, i iVar) throws DispatchException {
        try {
            return k10.W0(iVar);
        } catch (Throwable th) {
            throw new DispatchException(th, k10, iVar);
        }
    }
}
