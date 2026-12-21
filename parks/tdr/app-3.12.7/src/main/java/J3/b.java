package J3;

import Q3.k;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.resource.bitmap.u;
import p291w3.h;

/* JADX INFO: compiled from: BitmapDrawableTranscoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f4215a;

    public b(Resources resources) {
        this.f4215a = (Resources) k.d(resources);
    }

    @Override // J3.e
    public p317y3.c<BitmapDrawable> a(p317y3.c<Bitmap> cVar, h hVar) {
        return u.f(this.f4215a, cVar);
    }
}
