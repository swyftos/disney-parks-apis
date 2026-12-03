package p007cb;

import Ka.p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: cb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00028\u0000\"\u000e\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcb/y;", "S", "", "id", "Lkotlin/Function2;", "createNewSegment", "Lcb/z;", "c", "(Lcb/y;JLKa/p;)Ljava/lang/Object;", "Lcb/b;", "N", "b", "(Lcb/b;)Lcb/b;", "Lkotlinx/atomicfu/AtomicInt;", "", "delta", "Lkotlin/Function1;", "", "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILKa/l;)Z", "Lcb/B;", "a", "Lcb/B;", "CLOSED", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0649a {
    private static final B a = new B("CLOSED");

    public static final <N extends AbstractC0650b<N>> N b(N n) {
        while (true) {
            Object objG = n.g();
            if (objG == a) {
                return n;
            }
            AbstractC0650b abstractC0650b = (AbstractC0650b) objG;
            if (abstractC0650b != null) {
                n = (N) abstractC0650b;
            } else if (n.m()) {
                return n;
            }
        }
    }

    public static final <S extends y<S>> Object c(S s, long j, p<? super Long, ? super S, ? extends S> pVar) {
        while (true) {
            if (s.id >= j && !s.k()) {
                return z.a(s);
            }
            Object objG = s.g();
            if (objG == a) {
                return z.a(a);
            }
            S sInvoke = (S) ((AbstractC0650b) objG);
            if (sInvoke == null) {
                sInvoke = pVar.invoke(Long.valueOf(s.id + 1), s);
                if (s.o(sInvoke)) {
                    if (s.k()) {
                        s.n();
                    }
                }
            }
            s = (Object) sInvoke;
        }
    }
}
