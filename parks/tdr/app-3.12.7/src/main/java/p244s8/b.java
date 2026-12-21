package p244s8;

import jp.tokyodisneyresort.portalapp.domain.apis.TpsTokenService;
import p022b7.d;

/* JADX INFO: compiled from: TpsUrlLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b implements d<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<TpsTokenService> f51575a;

    public b(p139k7.b<TpsTokenService> bVar) {
        this.f51575a = bVar;
    }

    public static b a(p139k7.b<TpsTokenService> bVar) {
        return new b(bVar);
    }

    public static a c(TpsTokenService tpsTokenService) {
        return new a(tpsTokenService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.f51575a.get());
    }
}
