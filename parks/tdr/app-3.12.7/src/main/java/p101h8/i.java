package p101h8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: PriorityPassLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i implements d<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<CtokenPriorityPassService> f34096a;

    public i(b<CtokenPriorityPassService> bVar) {
        this.f34096a = bVar;
    }

    public static i a(b<CtokenPriorityPassService> bVar) {
        return new i(bVar);
    }

    public static h c(CtokenPriorityPassService ctokenPriorityPassService) {
        return new h(ctokenPriorityPassService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.f34096a.get());
    }
}
