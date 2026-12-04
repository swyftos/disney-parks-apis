package f8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;

/* JADX INFO: compiled from: PhotoBillingLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class k implements p015f7.d<j> {
    private final p042o7.b<CtokenOnlinePhotoService> a;

    public k(p042o7.b<CtokenOnlinePhotoService> bVar) {
        this.a = bVar;
    }

    public static k a(p042o7.b<CtokenOnlinePhotoService> bVar) {
        return new k(bVar);
    }

    public static j c(CtokenOnlinePhotoService ctokenOnlinePhotoService) {
        return new j(ctokenOnlinePhotoService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.a.get());
    }
}
