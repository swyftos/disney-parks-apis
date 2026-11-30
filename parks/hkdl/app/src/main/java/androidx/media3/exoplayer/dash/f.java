package androidx.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import e7.u0;
import f6.d0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import x5.h;
import x5.u;
import x5.w;
import z5.e0;
import z5.t0;
import z6.a1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements Handler.Callback {
    private final androidx.media3.exoplayer.upstream.b a;
    private final b b;
    private j6.c f;
    private long g;
    private boolean h;
    private boolean i;
    private boolean j;
    private final TreeMap<Long, Long> e = new TreeMap<>();
    private final Handler d = t0.A(this);
    private final p7.b c = new p7.b();

    private static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public interface b {
        void a(long j);

        void b();
    }

    public final class c implements u0 {
        private final a1 a;
        private final d0 b = new d0();
        private final n7.b c = new n7.b();
        private long d = -9223372036854775807L;

        c(androidx.media3.exoplayer.upstream.b bVar) {
            this.a = a1.m(bVar);
        }

        private n7.b h() {
            this.c.g();
            if (this.a.U(this.b, this.c, 0, false) != -4) {
                return null;
            }
            this.c.t();
            return this.c;
        }

        private void l(long j, long j2) {
            f.this.d.sendMessage(f.this.d.obtainMessage(1, new a(j, j2)));
        }

        private void m() {
            while (this.a.N(false)) {
                n7.b bVarH = h();
                if (bVarH != null) {
                    long j = ((e6.f) bVarH).f;
                    u uVarA = f.this.c.a(bVarH);
                    if (uVarA != null) {
                        p7.a aVar = (p7.a) uVarA.e(0);
                        if (f.h(aVar.a, aVar.b)) {
                            n(j, aVar);
                        }
                    }
                }
            }
            this.a.t();
        }

        private void n(long j, p7.a aVar) {
            long jF = f.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            l(j, jF);
        }

        @Override // e7.u0
        public void b(long j, int i, int i2, int i3, u0.a aVar) {
            this.a.b(j, i, i2, i3, aVar);
            m();
        }

        @Override // e7.u0
        public void c(e0 e0Var, int i, int i2) {
            this.a.a(e0Var, i);
        }

        @Override // e7.u0
        public int f(h hVar, int i, boolean z, int i2) throws IOException {
            return this.a.d(hVar, i, z);
        }

        @Override // e7.u0
        public void g(androidx.media3.common.a aVar) {
            this.a.g(aVar);
        }

        public boolean i(long j) {
            return f.this.j(j);
        }

        public void j(a7.f fVar) {
            long j = this.d;
            if (j == -9223372036854775807L || fVar.h > j) {
                this.d = fVar.h;
            }
            f.this.m(fVar);
        }

        public boolean k(a7.f fVar) {
            long j = this.d;
            return f.this.n(j != -9223372036854775807L && j < fVar.g);
        }

        public void o() {
            this.a.V();
        }
    }

    public f(j6.c cVar, b bVar, androidx.media3.exoplayer.upstream.b bVar2) {
        this.f = cVar;
        this.b = bVar;
        this.a = bVar2;
    }

    private Map.Entry<Long, Long> e(long j) {
        return this.e.ceilingEntry(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(p7.a aVar) {
        try {
            return t0.c1(t0.H(aVar.e));
        } catch (w unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j, long j2) {
        Long l = this.e.get(Long.valueOf(j2));
        if (l == null) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        if ("urn:mpeg:dash:event:2012".equals(str)) {
            return "1".equals(str2) || "2".equals(str2) || "3".equals(str2);
        }
        return false;
    }

    private void i() {
        if (this.h) {
            this.i = true;
            this.h = false;
            this.b.b();
        }
    }

    private void l() {
        this.b.a(this.g);
    }

    private void p() {
        Iterator<Map.Entry<Long, Long>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f.h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.a, aVar.b);
        return true;
    }

    boolean j(long j) {
        j6.c cVar = this.f;
        boolean z = false;
        if (!cVar.d) {
            return false;
        }
        if (this.i) {
            return true;
        }
        Map.Entry<Long, Long> entryE = e(cVar.h);
        if (entryE != null && entryE.getValue().longValue() < j) {
            this.g = entryE.getKey().longValue();
            l();
            z = true;
        }
        if (z) {
            i();
        }
        return z;
    }

    public c k() {
        return new c(this.a);
    }

    void m(a7.f fVar) {
        this.h = true;
    }

    boolean n(boolean z) {
        if (!this.f.d) {
            return false;
        }
        if (this.i) {
            return true;
        }
        if (!z) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.j = true;
        this.d.removeCallbacksAndMessages(null);
    }

    public void q(j6.c cVar) {
        this.i = false;
        this.g = -9223372036854775807L;
        this.f = cVar;
        p();
    }
}
