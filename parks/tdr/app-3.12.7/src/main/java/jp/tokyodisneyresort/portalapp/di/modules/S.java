package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideShowEntryPrepareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S implements p022b7.d<CtokenShowEntryPrepareService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37987a;

    public S(p139k7.b<Retrofit> bVar) {
        this.f37987a = bVar;
    }

    public static S a(p139k7.b<Retrofit> bVar) {
        return new S(bVar);
    }

    public static CtokenShowEntryPrepareService c(Retrofit retrofit) {
        return (CtokenShowEntryPrepareService) p022b7.g.e(C3664a.f38095a.Q(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenShowEntryPrepareService get() {
        return c(this.f37987a.get());
    }
}
