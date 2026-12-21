package Za;

import Xa.I;
import Xa.L;
import Xa.N;
import p144kotlin.Metadata;
import p337za.G;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042*\b\u0001\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0093\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u001e\b\u0002\u0010\u0016\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013j\u0004\u0018\u0001`\u00152*\b\u0001\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"E", "LXa/L;", "LCa/i;", "context", "", "capacity", "Lkotlin/Function2;", "LZa/s;", "LCa/e;", "Lza/G;", "", "block", "LZa/u;", "a", "(LXa/L;LCa/i;ILKa/p;)LZa/u;", "LZa/a;", "onBufferOverflow", "LXa/N;", "start", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "b", "(LXa/L;LCa/i;ILZa/a;LXa/N;LKa/l;LKa/p;)LZa/u;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q {
    public static final <E> u<E> a(L l10, Ca.i iVar, int i10, Ka.p<? super s<? super E>, ? super Ca.e<? super G>, ? extends Object> pVar) {
        return b(l10, iVar, i10, a.SUSPEND, N.DEFAULT, null, pVar);
    }

    public static final <E> u<E> b(L l10, Ca.i iVar, int i10, a aVar, N n10, Ka.l<? super Throwable, G> lVar, Ka.p<? super s<? super E>, ? super Ca.e<? super G>, ? extends Object> pVar) {
        r rVar = new r(I.k(l10, iVar), j.b(i10, aVar, null, 4, null));
        if (lVar != null) {
            rVar.K(lVar);
        }
        rVar.R0(n10, rVar, pVar);
        return rVar;
    }

    public static /* synthetic */ u c(L l10, Ca.i iVar, int i10, Ka.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iVar = Ca.j.f1408a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return a(l10, iVar, i10, pVar);
    }

    public static /* synthetic */ u d(L l10, Ca.i iVar, int i10, a aVar, N n10, Ka.l lVar, Ka.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iVar = Ca.j.f1408a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            n10 = N.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        Ka.l lVar2 = lVar;
        return b(l10, iVar, i10, aVar, n10, lVar2, pVar);
    }
}
