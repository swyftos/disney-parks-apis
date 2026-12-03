package K3;

import R3.k;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.resource.bitmap.u;
import p116x3.h;

/* JADX INFO: compiled from: BitmapDrawableTranscoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f2660a;

    public b(Resources resources) {
        this.f2660a = (Resources) k.d(resources);
    }

    @Override // K3.e
    public p126z3.c<BitmapDrawable> a(p126z3.c<Bitmap> cVar, h hVar) {
        return u.f(this.f2660a, cVar);
    }
}
