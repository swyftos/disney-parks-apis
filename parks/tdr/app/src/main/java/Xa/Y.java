package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0655g;
import p007cb.C0656h;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "LXa/X;", "", "mode", "Lza/G;", "a", "(LXa/X;I)V", "LCa/e;", "delegate", "", "undispatched", "d", "(LXa/X;LCa/e;Z)V", "e", "(LXa/X;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Y {
    public static final <T> void a(X<? super T> x, int i) {
        Ca.e<? super T> eVarC = x.c();
        boolean z = i == 4;
        if (z || !(eVarC instanceof C0655g) || b(i) != b(x.resumeMode)) {
            d(x, eVarC, z);
            return;
        }
        C0655g c0655g = (C0655g) eVarC;
        I i2 = c0655g.dispatcher;
        Ca.i context = c0655g.getContext();
        if (C0656h.d(i2, context)) {
            C0656h.c(i2, context, x);
        } else {
            e(x);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final <T> void d(X<? super T> x, Ca.e<? super T> eVar, boolean z) {
        Object objH;
        Object objJ = x.j();
        Throwable thF = x.f(objJ);
        if (thF != null) {
            p079za.r.Companion companion = p079za.r.INSTANCE;
            objH = p079za.s.a(thF);
        } else {
            p079za.r.Companion companion2 = p079za.r.INSTANCE;
            objH = x.h(objJ);
        }
        Object objB = p079za.r.b(objH);
        if (!z) {
            eVar.resumeWith(objB);
            return;
        }
        C1346t.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0655g c0655g = (C0655g) eVar;
        Ca.e<T> eVar2 = c0655g.continuation;
        Object obj = c0655g.countOrElement;
        Ca.i context = eVar2.getContext();
        Object objI = p007cb.I.i(context, obj);
        W0<?> w0M = objI != p007cb.I.a ? G.m(eVar2, context, objI) : null;
        try {
            c0655g.continuation.resumeWith(objB);
            p079za.G g = p079za.G.a;
        } finally {
            if (w0M == null || w0M.Q0()) {
                p007cb.I.f(context, objI);
            }
        }
    }

    private static final void e(X<?> x) {
        AbstractC0537g0 abstractC0537g0B = S0.a.b();
        if (abstractC0537g0B.f1()) {
            abstractC0537g0B.b1(x);
            return;
        }
        abstractC0537g0B.d1(true);
        try {
            d(x, x.c(), true);
            do {
            } while (abstractC0537g0B.i1());
        } catch (Throwable th) {
            try {
                x.i(th);
            } finally {
                abstractC0537g0B.Y0(true);
            }
        }
    }
}
