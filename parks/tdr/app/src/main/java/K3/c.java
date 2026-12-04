package K3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p116x3.h;

/* JADX INFO: compiled from: DrawableBytesTranscoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.d f2661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f2662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<J3.c, byte[]> f2663c;

    public c(A3.d dVar, e<Bitmap, byte[]> eVar, e<J3.c, byte[]> eVar2) {
        this.f2661a = dVar;
        this.f2662b = eVar;
        this.f2663c = eVar2;
    }

    @Override // K3.e
    public p126z3.c<byte[]> a(p126z3.c<Drawable> cVar, h hVar) {
        Drawable drawable = cVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f2662b.a(com.bumptech.glide.load.resource.bitmap.e.f(((BitmapDrawable) drawable).getBitmap(), this.f2661a), hVar);
        }
        if (drawable instanceof J3.c) {
            return this.f2663c.a(b(cVar), hVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static p126z3.c<J3.c> b(p126z3.c<Drawable> cVar) {
        return cVar;
    }
}
