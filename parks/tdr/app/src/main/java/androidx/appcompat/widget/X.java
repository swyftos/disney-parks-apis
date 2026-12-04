package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TintResources.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class X extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f6987b;

    public X(Context context, Resources resources) {
        super(resources);
        this.f6987b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i5) throws Resources.NotFoundException {
        Drawable drawableA = a(i5);
        Context context = this.f6987b.get();
        if (drawableA != null && context != null) {
            N.g().w(context, i5, drawableA);
        }
        return drawableA;
    }
}
