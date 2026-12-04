package androidx.media3.exoplayer.drm;

import K0.C0400g;
import N0.C0574a;
import N0.C0581h;
import N0.G;
import N0.InterfaceC0580g;
import S0.u1;
import U0.s;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<K0.m.b> f10565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f10566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f10567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f10568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f10570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f10571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, String> f10572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0581h<h.a> f10573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f10574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u1 f10575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p f10576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final UUID f10577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Looper f10578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f10579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HandlerThread f10582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f10583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Q0.b f10584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DrmSession.DrmSessionException f10585u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f10586v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f10587w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m.a f10588x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private m.d f10589y;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    public interface a {
        void a(Exception exc, boolean z4);

        void b();

        void c(DefaultDrmSession defaultDrmSession);
    }

    public interface b {
        void a(DefaultDrmSession defaultDrmSession, int i5);

        void b(DefaultDrmSession defaultDrmSession, int i5);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10590a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f10593b) {
                return false;
            }
            int i5 = dVar.f10596e + 1;
            dVar.f10596e = i5;
            if (i5 > DefaultDrmSession.this.f10574j.b(3)) {
                return false;
            }
            long jA = DefaultDrmSession.this.f10574j.a(new androidx.media3.exoplayer.upstream.b.a(new Y0.i(dVar.f10592a, mediaDrmCallbackException.f10641a, mediaDrmCallbackException.f10642b, mediaDrmCallbackException.f10643c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f10594c, mediaDrmCallbackException.f10644d), new Y0.j(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.f10596e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f10590a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i5, Object obj, boolean z4) {
            obtainMessage(i5, new d(Y0.i.a(), z4, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f10590a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i5 = message.what;
                if (i5 == 1) {
                    objB = DefaultDrmSession.this.f10576l.b(DefaultDrmSession.this.f10577m, (m.d) dVar.f10595d);
                } else {
                    if (i5 != 2) {
                        throw new RuntimeException();
                    }
                    objB = DefaultDrmSession.this.f10576l.a(DefaultDrmSession.this.f10577m, (m.a) dVar.f10595d);
                }
            } catch (MediaDrmCallbackException e5) {
                boolean zA = a(message, e5);
                objB = e5;
                if (zA) {
                    return;
                }
            } catch (Exception e6) {
                N0.m.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e6);
                objB = e6;
            }
            DefaultDrmSession.this.f10574j.c(dVar.f10592a);
            synchronized (this) {
                try {
                    if (!this.f10590a) {
                        DefaultDrmSession.this.f10579o.obtainMessage(message.what, Pair.create(dVar.f10595d, objB)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f10595d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10596e;

        public d(long j5, boolean z4, long j6, Object obj) {
            this.f10592a = j5;
            this.f10593b = z4;
            this.f10594c = j6;
            this.f10595d = obj;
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
            int i5 = message.what;
            if (i5 == 1) {
                DefaultDrmSession.this.D(obj, obj2);
            } else {
                if (i5 != 2) {
                    return;
                }
                DefaultDrmSession.this.x(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, m mVar, a aVar, b bVar, List<K0.m.b> list, int i5, boolean z4, boolean z5, byte[] bArr, HashMap<String, String> map, p pVar, Looper looper, androidx.media3.exoplayer.upstream.b bVar2, u1 u1Var) {
        if (i5 == 1 || i5 == 3) {
            C0574a.e(bArr);
        }
        this.f10577m = uuid;
        this.f10567c = aVar;
        this.f10568d = bVar;
        this.f10566b = mVar;
        this.f10569e = i5;
        this.f10570f = z4;
        this.f10571g = z5;
        if (bArr != null) {
            this.f10587w = bArr;
            this.f10565a = null;
        } else {
            this.f10565a = Collections.unmodifiableList((List) C0574a.e(list));
        }
        this.f10572h = map;
        this.f10576l = pVar;
        this.f10573i = new C0581h<>();
        this.f10574j = bVar2;
        this.f10575k = u1Var;
        this.f10580p = 2;
        this.f10578n = looper;
        this.f10579o = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Object obj, Object obj2) {
        if (obj == this.f10589y) {
            if (this.f10580p == 2 || v()) {
                this.f10589y = null;
                if (obj2 instanceof Exception) {
                    this.f10567c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f10566b.g((byte[]) obj2);
                    this.f10567c.b();
                } catch (Exception e5) {
                    this.f10567c.a(e5, true);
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
            byte[] bArrE = this.f10566b.e();
            this.f10586v = bArrE;
            this.f10566b.c(bArrE, this.f10575k);
            this.f10584t = this.f10566b.i(this.f10586v);
            final int i5 = 3;
            this.f10580p = 3;
            r(new InterfaceC0580g() { // from class: androidx.media3.exoplayer.drm.b
                @Override // N0.InterfaceC0580g
                public final void accept(Object obj) {
                    ((h.a) obj).k(i5);
                }
            });
            C0574a.e(this.f10586v);
            return true;
        } catch (NotProvisionedException unused) {
            this.f10567c.c(this);
            return false;
        } catch (Exception | NoSuchMethodError e5) {
            if (j.b(e5)) {
                this.f10567c.c(this);
                return false;
            }
            w(e5, 1);
            return false;
        }
    }

    private void F(byte[] bArr, int i5, boolean z4) {
        try {
            this.f10588x = this.f10566b.n(bArr, this.f10565a, i5, this.f10572h);
            ((c) G.h(this.f10583s)).b(2, C0574a.e(this.f10588x), z4);
        } catch (Exception | NoSuchMethodError e5) {
            y(e5, true);
        }
    }

    @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
    private boolean H() {
        try {
            this.f10566b.f(this.f10586v, this.f10587w);
            return true;
        } catch (Exception | NoSuchMethodError e5) {
            w(e5, 1);
            return false;
        }
    }

    private void I() {
        if (Thread.currentThread() != this.f10578n.getThread()) {
            N0.m.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f10578n.getThread().getName(), new IllegalStateException());
        }
    }

    private void r(InterfaceC0580g<h.a> interfaceC0580g) {
        Iterator<h.a> it = this.f10573i.F().iterator();
        while (it.hasNext()) {
            interfaceC0580g.accept(it.next());
        }
    }

    @RequiresNonNull({"sessionId"})
    private void s(boolean z4) {
        if (this.f10571g) {
            return;
        }
        byte[] bArr = (byte[]) G.h(this.f10586v);
        int i5 = this.f10569e;
        if (i5 != 0 && i5 != 1) {
            if (i5 == 2) {
                if (this.f10587w == null || H()) {
                    F(bArr, 2, z4);
                    return;
                }
                return;
            }
            if (i5 != 3) {
                return;
            }
            C0574a.e(this.f10587w);
            C0574a.e(this.f10586v);
            F(this.f10587w, 3, z4);
            return;
        }
        if (this.f10587w == null) {
            F(bArr, 1, z4);
            return;
        }
        if (this.f10580p == 4 || H()) {
            long jT = t();
            if (this.f10569e != 0 || jT > 60) {
                if (jT <= 0) {
                    w(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f10580p = 4;
                    r(new InterfaceC0580g() { // from class: U0.c
                        @Override // N0.InterfaceC0580g
                        public final void accept(Object obj) {
                            ((androidx.media3.exoplayer.drm.h.a) obj).j();
                        }
                    });
                    return;
                }
            }
            N0.m.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jT);
            F(bArr, 2, z4);
        }
    }

    private long t() {
        if (!C0400g.f1800d.equals(this.f10577m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C0574a.e(s.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    private boolean v() {
        int i5 = this.f10580p;
        return i5 == 3 || i5 == 4;
    }

    private void w(final Throwable th, int i5) {
        this.f10585u = new DrmSession.DrmSessionException(th, j.a(th, i5));
        N0.m.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            r(new InterfaceC0580g() { // from class: androidx.media3.exoplayer.drm.c
                @Override // N0.InterfaceC0580g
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
        if (this.f10580p != 4) {
            this.f10580p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj, Object obj2) {
        if (obj == this.f10588x && v()) {
            this.f10588x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                y((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f10569e == 3) {
                    this.f10566b.l((byte[]) G.h(this.f10587w), bArr);
                    r(new InterfaceC0580g() { // from class: U0.a
                        @Override // N0.InterfaceC0580g
                        public final void accept(Object obj3) {
                            ((androidx.media3.exoplayer.drm.h.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrL = this.f10566b.l(this.f10586v, bArr);
                int i5 = this.f10569e;
                if ((i5 == 2 || (i5 == 0 && this.f10587w != null)) && bArrL != null && bArrL.length != 0) {
                    this.f10587w = bArrL;
                }
                this.f10580p = 4;
                r(new InterfaceC0580g() { // from class: U0.b
                    @Override // N0.InterfaceC0580g
                    public final void accept(Object obj3) {
                        ((androidx.media3.exoplayer.drm.h.a) obj3).h();
                    }
                });
            } catch (Exception | NoSuchMethodError e5) {
                y(e5, true);
            }
        }
    }

    private void y(Throwable th, boolean z4) {
        if ((th instanceof NotProvisionedException) || j.b(th)) {
            this.f10567c.c(this);
        } else {
            w(th, z4 ? 1 : 2);
        }
    }

    private void z() {
        if (this.f10569e == 0 && this.f10580p == 4) {
            G.h(this.f10586v);
            s(false);
        }
    }

    void A(int i5) {
        if (i5 != 2) {
            return;
        }
        z();
    }

    void B() {
        if (E()) {
            s(true);
        }
    }

    void C(Exception exc, boolean z4) {
        w(exc, z4 ? 1 : 3);
    }

    void G() {
        this.f10589y = this.f10566b.d();
        ((c) G.h(this.f10583s)).b(1, C0574a.e(this.f10589y), true);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID a() {
        I();
        return this.f10577m;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean b() {
        I();
        return this.f10570f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException d() {
        I();
        if (this.f10580p == 1) {
            return this.f10585u;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final Q0.b e() {
        I();
        return this.f10584t;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void f(h.a aVar) {
        I();
        if (this.f10581q < 0) {
            N0.m.c("DefaultDrmSession", "Session reference count less than zero: " + this.f10581q);
            this.f10581q = 0;
        }
        if (aVar != null) {
            this.f10573i.a(aVar);
        }
        int i5 = this.f10581q + 1;
        this.f10581q = i5;
        if (i5 == 1) {
            C0574a.g(this.f10580p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f10582r = handlerThread;
            handlerThread.start();
            this.f10583s = new c(this.f10582r.getLooper());
            if (E()) {
                s(true);
            }
        } else if (aVar != null && v() && this.f10573i.d(aVar) == 1) {
            aVar.k(this.f10580p);
        }
        this.f10568d.a(this, this.f10581q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public Map<String, String> g() {
        I();
        byte[] bArr = this.f10586v;
        if (bArr == null) {
            return null;
        }
        return this.f10566b.b(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        I();
        return this.f10580p;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void h(h.a aVar) {
        I();
        int i5 = this.f10581q;
        if (i5 <= 0) {
            N0.m.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i6 = i5 - 1;
        this.f10581q = i6;
        if (i6 == 0) {
            this.f10580p = 0;
            ((e) G.h(this.f10579o)).removeCallbacksAndMessages(null);
            ((c) G.h(this.f10583s)).c();
            this.f10583s = null;
            ((HandlerThread) G.h(this.f10582r)).quit();
            this.f10582r = null;
            this.f10584t = null;
            this.f10585u = null;
            this.f10588x = null;
            this.f10589y = null;
            byte[] bArr = this.f10586v;
            if (bArr != null) {
                this.f10566b.k(bArr);
                this.f10586v = null;
            }
        }
        if (aVar != null) {
            this.f10573i.g(aVar);
            if (this.f10573i.d(aVar) == 0) {
                aVar.m();
            }
        }
        this.f10568d.b(this, this.f10581q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean i(String str) {
        I();
        return this.f10566b.j((byte[]) C0574a.i(this.f10586v), str);
    }

    public boolean u(byte[] bArr) {
        I();
        return Arrays.equals(this.f10586v, bArr);
    }
}
