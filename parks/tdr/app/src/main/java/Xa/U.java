package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\t\u001a\u00020\u0006*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "timeMillis", "Lza/G;", "a", "(JLCa/e;)Ljava/lang/Object;", "LCa/i;", "LXa/T;", "b", "(LCa/i;)LXa/T;", "delay", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class U {
    public static final Object a(long j, Ca.e<? super p079za.G> eVar) {
        if (j <= 0) {
            return p079za.G.a;
        }
        C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.E();
        if (j < Long.MAX_VALUE) {
            b(c0550n.getContext()).w0(j, c0550n);
        }
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Da.b.f() ? objY : p079za.G.a;
    }

    public static final T b(Ca.i iVar) {
        Ca.i.b bVar = iVar.get(Ca.f.INSTANCE);
        T t = bVar instanceof T ? (T) bVar : null;
        return t == null ? P.a() : t;
    }
}
