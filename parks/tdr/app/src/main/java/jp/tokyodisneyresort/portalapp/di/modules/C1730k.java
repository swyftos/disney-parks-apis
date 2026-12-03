package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenAvatarServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1730k implements p015f7.d<CtokenAvatarService> {
    private final p042o7.b<Retrofit> a;

    public C1730k(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1730k a(p042o7.b<Retrofit> bVar) {
        return new C1730k(bVar);
    }

    public static CtokenAvatarService c(Retrofit retrofit) {
        return (CtokenAvatarService) p015f7.g.e(C1640a.a.j(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenAvatarService get() {
        return c(this.a.get());
    }
}
