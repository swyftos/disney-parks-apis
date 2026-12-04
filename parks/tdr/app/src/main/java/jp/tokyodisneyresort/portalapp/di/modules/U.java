package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideShowEntryUnprepareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U implements p015f7.d<CtokenShowEntryUnprepareService> {
    private final p042o7.b<Retrofit> a;

    public U(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static U a(p042o7.b<Retrofit> bVar) {
        return new U(bVar);
    }

    public static CtokenShowEntryUnprepareService c(Retrofit retrofit) {
        return (CtokenShowEntryUnprepareService) p015f7.g.e(C1640a.a.S(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenShowEntryUnprepareService get() {
        return c(this.a.get());
    }
}
