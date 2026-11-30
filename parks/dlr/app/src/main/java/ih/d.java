package ih;

import android.graphics.drawable.Drawable;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    @Override // zg.v
    public Class<Drawable> a() {
        return this.a.getClass();
    }

    @Override // zg.v
    public void c() {
    }

    @Override // zg.v
    public int getSize() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }
}
