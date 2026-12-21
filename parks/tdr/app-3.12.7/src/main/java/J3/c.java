package J3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p291w3.h;

/* JADX INFO: compiled from: DrawableBytesTranscoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.d f4216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f4217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<I3.c, byte[]> f4218c;

    public c(p330z3.d dVar, e<Bitmap, byte[]> eVar, e<I3.c, byte[]> eVar2) {
        this.f4216a = dVar;
        this.f4217b = eVar;
        this.f4218c = eVar2;
    }

    @Override // J3.e
    public p317y3.c<byte[]> a(p317y3.c<Drawable> cVar, h hVar) {
        Drawable drawable = cVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f4217b.a(com.bumptech.glide.load.resource.bitmap.e.f(((BitmapDrawable) drawable).getBitmap(), this.f4216a), hVar);
        }
        if (drawable instanceof I3.c) {
            return this.f4218c.a(b(cVar), hVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static p317y3.c<I3.c> b(p317y3.c<Drawable> cVar) {
        return cVar;
    }
}
