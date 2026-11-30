package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.a1;
import com.google.common.collect.k1;
import com.google.common.collect.y0;
import com.google.common.collect.z0;
import h6.q0;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes13.dex */
final class j implements Closeable {
    private final f a;
    private final e b;
    private final String c;
    private final SocketFactory d;
    private final boolean e;
    private Uri i;
    private u.a k;
    private String l;
    private b n;
    private i o;
    private boolean q;
    private boolean r;
    private boolean s;
    private final ArrayDeque<n.e> f = new ArrayDeque<>();
    private final SparseArray<x> g = new SparseArray<>();
    private final d h = new d();
    private s j = new s(new c());
    private long m = 60000;
    private long t = -9223372036854775807L;
    private int p = -1;

    private final class b implements Runnable, Closeable {
        private final Handler a = q0.z();
        private final long b;
        private boolean c;

        public b(long j) {
            this.b = j;
        }

        public void b() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.postDelayed(this, this.b);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.c = false;
            this.a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.h.e(j.this.i, j.this.l);
            this.a.postDelayed(this, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements s.d {
        private final Handler a = q0.z();

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(List<String> list) {
            j.this.l1(list);
            if (u.e(list)) {
                g(list);
            } else {
                f(list);
            }
        }

        private void f(List<String> list) {
            j.this.h.d(Integer.parseInt((String) com.google.common.base.s.s(u.k(list).c.d("CSeq"))));
        }

        private void g(List<String> list) {
            y0<b0> y0VarX;
            y yVarL = u.l(list);
            int i = Integer.parseInt((String) com.google.common.base.s.s(yVarL.b.d("CSeq")));
            x xVar = (x) j.this.g.get(i);
            if (xVar == null) {
                return;
            }
            j.this.g.remove(i);
            int i2 = xVar.b;
            try {
                int i3 = yVarL.a;
                if (i3 == 200) {
                    switch (i2) {
                        case 1:
                        case 3:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                            return;
                        case 2:
                            h(new l(yVarL.b, i3, d0.b(yVarL.c)));
                            return;
                        case 4:
                            i(new v(i3, u.j(yVarL.b.d("Public"))));
                            return;
                        case 5:
                            j();
                            return;
                        case 6:
                            String strD = yVarL.b.d("Range");
                            z zVarD = strD == null ? z.c : z.d(strD);
                            try {
                                String strD2 = yVarL.b.d("RTP-Info");
                                y0VarX = strD2 == null ? y0.x() : b0.a(strD2, j.this.i);
                            } catch (e6.w unused) {
                                y0VarX = y0.x();
                            }
                            k(new w(yVarL.a, zVarD, y0VarX));
                            return;
                        case 10:
                            String strD3 = yVarL.b.d("Session");
                            String strD4 = yVarL.b.d("Transport");
                            if (strD3 == null || strD4 == null) {
                                throw e6.w.c("Missing mandatory session or transport header", null);
                            }
                            l(new a0(yVarL.a, u.m(strD3), strD4));
                            return;
                        default:
                            throw new IllegalStateException();
                    }
                }
                if (i3 == 401) {
                    if (j.this.k == null || j.this.r) {
                        j.this.h1(new RtspMediaSource.c(u.t(i2) + " " + yVarL.a));
                        return;
                    }
                    y0<String> y0VarE = yVarL.b.e("WWW-Authenticate");
                    if (y0VarE.isEmpty()) {
                        throw e6.w.c("Missing WWW-Authenticate header in a 401 response.", null);
                    }
                    for (int i4 = 0; i4 < y0VarE.size(); i4++) {
                        j.this.o = u.o((String) y0VarE.get(i4));
                        if (j.this.o.a == 2) {
                            break;
                        }
                    }
                    j.this.h.b();
                    j.this.r = true;
                    return;
                }
                if (i3 == 461) {
                    String str = u.t(i2) + " " + yVarL.a;
                    j.this.h1((i2 != 10 || ((String) com.google.common.base.s.s(xVar.c.d("Transport"))).contains("TCP")) ? new RtspMediaSource.c(str) : new RtspMediaSource.d(str));
                    return;
                }
                if (i3 != 301 && i3 != 302) {
                    j.this.h1(new RtspMediaSource.c(u.t(i2) + " " + yVarL.a));
                    return;
                }
                if (j.this.p != -1) {
                    j.this.p = 0;
                }
                String strD5 = yVarL.b.d(com.disney.wdpro.analytics.f.ACTION_TRACK_LOCATION);
                if (strD5 == null) {
                    j.this.a.a("Redirection without new location.", null);
                    return;
                }
                j.this.i = Uri.parse(strD5);
                u.a aVarN = u.n(j.this.i);
                if (aVarN != null) {
                    j.this.k = aVarN;
                }
                j.this.h.c(j.this.i, j.this.l);
            } catch (e6.w | IllegalArgumentException e) {
                j.this.h1(new RtspMediaSource.c(e));
            }
        }

        private void h(l lVar) {
            z zVarD = z.c;
            String str = (String) lVar.c.a.get("range");
            if (str != null) {
                try {
                    zVarD = z.d(str);
                } catch (e6.w e) {
                    j.this.a.a("SDP format error.", e);
                    return;
                }
            }
            y0<r> y0VarS0 = j.S0(lVar, j.this.i);
            if (y0VarS0.isEmpty()) {
                j.this.a.a("No playable track.", null);
            } else {
                j.this.a.c(zVarD, y0VarS0);
                j.this.q = true;
            }
        }

        private void i(v vVar) {
            if (j.this.n != null) {
                return;
            }
            if (j.v1(vVar.b)) {
                j.this.h.c(j.this.i, j.this.l);
            } else {
                j.this.a.a("DESCRIBE not supported.", null);
            }
        }

        private void j() {
            com.google.common.base.s.y(j.this.p == 2);
            j.this.p = 1;
            j.this.s = false;
            if (j.this.t != -9223372036854775807L) {
                j jVar = j.this;
                jVar.K1(q0.A1(jVar.t));
            }
        }

        private void k(w wVar) {
            boolean z = true;
            if (j.this.p != 1 && j.this.p != 2) {
                z = false;
            }
            com.google.common.base.s.y(z);
            j.this.p = 2;
            if (j.this.n == null) {
                j jVar = j.this;
                jVar.n = jVar.new b(jVar.m / 2);
                j.this.n.b();
            }
            j.this.t = -9223372036854775807L;
            j.this.b.e(q0.U0(wVar.b.a), wVar.c);
        }

        private void l(a0 a0Var) {
            com.google.common.base.s.y(j.this.p != -1);
            j.this.p = 1;
            j.this.l = a0Var.b.a;
            j.this.m = a0Var.b.b;
            j.this.g1();
        }

        @Override // androidx.media3.exoplayer.rtsp.s.d
        public void b(final List<String> list) {
            this.a.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e(list);
                }
            });
        }
    }

    private final class d {
        private int a;
        private x b;

        private d() {
        }

        private x a(int i, String str, Map<String, String> map, Uri uri) {
            String str2 = j.this.c;
            int i2 = this.a;
            this.a = i2 + 1;
            m.b bVar = new m.b(str2, str, i2);
            if (j.this.o != null) {
                com.google.common.base.s.s(j.this.k);
                try {
                    bVar.b("Authorization", j.this.o.a(j.this.k, uri, i));
                } catch (e6.w e) {
                    j.this.h1(new RtspMediaSource.c(e));
                }
            }
            bVar.d(map);
            return new x(uri, i, bVar.e(), ResidentOffersDataFactory.EMPTY_STRING);
        }

        private void h(x xVar) {
            int i = Integer.parseInt((String) com.google.common.base.s.s(xVar.c.d("CSeq")));
            com.google.common.base.s.y(j.this.g.get(i) == null);
            j.this.g.append(i, xVar);
            List<String> listQ = u.q(xVar);
            j.this.l1(listQ);
            j.this.j.n(listQ);
            this.b = xVar;
        }

        private void i(y yVar) {
            List<String> listR = u.r(yVar);
            j.this.l1(listR);
            j.this.j.n(listR);
        }

        public void b() {
            com.google.common.base.s.s(this.b);
            z0<String, String> z0VarB = this.b.c.b();
            HashMap map = new HashMap();
            for (String str : z0VarB.keySet()) {
                if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                    map.put(str, (String) k1.i(z0VarB.get(str)));
                }
            }
            h(a(this.b.b, j.this.l, map, this.b.a));
        }

        public void c(Uri uri, String str) {
            h(a(2, str, a1.q("Accept", "application/sdp"), uri));
        }

        public void d(int i) {
            i(new y(405, new m.b(j.this.c, j.this.l, i).e()));
            this.a = Math.max(this.a, i + 1);
        }

        public void e(Uri uri, String str) {
            h(a(4, str, a1.p(), uri));
        }

        public void f(Uri uri, String str) {
            com.google.common.base.s.y(j.this.p == 2);
            h(a(5, str, a1.p(), uri));
            j.this.s = true;
        }

        public void g(Uri uri, long j, String str) {
            boolean z = true;
            if (j.this.p != 1 && j.this.p != 2) {
                z = false;
            }
            com.google.common.base.s.y(z);
            h(a(6, str, a1.q("Range", z.b(j)), uri));
        }

        public void j(Uri uri, String str, String str2) {
            j.this.p = 0;
            h(a(10, str2, a1.q("Transport", str), uri));
        }

        public void k(Uri uri, String str) {
            if (j.this.p == -1 || j.this.p == 0) {
                return;
            }
            j.this.p = 0;
            h(a(12, str, a1.p(), uri));
        }
    }

    public interface e {
        void b();

        void e(long j, y0<b0> y0Var);

        void g(RtspMediaSource.c cVar);
    }

    public interface f {
        void a(String str, Throwable th2);

        void c(z zVar, y0<r> y0Var);
    }

    public j(f fVar, e eVar, String str, Uri uri, SocketFactory socketFactory, boolean z) {
        this.a = fVar;
        this.b = eVar;
        this.c = str;
        this.d = socketFactory;
        this.e = z;
        this.i = u.p(uri);
        this.k = u.n(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static y0<r> S0(l lVar, Uri uri) {
        y0.a aVar = new y0.a();
        for (int i = 0; i < lVar.c.b.size(); i++) {
            androidx.media3.exoplayer.rtsp.a aVar2 = (androidx.media3.exoplayer.rtsp.a) lVar.c.b.get(i);
            if (h.c(aVar2)) {
                aVar.i(new r(lVar.a, aVar2, uri));
            }
        }
        return aVar.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1() {
        n.e eVarPollFirst = this.f.pollFirst();
        if (eVarPollFirst == null) {
            this.b.b();
        } else {
            this.h.j(eVarPollFirst.c(), eVarPollFirst.d(), this.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(Throwable th2) {
        RtspMediaSource.c cVar = th2 instanceof RtspMediaSource.c ? (RtspMediaSource.c) th2 : new RtspMediaSource.c(th2);
        if (this.q) {
            this.b.g(cVar);
        } else {
            this.a.a(com.google.common.base.y.e(th2.getMessage()), th2);
        }
    }

    private Socket j1(Uri uri) throws IOException {
        com.google.common.base.s.d(uri.getHost() != null);
        return this.d.createSocket((String) com.google.common.base.s.s(uri.getHost()), uri.getPort() > 0 ? uri.getPort() : 554);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1(List<String> list) {
        if (this.e) {
            h6.t.b("RtspClient", com.google.common.base.l.k("\n").f(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v1(List<Integer> list) {
        return list.isEmpty() || list.contains(2);
    }

    public void A1(List<n.e> list) {
        this.f.addAll(list);
        g1();
    }

    public void H1() {
        this.p = 1;
    }

    public void J1() throws IOException {
        try {
            this.j.l(j1(this.i));
            this.h.e(this.i, this.l);
        } catch (IOException e2) {
            q0.m(this.j);
            throw e2;
        }
    }

    public void K1(long j) {
        this.h.g(this.i, j, (String) com.google.common.base.s.s(this.l));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.n;
        if (bVar != null) {
            bVar.close();
            this.n = null;
            this.h.k(this.i, (String) com.google.common.base.s.s(this.l));
        }
        this.j.close();
    }

    public int k1() {
        return this.p;
    }

    public void m1(int i, s.b bVar) {
        this.j.m(i, bVar);
    }

    public void s1() {
        try {
            close();
            s sVar = new s(new c());
            this.j = sVar;
            sVar.l(j1(this.i));
            this.l = null;
            this.r = false;
            this.o = null;
        } catch (IOException e2) {
            this.b.g(new RtspMediaSource.c(e2));
        }
    }

    public void u1(long j) {
        if (this.p == 2 && !this.s) {
            this.h.f(this.i, (String) com.google.common.base.s.s(this.l));
        }
        this.t = j;
    }
}
