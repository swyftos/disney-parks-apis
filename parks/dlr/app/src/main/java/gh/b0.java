package gh;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b0 implements xg.j<Bitmap, Bitmap> {

    private static final class a implements zg.v<Bitmap> {
        private final Bitmap a;

        a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // zg.v
        public Class<Bitmap> a() {
            return Bitmap.class;
        }

        @Override // zg.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.a;
        }

        @Override // zg.v
        public void c() {
        }

        @Override // zg.v
        public int getSize() {
            return sh.l.h(this.a);
        }
    }

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zg.v<Bitmap> a(Bitmap bitmap, int i, int i2, xg.h hVar) {
        return new a(bitmap);
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Bitmap bitmap, xg.h hVar) {
        return true;
    }
}
