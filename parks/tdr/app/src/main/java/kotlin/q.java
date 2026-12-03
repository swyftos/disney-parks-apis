package kotlin;

import Ca.i;
import Ka.p;
import Xa.InterfaceC0568w0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.x;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbb/n;", "LCa/i;", "currentContext", "Lza/G;", "b", "(Lbb/n;LCa/i;)V", "LXa/w0;", "collectJob", "d", "(LXa/w0;LXa/w0;)LXa/w0;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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
    public static final int c(n nVar, int i, i.b bVar) {
        i.c<?> key = bVar.getKey();
        i.b bVar2 = nVar.collectContext.get(key);
        if (key != InterfaceC0568w0.INSTANCE) {
            if (bVar != bVar2) {
                return Integer.MIN_VALUE;
            }
            return i + 1;
        }
        InterfaceC0568w0 interfaceC0568w0 = (InterfaceC0568w0) bVar2;
        C1346t.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC0568w0 interfaceC0568w0D = d((InterfaceC0568w0) bVar, interfaceC0568w0);
        if (interfaceC0568w0D == interfaceC0568w0) {
            return interfaceC0568w0 == null ? i : i + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0568w0D + ", expected child of " + interfaceC0568w0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final InterfaceC0568w0 d(InterfaceC0568w0 interfaceC0568w0, InterfaceC0568w0 interfaceC0568w1) {
        while (interfaceC0568w0 != null) {
            if (interfaceC0568w0 == interfaceC0568w1 || !(interfaceC0568w0 instanceof x)) {
                return interfaceC0568w0;
            }
            interfaceC0568w0 = ((x) interfaceC0568w0).N();
        }
        return null;
    }
}
