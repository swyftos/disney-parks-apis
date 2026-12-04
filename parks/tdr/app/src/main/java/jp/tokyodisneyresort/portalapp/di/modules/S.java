package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideShowEntryPrepareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S implements p015f7.d<CtokenShowEntryPrepareService> {
    private final p042o7.b<Retrofit> a;

    public S(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static S a(p042o7.b<Retrofit> bVar) {
        return new S(bVar);
    }

    public static CtokenShowEntryPrepareService c(Retrofit retrofit) {
        return (CtokenShowEntryPrepareService) p015f7.g.e(C1640a.a.Q(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenShowEntryPrepareService get() {
        return c(this.a.get());
    }
}
