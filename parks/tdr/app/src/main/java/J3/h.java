package J3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: GifFrameResourceDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements p116x3.j<p111w3.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.d f1467a;

    public h(A3.d dVar) {
        this.f1467a = dVar;
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<Bitmap> a(p111w3.a aVar, int i5, int i6, p116x3.h hVar) {
        return com.bumptech.glide.load.resource.bitmap.e.f(aVar.a(), this.f1467a);
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(p111w3.a aVar, p116x3.h hVar) {
        return true;
    }
}
