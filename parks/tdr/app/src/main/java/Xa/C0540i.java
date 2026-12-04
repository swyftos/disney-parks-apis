package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Xa.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\f\u001aU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000f\u0010\u0010\u001aO\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LXa/J;", "LCa/i;", "context", "LXa/L;", "start", "Lkotlin/Function2;", "LCa/e;", "Lza/G;", "", "block", "LXa/w0;", "c", "(LXa/J;LCa/i;LXa/L;LKa/p;)LXa/w0;", "T", "LXa/Q;", "a", "(LXa/J;LCa/i;LXa/L;LKa/p;)LXa/Q;", "e", "(LCa/i;LKa/p;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C0540i {
    public static final <T> Q<T> a(J j, Ca.i iVar, L l, Ka.p<? super J, ? super Ca.e<? super T>, ? extends Object> pVar) {
        Ca.i iVarK = G.k(j, iVar);
        S d0 = l.g() ? new D0(iVarK, pVar) : new S(iVarK, true);
        ((AbstractC0524a) d0).O0(l, d0, pVar);
        return (Q<T>) d0;
    }

    public static /* synthetic */ Q b(J j, Ca.i iVar, L l, Ka.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            iVar = Ca.j.a;
        }
        if ((i & 2) != 0) {
            l = L.DEFAULT;
        }
        return C0536g.a(j, iVar, l, pVar);
    }

    public static final InterfaceC0568w0 c(J j, Ca.i iVar, L l, Ka.p<? super J, ? super Ca.e<? super p079za.G>, ? extends Object> pVar) {
        Ca.i iVarK = G.k(j, iVar);
        AbstractC0524a e0 = l.g() ? new E0(iVarK, pVar) : new O0(iVarK, true);
        e0.O0(l, e0, pVar);
        return e0;
    }

    public static /* synthetic */ InterfaceC0568w0 d(J j, Ca.i iVar, L l, Ka.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            iVar = Ca.j.a;
        }
        if ((i & 2) != 0) {
            l = L.DEFAULT;
        }
        return C0536g.c(j, iVar, l, pVar);
    }

    public static final <T> Object e(Ca.i iVar, Ka.p<? super J, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        Object objQ0;
        Ca.i context = eVar.getContext();
        Ca.i iVarJ = G.j(context, iVar);
        C0572y0.g(iVarJ);
        if (iVarJ == context) {
            p007cb.x xVar = new p007cb.x(iVarJ, eVar);
            objQ0 = p010db.b.b(xVar, xVar, pVar);
        } else {
            Ca.f.Companion companion = Ca.f.INSTANCE;
            if (C1346t.a(iVarJ.get(companion), context.get(companion))) {
                W0 w0 = new W0(iVarJ, eVar);
                Ca.i context2 = w0.getContext();
                Object objI = p007cb.I.i(context2, null);
                try {
                    Object objB = p010db.b.b(w0, w0, pVar);
                    p007cb.I.f(context2, objI);
                    objQ0 = objB;
                } catch (Throwable th) {
                    p007cb.I.f(context2, objI);
                    throw th;
                }
            } else {
                W w = new W(iVarJ, eVar);
                p010db.a.c(pVar, w, w);
                objQ0 = w.Q0();
            }
        }
        if (objQ0 == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objQ0;
    }
}
