package androidx.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import b7.a1;
import e6.h;
import e6.u;
import e6.w;
import h6.c0;
import h6.q0;
import j7.u0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import l6.y;

/* JADX INFO: loaded from: classes13.dex */
public final class f implements Handler.Callback {
    private final f7.b a;
    private final b b;
    private p6.c f;
    private long g;
    private boolean h;
    private boolean i;
    private boolean j;
    private final TreeMap<Long, Long> e = new TreeMap<>();
    private final Handler d = q0.A(this);
    private final u7.b c = new u7.b();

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
        private final y b = new y();
        private final s7.b c = new s7.b();
        private long d = -9223372036854775807L;

        c(f7.b bVar) {
            this.a = a1.m(bVar);
        }

        private s7.b h() {
            this.c.c();
            if (this.a.U(this.b, this.c, 0, false) != -4) {
                return null;
            }
            this.c.p();
            return this.c;
        }

        private void l(long j, long j2) {
            f.this.d.sendMessage(f.this.d.obtainMessage(1, new a(j, j2)));
        }

        private void m() {
            while (this.a.N(false)) {
                s7.b bVarH = h();
                if (bVarH != null) {
                    long j = bVarH.f;
                    u uVarA = f.this.c.a(bVarH);
                    if (uVarA != null) {
                        u7.a aVar = (u7.a) uVarA.e(0);
                        if (f.h(aVar.a, aVar.b)) {
                            n(j, aVar);
                        }
                    }
                }
            }
            this.a.t();
        }

        private void n(long j, u7.a aVar) {
            long jF = f.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            l(j, jF);
        }

        @Override // j7.u0
        public void a(c0 c0Var, int i, int i2) {
            this.a.e(c0Var, i);
        }

        @Override // j7.u0
        public void c(long j, int i, int i2, int i3, u0.a aVar) {
            this.a.c(j, i, i2, i3, aVar);
            m();
        }

        @Override // j7.u0
        public void d(androidx.media3.common.a aVar) {
            this.a.d(aVar);
        }

        @Override // j7.u0
        public int f(h hVar, int i, boolean z, int i2) throws IOException {
            return this.a.g(hVar, i, z);
        }

        public boolean i(long j) {
            return f.this.j(j);
        }

        public void j(c7.f fVar) {
            long j = this.d;
            if (j == -9223372036854775807L || fVar.h > j) {
                this.d = fVar.h;
            }
            f.this.m(fVar);
        }

        public boolean k(c7.f fVar) {
            long j = this.d;
            return f.this.n(j != -9223372036854775807L && j < fVar.g);
        }

        public void o() {
            this.a.V();
        }
    }

    public f(p6.c cVar, b bVar, f7.b bVar2) {
        this.f = cVar;
        this.b = bVar;
        this.a = bVar2;
    }

    private Map.Entry<Long, Long> e(long j) {
        return this.e.ceilingEntry(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(u7.a aVar) {
        try {
            return q0.c1(q0.H(aVar.e));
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
        p6.c cVar = this.f;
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

    void m(c7.f fVar) {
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

    public void q(p6.c cVar) {
        this.i = false;
        this.g = -9223372036854775807L;
        this.f = cVar;
        p();
    }
}
