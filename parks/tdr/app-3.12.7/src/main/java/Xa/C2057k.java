package Xa;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Xa.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\f\u001aU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000f\u0010\u0010\u001aO\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LXa/L;", "LCa/i;", "context", "LXa/N;", "start", "Lkotlin/Function2;", "LCa/e;", "Lza/G;", "", "block", "LXa/y0;", "c", "(LXa/L;LCa/i;LXa/N;LKa/p;)LXa/y0;", "T", "LXa/T;", "a", "(LXa/L;LCa/i;LXa/N;LKa/p;)LXa/T;", "e", "(LCa/i;LKa/p;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C2057k {
    public static final <T> T<T> a(L l10, Ca.i iVar, N n10, Ka.p<? super L, ? super Ca.e<? super T>, ? extends Object> pVar) {
        Ca.i iVarK = I.k(l10, iVar);
        U f10 = n10.g() ? new F0(iVarK, pVar) : new U(iVarK, true);
        ((AbstractC2037a) f10).R0(n10, f10, pVar);
        return (T<T>) f10;
    }

    public static /* synthetic */ T b(L l10, Ca.i iVar, N n10, Ka.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = Ca.j.f1408a;
        }
        if ((i10 & 2) != 0) {
            n10 = N.DEFAULT;
        }
        return C2053i.a(l10, iVar, n10, pVar);
    }

    public static final InterfaceC2085y0 c(L l10, Ca.i iVar, N n10, Ka.p<? super L, ? super Ca.e<? super p337za.G>, ? extends Object> pVar) {
        Ca.i iVarK = I.k(l10, iVar);
        AbstractC2037a g10 = n10.g() ? new G0(iVarK, pVar) : new Q0(iVarK, true);
        g10.R0(n10, g10, pVar);
        return g10;
    }

    public static /* synthetic */ InterfaceC2085y0 d(L l10, Ca.i iVar, N n10, Ka.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = Ca.j.f1408a;
        }
        if ((i10 & 2) != 0) {
            n10 = N.DEFAULT;
        }
        return C2053i.c(l10, iVar, n10, pVar);
    }

    public static final <T> Object e(Ca.i iVar, Ka.p<? super L, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        Object objT0;
        Ca.i context = eVar.getContext();
        Ca.i iVarJ = I.j(context, iVar);
        A0.g(iVarJ);
        if (iVarJ == context) {
            p039cb.x xVar = new p039cb.x(iVarJ, eVar);
            objT0 = p052db.b.b(xVar, xVar, pVar);
        } else {
            Ca.f.Companion bVar = Ca.f.INSTANCE;
            if (C4448t.a(iVarJ.get(bVar), context.get(bVar))) {
                Y0 y10 = new Y0(iVarJ, eVar);
                Ca.i context2 = y10.getContext();
                Object objI = p039cb.I.i(context2, null);
                try {
                    Object objB = p052db.b.b(y10, y10, pVar);
                    p039cb.I.f(context2, objI);
                    objT0 = objB;
                } catch (Throwable th) {
                    p039cb.I.f(context2, objI);
                    throw th;
                }
            } else {
                Y y11 = new Y(iVarJ, eVar);
                p052db.a.c(pVar, y11, y11);
                objT0 = y11.T0();
            }
        }
        if (objT0 == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objT0;
    }
}
