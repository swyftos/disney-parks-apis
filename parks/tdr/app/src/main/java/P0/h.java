package P0;

import N0.C0574a;
import N0.G;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<o> f3657b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f3658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f3659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f3660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f3661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f3662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f3663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f3664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f3665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d f3666k;

    /* JADX INFO: compiled from: DefaultDataSource.java */
    public static final class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f3668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f3669c;

        public a(Context context) {
            this(context, new i.b());
        }

        @Override // P0.d.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h a() {
            h hVar = new h(this.f3667a, this.f3668b.a());
            o oVar = this.f3669c;
            if (oVar != null) {
                hVar.d(oVar);
            }
            return hVar;
        }

        public a(Context context, d.a aVar) {
            this.f3667a = context.getApplicationContext();
            this.f3668b = aVar;
        }
    }

    public h(Context context, d dVar) {
        this.f3656a = context.getApplicationContext();
        this.f3658c = (d) C0574a.e(dVar);
    }

    private void p(d dVar) {
        for (int i5 = 0; i5 < this.f3657b.size(); i5++) {
            dVar.d(this.f3657b.get(i5));
        }
    }

    private d q() {
        if (this.f3660e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f3656a);
            this.f3660e = assetDataSource;
            p(assetDataSource);
        }
        return this.f3660e;
    }

    private d r() {
        if (this.f3661f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f3656a);
            this.f3661f = contentDataSource;
            p(contentDataSource);
        }
        return this.f3661f;
    }

    private d s() {
        if (this.f3664i == null) {
            c cVar = new c();
            this.f3664i = cVar;
            p(cVar);
        }
        return this.f3664i;
    }

    private d t() {
        if (this.f3659d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f3659d = fileDataSource;
            p(fileDataSource);
        }
        return this.f3659d;
    }

    private d u() {
        if (this.f3665j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f3656a);
            this.f3665j = rawResourceDataSource;
            p(rawResourceDataSource);
        }
        return this.f3665j;
    }

    private d v() {
        if (this.f3662g == null) {
            try {
                d dVar = (d) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f3662g = dVar;
                p(dVar);
            } catch (ClassNotFoundException unused) {
                N0.m.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e5) {
                throw new RuntimeException("Error instantiating RTMP extension", e5);
            }
            if (this.f3662g == null) {
                this.f3662g = this.f3658c;
            }
        }
        return this.f3662g;
    }

    private d w() {
        if (this.f3663h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f3663h = udpDataSource;
            p(udpDataSource);
        }
        return this.f3663h;
    }

    private void x(d dVar, o oVar) {
        if (dVar != null) {
            dVar.d(oVar);
        }
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws IOException {
        return ((d) C0574a.e(this.f3666k)).c(bArr, i5, i6);
    }

    @Override // P0.d
    public void close() throws IOException {
        d dVar = this.f3666k;
        if (dVar != null) {
            try {
                dVar.close();
            } finally {
                this.f3666k = null;
            }
        }
    }

    @Override // P0.d
    public void d(o oVar) {
        C0574a.e(oVar);
        this.f3658c.d(oVar);
        this.f3657b.add(oVar);
        x(this.f3659d, oVar);
        x(this.f3660e, oVar);
        x(this.f3661f, oVar);
        x(this.f3662g, oVar);
        x(this.f3663h, oVar);
        x(this.f3664i, oVar);
        x(this.f3665j, oVar);
    }

    @Override // P0.d
    public Map<String, List<String>> f() {
        d dVar = this.f3666k;
        return dVar == null ? Collections.EMPTY_MAP : dVar.f();
    }

    @Override // P0.d
    public Uri getUri() {
        d dVar = this.f3666k;
        if (dVar == null) {
            return null;
        }
        return dVar.getUri();
    }

    @Override // P0.d
    public long h(g gVar) throws IOException {
        C0574a.g(this.f3666k == null);
        String scheme = gVar.f3635a.getScheme();
        if (G.F0(gVar.f3635a)) {
            String path = gVar.f3635a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f3666k = t();
            } else {
                this.f3666k = q();
            }
        } else if ("asset".equals(scheme)) {
            this.f3666k = q();
        } else if ("content".equals(scheme)) {
            this.f3666k = r();
        } else if ("rtmp".equals(scheme)) {
            this.f3666k = v();
        } else if ("udp".equals(scheme)) {
            this.f3666k = w();
        } else if (Guest.DATA.equals(scheme)) {
            this.f3666k = s();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f3666k = u();
        } else {
            this.f3666k = this.f3658c;
        }
        return this.f3666k.h(gVar);
    }
}
