package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideApplicationServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3682c implements p022b7.d<ApplicationService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38118a;

    public C3682c(p139k7.b<Retrofit> bVar) {
        this.f38118a = bVar;
    }

    public static C3682c a(p139k7.b<Retrofit> bVar) {
        return new C3682c(bVar);
    }

    public static ApplicationService c(Retrofit retrofit) {
        return (ApplicationService) p022b7.g.e(C3664a.f38095a.b(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ApplicationService get() {
        return c(this.f38118a.get());
    }
}
