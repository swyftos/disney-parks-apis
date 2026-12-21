package p062e8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: OnlinePhotoLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class h implements d<OnlinePhotoLogic> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<OnlinePhotoService> f33075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<CtokenOnlinePhotoService> f33076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<EtagOnlinePhotoService> f33077c;

    public h(b<OnlinePhotoService> bVar, b<CtokenOnlinePhotoService> bVar2, b<EtagOnlinePhotoService> bVar3) {
        this.f33075a = bVar;
        this.f33076b = bVar2;
        this.f33077c = bVar3;
    }

    public static h a(b<OnlinePhotoService> bVar, b<CtokenOnlinePhotoService> bVar2, b<EtagOnlinePhotoService> bVar3) {
        return new h(bVar, bVar2, bVar3);
    }

    public static OnlinePhotoLogic c(OnlinePhotoService onlinePhotoService, CtokenOnlinePhotoService ctokenOnlinePhotoService, EtagOnlinePhotoService etagOnlinePhotoService) {
        return new OnlinePhotoLogic(onlinePhotoService, ctokenOnlinePhotoService, etagOnlinePhotoService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlinePhotoLogic get() {
        return c(this.f33075a.get(), this.f33076b.get(), this.f33077c.get());
    }
}
