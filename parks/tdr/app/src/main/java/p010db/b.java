package p010db;

import Ca.e;
import Ca.i;
import Ka.p;
import Xa.A;
import Xa.C0;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.I;
import p007cb.x;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.a;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.V;
import p079za.r;
import p079za.s;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u000e\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"R", "T", "Lkotlin/Function2;", "LCa/e;", "", "receiver", "completion", "Lza/G;", "a", "(LKa/p;Ljava/lang/Object;LCa/e;)V", "Lcb/x;", "block", "b", "(Lcb/x;Ljava/lang/Object;LKa/p;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b {
    public static final <R, T> void a(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r, e<? super T> eVar) {
        e eVarA = h.a(eVar);
        try {
            i context = eVarA.getContext();
            Object objI = I.i(context, null);
            try {
                h.b(eVarA);
                Object objD = !(pVar instanceof a) ? Da.b.d(pVar, r, eVarA) : ((p) V.f(pVar, 2)).invoke(r, eVarA);
                I.f(context, objI);
                if (objD != Da.b.f()) {
                    eVarA.resumeWith(r.b(objD));
                }
            } catch (Throwable th) {
                I.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).getCause();
            }
            r.Companion companion = r.INSTANCE;
            eVarA.resumeWith(r.b(s.a(th)));
        }
    }

    public static final <T, R> Object b(x<? super T> xVar, R r, p<? super R, ? super e<? super T>, ? extends Object> pVar) {
        Object a;
        try {
            a = !(pVar instanceof a) ? Da.b.d(pVar, r, xVar) : ((p) V.f(pVar, 2)).invoke(r, xVar);
        } catch (Throwable th) {
            a = new A(th, false, 2, null);
        }
        if (a == Da.b.f()) {
            return Da.b.f();
        }
        Object objJ0 = xVar.j0(a);
        if (objJ0 == C0.b) {
            return Da.b.f();
        }
        xVar.P0();
        if (objJ0 instanceof A) {
            throw ((A) objJ0).cause;
        }
        return C0.h(objJ0);
    }

    public static final <T, R> Object c(x<? super T> xVar, R r, p<? super R, ? super e<? super T>, ? extends Object> pVar) throws Throwable {
        Object a;
        try {
            a = !(pVar instanceof a) ? Da.b.d(pVar, r, xVar) : ((p) V.f(pVar, 2)).invoke(r, xVar);
        } catch (Throwable th) {
            a = new A(th, false, 2, null);
        }
        if (a == Da.b.f()) {
            return Da.b.f();
        }
        Object objJ0 = xVar.j0(a);
        if (objJ0 == C0.b) {
            return Da.b.f();
        }
        xVar.P0();
        if (objJ0 instanceof A) {
            Throwable th2 = ((A) objJ0).cause;
            if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != xVar) {
                throw th2;
            }
            if (a instanceof A) {
                throw ((A) a).cause;
            }
        } else {
            a = C0.h(objJ0);
        }
        return a;
    }
}
