package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class g0 extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f1825b;

    public g0(Context context, Resources resources) {
        super(resources);
        this.f1825b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i6) throws Resources.NotFoundException {
        Drawable drawableA = a(i6);
        Context context = this.f1825b.get();
        if (drawableA != null && context != null) {
            y.g().w(context, i6, drawableA);
        }
        return drawableA;
    }
}
