package p002ab;

import Ca.e;
import Da.b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lab/e;", "Lab/d;", "flow", "Lza/G;", "a", "(Lab/e;Lab/d;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class i {
    public static final <T> Object a(e<? super T> eVar, d<? extends T> dVar, e<? super G> eVar2) {
        f.j(eVar);
        Object objCollect = dVar.collect(eVar, eVar2);
        return objCollect == b.f() ? objCollect : G.a;
    }
}
