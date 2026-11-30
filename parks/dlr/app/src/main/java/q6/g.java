package q6;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import h6.q0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class g implements m {
    private a0.d A;
    public final List<DrmInitData.SchemeData> a;
    private final a0 b;
    private final a c;
    private final b d;
    private final int e;
    private final boolean f;
    private final boolean g;
    private final HashMap<String, String> h;
    private final h6.l<t.a> i;
    private final f7.k j;
    private final k2 k;
    private final j0 l;
    private final UUID m;
    private final Looper n;
    private final e o;
    private final Object p;
    private int q;
    private int r;
    private HandlerThread s;
    private c t;
    private k6.b u;
    private m.a v;
    private byte[] w;
    private byte[] x;
    private a0.a y;
    private h0.b z;

    public interface a {
        void a(g gVar);

        void onProvisionCompleted();

        void onProvisionError(Exception exc, boolean z);
    }

    public interface b {
        void a(g gVar, int i);

        void b(g gVar, int i);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {
        private boolean a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, k0 k0Var) {
            d dVar = (d) message.obj;
            if (!dVar.b) {
                return false;
            }
            int i = dVar.e + 1;
            dVar.e = i;
            if (i > g.this.j.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            b7.y yVar = new b7.y(dVar.a, k0Var.a, k0Var.b, k0Var.c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.c, k0Var.d);
            long jB = g.this.j.b(new f7.k.c(yVar, new b7.b0(3), k0Var.getCause() instanceof IOException ? (IOException) k0Var.getCause() : new f(k0Var.getCause()), dVar.e));
            if (jB == -9223372036854775807L) {
                return false;
            }
            synchronized (g.this.p) {
                try {
                    if (g.this.z != null) {
                        g.this.z.c(yVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (this) {
                try {
                    if (this.a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jB);
                    return true;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        void b(int i, Object obj, boolean z) {
            obtainMessage(i, new d(b7.y.b(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i = message.what;
                if (i == 1) {
                    objB = g.this.l.b(g.this.m, (a0.d) dVar.d);
                } else {
                    if (i != 2) {
                        throw new RuntimeException();
                    }
                    j0.b bVarA = g.this.l.a(g.this.m, (a0.a) dVar.d);
                    synchronized (g.this.p) {
                        try {
                            if (g.this.z != null && bVarA.b != null) {
                                g.this.z.c(bVarA.b.a(dVar.a, SystemClock.elapsedRealtime() - dVar.c));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    objB = bVarA;
                }
            } catch (k0 e) {
                boolean zA = a(message, e);
                objB = e;
                if (zA) {
                    return;
                }
            } catch (Exception e2) {
                h6.t.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objB = e2;
            }
            g.this.j.onLoadTaskConcluded(dVar.a);
            synchronized (this) {
                try {
                    if (!this.a) {
                        g.this.o.obtainMessage(message.what, Pair.create(dVar.d, objB)).sendToTarget();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private static final class d {
        public final long a;
        public final boolean b;
        public final long c;
        public final Object d;
        public int e;

        public d(long j, boolean z, long j2, Object obj) {
            this.a = j;
            this.b = z;
            this.c = j2;
            this.d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 1) {
                g.this.A(obj, obj2);
            } else {
                if (i != 2) {
                    return;
                }
                g.this.u(obj, obj2);
            }
        }
    }

    public static final class f extends IOException {
        public f(Throwable th2) {
            super(th2);
        }
    }

    public g(UUID uuid, a0 a0Var, a aVar, b bVar, List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> map, j0 j0Var, Looper looper, f7.k kVar, k2 k2Var) {
        if (i == 1 || i == 3) {
            com.google.common.base.s.s(bArr);
        }
        this.m = uuid;
        this.c = aVar;
        this.d = bVar;
        this.b = a0Var;
        this.e = i;
        this.f = z;
        this.g = z2;
        if (bArr != null) {
            this.x = bArr;
            this.a = null;
        } else {
            this.a = Collections.unmodifiableList((List) com.google.common.base.s.s(list));
        }
        this.h = map;
        this.l = j0Var;
        this.i = new h6.l<>();
        this.j = kVar;
        this.k = k2Var;
        this.q = 2;
        this.n = looper;
        this.o = new e(looper);
        this.p = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Object obj, Object obj2) {
        if (obj == this.A) {
            if (this.q == 2 || s()) {
                this.A = null;
                if (obj2 instanceof Exception) {
                    this.c.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.b.provideProvisionResponse(((j0.b) obj2).a);
                    this.c.onProvisionCompleted();
                } catch (Exception e2) {
                    this.c.onProvisionError(e2, true);
                }
            }
        }
    }

    private boolean B() {
        if (s()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.b.openSession();
            this.w = bArrOpenSession;
            this.b.a(bArrOpenSession, this.k);
            this.u = this.b.createCryptoConfig(this.w);
            final int i = 3;
            this.q = 3;
            o(new h6.k() { // from class: q6.b
                @Override // h6.k
                public final void accept(Object obj) {
                    ((t.a) obj).k(i);
                }
            });
            com.google.common.base.s.s(this.w);
            return true;
        } catch (NotProvisionedException unused) {
            this.c.a(this);
            return false;
        } catch (Exception | NoSuchMethodError e2) {
            if (x.d(e2)) {
                this.c.a(this);
                return false;
            }
            t(e2, 1);
            return false;
        }
    }

    private void C(byte[] bArr, int i, boolean z) {
        try {
            synchronized (this.p) {
                try {
                    h0.b bVar = new h0.b();
                    this.z = bVar;
                    List<DrmInitData.SchemeData> list = this.a;
                    if (list != null) {
                        bVar.e(list);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.y = this.b.getKeyRequest(bArr, this.a, i, this.h);
            ((c) q0.i(this.t)).b(2, com.google.common.base.s.s(this.y), z);
        } catch (Exception | NoSuchMethodError e2) {
            v(e2, true);
        }
    }

    private boolean E() {
        try {
            this.b.restoreKeys(this.w, this.x);
            return true;
        } catch (Exception | NoSuchMethodError e2) {
            t(e2, 1);
            return false;
        }
    }

    private void F() {
        if (Thread.currentThread() != this.n.getThread()) {
            h6.t.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.n.getThread().getName(), new IllegalStateException());
        }
    }

    private void o(h6.k<t.a> kVar) {
        Iterator<t.a> it = this.i.elementSet().iterator();
        while (it.hasNext()) {
            kVar.accept(it.next());
        }
    }

    private void p(boolean z) {
        if (this.g) {
            return;
        }
        byte[] bArr = (byte[]) q0.i(this.w);
        int i = this.e;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.x == null || E()) {
                    C(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            com.google.common.base.s.s(this.x);
            com.google.common.base.s.s(this.w);
            C(this.x, 3, z);
            return;
        }
        if (this.x == null) {
            C(bArr, 1, z);
            return;
        }
        if (this.q == 4 || E()) {
            long jQ = q();
            if (this.e != 0 || jQ > 60) {
                if (jQ <= 0) {
                    t(new i0(), 2);
                    return;
                } else {
                    this.q = 4;
                    o(new h6.k() { // from class: q6.f
                        @Override // h6.k
                        public final void accept(Object obj) {
                            ((t.a) obj).j();
                        }
                    });
                    return;
                }
            }
            h6.t.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jQ);
            C(bArr, 2, z);
        }
    }

    private long q() {
        if (!e6.f.d.equals(this.m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) com.google.common.base.s.s(m0.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean s() {
        int i = this.q;
        return i == 3 || i == 4;
    }

    private void t(final Throwable th2, int i) {
        this.v = new m.a(th2, x.b(th2, i));
        h6.t.d("DefaultDrmSession", "DRM session error", th2);
        if (th2 instanceof Exception) {
            o(new h6.k() { // from class: q6.e
                @Override // h6.k
                public final void accept(Object obj) {
                    ((t.a) obj).l((Exception) th2);
                }
            });
        } else {
            if (!(th2 instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th2);
            }
            if (!x.e(th2) && !x.d(th2)) {
                throw ((Error) th2);
            }
        }
        if (this.q != 4) {
            this.q = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(Object obj, Object obj2) {
        final h0 h0VarD;
        if (obj == this.y && s()) {
            this.y = null;
            synchronized (this.p) {
                h0VarD = ((h0.b) com.google.common.base.s.s(this.z)).d();
                this.z = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                v((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = ((j0.b) obj2).a;
                if (this.e == 3) {
                    this.b.provideKeyResponse((byte[]) q0.i(this.x), bArr);
                    o(new h6.k() { // from class: q6.c
                        @Override // h6.k
                        public final void accept(Object obj3) {
                            ((t.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.b.provideKeyResponse(this.w, bArr);
                int i = this.e;
                if ((i == 2 || (i == 0 && this.x != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.x = bArrProvideKeyResponse;
                }
                this.q = 4;
                o(new h6.k() { // from class: q6.d
                    @Override // h6.k
                    public final void accept(Object obj3) {
                        ((t.a) obj3).h(h0VarD);
                    }
                });
            } catch (Exception | NoSuchMethodError e2) {
                v(e2, true);
            }
        }
    }

    private void v(Throwable th2, boolean z) {
        if ((th2 instanceof NotProvisionedException) || x.d(th2)) {
            this.c.a(this);
        } else {
            t(th2, z ? 1 : 2);
        }
    }

    private void w() {
        if (this.e == 0 && this.q == 4) {
            q0.i(this.w);
            p(false);
        }
    }

    void D() {
        this.A = this.b.getProvisionRequest();
        ((c) q0.i(this.t)).b(1, com.google.common.base.s.s(this.A), true);
    }

    @Override // q6.m
    public void a(t.a aVar) {
        F();
        if (this.r < 0) {
            h6.t.c("DefaultDrmSession", "Session reference count less than zero: " + this.r);
            this.r = 0;
        }
        if (aVar != null) {
            this.i.a(aVar);
        }
        int i = this.r + 1;
        this.r = i;
        if (i == 1) {
            com.google.common.base.s.y(this.q == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.s = handlerThread;
            handlerThread.start();
            this.t = new c(this.s.getLooper());
            if (B()) {
                p(true);
            }
        } else if (aVar != null && s() && this.i.count(aVar) == 1) {
            aVar.k(this.q);
        }
        this.d.a(this, this.r);
    }

    @Override // q6.m
    public void c(t.a aVar) {
        F();
        int i = this.r;
        if (i <= 0) {
            h6.t.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.r = i2;
        if (i2 == 0) {
            this.q = 0;
            ((e) q0.i(this.o)).removeCallbacksAndMessages(null);
            ((c) q0.i(this.t)).c();
            this.t = null;
            ((HandlerThread) q0.i(this.s)).quit();
            this.s = null;
            this.u = null;
            this.v = null;
            this.y = null;
            synchronized (this.p) {
                this.z = null;
            }
            this.A = null;
            byte[] bArr = this.w;
            if (bArr != null) {
                this.b.closeSession(bArr);
                this.w = null;
            }
        }
        if (aVar != null) {
            this.i.d(aVar);
            if (this.i.count(aVar) == 0) {
                aVar.m();
            }
        }
        this.d.b(this, this.r);
    }

    @Override // q6.m
    public final k6.b getCryptoConfig() {
        F();
        return this.u;
    }

    @Override // q6.m
    public final m.a getError() {
        F();
        if (this.q == 1) {
            return this.v;
        }
        return null;
    }

    @Override // q6.m
    public final UUID getSchemeUuid() {
        F();
        return this.m;
    }

    @Override // q6.m
    public final int getState() {
        F();
        return this.q;
    }

    @Override // q6.m
    public boolean playClearSamplesWithoutKeys() {
        F();
        return this.f;
    }

    @Override // q6.m
    public Map<String, String> queryKeyStatus() {
        F();
        byte[] bArr = this.w;
        if (bArr == null) {
            return null;
        }
        return this.b.queryKeyStatus(bArr);
    }

    public boolean r(byte[] bArr) {
        F();
        return Arrays.equals(this.w, bArr);
    }

    @Override // q6.m
    public boolean requiresSecureDecoder(String str) {
        F();
        return this.b.requiresSecureDecoder((byte[]) com.google.common.base.s.s(this.w), str);
    }

    void x(int i) {
        if (i != 2) {
            return;
        }
        w();
    }

    void y() {
        if (B()) {
            p(true);
        }
    }

    void z(Exception exc, boolean z) {
        t(exc, z ? 1 : 3);
    }
}
