package J7;

import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;

/* JADX INFO: compiled from: ApplicationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d implements p015f7.d<c> {
    private final p042o7.b<ApplicationService> a;

    public d(p042o7.b<ApplicationService> bVar) {
        this.a = bVar;
    }

    public static d a(p042o7.b<ApplicationService> bVar) {
        return new d(bVar);
    }

    public static c c(ApplicationService applicationService) {
        return new c(applicationService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.a.get());
    }
}
