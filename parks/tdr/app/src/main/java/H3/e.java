package H3;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e extends c<Drawable> {
    private e(Drawable drawable) {
        super(drawable);
    }

    static p126z3.c<Drawable> f(Drawable drawable) {
        if (drawable != null) {
            return new e(drawable);
        }
        return null;
    }

    @Override // p126z3.c
    public Class<Drawable> c() {
        return this.f1256a.getClass();
    }

    @Override // p126z3.c
    public int d() {
        return Math.max(1, this.f1256a.getIntrinsicWidth() * this.f1256a.getIntrinsicHeight() * 4);
    }

    @Override // p126z3.c
    public void b() {
    }
}
