package l6;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import g6.k2;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
    private final z5.n<t.a> i;
    private final androidx.media3.exoplayer.upstream.k j;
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
    private e6.b u;
    private m.a v;
    private byte[] w;
    private byte[] x;
    private a0.a y;
    private h0.b z;

    public interface a {
        void a(Exception exc, boolean z);

        void b();

        void c(g gVar);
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
            z6.y yVar = new z6.y(dVar.a, k0Var.a, k0Var.b, k0Var.c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.c, k0Var.d);
            long retryDelayMsFor = g.this.j.getRetryDelayMsFor(new androidx.media3.exoplayer.upstream.k.c(yVar, new z6.b0(3), k0Var.getCause() instanceof IOException ? (IOException) k0Var.getCause() : new f(k0Var.getCause()), dVar.e));
            if (retryDelayMsFor == -9223372036854775807L) {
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
                    sendMessageDelayed(Message.obtain(message), retryDelayMsFor);
                    return true;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        void b(int i, Object obj, boolean z) {
            obtainMessage(i, new d(z6.y.b(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objExecuteProvisionRequest;
            d dVar = (d) message.obj;
            try {
                int i = message.what;
                if (i == 1) {
                    objExecuteProvisionRequest = g.this.l.executeProvisionRequest(g.this.m, (a0.d) dVar.d);
                } else {
                    if (i != 2) {
                        throw new RuntimeException();
                    }
                    j0.b bVarExecuteKeyRequest = g.this.l.executeKeyRequest(g.this.m, (a0.a) dVar.d);
                    synchronized (g.this.p) {
                        try {
                            if (g.this.z != null && bVarExecuteKeyRequest.b != null) {
                                g.this.z.c(bVarExecuteKeyRequest.b.a(dVar.a, SystemClock.elapsedRealtime() - dVar.c));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    objExecuteProvisionRequest = bVarExecuteKeyRequest;
                }
            } catch (k0 e) {
                boolean zA = a(message, e);
                objExecuteProvisionRequest = e;
                if (zA) {
                    return;
                }
            } catch (Exception e2) {
                z5.v.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objExecuteProvisionRequest = e2;
            }
            g.this.j.onLoadTaskConcluded(dVar.a);
            synchronized (this) {
                try {
                    if (!this.a) {
                        g.this.o.obtainMessage(message.what, Pair.create(dVar.d, objExecuteProvisionRequest)).sendToTarget();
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
                g.this.F(obj, obj2);
            } else {
                if (i != 2) {
                    return;
                }
                g.this.z(obj, obj2);
            }
        }
    }

    public static final class f extends IOException {
        public f(Throwable th2) {
            super(th2);
        }
    }

    public g(UUID uuid, a0 a0Var, a aVar, b bVar, List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> map, j0 j0Var, Looper looper, androidx.media3.exoplayer.upstream.k kVar, k2 k2Var) {
        if (i == 1 || i == 3) {
            com.google.common.base.p.s(bArr);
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
            this.a = Collections.unmodifiableList((List) com.google.common.base.p.s(list));
        }
        this.h = map;
        this.l = j0Var;
        this.i = new z5.n<>();
        this.j = kVar;
        this.k = k2Var;
        this.q = 2;
        this.n = looper;
        this.o = new e(looper);
        this.p = new Object();
    }

    private void A(Throwable th2, boolean z) {
        if ((th2 instanceof NotProvisionedException) || x.d(th2)) {
            this.c.c(this);
        } else {
            y(th2, z ? 1 : 2);
        }
    }

    private void B() {
        if (this.e == 0 && this.q == 4) {
            t0.i(this.w);
            u(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(Object obj, Object obj2) {
        if (obj == this.A) {
            if (this.q == 2 || x()) {
                this.A = null;
                if (obj2 instanceof Exception) {
                    this.c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.b.h(((j0.b) obj2).a);
                    this.c.b();
                } catch (Exception e2) {
                    this.c.a(e2, true);
                }
            }
        }
    }

    private boolean G() {
        if (x()) {
            return true;
        }
        try {
            byte[] bArrD = this.b.d();
            this.w = bArrD;
            this.b.f(bArrD, this.k);
            this.u = this.b.j(this.w);
            final int i = 3;
            this.q = 3;
            t(new z5.m() { // from class: l6.b
                public final void accept(Object obj) {
                    ((t.a) obj).k(i);
                }
            });
            com.google.common.base.p.s(this.w);
            return true;
        } catch (NotProvisionedException unused) {
            this.c.c(this);
            return false;
        } catch (Exception | NoSuchMethodError e2) {
            if (x.d(e2)) {
                this.c.c(this);
                return false;
            }
            y(e2, 1);
            return false;
        }
    }

    private void H(byte[] bArr, int i, boolean z) {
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
            this.y = this.b.m(bArr, this.a, i, this.h);
            ((c) t0.i(this.t)).b(2, com.google.common.base.p.s(this.y), z);
        } catch (Exception | NoSuchMethodError e2) {
            A(e2, true);
        }
    }

    private boolean J() {
        try {
            this.b.e(this.w, this.x);
            return true;
        } catch (Exception | NoSuchMethodError e2) {
            y(e2, 1);
            return false;
        }
    }

    private void K() {
        if (Thread.currentThread() != this.n.getThread()) {
            z5.v.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.n.getThread().getName(), new IllegalStateException());
        }
    }

    private void t(z5.m<t.a> mVar) {
        Iterator it = this.i.C1().iterator();
        while (it.hasNext()) {
            mVar.accept((t.a) it.next());
        }
    }

    private void u(boolean z) {
        if (this.g) {
            return;
        }
        byte[] bArr = (byte[]) t0.i(this.w);
        int i = this.e;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.x == null || J()) {
                    H(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            com.google.common.base.p.s(this.x);
            com.google.common.base.p.s(this.w);
            H(this.x, 3, z);
            return;
        }
        if (this.x == null) {
            H(bArr, 1, z);
            return;
        }
        if (this.q == 4 || J()) {
            long jV = v();
            if (this.e != 0 || jV > 60) {
                if (jV <= 0) {
                    y(new i0(), 2);
                    return;
                } else {
                    this.q = 4;
                    t(new z5.m() { // from class: l6.f
                        public final void accept(Object obj) {
                            ((t.a) obj).j();
                        }
                    });
                    return;
                }
            }
            z5.v.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jV);
            H(bArr, 2, z);
        }
    }

    private long v() {
        if (!x5.f.d.equals(this.m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) com.google.common.base.p.s(m0.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean x() {
        int i = this.q;
        return i == 3 || i == 4;
    }

    private void y(final Throwable th2, int i) {
        this.v = new m.a(th2, x.b(th2, i));
        z5.v.d("DefaultDrmSession", "DRM session error", th2);
        if (th2 instanceof Exception) {
            t(new z5.m() { // from class: l6.e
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
    public void z(Object obj, Object obj2) {
        final h0 h0VarD;
        if (obj == this.y && x()) {
            this.y = null;
            synchronized (this.p) {
                h0VarD = ((h0.b) com.google.common.base.p.s(this.z)).d();
                this.z = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                A((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = ((j0.b) obj2).a;
                if (this.e == 3) {
                    this.b.g((byte[]) t0.i(this.x), bArr);
                    t(new z5.m() { // from class: l6.c
                        public final void accept(Object obj3) {
                            ((t.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrG = this.b.g(this.w, bArr);
                int i = this.e;
                if ((i == 2 || (i == 0 && this.x != null)) && bArrG != null && bArrG.length != 0) {
                    this.x = bArrG;
                }
                this.q = 4;
                t(new z5.m() { // from class: l6.d
                    public final void accept(Object obj3) {
                        ((t.a) obj3).h(h0VarD);
                    }
                });
            } catch (Exception | NoSuchMethodError e2) {
                A(e2, true);
            }
        }
    }

    void C(int i) {
        if (i != 2) {
            return;
        }
        B();
    }

    void D() {
        if (G()) {
            u(true);
        }
    }

    void E(Exception exc, boolean z) {
        y(exc, z ? 1 : 3);
    }

    void I() {
        this.A = this.b.b();
        ((c) t0.i(this.t)).b(1, com.google.common.base.p.s(this.A), true);
    }

    @Override // l6.m
    public boolean a() {
        K();
        return this.f;
    }

    @Override // l6.m
    public void b(t.a aVar) {
        K();
        int i = this.r;
        if (i <= 0) {
            z5.v.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.r = i2;
        if (i2 == 0) {
            this.q = 0;
            ((e) t0.i(this.o)).removeCallbacksAndMessages(null);
            ((c) t0.i(this.t)).c();
            this.t = null;
            ((HandlerThread) t0.i(this.s)).quit();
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
                this.b.l(bArr);
                this.w = null;
            }
        }
        if (aVar != null) {
            this.i.c(aVar);
            if (this.i.U1(aVar) == 0) {
                aVar.m();
            }
        }
        this.d.a(this, this.r);
    }

    @Override // l6.m
    public final e6.b c() {
        K();
        return this.u;
    }

    @Override // l6.m
    public Map<String, String> d() {
        K();
        byte[] bArr = this.w;
        if (bArr == null) {
            return null;
        }
        return this.b.a(bArr);
    }

    @Override // l6.m
    public final UUID f() {
        K();
        return this.m;
    }

    @Override // l6.m
    public void g(t.a aVar) {
        K();
        if (this.r < 0) {
            z5.v.c("DefaultDrmSession", "Session reference count less than zero: " + this.r);
            this.r = 0;
        }
        if (aVar != null) {
            this.i.a(aVar);
        }
        int i = this.r + 1;
        this.r = i;
        if (i == 1) {
            com.google.common.base.p.y(this.q == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.s = handlerThread;
            handlerThread.start();
            this.t = new c(this.s.getLooper());
            if (G()) {
                u(true);
            }
        } else if (aVar != null && x() && this.i.U1(aVar) == 1) {
            aVar.k(this.q);
        }
        this.d.b(this, this.r);
    }

    @Override // l6.m
    public final m.a getError() {
        K();
        if (this.q == 1) {
            return this.v;
        }
        return null;
    }

    @Override // l6.m
    public final int getState() {
        K();
        return this.q;
    }

    @Override // l6.m
    public boolean h(String str) {
        K();
        return this.b.k((byte[]) com.google.common.base.p.s(this.w), str);
    }

    public boolean w(byte[] bArr) {
        K();
        return Arrays.equals(this.w, bArr);
    }
}
