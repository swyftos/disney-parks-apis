package I3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: GifFrameResourceDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements p291w3.j<p278v3.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.d f2770a;

    public h(p330z3.d dVar) {
        this.f2770a = dVar;
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p317y3.c<Bitmap> a(p278v3.a aVar, int i10, int i11, p291w3.h hVar) {
        return com.bumptech.glide.load.resource.bitmap.e.f(aVar.a(), this.f2770a);
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(p278v3.a aVar, p291w3.h hVar) {
        return true;
    }
}
