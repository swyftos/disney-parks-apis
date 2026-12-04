package p007cb;

import Ca.e;
import Ca.i;
import Xa.AbstractC0537g0;
import Xa.B;
import Xa.G;
import Xa.I;
import Xa.InterfaceC0568w0;
import Xa.S0;
import Xa.W0;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.DispatchException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.r;
import p079za.s;

/* JADX INFO: renamed from: cb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0010\u001a\u00020\u0006\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u0017"}, d2 = {"LXa/I;", "LCa/i;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runnable", "Lza/G;", "c", "(LXa/I;LCa/i;Ljava/lang/Runnable;)V", "", "d", "(LXa/I;LCa/i;)Z", "T", "LCa/e;", "Lza/r;", "result", "b", "(LCa/e;Ljava/lang/Object;)V", "Lcb/B;", "a", "Lcb/B;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0656h {
    private static final B a = new B("UNDEFINED");
    public static final B b = new B("REUSABLE_CLAIMED");

    public static final <T> void b(e<? super T> eVar, Object obj) throws DispatchException {
        if (!(eVar instanceof C0655g)) {
            eVar.resumeWith(obj);
            return;
        }
        C0655g c0655g = (C0655g) eVar;
        Object objB = B.b(obj);
        if (d(c0655g.dispatcher, c0655g.getContext())) {
            c0655g._state = objB;
            c0655g.resumeMode = 1;
            c(c0655g.dispatcher, c0655g.getContext(), c0655g);
            return;
        }
        AbstractC0537g0 abstractC0537g0B = S0.a.b();
        if (abstractC0537g0B.f1()) {
            c0655g._state = objB;
            c0655g.resumeMode = 1;
            abstractC0537g0B.b1(c0655g);
            return;
        }
        abstractC0537g0B.d1(true);
        try {
            InterfaceC0568w0 interfaceC0568w0 = (InterfaceC0568w0) c0655g.getContext().get(InterfaceC0568w0.INSTANCE);
            if (interfaceC0568w0 == null || interfaceC0568w0.a()) {
                e<T> eVar2 = c0655g.continuation;
                Object obj2 = c0655g.countOrElement;
                i context = eVar2.getContext();
                Object objI = I.i(context, obj2);
                W0<?> w0M = objI != I.a ? G.m(eVar2, context, objI) : null;
                try {
                    c0655g.continuation.resumeWith(obj);
                    p079za.G g = p079za.G.a;
                    if (w0M == null || w0M.Q0()) {
                        I.f(context, objI);
                    }
                } catch (Throwable th) {
                    if (w0M == null || w0M.Q0()) {
                        I.f(context, objI);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionH = interfaceC0568w0.h();
                c0655g.b(objB, cancellationExceptionH);
                r.Companion companion = r.INSTANCE;
                c0655g.resumeWith(r.b(s.a(cancellationExceptionH)));
            }
            while (abstractC0537g0B.i1()) {
            }
        } catch (Throwable th2) {
            try {
                c0655g.i(th2);
            } finally {
                abstractC0537g0B.Y0(true);
            }
        }
    }

    public static final void c(I i, i iVar, Runnable runnable) throws DispatchException {
        try {
            i.U0(iVar, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, i, iVar);
        }
    }

    public static final boolean d(I i, i iVar) throws DispatchException {
        try {
            return i.V0(iVar);
        } catch (Throwable th) {
            throw new DispatchException(th, i, iVar);
        }
    }
}
