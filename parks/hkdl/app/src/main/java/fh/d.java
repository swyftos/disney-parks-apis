package fh;

import android.graphics.drawable.Drawable;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d extends c<Drawable> {
    private d(Drawable drawable) {
        super(drawable);
    }

    static v<Drawable> d(Drawable drawable) {
        if (drawable != null) {
            return new d(drawable);
        }
        return null;
    }

    @Override // wg.v
    public void a() {
    }

    @Override // wg.v
    public Class<Drawable> b() {
        return this.a.getClass();
    }

    @Override // wg.v
    public int getSize() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }
}
