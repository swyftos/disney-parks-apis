package p270u8;

import android.content.Context;
import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: VideoDownloadLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class o implements d<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<Context> f56625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<VideoDownloadService> f56626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<W7.d> f56627c;

    public o(b<Context> bVar, b<VideoDownloadService> bVar2, b<W7.d> bVar3) {
        this.f56625a = bVar;
        this.f56626b = bVar2;
        this.f56627c = bVar3;
    }

    public static o a(b<Context> bVar, b<VideoDownloadService> bVar2, b<W7.d> bVar3) {
        return new o(bVar, bVar2, bVar3);
    }

    public static l c(Context context, VideoDownloadService videoDownloadService, W7.d dVar) {
        return new l(context, videoDownloadService, dVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c(this.f56625a.get(), this.f56626b.get(), this.f56627c.get());
    }
}
