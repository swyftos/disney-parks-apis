package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TintResources.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class X extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f16339b;

    public X(Context context, Resources resources) {
        super(resources);
        this.f16339b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) throws Resources.NotFoundException {
        Drawable drawableA = a(i10);
        Context context = this.f16339b.get();
        if (drawableA != null && context != null) {
            N.g().w(context, i10, drawableA);
        }
        return drawableA;
    }
}
