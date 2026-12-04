package H3;

import R3.k;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c<T extends Drawable> implements p126z3.c<T>, p126z3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f1256a;

    public c(T t5) {
        this.f1256a = (T) k.d(t5);
    }

    @Override // p126z3.b
    public void a() {
        T t5 = this.f1256a;
        if (t5 instanceof BitmapDrawable) {
            ((BitmapDrawable) t5).getBitmap().prepareToDraw();
        } else if (t5 instanceof J3.c) {
            ((J3.c) t5).e().prepareToDraw();
        }
    }

    @Override // p126z3.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f1256a.getConstantState();
        return constantState == null ? this.f1256a : (T) constantState.newDrawable();
    }
}
