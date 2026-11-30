package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import java.io.IOException;
import javax.net.SocketFactory;
import z5.t0;
import z6.e1;
import z6.m0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class RtspMediaSource extends z6.a {
    private final androidx.media3.exoplayer.rtsp.b.a h;
    private final String i;
    private final Uri j;
    private final SocketFactory k;
    private final boolean l;
    private boolean n;
    private boolean o;
    private x5.r q;
    private long m = -9223372036854775807L;
    private boolean p = true;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int h = 0;
        private long c = 8000;
        private String d = "AndroidXMedia3/1.9.2";
        private SocketFactory e = SocketFactory.getDefault();
        private boolean f;
        private boolean g;

        private boolean m(x5.r rVar) {
            if (this.f) {
                return true;
            }
            String scheme = ((x5.r.h) com.google.common.base.p.s(rVar.b)).a.getScheme();
            return scheme != null && com.google.common.base.c.a("rtspt", scheme);
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public RtspMediaSource g(x5.r rVar) {
            com.google.common.base.p.s(rVar.b);
            return new RtspMediaSource(rVar, m(rVar) ? new f0(this.c) : new h0(this.c), this.d, this.e, this.g);
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory d(l6.w wVar) {
            return this;
        }

        public Factory k(boolean z) {
            this.f = z;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory e(androidx.media3.exoplayer.upstream.k kVar) {
            return this;
        }
    }

    class a implements n.d {
        a() {
        }

        @Override // androidx.media3.exoplayer.rtsp.n.d
        public void a() {
            RtspMediaSource.this.n = false;
            RtspMediaSource.this.M();
        }

        @Override // androidx.media3.exoplayer.rtsp.n.d
        public void b(z zVar) {
            RtspMediaSource.this.m = t0.U0(zVar.a());
            RtspMediaSource.this.n = !zVar.c();
            RtspMediaSource.this.o = zVar.c();
            RtspMediaSource.this.p = false;
            RtspMediaSource.this.M();
        }
    }

    class b extends z6.w {
        b(x5.d0 d0Var) {
            super(d0Var);
        }

        @Override // z6.w
        public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
            super.g(i, bVar, z);
            bVar.f = true;
            return bVar;
        }

        @Override // z6.w
        public x5.d0.c o(int i, x5.d0.c cVar, long j) {
            super.o(i, cVar, j);
            cVar.k = true;
            return cVar;
        }
    }

    public static class c extends IOException {
        public c(String str) {
            super(str);
        }

        public c(Throwable th2) {
            super(th2);
        }

        public c(String str, Throwable th2) {
            super(str, th2);
        }
    }

    public static final class d extends c {
        public d(String str) {
            super(str);
        }
    }

    static {
        x5.s.a("media3.exoplayer.rtsp");
    }

    RtspMediaSource(x5.r rVar, androidx.media3.exoplayer.rtsp.b.a aVar, String str, SocketFactory socketFactory, boolean z) {
        this.q = rVar;
        this.h = aVar;
        this.i = str;
        this.j = L(((x5.r.h) com.google.common.base.p.s(rVar.b)).a);
        this.k = socketFactory;
        this.l = z;
    }

    private static Uri L(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme == null || !com.google.common.base.c.a("rtspt", scheme)) {
            return uri;
        }
        return Uri.parse("rtsp" + uri.toString().substring(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        x5.d0 e1Var = new e1(this.m, this.n, false, this.o, null, a());
        if (this.p) {
            e1Var = new b(e1Var);
        }
        E(e1Var);
    }

    @Override // z6.a
    protected void D(c6.d0 d0Var) {
        M();
    }

    @Override // z6.a
    protected void F() {
    }

    @Override // z6.d0
    public synchronized x5.r a() {
        return this.q;
    }

    @Override // z6.d0
    public void b(z6.c0 c0Var) {
        ((n) c0Var).Y();
    }

    @Override // z6.d0
    public z6.c0 c(z6.d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        return new n(bVar2, this.h, this.j, new a(), this.i, this.k, this.l);
    }

    @Override // z6.d0
    public synchronized void d(x5.r rVar) {
        this.q = rVar;
    }

    @Override // z6.d0
    public void g() {
    }
}
