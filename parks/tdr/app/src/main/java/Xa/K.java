package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.CoroutineScope;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aG\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u00028F¢\u0006\f\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"R", "Lkotlin/Function2;", "LXa/J;", "LCa/e;", "", "block", "b", "(LKa/p;LCa/e;)Ljava/lang/Object;", "LCa/i;", "context", "a", "(LCa/i;)LXa/J;", "Lza/G;", "c", "(LXa/J;)V", "", "d", "(LXa/J;)Z", "isActive$annotations", "isActive", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class K {
    public static final J a(Ca.i iVar) {
        if (iVar.get(InterfaceC0568w0.INSTANCE) == null) {
            iVar = iVar.plus(C0574z0.b(null, 1, null));
        }
        return new CoroutineScope(iVar);
    }

    public static final <R> Object b(Ka.p<? super J, ? super Ca.e<? super R>, ? extends Object> pVar, Ca.e<? super R> eVar) {
        p007cb.x xVar = new p007cb.x(eVar.getContext(), eVar);
        Object objB = p010db.b.b(xVar, xVar, pVar);
        if (objB == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objB;
    }

    public static final void c(J j) {
        C0572y0.g(j.getCoroutineContext());
    }

    public static final boolean d(J j) {
        InterfaceC0568w0 interfaceC0568w0 = (InterfaceC0568w0) j.getCoroutineContext().get(InterfaceC0568w0.INSTANCE);
        if (interfaceC0568w0 != null) {
            return interfaceC0568w0.a();
        }
        return true;
    }
}
