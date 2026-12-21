package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenStandbyPassService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideCtokenStandbyServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class r implements p022b7.d<CtokenStandbyPassService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38251a;

    public r(p139k7.b<Retrofit> bVar) {
        this.f38251a = bVar;
    }

    public static r a(p139k7.b<Retrofit> bVar) {
        return new r(bVar);
    }

    public static CtokenStandbyPassService c(Retrofit retrofit) {
        return (CtokenStandbyPassService) p022b7.g.e(C3664a.f38095a.q(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenStandbyPassService get() {
        return c(this.f38251a.get());
    }
}
