package ih;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import sh.k;
import zg.r;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class c<T extends Drawable> implements v<T>, r {
    protected final T a;

    public c(T t) {
        this.a = (T) k.d(t);
    }

    @Override // zg.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        return constantState == null ? this.a : (T) constantState.newDrawable();
    }

    @Override // zg.r
    public void initialize() {
        T t = this.a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof kh.c) {
            ((kh.c) t).e().prepareToDraw();
        }
    }
}
