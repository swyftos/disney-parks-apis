package T7;

import jp.tokyodisneyresort.portalapp.domain.apis.FutureMultiAssignService;
import p022b7.d;

/* JADX INFO: compiled from: FutureMultiAssignLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<FutureMultiAssignService> f11329a;

    public c(p139k7.b<FutureMultiAssignService> bVar) {
        this.f11329a = bVar;
    }

    public static c a(p139k7.b<FutureMultiAssignService> bVar) {
        return new c(bVar);
    }

    public static b c(FutureMultiAssignService futureMultiAssignService) {
        return new b(futureMultiAssignService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.f11329a.get());
    }
}
