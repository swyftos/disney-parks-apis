package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.MapImageService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideMapImageServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G implements p015f7.d<MapImageService> {
    private final p042o7.b<Retrofit> a;

    public G(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static G a(p042o7.b<Retrofit> bVar) {
        return new G(bVar);
    }

    public static MapImageService c(Retrofit retrofit) {
        return (MapImageService) p015f7.g.e(C1640a.a.F(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MapImageService get() {
        return c(this.a.get());
    }
}
