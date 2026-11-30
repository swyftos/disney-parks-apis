package j6;

import android.content.Context;
import android.net.Uri;
import h6.q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k implements f {
    private final Context a;
    private final List<x> b = new ArrayList();
    private final f c;
    private f d;
    private f e;
    private f f;
    private f g;
    private f h;
    private f i;
    private f j;
    private f k;

    public static final class a implements f.a {
        private final Context a;
        private final f.a b;
        private x c;

        public a(Context context) {
            this(context, new l.b());
        }

        @Override // j6.f.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createDataSource() {
            k kVar = new k(this.a, this.b.createDataSource());
            x xVar = this.c;
            if (xVar != null) {
                kVar.a(xVar);
            }
            return kVar;
        }

        public a(Context context, f.a aVar) {
            this.a = context.getApplicationContext();
            this.b = (f.a) com.google.common.base.s.s(aVar);
        }
    }

    public k(Context context, f fVar) {
        this.a = context.getApplicationContext();
        this.c = (f) com.google.common.base.s.s(fVar);
    }

    private void d(f fVar) {
        for (int i = 0; i < this.b.size(); i++) {
            fVar.a(this.b.get(i));
        }
    }

    private f f() {
        if (this.e == null) {
            j6.a aVar = new j6.a(this.a);
            this.e = aVar;
            d(aVar);
        }
        return this.e;
    }

    private f g() {
        if (this.f == null) {
            d dVar = new d(this.a);
            this.f = dVar;
            d(dVar);
        }
        return this.f;
    }

    private f h() {
        if (this.i == null) {
            e eVar = new e();
            this.i = eVar;
            d(eVar);
        }
        return this.i;
    }

    private f i() {
        if (this.d == null) {
            o oVar = new o();
            this.d = oVar;
            d(oVar);
        }
        return this.d;
    }

    private f j() {
        if (this.j == null) {
            v vVar = new v(this.a);
            this.j = vVar;
            d(vVar);
        }
        return this.j;
    }

    private f k() {
        if (this.g == null) {
            try {
                f fVar = (f) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.g = fVar;
                d(fVar);
            } catch (ClassNotFoundException unused) {
                h6.t.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.g == null) {
                this.g = this.c;
            }
        }
        return this.g;
    }

    private f l() {
        if (this.h == null) {
            y yVar = new y();
            this.h = yVar;
            d(yVar);
        }
        return this.h;
    }

    private void m(f fVar, x xVar) {
        if (fVar != null) {
            fVar.a(xVar);
        }
    }

    @Override // j6.f
    public void a(x xVar) {
        com.google.common.base.s.s(xVar);
        this.c.a(xVar);
        this.b.add(xVar);
        m(this.d, xVar);
        m(this.e, xVar);
        m(this.f, xVar);
        m(this.g, xVar);
        m(this.h, xVar);
        m(this.i, xVar);
        m(this.j, xVar);
    }

    @Override // j6.f
    public long b(j jVar) throws IOException {
        com.google.common.base.s.y(this.k == null);
        String scheme = jVar.a.getScheme();
        if (q0.M0(jVar.a)) {
            String path = jVar.a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.k = i();
            } else {
                this.k = f();
            }
        } else if ("asset".equals(scheme)) {
            this.k = f();
        } else if ("content".equals(scheme)) {
            this.k = g();
        } else if ("rtmp".equals(scheme)) {
            this.k = k();
        } else if ("udp".equals(scheme)) {
            this.k = l();
        } else if ("data".equals(scheme)) {
            this.k = h();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.k = j();
        } else {
            this.k = this.c;
        }
        return this.k.b(jVar);
    }

    @Override // j6.f
    public void close() throws IOException {
        f fVar = this.k;
        if (fVar != null) {
            try {
                fVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // j6.f
    public Map<String, List<String>> getResponseHeaders() {
        f fVar = this.k;
        return fVar == null ? Collections.EMPTY_MAP : fVar.getResponseHeaders();
    }

    @Override // j6.f
    public Uri getUri() {
        f fVar = this.k;
        if (fVar == null) {
            return null;
        }
        return fVar.getUri();
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return ((f) com.google.common.base.s.s(this.k)).read(bArr, i, i2);
    }
}
