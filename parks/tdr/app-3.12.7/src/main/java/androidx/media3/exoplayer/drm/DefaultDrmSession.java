package androidx.media3.exoplayer.drm;

import J0.C0888g;
import M0.C1466a;
import M0.C1473h;
import M0.G;
import M0.InterfaceC1472g;
import R0.u1;
import T0.s;
import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<J0.m.b> f19917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f19918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f19919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f19920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f19921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f19922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f19923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, String> f19924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C1473h<h.a> f19925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f19926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u1 f19927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p f19928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final UUID f19929m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Looper f19930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f19931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f19932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f19933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HandlerThread f19934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f19935s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private P0.b f19936t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DrmSession.DrmSessionException f19937u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f19938v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f19939w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m.a f19940x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private m.d f19941y;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    public interface a {
        void a(Exception exc, boolean z10);

        void b();

        void c(DefaultDrmSession defaultDrmSession);
    }

    public interface b {
        void a(DefaultDrmSession defaultDrmSession, int i10);

        void b(DefaultDrmSession defaultDrmSession, int i10);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f19942a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f19945b) {
                return false;
            }
            int i10 = dVar.f19948e + 1;
            dVar.f19948e = i10;
            if (i10 > DefaultDrmSession.this.f19926j.b(3)) {
                return false;
            }
            long jA = DefaultDrmSession.this.f19926j.a(new androidx.media3.exoplayer.upstream.b.a(new X0.i(dVar.f19944a, mediaDrmCallbackException.f19993a, mediaDrmCallbackException.f19994b, mediaDrmCallbackException.f19995c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f19946c, mediaDrmCallbackException.f19996d), new X0.j(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.f19948e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f19942a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(X0.i.a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f19942a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    objB = DefaultDrmSession.this.f19928l.b(DefaultDrmSession.this.f19929m, (m.d) dVar.f19947d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    objB = DefaultDrmSession.this.f19928l.a(DefaultDrmSession.this.f19929m, (m.a) dVar.f19947d);
                }
            } catch (MediaDrmCallbackException e10) {
                boolean zA = a(message, e10);
                objB = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                M0.m.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objB = e11;
            }
            DefaultDrmSession.this.f19926j.c(dVar.f19944a);
            synchronized (this) {
                try {
                    if (!this.f19942a) {
                        DefaultDrmSession.this.f19931o.obtainMessage(message.what, Pair.create(dVar.f19947d, objB)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f19946c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f19947d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f19948e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f19944a = j10;
            this.f19945b = z10;
            this.f19946c = j11;
            this.f19947d = obj;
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
            int i10 = message.what;
            if (i10 == 1) {
                DefaultDrmSession.this.D(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                DefaultDrmSession.this.x(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, m mVar, a aVar, b bVar, List<J0.m.b> list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap<String, String> map, p pVar, Looper looper, androidx.media3.exoplayer.upstream.b bVar2, u1 u1Var) {
        if (i10 == 1 || i10 == 3) {
            C1466a.e(bArr);
        }
        this.f19929m = uuid;
        this.f19919c = aVar;
        this.f19920d = bVar;
        this.f19918b = mVar;
        this.f19921e = i10;
        this.f19922f = z10;
        this.f19923g = z11;
        if (bArr != null) {
            this.f19939w = bArr;
            this.f19917a = null;
        } else {
            this.f19917a = Collections.unmodifiableList((List) C1466a.e(list));
        }
        this.f19924h = map;
        this.f19928l = pVar;
        this.f19925i = new C1473h<>();
        this.f19926j = bVar2;
        this.f19927k = u1Var;
        this.f19932p = 2;
        this.f19930n = looper;
        this.f19931o = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Object obj, Object obj2) {
        if (obj == this.f19941y) {
            if (this.f19932p == 2 || v()) {
                this.f19941y = null;
                if (obj2 instanceof Exception) {
                    this.f19919c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f19918b.f((byte[]) obj2);
                    this.f19919c.b();
                } catch (Exception e10) {
                    this.f19919c.a(e10, true);
                }
            }
        }
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    private boolean E() {
        if (v()) {
            return true;
        }
        try {
            byte[] bArrD = this.f19918b.d();
            this.f19938v = bArrD;
            this.f19918b.h(bArrD, this.f19927k);
            this.f19936t = this.f19918b.i(this.f19938v);
            final int i10 = 3;
            this.f19932p = 3;
            r(new InterfaceC1472g() { // from class: androidx.media3.exoplayer.drm.b
                @Override // M0.InterfaceC1472g
                public final void accept(Object obj) {
                    ((h.a) obj).k(i10);
                }
            });
            C1466a.e(this.f19938v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f19919c.c(this);
            return false;
        } catch (Exception | NoSuchMethodError e10) {
            if (j.b(e10)) {
                this.f19919c.c(this);
                return false;
            }
            w(e10, 1);
            return false;
        }
    }

    private void F(byte[] bArr, int i10, boolean z10) {
        try {
            this.f19940x = this.f19918b.n(bArr, this.f19917a, i10, this.f19924h);
            ((c) G.h(this.f19935s)).b(2, C1466a.e(this.f19940x), z10);
        } catch (Exception | NoSuchMethodError e10) {
            y(e10, true);
        }
    }

    @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
    private boolean H() {
        try {
            this.f19918b.e(this.f19938v, this.f19939w);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            w(e10, 1);
            return false;
        }
    }

    private void I() {
        if (Thread.currentThread() != this.f19930n.getThread()) {
            M0.m.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f19930n.getThread().getName(), new IllegalStateException());
        }
    }

    private void r(InterfaceC1472g<h.a> interfaceC1472g) {
        Iterator<h.a> it = this.f19925i.E().iterator();
        while (it.hasNext()) {
            interfaceC1472g.accept(it.next());
        }
    }

    @RequiresNonNull({"sessionId"})
    private void s(boolean z10) {
        if (this.f19923g) {
            return;
        }
        byte[] bArr = (byte[]) G.h(this.f19938v);
        int i10 = this.f19921e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f19939w == null || H()) {
                    F(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            C1466a.e(this.f19939w);
            C1466a.e(this.f19938v);
            F(this.f19939w, 3, z10);
            return;
        }
        if (this.f19939w == null) {
            F(bArr, 1, z10);
            return;
        }
        if (this.f19932p == 4 || H()) {
            long jT = t();
            if (this.f19921e != 0 || jT > 60) {
                if (jT <= 0) {
                    w(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f19932p = 4;
                    r(new InterfaceC1472g() { // from class: T0.c
                        @Override // M0.InterfaceC1472g
                        public final void accept(Object obj) {
                            ((androidx.media3.exoplayer.drm.h.a) obj).j();
                        }
                    });
                    return;
                }
            }
            M0.m.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jT);
            F(bArr, 2, z10);
        }
    }

    private long t() {
        if (!C0888g.f3355d.equals(this.f19929m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C1466a.e(s.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    private boolean v() {
        int i10 = this.f19932p;
        return i10 == 3 || i10 == 4;
    }

    private void w(final Throwable th, int i10) {
        this.f19937u = new DrmSession.DrmSessionException(th, j.a(th, i10));
        M0.m.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            r(new InterfaceC1472g() { // from class: androidx.media3.exoplayer.drm.c
                @Override // M0.InterfaceC1472g
                public final void accept(Object obj) {
                    ((h.a) obj).l((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!j.c(th) && !j.b(th)) {
                throw ((Error) th);
            }
        }
        if (this.f19932p != 4) {
            this.f19932p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj, Object obj2) {
        if (obj == this.f19940x && v()) {
            this.f19940x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                y((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f19921e == 3) {
                    this.f19918b.l((byte[]) G.h(this.f19939w), bArr);
                    r(new InterfaceC1472g() { // from class: T0.a
                        @Override // M0.InterfaceC1472g
                        public final void accept(Object obj3) {
                            ((androidx.media3.exoplayer.drm.h.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrL = this.f19918b.l(this.f19938v, bArr);
                int i10 = this.f19921e;
                if ((i10 == 2 || (i10 == 0 && this.f19939w != null)) && bArrL != null && bArrL.length != 0) {
                    this.f19939w = bArrL;
                }
                this.f19932p = 4;
                r(new InterfaceC1472g() { // from class: T0.b
                    @Override // M0.InterfaceC1472g
                    public final void accept(Object obj3) {
                        ((androidx.media3.exoplayer.drm.h.a) obj3).h();
                    }
                });
            } catch (Exception | NoSuchMethodError e10) {
                y(e10, true);
            }
        }
    }

    private void y(Throwable th, boolean z10) {
        if ((th instanceof NotProvisionedException) || j.b(th)) {
            this.f19919c.c(this);
        } else {
            w(th, z10 ? 1 : 2);
        }
    }

    private void z() {
        if (this.f19921e == 0 && this.f19932p == 4) {
            G.h(this.f19938v);
            s(false);
        }
    }

    void A(int i10) {
        if (i10 != 2) {
            return;
        }
        z();
    }

    void B() {
        if (E()) {
            s(true);
        }
    }

    void C(Exception exc, boolean z10) {
        w(exc, z10 ? 1 : 3);
    }

    void G() {
        this.f19941y = this.f19918b.c();
        ((c) G.h(this.f19935s)).b(1, C1466a.e(this.f19941y), true);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID a() {
        I();
        return this.f19929m;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean b() {
        I();
        return this.f19922f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException d() {
        I();
        if (this.f19932p == 1) {
            return this.f19937u;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final P0.b e() {
        I();
        return this.f19936t;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void f(h.a aVar) {
        I();
        if (this.f19933q < 0) {
            M0.m.c("DefaultDrmSession", "Session reference count less than zero: " + this.f19933q);
            this.f19933q = 0;
        }
        if (aVar != null) {
            this.f19925i.a(aVar);
        }
        int i10 = this.f19933q + 1;
        this.f19933q = i10;
        if (i10 == 1) {
            C1466a.g(this.f19932p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f19934r = handlerThread;
            handlerThread.start();
            this.f19935s = new c(this.f19934r.getLooper());
            if (E()) {
                s(true);
            }
        } else if (aVar != null && v() && this.f19925i.d(aVar) == 1) {
            aVar.k(this.f19932p);
        }
        this.f19920d.a(this, this.f19933q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public Map<String, String> g() {
        I();
        byte[] bArr = this.f19938v;
        if (bArr == null) {
            return null;
        }
        return this.f19918b.b(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        I();
        return this.f19932p;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void h(h.a aVar) {
        I();
        int i10 = this.f19933q;
        if (i10 <= 0) {
            M0.m.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f19933q = i11;
        if (i11 == 0) {
            this.f19932p = 0;
            ((e) G.h(this.f19931o)).removeCallbacksAndMessages(null);
            ((c) G.h(this.f19935s)).c();
            this.f19935s = null;
            ((HandlerThread) G.h(this.f19934r)).quit();
            this.f19934r = null;
            this.f19936t = null;
            this.f19937u = null;
            this.f19940x = null;
            this.f19941y = null;
            byte[] bArr = this.f19938v;
            if (bArr != null) {
                this.f19918b.k(bArr);
                this.f19938v = null;
            }
        }
        if (aVar != null) {
            this.f19925i.g(aVar);
            if (this.f19925i.d(aVar) == 0) {
                aVar.m();
            }
        }
        this.f19920d.b(this, this.f19933q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean i(String str) {
        I();
        return this.f19918b.j((byte[]) C1466a.i(this.f19938v), str);
    }

    public boolean u(byte[] bArr) {
        I();
        return Arrays.equals(this.f19938v, bArr);
    }
}
