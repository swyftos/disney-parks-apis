package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideVideoDownloadServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3692d0 implements p022b7.d<VideoDownloadService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38131a;

    public C3692d0(p139k7.b<Retrofit> bVar) {
        this.f38131a = bVar;
    }

    public static C3692d0 a(p139k7.b<Retrofit> bVar) {
        return new C3692d0(bVar);
    }

    public static VideoDownloadService c(Retrofit retrofit) {
        return (VideoDownloadService) p022b7.g.e(C3664a.f38095a.b0(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VideoDownloadService get() {
        return c(this.f38131a.get());
    }
}
