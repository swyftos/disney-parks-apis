package G3;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e extends c<Drawable> {
    private e(Drawable drawable) {
        super(drawable);
    }

    static p317y3.c<Drawable> f(Drawable drawable) {
        if (drawable != null) {
            return new e(drawable);
        }
        return null;
    }

    @Override // p317y3.c
    public Class<Drawable> c() {
        return this.f2320a.getClass();
    }

    @Override // p317y3.c
    public int d() {
        return Math.max(1, this.f2320a.getIntrinsicWidth() * this.f2320a.getIntrinsicHeight() * 4);
    }

    @Override // p317y3.c
    public void b() {
    }
}
