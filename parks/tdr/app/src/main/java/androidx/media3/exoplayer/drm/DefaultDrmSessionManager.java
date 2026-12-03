package androidx.media3.exoplayer.drm;

import K0.C0400g;
import K0.r;
import K0.y;
import N0.C0574a;
import N0.G;
import S0.u1;
import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import v5.U;
import v5.Y;
import v5.t;
import v5.v;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DefaultDrmSessionManager implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f10598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.c f10599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f10600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f10601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f10602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f10603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f10604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f10605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f10606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f10607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f10608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<DefaultDrmSession> f10609m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set<e> f10610n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<DefaultDrmSession> f10611o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10612p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private m f10613q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DefaultDrmSession f10614r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DefaultDrmSession f10615s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f10616t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f10617u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f10618v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f10619w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u1 f10620x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile d f10621y;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f10625d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f10622a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f10623b = C0400g.f1800d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m.c f10624c = n.f10671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f10626e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10627f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f10628g = new androidx.media3.exoplayer.upstream.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f10629h = 300000;

        public DefaultDrmSessionManager a(p pVar) {
            return new DefaultDrmSessionManager(this.f10623b, this.f10624c, pVar, this.f10622a, this.f10625d, this.f10626e, this.f10627f, this.f10628g, this.f10629h);
        }

        public b b(androidx.media3.exoplayer.upstream.b bVar) {
            this.f10628g = (androidx.media3.exoplayer.upstream.b) C0574a.e(bVar);
            return this;
        }

        public b c(boolean z4) {
            this.f10625d = z4;
            return this;
        }

        public b d(boolean z4) {
            this.f10627f = z4;
            return this;
        }

        public b e(int... iArr) {
            for (int i5 : iArr) {
                boolean z4 = true;
                if (i5 != 2 && i5 != 1) {
                    z4 = false;
                }
                C0574a.a(z4);
            }
            this.f10626e = (int[]) iArr.clone();
            return this;
        }

        public b f(UUID uuid, m.c cVar) {
            this.f10623b = (UUID) C0574a.e(uuid);
            this.f10624c = (m.c) C0574a.e(cVar);
            return this;
        }
    }

    private class c implements m.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.drm.m.b
        public void a(m mVar, byte[] bArr, int i5, int i6, byte[] bArr2) {
            ((d) C0574a.e(DefaultDrmSessionManager.this.f10621y)).obtainMessage(i5, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f10609m) {
                if (defaultDrmSession.u(bArr)) {
                    defaultDrmSession.A(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements i.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h.a f10632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DrmSession f10633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f10634d;

        public e(h.a aVar) {
            this.f10632b = aVar;
        }

        public static /* synthetic */ void c(e eVar, r rVar) {
            if (DefaultDrmSessionManager.this.f10612p == 0 || eVar.f10634d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            eVar.f10633c = defaultDrmSessionManager.u((Looper) C0574a.e(defaultDrmSessionManager.f10616t), eVar.f10632b, rVar, false);
            DefaultDrmSessionManager.this.f10610n.add(eVar);
        }

        public static /* synthetic */ void d(e eVar) {
            if (eVar.f10634d) {
                return;
            }
            DrmSession drmSession = eVar.f10633c;
            if (drmSession != null) {
                drmSession.h(eVar.f10632b);
            }
            DefaultDrmSessionManager.this.f10610n.remove(eVar);
            eVar.f10634d = true;
        }

        @Override // androidx.media3.exoplayer.drm.i.b
        public void a() {
            G.R0((Handler) C0574a.e(DefaultDrmSessionManager.this.f10617u), new Runnable() { // from class: androidx.media3.exoplayer.drm.e
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.e.d(this.f10650a);
                }
            });
        }

        public void e(final r rVar) {
            ((Handler) C0574a.e(DefaultDrmSessionManager.this.f10617u)).post(new Runnable() { // from class: androidx.media3.exoplayer.drm.d
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.e.c(this.f10648a, rVar);
                }
            });
        }
    }

    private class f implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DefaultDrmSession> f10636a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DefaultDrmSession f10637b;

        public f() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void a(Exception exc, boolean z4) {
            this.f10637b = null;
            t tVarV = t.v(this.f10636a);
            this.f10636a.clear();
            Y yK = tVarV.k();
            while (yK.hasNext()) {
                ((DefaultDrmSession) yK.next()).C(exc, z4);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void b() {
            this.f10637b = null;
            t tVarV = t.v(this.f10636a);
            this.f10636a.clear();
            Y yK = tVarV.k();
            while (yK.hasNext()) {
                ((DefaultDrmSession) yK.next()).B();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void c(DefaultDrmSession defaultDrmSession) {
            this.f10636a.add(defaultDrmSession);
            if (this.f10637b != null) {
                return;
            }
            this.f10637b = defaultDrmSession;
            defaultDrmSession.G();
        }

        public void d(DefaultDrmSession defaultDrmSession) {
            this.f10636a.remove(defaultDrmSession);
            if (this.f10637b == defaultDrmSession) {
                this.f10637b = null;
                if (this.f10636a.isEmpty()) {
                    return;
                }
                DefaultDrmSession next = this.f10636a.iterator().next();
                this.f10637b = next;
                next.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void a(DefaultDrmSession defaultDrmSession, int i5) {
            if (DefaultDrmSessionManager.this.f10608l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f10611o.remove(defaultDrmSession);
                ((Handler) C0574a.e(DefaultDrmSessionManager.this.f10617u)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void b(final DefaultDrmSession defaultDrmSession, int i5) {
            if (i5 == 1 && DefaultDrmSessionManager.this.f10612p > 0 && DefaultDrmSessionManager.this.f10608l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f10611o.add(defaultDrmSession);
                ((Handler) C0574a.e(DefaultDrmSessionManager.this.f10617u)).postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.h(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f10608l);
            } else if (i5 == 0) {
                DefaultDrmSessionManager.this.f10609m.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f10614r == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f10614r = null;
                }
                if (DefaultDrmSessionManager.this.f10615s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f10615s = null;
                }
                DefaultDrmSessionManager.this.f10605i.d(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f10608l != -9223372036854775807L) {
                    ((Handler) C0574a.e(DefaultDrmSessionManager.this.f10617u)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f10611o.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.D();
        }
    }

    @EnsuresNonNull({"this.playbackLooper", "this.playbackHandler"})
    private synchronized void A(Looper looper) {
        try {
            Looper looper2 = this.f10616t;
            if (looper2 == null) {
                this.f10616t = looper;
                this.f10617u = new Handler(looper);
            } else {
                C0574a.g(looper2 == looper);
                C0574a.e(this.f10617u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private DrmSession B(int i5, boolean z4) {
        m mVar = (m) C0574a.e(this.f10613q);
        if ((mVar.h() == 2 && U0.l.f4461d) || G.I0(this.f10603g, i5) == -1 || mVar.h() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f10614r;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionY = y(t.z(), true, null, z4);
            this.f10609m.add(defaultDrmSessionY);
            this.f10614r = defaultDrmSessionY;
        } else {
            defaultDrmSession.f(null);
        }
        return this.f10614r;
    }

    private void C(Looper looper) {
        if (this.f10621y == null) {
            this.f10621y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (this.f10613q != null && this.f10612p == 0 && this.f10609m.isEmpty() && this.f10610n.isEmpty()) {
            ((m) C0574a.e(this.f10613q)).a();
            this.f10613q = null;
        }
    }

    private void E() {
        Y yK = v.u(this.f10611o).k();
        while (yK.hasNext()) {
            ((DrmSession) yK.next()).h(null);
        }
    }

    private void F() {
        Y yK = v.u(this.f10610n).k();
        while (yK.hasNext()) {
            ((e) yK.next()).a();
        }
    }

    private void H(DrmSession drmSession, h.a aVar) {
        drmSession.h(aVar);
        if (this.f10608l != -9223372036854775807L) {
            drmSession.h(null);
        }
    }

    private void I(boolean z4) {
        if (z4 && this.f10616t == null) {
            N0.m.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) C0574a.e(this.f10616t)).getThread()) {
            N0.m.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f10616t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public DrmSession u(Looper looper, h.a aVar, r rVar, boolean z4) {
        List<K0.m.b> listZ;
        C(looper);
        K0.m mVar = rVar.f1912r;
        if (mVar == null) {
            return B(y.i(rVar.f1908n), z4);
        }
        DefaultDrmSession defaultDrmSession = null;
        Object[] objArr = 0;
        if (this.f10619w == null) {
            listZ = z((K0.m) C0574a.e(mVar), this.f10598b, false);
            if (listZ.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f10598b);
                N0.m.d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.l(missingSchemeDataException);
                }
                return new l(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listZ = null;
        }
        if (this.f10602f) {
            for (DefaultDrmSession defaultDrmSession2 : this.f10609m) {
                if (G.c(defaultDrmSession2.f10565a, listZ)) {
                    defaultDrmSession = defaultDrmSession2;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f10615s;
        }
        if (defaultDrmSession != null) {
            defaultDrmSession.f(aVar);
            return defaultDrmSession;
        }
        DefaultDrmSession defaultDrmSessionY = y(listZ, false, aVar, z4);
        if (!this.f10602f) {
            this.f10615s = defaultDrmSessionY;
        }
        this.f10609m.add(defaultDrmSessionY);
        return defaultDrmSessionY;
    }

    private static boolean v(DrmSession drmSession) {
        if (drmSession.getState() != 1) {
            return false;
        }
        Throwable cause = ((DrmSession.DrmSessionException) C0574a.e(drmSession.d())).getCause();
        return (cause instanceof ResourceBusyException) || j.c(cause);
    }

    private boolean w(K0.m mVar) {
        if (this.f10619w != null) {
            return true;
        }
        if (z(mVar, this.f10598b, true).isEmpty()) {
            if (mVar.f1840d != 1 || !mVar.c(0).b(C0400g.f1798b)) {
                return false;
            }
            N0.m.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f10598b);
        }
        String str = mVar.f1839c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return G.f3052a >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession x(List<K0.m.b> list, boolean z4, h.a aVar) {
        C0574a.e(this.f10613q);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f10598b, this.f10613q, this.f10605i, this.f10607k, list, this.f10618v, this.f10604h | z4, z4, this.f10619w, this.f10601e, this.f10600d, (Looper) C0574a.e(this.f10616t), this.f10606j, (u1) C0574a.e(this.f10620x));
        defaultDrmSession.f(aVar);
        if (this.f10608l != -9223372036854775807L) {
            defaultDrmSession.f(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession y(List<K0.m.b> list, boolean z4, h.a aVar, boolean z5) {
        DefaultDrmSession defaultDrmSessionX = x(list, z4, aVar);
        if (v(defaultDrmSessionX) && !this.f10611o.isEmpty()) {
            E();
            H(defaultDrmSessionX, aVar);
            defaultDrmSessionX = x(list, z4, aVar);
        }
        if (!v(defaultDrmSessionX) || !z5 || this.f10610n.isEmpty()) {
            return defaultDrmSessionX;
        }
        F();
        if (!this.f10611o.isEmpty()) {
            E();
        }
        H(defaultDrmSessionX, aVar);
        return x(list, z4, aVar);
    }

    private static List<K0.m.b> z(K0.m mVar, UUID uuid, boolean z4) {
        ArrayList arrayList = new ArrayList(mVar.f1840d);
        for (int i5 = 0; i5 < mVar.f1840d; i5++) {
            K0.m.b bVarC = mVar.c(i5);
            if ((bVarC.b(uuid) || (C0400g.f1799c.equals(uuid) && bVarC.b(C0400g.f1798b))) && (bVarC.f1845e != null || z4)) {
                arrayList.add(bVarC);
            }
        }
        return arrayList;
    }

    public void G(int i5, byte[] bArr) {
        C0574a.g(this.f10609m.isEmpty());
        if (i5 == 1 || i5 == 3) {
            C0574a.e(bArr);
        }
        this.f10618v = i5;
        this.f10619w = bArr;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public final void a() {
        I(true);
        int i5 = this.f10612p - 1;
        this.f10612p = i5;
        if (i5 != 0) {
            return;
        }
        if (this.f10608l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f10609m);
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((DefaultDrmSession) arrayList.get(i6)).h(null);
            }
        }
        F();
        D();
    }

    @Override // androidx.media3.exoplayer.drm.i
    public void b(Looper looper, u1 u1Var) {
        A(looper);
        this.f10620x = u1Var;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public int c(r rVar) {
        I(false);
        int iH = ((m) C0574a.e(this.f10613q)).h();
        K0.m mVar = rVar.f1912r;
        if (mVar == null) {
            if (G.I0(this.f10603g, y.i(rVar.f1908n)) == -1) {
                return 0;
            }
        } else if (!w(mVar)) {
            return 1;
        }
        return iH;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public i.b d(h.a aVar, r rVar) {
        C0574a.g(this.f10612p > 0);
        C0574a.i(this.f10616t);
        e eVar = new e(aVar);
        eVar.e(rVar);
        return eVar;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public DrmSession e(h.a aVar, r rVar) {
        I(false);
        C0574a.g(this.f10612p > 0);
        C0574a.i(this.f10616t);
        return u(this.f10616t, aVar, rVar, true);
    }

    @Override // androidx.media3.exoplayer.drm.i
    public final void t() {
        I(true);
        int i5 = this.f10612p;
        this.f10612p = i5 + 1;
        if (i5 != 0) {
            return;
        }
        if (this.f10613q == null) {
            m mVarA = this.f10599c.a(this.f10598b);
            this.f10613q = mVarA;
            mVarA.m(new c());
        } else if (this.f10608l != -9223372036854775807L) {
            for (int i6 = 0; i6 < this.f10609m.size(); i6++) {
                this.f10609m.get(i6).f(null);
            }
        }
    }

    private DefaultDrmSessionManager(UUID uuid, m.c cVar, p pVar, HashMap<String, String> map, boolean z4, int[] iArr, boolean z5, androidx.media3.exoplayer.upstream.b bVar, long j5) {
        C0574a.e(uuid);
        C0574a.b(!C0400g.f1798b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f10598b = uuid;
        this.f10599c = cVar;
        this.f10600d = pVar;
        this.f10601e = map;
        this.f10602f = z4;
        this.f10603g = iArr;
        this.f10604h = z5;
        this.f10606j = bVar;
        this.f10605i = new f();
        this.f10607k = new g();
        this.f10618v = 0;
        this.f10609m = new ArrayList();
        this.f10610n = U.h();
        this.f10611o = U.h();
        this.f10608l = j5;
    }
}
