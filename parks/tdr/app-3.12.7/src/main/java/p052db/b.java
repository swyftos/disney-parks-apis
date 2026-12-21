package p052db;

import Ca.e;
import Ca.i;
import Ka.p;
import Xa.C;
import Xa.E0;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import p039cb.I;
import p039cb.x;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.a;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.jvm.internal.V;
import p337za.r;
import p337za.s;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u000e\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"R", "T", "Lkotlin/Function2;", "LCa/e;", "", "receiver", "completion", "Lza/G;", "a", "(LKa/p;Ljava/lang/Object;LCa/e;)V", "Lcb/x;", "block", "b", "(Lcb/x;Ljava/lang/Object;LKa/p;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final <R, T> void a(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> eVar) {
        e eVarA = h.a(eVar);
        try {
            i context = eVarA.getContext();
            Object objI = I.i(context, null);
            try {
                h.b(eVarA);
                Object objD = !(pVar instanceof a) ? Da.b.d(pVar, r10, eVarA) : ((p) V.f(pVar, 2)).invoke(r10, eVarA);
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

    public static final <T, R> Object b(x<? super T> xVar, R r10, p<? super R, ? super e<? super T>, ? extends Object> pVar) {
        Object c10;
        try {
            c10 = !(pVar instanceof a) ? Da.b.d(pVar, r10, xVar) : ((p) V.f(pVar, 2)).invoke(r10, xVar);
        } catch (Throwable th) {
            c10 = new C(th, false, 2, null);
        }
        if (c10 == Da.b.f()) {
            return Da.b.f();
        }
        Object objM0 = xVar.m0(c10);
        if (objM0 == E0.f13358b) {
            return Da.b.f();
        }
        xVar.S0();
        if (objM0 instanceof C) {
            throw ((C) objM0).cause;
        }
        return E0.h(objM0);
    }

    public static final <T, R> Object c(x<? super T> xVar, R r10, p<? super R, ? super e<? super T>, ? extends Object> pVar) throws Throwable {
        Object c10;
        try {
            c10 = !(pVar instanceof a) ? Da.b.d(pVar, r10, xVar) : ((p) V.f(pVar, 2)).invoke(r10, xVar);
        } catch (Throwable th) {
            c10 = new C(th, false, 2, null);
        }
        if (c10 == Da.b.f()) {
            return Da.b.f();
        }
        Object objM0 = xVar.m0(c10);
        if (objM0 == E0.f13358b) {
            return Da.b.f();
        }
        xVar.S0();
        if (objM0 instanceof C) {
            Throwable th2 = ((C) objM0).cause;
            if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != xVar) {
                throw th2;
            }
            if (c10 instanceof C) {
                throw ((C) c10).cause;
            }
        } else {
            c10 = E0.h(objM0);
        }
        return c10;
    }
}
