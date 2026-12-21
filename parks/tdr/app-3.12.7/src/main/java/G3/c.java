package G3;

import Q3.k;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c<T extends Drawable> implements p317y3.c<T>, p317y3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f2320a;

    public c(T t10) {
        this.f2320a = (T) k.d(t10);
    }

    @Override // p317y3.b
    public void a() {
        T t10 = this.f2320a;
        if (t10 instanceof BitmapDrawable) {
            ((BitmapDrawable) t10).getBitmap().prepareToDraw();
        } else if (t10 instanceof I3.c) {
            ((I3.c) t10).e().prepareToDraw();
        }
    }

    @Override // p317y3.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f2320a.getConstantState();
        return constantState == null ? this.f2320a : (T) constantState.newDrawable();
    }
}
