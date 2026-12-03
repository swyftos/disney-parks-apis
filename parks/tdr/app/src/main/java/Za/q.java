package Za;

import Xa.J;
import Xa.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042*\b\u0001\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0093\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u001e\b\u0002\u0010\u0016\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013j\u0004\u0018\u0001`\u00152*\b\u0001\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"E", "LXa/J;", "LCa/i;", "context", "", "capacity", "Lkotlin/Function2;", "LZa/s;", "LCa/e;", "Lza/G;", "", "block", "LZa/u;", "a", "(LXa/J;LCa/i;ILKa/p;)LZa/u;", "LZa/a;", "onBufferOverflow", "LXa/L;", "start", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "b", "(LXa/J;LCa/i;ILZa/a;LXa/L;LKa/l;LKa/p;)LZa/u;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q {
    public static final <E> u<E> a(J j, Ca.i iVar, int i, Ka.p<? super s<? super E>, ? super Ca.e<? super G>, ? extends Object> pVar) {
        return b(j, iVar, i, a.SUSPEND, L.DEFAULT, null, pVar);
    }

    public static final <E> u<E> b(J j, Ca.i iVar, int i, a aVar, L l, Ka.l<? super Throwable, G> lVar, Ka.p<? super s<? super E>, ? super Ca.e<? super G>, ? extends Object> pVar) {
        r rVar = new r(Xa.G.k(j, iVar), j.b(i, aVar, null, 4, null));
        if (lVar != null) {
            rVar.G(lVar);
        }
        rVar.O0(l, rVar, pVar);
        return rVar;
    }

    public static /* synthetic */ u c(J j, Ca.i iVar, int i, Ka.p pVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iVar = Ca.j.a;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return a(j, iVar, i, pVar);
    }

    public static /* synthetic */ u d(J j, Ca.i iVar, int i, a aVar, L l, Ka.l lVar, Ka.p pVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iVar = Ca.j.a;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i2 & 8) != 0) {
            l = L.DEFAULT;
        }
        if ((i2 & 16) != 0) {
            lVar = null;
        }
        Ka.l lVar2 = lVar;
        return b(j, iVar, i, aVar, l, lVar2, pVar);
    }
}
