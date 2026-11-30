package c6;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d0> f10918b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f10919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f10920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f10921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f10922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f10923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f10924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f10925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f10926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f10927k;

    public static final class a implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g.a f10929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d0 f10930c;

        public a(Context context) {
            this(context, new n.b());
        }

        @Override // c6.g.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createDataSource() {
            l lVar = new l(this.f10928a, this.f10929b.createDataSource());
            d0 d0Var = this.f10930c;
            if (d0Var != null) {
                lVar.addTransferListener(d0Var);
            }
            return lVar;
        }

        public a(Context context, g.a aVar) {
            this.f10928a = context.getApplicationContext();
            this.f10929b = (g.a) com.google.common.base.p.s(aVar);
        }
    }

    public l(Context context, g gVar) {
        this.f10917a = context.getApplicationContext();
        this.f10919c = (g) com.google.common.base.p.s(gVar);
    }

    private void k(g gVar) {
        for (int i6 = 0; i6 < this.f10918b.size(); i6++) {
            gVar.addTransferListener(this.f10918b.get(i6));
        }
    }

    private g q() {
        if (this.f10921e == null) {
            c6.a aVar = new c6.a(this.f10917a);
            this.f10921e = aVar;
            k(aVar);
        }
        return this.f10921e;
    }

    private g r() {
        if (this.f10922f == null) {
            d dVar = new d(this.f10917a);
            this.f10922f = dVar;
            k(dVar);
        }
        return this.f10922f;
    }

    private g s() {
        if (this.f10925i == null) {
            e eVar = new e();
            this.f10925i = eVar;
            k(eVar);
        }
        return this.f10925i;
    }

    private g t() {
        if (this.f10920d == null) {
            q qVar = new q();
            this.f10920d = qVar;
            k(qVar);
        }
        return this.f10920d;
    }

    private g u() {
        if (this.f10926j == null) {
            a0 a0Var = new a0(this.f10917a);
            this.f10926j = a0Var;
            k(a0Var);
        }
        return this.f10926j;
    }

    private g v() {
        if (this.f10923g == null) {
            try {
                g gVar = (g) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f10923g = gVar;
                k(gVar);
            } catch (ClassNotFoundException unused) {
                z5.v.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e7) {
                throw new RuntimeException("Error instantiating RTMP extension", e7);
            }
            if (this.f10923g == null) {
                this.f10923g = this.f10919c;
            }
        }
        return this.f10923g;
    }

    private g w() {
        if (this.f10924h == null) {
            e0 e0Var = new e0();
            this.f10924h = e0Var;
            k(e0Var);
        }
        return this.f10924h;
    }

    private void x(g gVar, d0 d0Var) {
        if (gVar != null) {
            gVar.addTransferListener(d0Var);
        }
    }

    @Override // c6.g
    public void addTransferListener(d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        this.f10919c.addTransferListener(d0Var);
        this.f10918b.add(d0Var);
        x(this.f10920d, d0Var);
        x(this.f10921e, d0Var);
        x(this.f10922f, d0Var);
        x(this.f10923g, d0Var);
        x(this.f10924h, d0Var);
        x(this.f10925i, d0Var);
        x(this.f10926j, d0Var);
    }

    @Override // c6.g
    public void close() throws IOException {
        g gVar = this.f10927k;
        if (gVar != null) {
            try {
                gVar.close();
            } finally {
                this.f10927k = null;
            }
        }
    }

    @Override // c6.g
    public Map<String, List<String>> getResponseHeaders() {
        g gVar = this.f10927k;
        return gVar == null ? Collections.EMPTY_MAP : gVar.getResponseHeaders();
    }

    @Override // c6.g
    public Uri getUri() {
        g gVar = this.f10927k;
        if (gVar == null) {
            return null;
        }
        return gVar.getUri();
    }

    @Override // c6.g
    public long open(k kVar) throws IOException {
        com.google.common.base.p.y(this.f10927k == null);
        String scheme = kVar.f10896a.getScheme();
        if (t0.M0(kVar.f10896a)) {
            String path = kVar.f10896a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f10927k = t();
            } else {
                this.f10927k = q();
            }
        } else if ("asset".equals(scheme)) {
            this.f10927k = q();
        } else if ("content".equals(scheme)) {
            this.f10927k = r();
        } else if ("rtmp".equals(scheme)) {
            this.f10927k = v();
        } else if ("udp".equals(scheme)) {
            this.f10927k = w();
        } else if ("data".equals(scheme)) {
            this.f10927k = s();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f10927k = u();
        } else {
            this.f10927k = this.f10919c;
        }
        return this.f10927k.open(kVar);
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        return ((g) com.google.common.base.p.s(this.f10927k)).read(bArr, i6, i7);
    }
}
