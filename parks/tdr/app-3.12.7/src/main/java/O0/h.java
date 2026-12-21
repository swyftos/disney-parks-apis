package O0;

import M0.C1466a;
import M0.G;
import android.content.Context;
import android.net.Uri;
import androidx.media3.datasource.AssetDataSource;
import androidx.media3.datasource.ContentDataSource;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.RawResourceDataSource;
import androidx.media3.datasource.UdpDataSource;
import com.disney.id.android.Guest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DefaultDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<o> f9398b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f9399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f9400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f9401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f9402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f9403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f9404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f9405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f9406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d f9407k;

    /* JADX INFO: compiled from: DefaultDataSource.java */
    public static final class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f9408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f9409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f9410c;

        public a(Context context) {
            this(context, new i.b());
        }

        @Override // O0.d.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h a() {
            h hVar = new h(this.f9408a, this.f9409b.a());
            o oVar = this.f9410c;
            if (oVar != null) {
                hVar.h(oVar);
            }
            return hVar;
        }

        public a(Context context, d.a aVar) {
            this.f9408a = context.getApplicationContext();
            this.f9409b = aVar;
        }
    }

    public h(Context context, d dVar) {
        this.f9397a = context.getApplicationContext();
        this.f9399c = (d) C1466a.e(dVar);
    }

    private void p(d dVar) {
        for (int i10 = 0; i10 < this.f9398b.size(); i10++) {
            dVar.h(this.f9398b.get(i10));
        }
    }

    private d q() {
        if (this.f9401e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f9397a);
            this.f9401e = assetDataSource;
            p(assetDataSource);
        }
        return this.f9401e;
    }

    private d r() {
        if (this.f9402f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f9397a);
            this.f9402f = contentDataSource;
            p(contentDataSource);
        }
        return this.f9402f;
    }

    private d s() {
        if (this.f9405i == null) {
            c cVar = new c();
            this.f9405i = cVar;
            p(cVar);
        }
        return this.f9405i;
    }

    private d t() {
        if (this.f9400d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f9400d = fileDataSource;
            p(fileDataSource);
        }
        return this.f9400d;
    }

    private d u() {
        if (this.f9406j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f9397a);
            this.f9406j = rawResourceDataSource;
            p(rawResourceDataSource);
        }
        return this.f9406j;
    }

    private d v() {
        if (this.f9403g == null) {
            try {
                d dVar = (d) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f9403g = dVar;
                p(dVar);
            } catch (ClassNotFoundException unused) {
                M0.m.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f9403g == null) {
                this.f9403g = this.f9399c;
            }
        }
        return this.f9403g;
    }

    private d w() {
        if (this.f9404h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f9404h = udpDataSource;
            p(udpDataSource);
        }
        return this.f9404h;
    }

    private void x(d dVar, o oVar) {
        if (dVar != null) {
            dVar.h(oVar);
        }
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws IOException {
        return ((d) C1466a.e(this.f9407k)).c(bArr, i10, i11);
    }

    @Override // O0.d
    public void close() throws IOException {
        d dVar = this.f9407k;
        if (dVar != null) {
            try {
                dVar.close();
            } finally {
                this.f9407k = null;
            }
        }
    }

    @Override // O0.d
    public Map<String, List<String>> e() {
        d dVar = this.f9407k;
        return dVar == null ? Collections.EMPTY_MAP : dVar.e();
    }

    @Override // O0.d
    public Uri getUri() {
        d dVar = this.f9407k;
        if (dVar == null) {
            return null;
        }
        return dVar.getUri();
    }

    @Override // O0.d
    public void h(o oVar) {
        C1466a.e(oVar);
        this.f9399c.h(oVar);
        this.f9398b.add(oVar);
        x(this.f9400d, oVar);
        x(this.f9401e, oVar);
        x(this.f9402f, oVar);
        x(this.f9403g, oVar);
        x(this.f9404h, oVar);
        x(this.f9405i, oVar);
        x(this.f9406j, oVar);
    }

    @Override // O0.d
    public long i(g gVar) throws IOException {
        C1466a.g(this.f9407k == null);
        String scheme = gVar.f9376a.getScheme();
        if (G.F0(gVar.f9376a)) {
            String path = gVar.f9376a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f9407k = t();
            } else {
                this.f9407k = q();
            }
        } else if ("asset".equals(scheme)) {
            this.f9407k = q();
        } else if ("content".equals(scheme)) {
            this.f9407k = r();
        } else if ("rtmp".equals(scheme)) {
            this.f9407k = v();
        } else if ("udp".equals(scheme)) {
            this.f9407k = w();
        } else if (Guest.DATA.equals(scheme)) {
            this.f9407k = s();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f9407k = u();
        } else {
            this.f9407k = this.f9399c;
        }
        return this.f9407k.i(gVar);
    }
}
