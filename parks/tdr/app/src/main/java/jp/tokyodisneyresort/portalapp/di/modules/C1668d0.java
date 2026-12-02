package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideVideoDownloadServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1668d0 implements p015f7.d<VideoDownloadService> {
    private final p042o7.b<Retrofit> a;

    public C1668d0(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1668d0 a(p042o7.b<Retrofit> bVar) {
        return new C1668d0(bVar);
    }

    public static VideoDownloadService c(Retrofit retrofit) {
        return (VideoDownloadService) p015f7.g.e(C1640a.a.b0(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VideoDownloadService get() {
        return c(this.a.get());
    }
}
