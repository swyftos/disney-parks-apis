package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import b7.e1;
import b7.m0;
import h6.q0;
import java.io.IOException;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class RtspMediaSource extends b7.a {
    private final androidx.media3.exoplayer.rtsp.b.a h;
    private final String i;
    private final Uri j;
    private final SocketFactory k;
    private final boolean l;
    private boolean n;
    private boolean o;
    private e6.r q;
    private long m = -9223372036854775807L;
    private boolean p = true;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int h = 0;
        private long c = 8000;
        private String d = "AndroidXMedia3/1.9.2";
        private SocketFactory e = SocketFactory.getDefault();
        private boolean f;
        private boolean g;

        private boolean l(e6.r rVar) {
            if (this.f) {
                return true;
            }
            String scheme = ((e6.r.h) com.google.common.base.s.s(rVar.b)).a.getScheme();
            return scheme != null && com.google.common.base.c.a("rtspt", scheme);
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public RtspMediaSource g(e6.r rVar) {
            com.google.common.base.s.s(rVar.b);
            return new RtspMediaSource(rVar, l(rVar) ? new f0(this.c) : new h0(this.c), this.d, this.e, this.g);
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory e(q6.w wVar) {
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory f(f7.k kVar) {
            return this;
        }
    }

    class a implements n.d {
        a() {
        }

        @Override // androidx.media3.exoplayer.rtsp.n.d
        public void a() {
            RtspMediaSource.this.n = false;
            RtspMediaSource.this.I();
        }

        @Override // androidx.media3.exoplayer.rtsp.n.d
        public void b(z zVar) {
            RtspMediaSource.this.m = q0.U0(zVar.a());
            RtspMediaSource.this.n = !zVar.c();
            RtspMediaSource.this.o = zVar.c();
            RtspMediaSource.this.p = false;
            RtspMediaSource.this.I();
        }
    }

    class b extends b7.w {
        b(e6.d0 d0Var) {
            super(d0Var);
        }

        @Override // b7.w, e6.d0
        public e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
            super.g(i, bVar, z);
            bVar.f = true;
            return bVar;
        }

        @Override // b7.w, e6.d0
        public e6.d0.c o(int i, e6.d0.c cVar, long j) {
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
        e6.s.a("media3.exoplayer.rtsp");
    }

    RtspMediaSource(e6.r rVar, androidx.media3.exoplayer.rtsp.b.a aVar, String str, SocketFactory socketFactory, boolean z) {
        this.q = rVar;
        this.h = aVar;
        this.i = str;
        this.j = H(((e6.r.h) com.google.common.base.s.s(rVar.b)).a);
        this.k = socketFactory;
        this.l = z;
    }

    private static Uri H(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme == null || !com.google.common.base.c.a("rtspt", scheme)) {
            return uri;
        }
        return Uri.parse("rtsp" + uri.toString().substring(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        e6.d0 e1Var = new e1(this.m, this.n, false, this.o, null, getMediaItem());
        if (this.p) {
            e1Var = new b(e1Var);
        }
        A(e1Var);
    }

    @Override // b7.a
    protected void B() {
    }

    @Override // b7.d0
    public synchronized void c(e6.r rVar) {
        this.q = rVar;
    }

    @Override // b7.d0
    public synchronized e6.r getMediaItem() {
        return this.q;
    }

    @Override // b7.d0
    public void h(b7.c0 c0Var) {
        ((n) c0Var).N();
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // b7.d0
    public b7.c0 o(b7.d0.b bVar, f7.b bVar2, long j) {
        return new n(bVar2, this.h, this.j, new a(), this.i, this.k, this.l);
    }

    @Override // b7.a
    protected void z(j6.x xVar) {
        I();
    }
}
