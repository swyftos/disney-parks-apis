package sf0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class d {
    private final TypedArray a;
    private final TypedArray b;

    public d(Context context, int i, int i2) {
        this.a = context.obtainStyledAttributes(i, b());
        this.b = context.obtainStyledAttributes(i2, b());
    }

    protected final Drawable a(int i) {
        Drawable drawable = this.a.getDrawable(i);
        return drawable != null ? drawable : this.b.getDrawable(i);
    }

    protected abstract int[] b();

    protected final int c(int i) {
        int resourceId = this.a.getResourceId(i, 0);
        return resourceId != 0 ? resourceId : this.b.getResourceId(i, 0);
    }

    protected final int d(int i) {
        int color = this.a.getColor(i, 0);
        return color != 0 ? color : this.b.getColor(i, 0);
    }

    protected final void e() {
        this.a.recycle();
        this.b.recycle();
    }
}
