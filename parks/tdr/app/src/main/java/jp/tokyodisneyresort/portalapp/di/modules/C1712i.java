package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAvatarServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1712i implements p015f7.d<AvatarService> {
    private final p042o7.b<Retrofit> a;

    public C1712i(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1712i a(p042o7.b<Retrofit> bVar) {
        return new C1712i(bVar);
    }

    public static AvatarService c(Retrofit retrofit) {
        return (AvatarService) p015f7.g.e(C1640a.a.h(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AvatarService get() {
        return c(this.a.get());
    }
}
