package p244s8;

import jp.tokyodisneyresort.portalapp.domain.apis.UrlService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: UrlLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e implements d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<UrlService> f51579a;

    public e(b<UrlService> bVar) {
        this.f51579a = bVar;
    }

    public static e a(b<UrlService> bVar) {
        return new e(bVar);
    }

    public static d c(UrlService urlService) {
        return new d(urlService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.f51579a.get());
    }
}
