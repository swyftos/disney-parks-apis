package fh;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import ph.k;
import wg.r;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class c<T extends Drawable> implements v<T>, r {
    protected final T a;

    public c(T t) {
        this.a = (T) k.e(t);
    }

    @Override // wg.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        return constantState == null ? this.a : (T) constantState.newDrawable();
    }

    @Override // wg.r
    public void initialize() {
        T t = this.a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof hh.c) {
            ((hh.c) t).e().prepareToDraw();
        }
    }
}
