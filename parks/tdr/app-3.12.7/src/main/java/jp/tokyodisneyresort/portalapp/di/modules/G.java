package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.MapImageService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideMapImageServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G implements p022b7.d<MapImageService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37840a;

    public G(p139k7.b<Retrofit> bVar) {
        this.f37840a = bVar;
    }

    public static G a(p139k7.b<Retrofit> bVar) {
        return new G(bVar);
    }

    public static MapImageService c(Retrofit retrofit) {
        return (MapImageService) p022b7.g.e(C3664a.f38095a.F(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MapImageService get() {
        return c(this.f37840a.get());
    }
}
