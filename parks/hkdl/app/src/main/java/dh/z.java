package dh;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class z implements ug.k<InputStream, Bitmap> {
    private final m a;
    private final xg.b b;

    static class a implements m.b {
        private final w a;
        private final ph.d b;

        a(w wVar, ph.d dVar) {
            this.a = wVar;
            this.b = dVar;
        }

        @Override // dh.m.b
        public void a() {
            this.a.b();
        }

        @Override // dh.m.b
        public void b(xg.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }
    }

    public z(m mVar, xg.b bVar) {
        this.a = mVar;
        this.b = bVar;
    }

    @Override // ug.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wg.v<Bitmap> b(InputStream inputStream, int i, int i2, ug.i iVar) throws IOException {
        boolean z;
        w wVar;
        if (inputStream instanceof w) {
            wVar = (w) inputStream;
            z = false;
        } else {
            z = true;
            wVar = new w(inputStream, this.b);
        }
        ph.d dVarB = ph.d.b(wVar);
        try {
            return this.a.f(new ph.i(dVarB), i, i2, iVar, new a(wVar, dVarB));
        } finally {
            dVarB.release();
            if (z) {
                wVar.release();
            }
        }
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, ug.i iVar) {
        return this.a.p(inputStream);
    }
}
