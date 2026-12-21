package G7;

import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;

/* JADX INFO: compiled from: ApplicationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e implements p022b7.d<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<ApplicationService> f2348a;

    public e(p139k7.b<ApplicationService> bVar) {
        this.f2348a = bVar;
    }

    public static e a(p139k7.b<ApplicationService> bVar) {
        return new e(bVar);
    }

    public static d c(ApplicationService applicationService) {
        return new d(applicationService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.f2348a.get());
    }
}
