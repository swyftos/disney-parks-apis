package p283v8;

import Tb.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p166m7.a;
import p283v8.k;

/* JADX INFO: compiled from: OlcAsyncMiddleware.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\b0\u00072\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lv8/l;", "Lv8/k;", "T", "Lm7/a;", "Lv8/j;", "<init>", "()V", "LTb/c;", "Ll7/a;", "observable", "c", "(LTb/c;)LTb/c;", "Ln7/a;", "store", "Lv8/v;", "requestingDisplayType", "Lza/G;", "d", "(Ln7/a;Lv8/v;)V", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class l<T extends k> extends a<T, j> {
    @Override // p166m7.a
    public c<p153l7.a<T, j>> c(c<p153l7.a<T, j>> observable) {
        C4448t.f(observable, "observable");
        c<p153l7.a<T, j>> cVarX = observable.x(gc.a.c());
        C4448t.e(cVarX, "subscribeOn(...)");
        return cVarX;
    }

    public final void d(p178n7.a<T> store, v requestingDisplayType) {
        C4448t.f(store, "store");
        C4448t.f(requestingDisplayType, "requestingDisplayType");
        T tA = store.a();
        tA.a(new RequestStatus(t.REQUESTING, requestingDisplayType));
        store.c(tA);
    }

    public final void e(p178n7.a<T> store, v requestingDisplayType) {
        C4448t.f(store, "store");
        C4448t.f(requestingDisplayType, "requestingDisplayType");
        T tA = store.a();
        tA.a(new RequestStatus(t.SUCCEEDED, requestingDisplayType));
        store.c(tA);
    }
}
