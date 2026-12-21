package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideShowEntryUnprepareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U implements p022b7.d<CtokenShowEntryUnprepareService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38009a;

    public U(p139k7.b<Retrofit> bVar) {
        this.f38009a = bVar;
    }

    public static U a(p139k7.b<Retrofit> bVar) {
        return new U(bVar);
    }

    public static CtokenShowEntryUnprepareService c(Retrofit retrofit) {
        return (CtokenShowEntryUnprepareService) p022b7.g.e(C3664a.f38095a.S(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenShowEntryUnprepareService get() {
        return c(this.f38009a.get());
    }
}
