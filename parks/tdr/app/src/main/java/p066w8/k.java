package p066w8;

import Tb.c;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.j;
import q7.a;

/* JADX INFO: compiled from: OlcAsyncMiddleware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\b0\u00072\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lw8/k;", "Lw8/j;", "T", "Lq7/a;", "Lw8/i;", "<init>", "()V", "LTb/c;", "Lp7/a;", "observable", "c", "(LTb/c;)LTb/c;", "Lr7/a;", "store", "Lw8/u;", "requestingDisplayType", "Lza/G;", "d", "(Lr7/a;Lw8/u;)V", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class k<T extends j> extends a<T, i> {
    public c<p7.a<T, i>> c(c<p7.a<T, i>> observable) {
        C1346t.f(observable, "observable");
        c<p7.a<T, i>> cVarX = observable.x(gc.a.c());
        C1346t.e(cVarX, "subscribeOn(...)");
        return cVarX;
    }

    public final void d(r7.a<T> store, u requestingDisplayType) {
        C1346t.f(store, "store");
        C1346t.f(requestingDisplayType, "requestingDisplayType");
        j jVar = (j) store.a();
        jVar.a(new RequestStatus(s.REQUESTING, requestingDisplayType));
        store.c(jVar);
    }

    public final void e(r7.a<T> store, u requestingDisplayType) {
        C1346t.f(store, "store");
        C1346t.f(requestingDisplayType, "requestingDisplayType");
        Object objA = store.a();
        ((j) objA).a(new RequestStatus(s.SUCCEEDED, requestingDisplayType));
        store.c(objA);
    }
}
