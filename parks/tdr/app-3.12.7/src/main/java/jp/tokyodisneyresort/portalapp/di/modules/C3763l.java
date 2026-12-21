package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenFastPassService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenFastPassServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3763l implements p022b7.d<CtokenFastPassService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38203a;

    public C3763l(p139k7.b<Retrofit> bVar) {
        this.f38203a = bVar;
    }

    public static C3763l a(p139k7.b<Retrofit> bVar) {
        return new C3763l(bVar);
    }

    public static CtokenFastPassService c(Retrofit retrofit) {
        return (CtokenFastPassService) p022b7.g.e(C3664a.f38095a.k(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenFastPassService get() {
        return c(this.f38203a.get());
    }
}
