package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ExperienceShareService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideExperienceShareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1864z implements p015f7.d<ExperienceShareService> {
    private final p042o7.b<Retrofit> a;

    public C1864z(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1864z a(p042o7.b<Retrofit> bVar) {
        return new C1864z(bVar);
    }

    public static ExperienceShareService c(Retrofit retrofit) {
        return (ExperienceShareService) p015f7.g.e(C1640a.a.y(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExperienceShareService get() {
        return c(this.a.get());
    }
}
