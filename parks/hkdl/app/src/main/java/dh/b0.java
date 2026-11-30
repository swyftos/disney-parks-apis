package dh;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b0 implements ug.k<Bitmap, Bitmap> {

    private static final class a implements wg.v<Bitmap> {
        private final Bitmap a;

        a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // wg.v
        public void a() {
        }

        @Override // wg.v
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @Override // wg.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.a;
        }

        @Override // wg.v
        public int getSize() {
            return ph.l.h(this.a);
        }
    }

    @Override // ug.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wg.v<Bitmap> b(Bitmap bitmap, int i, int i2, ug.i iVar) {
        return new a(bitmap);
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, ug.i iVar) {
        return true;
    }
}
