package p062e8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: PhotoBillingLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class k implements d<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<CtokenOnlinePhotoService> f33093a;

    public k(b<CtokenOnlinePhotoService> bVar) {
        this.f33093a = bVar;
    }

    public static k a(b<CtokenOnlinePhotoService> bVar) {
        return new k(bVar);
    }

    public static j c(CtokenOnlinePhotoService ctokenOnlinePhotoService) {
        return new j(ctokenOnlinePhotoService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.f33093a.get());
    }
}
