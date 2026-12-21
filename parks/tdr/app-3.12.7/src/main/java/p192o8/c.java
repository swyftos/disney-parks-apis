package p192o8;

import jp.tokyodisneyresort.portalapp.domain.spotlight.SpotlightService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: SpotlightLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<SpotlightService> f49525a;

    public c(b<SpotlightService> bVar) {
        this.f49525a = bVar;
    }

    public static c a(b<SpotlightService> bVar) {
        return new c(bVar);
    }

    public static b c(SpotlightService spotlightService) {
        return new b(spotlightService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.f49525a.get());
    }
}
