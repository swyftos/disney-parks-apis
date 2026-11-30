package gh;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class z implements xg.j<InputStream, Bitmap> {
    private final n a;
    private final ah.b b;

    static class a implements n.b {
        private final x a;
        private final sh.d b;

        a(x xVar, sh.d dVar) {
            this.a = xVar;
            this.b = dVar;
        }

        @Override // gh.n.b
        public void a() {
            this.a.b();
        }

        @Override // gh.n.b
        public void b(ah.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionB = this.b.b();
            if (iOExceptionB != null) {
                if (bitmap == null) {
                    throw iOExceptionB;
                }
                dVar.c(bitmap);
                throw iOExceptionB;
            }
        }
    }

    public z(n nVar, ah.b bVar) {
        this.a = nVar;
        this.b = bVar;
    }

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zg.v<Bitmap> a(InputStream inputStream, int i, int i2, xg.h hVar) throws IOException {
        boolean z;
        x xVar;
        if (inputStream instanceof x) {
            xVar = (x) inputStream;
            z = false;
        } else {
            z = true;
            xVar = new x(inputStream, this.b);
        }
        sh.d dVarC = sh.d.c(xVar);
        try {
            return this.a.f(new sh.i(dVarC), i, i2, hVar, new a(xVar, dVarC));
        } finally {
            dVarC.release();
            if (z) {
                xVar.release();
            }
        }
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, xg.h hVar) {
        return this.a.p(inputStream);
    }
}
