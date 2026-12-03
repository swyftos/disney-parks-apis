package f8;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;

/* JADX INFO: compiled from: OnlinePhotoLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class h implements p015f7.d<OnlinePhotoLogic> {
    private final p042o7.b<OnlinePhotoService> a;
    private final p042o7.b<CtokenOnlinePhotoService> b;
    private final p042o7.b<EtagOnlinePhotoService> c;

    public h(p042o7.b<OnlinePhotoService> bVar, p042o7.b<CtokenOnlinePhotoService> bVar2, p042o7.b<EtagOnlinePhotoService> bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
    }

    public static h a(p042o7.b<OnlinePhotoService> bVar, p042o7.b<CtokenOnlinePhotoService> bVar2, p042o7.b<EtagOnlinePhotoService> bVar3) {
        return new h(bVar, bVar2, bVar3);
    }

    public static OnlinePhotoLogic c(OnlinePhotoService onlinePhotoService, CtokenOnlinePhotoService ctokenOnlinePhotoService, EtagOnlinePhotoService etagOnlinePhotoService) {
        return new OnlinePhotoLogic(onlinePhotoService, ctokenOnlinePhotoService, etagOnlinePhotoService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlinePhotoLogic get() {
        return c(this.a.get(), this.b.get(), this.c.get());
    }
}
