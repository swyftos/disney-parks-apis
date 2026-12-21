package Xa;

import p039cb.CoroutineScope;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aG\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u00028F¢\u0006\f\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"R", "Lkotlin/Function2;", "LXa/L;", "LCa/e;", "", "block", "b", "(LKa/p;LCa/e;)Ljava/lang/Object;", "LCa/i;", "context", "a", "(LCa/i;)LXa/L;", "Lza/G;", "c", "(LXa/L;)V", "", "d", "(LXa/L;)Z", "isActive$annotations", "isActive", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class M {
    public static final L a(Ca.i iVar) {
        if (iVar.get(InterfaceC2085y0.INSTANCE) == null) {
            iVar = iVar.plus(B0.b(null, 1, null));
        }
        return new CoroutineScope(iVar);
    }

    public static final <R> Object b(Ka.p<? super L, ? super Ca.e<? super R>, ? extends Object> pVar, Ca.e<? super R> eVar) {
        p039cb.x xVar = new p039cb.x(eVar.getContext(), eVar);
        Object objB = p052db.b.b(xVar, xVar, pVar);
        if (objB == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objB;
    }

    public static final void c(L l10) {
        A0.g(l10.getCoroutineContext());
    }

    public static final boolean d(L l10) {
        InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) l10.getCoroutineContext().get(InterfaceC2085y0.INSTANCE);
        if (interfaceC2085y0 != null) {
            return interfaceC2085y0.a();
        }
        return true;
    }
}
