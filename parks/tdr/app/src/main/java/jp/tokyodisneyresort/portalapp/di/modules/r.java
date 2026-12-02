package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideCtokenStandbyServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class r implements p015f7.d<CtokenStandbyPassService> {
    private final p042o7.b<Retrofit> a;

    public r(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static r a(p042o7.b<Retrofit> bVar) {
        return new r(bVar);
    }

    public static CtokenStandbyPassService c(Retrofit retrofit) {
        return (CtokenStandbyPassService) p015f7.g.e(C1640a.a.q(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenStandbyPassService get() {
        return c(this.a.get());
    }
}
