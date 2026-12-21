package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenAvatarServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3754k implements p022b7.d<CtokenAvatarService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38195a;

    public C3754k(p139k7.b<Retrofit> bVar) {
        this.f38195a = bVar;
    }

    public static C3754k a(p139k7.b<Retrofit> bVar) {
        return new C3754k(bVar);
    }

    public static CtokenAvatarService c(Retrofit retrofit) {
        return (CtokenAvatarService) p022b7.g.e(C3664a.f38095a.j(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenAvatarService get() {
        return c(this.f38195a.get());
    }
}
