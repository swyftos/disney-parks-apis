package Xa;

import p144kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Xa.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aN\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "LCa/i;", "context", "Lkotlin/Function2;", "LXa/L;", "LCa/e;", "", "block", "a", "(LCa/i;LKa/p;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C2055j {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final <T> T a(Ca.i iVar, Ka.p<? super L, ? super Ca.e<? super T>, ? extends Object> pVar) throws InterruptedException {
        AbstractC2054i0 abstractC2054i0A;
        Ca.i iVarK;
        Thread threadCurrentThread = Thread.currentThread();
        Ca.f fVar = (Ca.f) iVar.get(Ca.f.INSTANCE);
        if (fVar == null) {
            abstractC2054i0A = U0.f13386a.b();
            iVarK = I.k(C2073s0.f13443a, iVar.plus(abstractC2054i0A));
        } else {
            AbstractC2054i0 abstractC2054i0 = fVar instanceof AbstractC2054i0 ? (AbstractC2054i0) fVar : null;
            if (abstractC2054i0 == null) {
                abstractC2054i0A = U0.f13386a.a();
            } else {
                AbstractC2054i0 abstractC2054i1 = abstractC2054i0.k1() ? abstractC2054i0 : null;
                if (abstractC2054i1 == null) {
                    abstractC2054i0A = U0.f13386a.a();
                } else {
                    abstractC2054i0A = abstractC2054i1;
                }
            }
            iVarK = I.k(C2073s0.f13443a, iVar);
        }
        C2049g c2049g = new C2049g(iVarK, threadCurrentThread, abstractC2054i0A);
        c2049g.R0(N.DEFAULT, c2049g, pVar);
        return (T) c2049g.S0();
    }

    public static /* synthetic */ Object b(Ca.i iVar, Ka.p pVar, int i10, Object obj) throws InterruptedException {
        if ((i10 & 1) != 0) {
            iVar = Ca.j.f1408a;
        }
        return C2053i.e(iVar, pVar);
    }
}
