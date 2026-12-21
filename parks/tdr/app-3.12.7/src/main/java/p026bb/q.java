package p026bb;

import Ca.i;
import Ka.p;
import Xa.InterfaceC2085y0;
import p039cb.x;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbb/n;", "LCa/i;", "currentContext", "Lza/G;", "b", "(Lbb/n;LCa/i;)V", "LXa/y0;", "collectJob", "d", "(LXa/y0;LXa/y0;)LXa/y0;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q {
    public static final void b(final n<?> nVar, i iVar) {
        if (((Number) iVar.fold(0, new p() { // from class: bb.p
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(q.c(nVar, ((Integer) obj).intValue(), (i.b) obj2));
            }
        })).intValue() == nVar.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + nVar.collectContext + ",\n\t\tbut emission happened in " + iVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(n nVar, int i10, i.b bVar) {
        i.c<?> key = bVar.getKey();
        i.b bVar2 = nVar.collectContext.get(key);
        if (key != InterfaceC2085y0.INSTANCE) {
            if (bVar != bVar2) {
                return Integer.MIN_VALUE;
            }
            return i10 + 1;
        }
        InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) bVar2;
        C4448t.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC2085y0 interfaceC2085y0D = d((InterfaceC2085y0) bVar, interfaceC2085y0);
        if (interfaceC2085y0D == interfaceC2085y0) {
            return interfaceC2085y0 == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC2085y0D + ", expected child of " + interfaceC2085y0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final InterfaceC2085y0 d(InterfaceC2085y0 interfaceC2085y0, InterfaceC2085y0 interfaceC2085y1) {
        while (interfaceC2085y0 != null) {
            if (interfaceC2085y0 == interfaceC2085y1 || !(interfaceC2085y0 instanceof x)) {
                return interfaceC2085y0;
            }
            interfaceC2085y0 = ((x) interfaceC2085y0).T();
        }
        return null;
    }
}
