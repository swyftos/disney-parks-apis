package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import com.google.common.collect.j0;
import com.google.common.collect.k0;
import com.google.common.collect.l0;
import com.google.common.collect.r0;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        private final Handler a = t0.z();
        private final long b;
        private boolean c;

        public b(long j) {
            this.b = j;
        }

        public void a() {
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
        private final Handler a = t0.z();

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public void e(List<String> list) throws x5.w {
            j.this.M0(list);
            if (u.e(list)) {
                g(list);
            } else {
                f(list);
            }
        }

        private void f(List<String> list) {
            j.this.h.d(Integer.parseInt((String) com.google.common.base.p.s(u.k(list).c.d("CSeq"))));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private void g(List<String> list) throws x5.w {
            j0<b0> j0VarW;
            y yVarL = u.l(list);
            int i = Integer.parseInt((String) com.google.common.base.p.s(yVarL.b.d("CSeq")));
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
                                j0VarW = strD2 == null ? j0.w() : b0.a(strD2, j.this.i);
                            } catch (x5.w unused) {
                                j0VarW = j0.w();
                            }
                            k(new w(yVarL.a, zVarD, j0VarW));
                            return;
                        case 10:
                            String strD3 = yVarL.b.d("Session");
                            String strD4 = yVarL.b.d("Transport");
                            if (strD3 == null || strD4 == null) {
                                throw x5.w.c("Missing mandatory session or transport header", (Throwable) null);
                            }
                            l(new a0(yVarL.a, u.m(strD3), strD4));
                            return;
                        default:
                            throw new IllegalStateException();
                    }
                }
                if (i3 == 401) {
                    if (j.this.k == null || j.this.r) {
                        j.this.A0(new RtspMediaSource.c(u.t(i2) + " " + yVarL.a));
                        return;
                    }
                    j0<String> j0VarE = yVarL.b.e("WWW-Authenticate");
                    if (j0VarE.isEmpty()) {
                        throw x5.w.c("Missing WWW-Authenticate header in a 401 response.", (Throwable) null);
                    }
                    for (int i4 = 0; i4 < j0VarE.size(); i4++) {
                        j.this.o = u.o((String) j0VarE.get(i4));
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
                    j.this.A0((i2 != 10 || ((String) com.google.common.base.p.s(xVar.c.d("Transport"))).contains("TCP")) ? new RtspMediaSource.c(str) : new RtspMediaSource.d(str));
                    return;
                }
                if (i3 != 301 && i3 != 302) {
                    j.this.A0(new RtspMediaSource.c(u.t(i2) + " " + yVarL.a));
                    return;
                }
                if (j.this.p != -1) {
                    j.this.p = 0;
                }
                String strD5 = yVarL.b.d("Location");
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
            } catch (x5.w | IllegalArgumentException e) {
                j.this.A0(new RtspMediaSource.c((Throwable) e));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private void h(l lVar) {
            z zVarD = z.c;
            String str = (String) lVar.c.a.get("range");
            if (str != null) {
                try {
                    zVarD = z.d(str);
                } catch (x5.w e) {
                    j.this.a.a("SDP format error.", e);
                    return;
                }
            }
            j0<r> j0VarY0 = j.y0(lVar, j.this.i);
            if (j0VarY0.isEmpty()) {
                j.this.a.a("No playable track.", null);
            } else {
                j.this.a.c(zVarD, j0VarY0);
                j.this.q = true;
            }
        }

        private void i(v vVar) {
            if (j.this.n != null) {
                return;
            }
            if (j.g1(vVar.b)) {
                j.this.h.c(j.this.i, j.this.l);
            } else {
                j.this.a.a("DESCRIBE not supported.", null);
            }
        }

        private void j() {
            com.google.common.base.p.y(j.this.p == 2);
            j.this.p = 1;
            j.this.s = false;
            if (j.this.t != -9223372036854775807L) {
                j jVar = j.this;
                jVar.m1(t0.F1(jVar.t));
            }
        }

        private void k(w wVar) {
            boolean z = true;
            if (j.this.p != 1 && j.this.p != 2) {
                z = false;
            }
            com.google.common.base.p.y(z);
            j.this.p = 2;
            if (j.this.n == null) {
                j jVar = j.this;
                jVar.n = jVar.new b(jVar.m / 2);
                j.this.n.a();
            }
            j.this.t = -9223372036854775807L;
            j.this.b.d(t0.U0(wVar.b.a), wVar.c);
        }

        private void l(a0 a0Var) {
            com.google.common.base.p.y(j.this.p != -1);
            j.this.p = 1;
            j.this.l = a0Var.b.a;
            j.this.m = a0Var.b.b;
            j.this.z0();
        }

        @Override // androidx.media3.exoplayer.rtsp.s.d
        public void b(final List<String> list) {
            this.a.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.k
                /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
                @Override // java.lang.Runnable
                public final void run() throws x5.w {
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
                com.google.common.base.p.s(j.this.k);
                try {
                    bVar.b("Authorization", j.this.o.a(j.this.k, uri, i));
                } catch (x5.w e) {
                    j.this.A0(new RtspMediaSource.c((Throwable) e));
                }
            }
            bVar.d(map);
            return new x(uri, i, bVar.e(), "");
        }

        private void h(x xVar) {
            int i = Integer.parseInt((String) com.google.common.base.p.s(xVar.c.d("CSeq")));
            com.google.common.base.p.y(j.this.g.get(i) == null);
            j.this.g.append(i, xVar);
            List<String> listQ = u.q(xVar);
            j.this.M0(listQ);
            j.this.j.l(listQ);
            this.b = xVar;
        }

        private void i(y yVar) {
            List<String> listR = u.r(yVar);
            j.this.M0(listR);
            j.this.j.l(listR);
        }

        public void b() {
            com.google.common.base.p.s(this.b);
            k0<String, String> k0VarB = this.b.c.b();
            HashMap map = new HashMap();
            for (String str : k0VarB.keySet()) {
                if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                    map.put(str, (String) r0.h(k0VarB.get(str)));
                }
            }
            h(a(this.b.b, j.this.l, map, this.b.a));
        }

        public void c(Uri uri, String str) {
            h(a(2, str, l0.o("Accept", "application/sdp"), uri));
        }

        public void d(int i) {
            i(new y(405, new m.b(j.this.c, j.this.l, i).e()));
            this.a = Math.max(this.a, i + 1);
        }

        public void e(Uri uri, String str) {
            h(a(4, str, l0.n(), uri));
        }

        public void f(Uri uri, String str) {
            com.google.common.base.p.y(j.this.p == 2);
            h(a(5, str, l0.n(), uri));
            j.this.s = true;
        }

        public void g(Uri uri, long j, String str) {
            boolean z = true;
            if (j.this.p != 1 && j.this.p != 2) {
                z = false;
            }
            com.google.common.base.p.y(z);
            h(a(6, str, l0.o("Range", z.b(j)), uri));
        }

        public void j(Uri uri, String str, String str2) {
            j.this.p = 0;
            h(a(10, str2, l0.o("Transport", str), uri));
        }

        public void k(Uri uri, String str) {
            if (j.this.p == -1 || j.this.p == 0) {
                return;
            }
            j.this.p = 0;
            h(a(12, str, l0.n(), uri));
        }
    }

    public interface e {
        void b();

        void d(long j, j0<b0> j0Var);

        void e(RtspMediaSource.c cVar);
    }

    public interface f {
        void a(String str, Throwable th2);

        void c(z zVar, j0<r> j0Var);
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
    public void A0(Throwable th2) {
        RtspMediaSource.c cVar = th2 instanceof RtspMediaSource.c ? (RtspMediaSource.c) th2 : new RtspMediaSource.c(th2);
        if (this.q) {
            this.b.e(cVar);
        } else {
            this.a.a(com.google.common.base.v.e(th2.getMessage()), th2);
        }
    }

    private Socket J0(Uri uri) throws IOException {
        com.google.common.base.p.d(uri.getHost() != null);
        return this.d.createSocket((String) com.google.common.base.p.s(uri.getHost()), uri.getPort() > 0 ? uri.getPort() : 554);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(List<String> list) {
        if (this.e) {
            z5.v.b("RtspClient", com.google.common.base.i.i("\n").e(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g1(List<Integer> list) {
        return list.isEmpty() || list.contains(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j0<r> y0(l lVar, Uri uri) {
        j0.a aVar = new j0.a();
        for (int i = 0; i < lVar.c.b.size(); i++) {
            androidx.media3.exoplayer.rtsp.a aVar2 = (androidx.media3.exoplayer.rtsp.a) lVar.c.b.get(i);
            if (h.c(aVar2)) {
                aVar.i(new r(lVar.a, aVar2, uri));
            }
        }
        return aVar.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        n.e eVarPollFirst = this.f.pollFirst();
        if (eVarPollFirst == null) {
            this.b.b();
        } else {
            this.h.j(eVarPollFirst.c(), eVarPollFirst.d(), this.l);
        }
    }

    public int K0() {
        return this.p;
    }

    public void T0(int i, s.b bVar) {
        this.j.k(i, bVar);
    }

    public void V0() {
        try {
            close();
            s sVar = new s(new c());
            this.j = sVar;
            sVar.i(J0(this.i));
            this.l = null;
            this.r = false;
            this.o = null;
        } catch (IOException e2) {
            this.b.e(new RtspMediaSource.c(e2));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.n;
        if (bVar != null) {
            bVar.close();
            this.n = null;
            this.h.k(this.i, (String) com.google.common.base.p.s(this.l));
        }
        this.j.close();
    }

    public void f1(long j) {
        if (this.p == 2 && !this.s) {
            this.h.f(this.i, (String) com.google.common.base.p.s(this.l));
        }
        this.t = j;
    }

    public void i1(List<n.e> list) {
        this.f.addAll(list);
        z0();
    }

    public void j1() {
        this.p = 1;
    }

    public void k1() throws IOException {
        try {
            this.j.i(J0(this.i));
            this.h.e(this.i, this.l);
        } catch (IOException e2) {
            t0.m(this.j);
            throw e2;
        }
    }

    public void m1(long j) {
        this.h.g(this.i, j, (String) com.google.common.base.p.s(this.l));
    }
}
