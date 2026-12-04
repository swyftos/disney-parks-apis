package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"T", "Lza/r;", "", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "LXa/l;", "caller", "c", "(Ljava/lang/Object;LXa/l;)Ljava/lang/Object;", "state", "LCa/e;", "uCont", "a", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B {
    public static final <T> Object a(Object obj, Ca.e<? super T> eVar) {
        if (!(obj instanceof A)) {
            return p079za.r.b(obj);
        }
        p079za.r.Companion companion = p079za.r.INSTANCE;
        return p079za.r.b(p079za.s.a(((A) obj).cause));
    }

    public static final <T> Object b(Object obj) {
        Throwable thE = p079za.r.e(obj);
        return thE == null ? obj : new A(thE, false, 2, null);
    }

    public static final <T> Object c(Object obj, InterfaceC0546l<?> interfaceC0546l) {
        Throwable thE = p079za.r.e(obj);
        return thE == null ? obj : new A(thE, false, 2, null);
    }
}
