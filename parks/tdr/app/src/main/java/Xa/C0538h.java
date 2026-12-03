package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aN\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "LCa/i;", "context", "Lkotlin/Function2;", "LXa/J;", "LCa/e;", "", "block", "a", "(LCa/i;LKa/p;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
final /* synthetic */ class C0538h {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final <T> T a(Ca.i iVar, Ka.p<? super J, ? super Ca.e<? super T>, ? extends Object> pVar) throws InterruptedException {
        AbstractC0537g0 abstractC0537g0A;
        Ca.i iVarK;
        Thread threadCurrentThread = Thread.currentThread();
        Ca.f fVar = (Ca.f) iVar.get(Ca.f.INSTANCE);
        if (fVar == null) {
            abstractC0537g0A = S0.a.b();
            iVarK = G.k(C0557q0.a, iVar.plus(abstractC0537g0A));
        } else {
            AbstractC0537g0 abstractC0537g0 = fVar instanceof AbstractC0537g0 ? (AbstractC0537g0) fVar : null;
            if (abstractC0537g0 == null) {
                abstractC0537g0A = S0.a.a();
            } else {
                AbstractC0537g0 abstractC0537g1 = abstractC0537g0.j1() ? abstractC0537g0 : null;
                if (abstractC0537g1 == null) {
                    abstractC0537g0A = S0.a.a();
                } else {
                    abstractC0537g0A = abstractC0537g1;
                }
            }
            iVarK = G.k(C0557q0.a, iVar);
        }
        C0532e c0532e = new C0532e(iVarK, threadCurrentThread, abstractC0537g0A);
        c0532e.O0(L.DEFAULT, c0532e, pVar);
        return (T) c0532e.P0();
    }

    public static /* synthetic */ Object b(Ca.i iVar, Ka.p pVar, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            iVar = Ca.j.a;
        }
        return C0536g.e(iVar, pVar);
    }
}
