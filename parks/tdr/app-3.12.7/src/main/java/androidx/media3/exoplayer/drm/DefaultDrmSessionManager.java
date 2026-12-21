package androidx.media3.exoplayer.drm;

import J0.C0888g;
import J0.r;
import J0.y;
import M0.C1466a;
import M0.G;
import R0.u1;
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
import p267u5.AbstractC5173t;
import p267u5.AbstractC5175v;
import p267u5.U;
import p267u5.Y;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class DefaultDrmSessionManager implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f19950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.c f19951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f19952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f19953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f19954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f19955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f19956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f19957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f19958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f19959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f19960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<DefaultDrmSession> f19961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set<e> f19962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<DefaultDrmSession> f19963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f19964p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private m f19965q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DefaultDrmSession f19966r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DefaultDrmSession f19967s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f19968t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f19969u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f19970v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f19971w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u1 f19972x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile d f19973y;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f19977d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f19974a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f19975b = C0888g.f3355d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m.c f19976c = n.f20023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f19978e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19979f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f19980g = new androidx.media3.exoplayer.upstream.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f19981h = 300000;

        public DefaultDrmSessionManager a(p pVar) {
            return new DefaultDrmSessionManager(this.f19975b, this.f19976c, pVar, this.f19974a, this.f19977d, this.f19978e, this.f19979f, this.f19980g, this.f19981h);
        }

        public b b(androidx.media3.exoplayer.upstream.b bVar) {
            this.f19980g = (androidx.media3.exoplayer.upstream.b) C1466a.e(bVar);
            return this;
        }

        public b c(boolean z10) {
            this.f19977d = z10;
            return this;
        }

        public b d(boolean z10) {
            this.f19979f = z10;
            return this;
        }

        public b e(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                C1466a.a(z10);
            }
            this.f19978e = (int[]) iArr.clone();
            return this;
        }

        public b f(UUID uuid, m.c cVar) {
            this.f19975b = (UUID) C1466a.e(uuid);
            this.f19976c = (m.c) C1466a.e(cVar);
            return this;
        }
    }

    private class c implements m.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.drm.m.b
        public void a(m mVar, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((d) C1466a.e(DefaultDrmSessionManager.this.f19973y)).obtainMessage(i10, bArr).sendToTarget();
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
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f19961m) {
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
        private final h.a f19984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DrmSession f19985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f19986d;

        public e(h.a aVar) {
            this.f19984b = aVar;
        }

        public static /* synthetic */ void c(e eVar, r rVar) {
            if (DefaultDrmSessionManager.this.f19964p == 0 || eVar.f19986d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            eVar.f19985c = defaultDrmSessionManager.u((Looper) C1466a.e(defaultDrmSessionManager.f19968t), eVar.f19984b, rVar, false);
            DefaultDrmSessionManager.this.f19962n.add(eVar);
        }

        public static /* synthetic */ void d(e eVar) {
            if (eVar.f19986d) {
                return;
            }
            DrmSession drmSession = eVar.f19985c;
            if (drmSession != null) {
                drmSession.h(eVar.f19984b);
            }
            DefaultDrmSessionManager.this.f19962n.remove(eVar);
            eVar.f19986d = true;
        }

        @Override // androidx.media3.exoplayer.drm.i.b
        public void a() {
            G.R0((Handler) C1466a.e(DefaultDrmSessionManager.this.f19969u), new Runnable() { // from class: androidx.media3.exoplayer.drm.e
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.e.d(this.f20002a);
                }
            });
        }

        public void e(final r rVar) {
            ((Handler) C1466a.e(DefaultDrmSessionManager.this.f19969u)).post(new Runnable() { // from class: androidx.media3.exoplayer.drm.d
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.e.c(this.f20000a, rVar);
                }
            });
        }
    }

    private class f implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DefaultDrmSession> f19988a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DefaultDrmSession f19989b;

        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void a(Exception exc, boolean z10) {
            this.f19989b = null;
            AbstractC5173t abstractC5173tV = AbstractC5173t.v(this.f19988a);
            this.f19988a.clear();
            Y it = abstractC5173tV.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).C(exc, z10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void b() {
            this.f19989b = null;
            AbstractC5173t abstractC5173tV = AbstractC5173t.v(this.f19988a);
            this.f19988a.clear();
            Y it = abstractC5173tV.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).B();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void c(DefaultDrmSession defaultDrmSession) {
            this.f19988a.add(defaultDrmSession);
            if (this.f19989b != null) {
                return;
            }
            this.f19989b = defaultDrmSession;
            defaultDrmSession.G();
        }

        public void d(DefaultDrmSession defaultDrmSession) {
            this.f19988a.remove(defaultDrmSession);
            if (this.f19989b == defaultDrmSession) {
                this.f19989b = null;
                if (this.f19988a.isEmpty()) {
                    return;
                }
                DefaultDrmSession next = this.f19988a.iterator().next();
                this.f19989b = next;
                next.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void a(DefaultDrmSession defaultDrmSession, int i10) {
            if (DefaultDrmSessionManager.this.f19960l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f19963o.remove(defaultDrmSession);
                ((Handler) C1466a.e(DefaultDrmSessionManager.this.f19969u)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void b(final DefaultDrmSession defaultDrmSession, int i10) {
            if (i10 == 1 && DefaultDrmSessionManager.this.f19964p > 0 && DefaultDrmSessionManager.this.f19960l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f19963o.add(defaultDrmSession);
                ((Handler) C1466a.e(DefaultDrmSessionManager.this.f19969u)).postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.h(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f19960l);
            } else if (i10 == 0) {
                DefaultDrmSessionManager.this.f19961m.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f19966r == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f19966r = null;
                }
                if (DefaultDrmSessionManager.this.f19967s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f19967s = null;
                }
                DefaultDrmSessionManager.this.f19957i.d(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f19960l != -9223372036854775807L) {
                    ((Handler) C1466a.e(DefaultDrmSessionManager.this.f19969u)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f19963o.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.D();
        }
    }

    @EnsuresNonNull({"this.playbackLooper", "this.playbackHandler"})
    private synchronized void A(Looper looper) {
        try {
            Looper looper2 = this.f19968t;
            if (looper2 == null) {
                this.f19968t = looper;
                this.f19969u = new Handler(looper);
            } else {
                C1466a.g(looper2 == looper);
                C1466a.e(this.f19969u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private DrmSession B(int i10, boolean z10) {
        m mVar = (m) C1466a.e(this.f19965q);
        if ((mVar.g() == 2 && T0.l.f11255d) || G.I0(this.f19955g, i10) == -1 || mVar.g() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f19966r;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionY = y(AbstractC5173t.B(), true, null, z10);
            this.f19961m.add(defaultDrmSessionY);
            this.f19966r = defaultDrmSessionY;
        } else {
            defaultDrmSession.f(null);
        }
        return this.f19966r;
    }

    private void C(Looper looper) {
        if (this.f19973y == null) {
            this.f19973y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (this.f19965q != null && this.f19964p == 0 && this.f19961m.isEmpty() && this.f19962n.isEmpty()) {
            ((m) C1466a.e(this.f19965q)).a();
            this.f19965q = null;
        }
    }

    private void E() {
        Y it = AbstractC5175v.u(this.f19963o).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).h(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void F() {
        Y it = AbstractC5175v.u(this.f19962n).iterator();
        while (it.hasNext()) {
            ((e) it.next()).a();
        }
    }

    private void H(DrmSession drmSession, h.a aVar) {
        drmSession.h(aVar);
        if (this.f19960l != -9223372036854775807L) {
            drmSession.h(null);
        }
    }

    private void I(boolean z10) {
        if (z10 && this.f19968t == null) {
            M0.m.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) C1466a.e(this.f19968t)).getThread()) {
            M0.m.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f19968t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public DrmSession u(Looper looper, h.a aVar, r rVar, boolean z10) {
        List<J0.m.b> listZ;
        C(looper);
        J0.m mVar = rVar.f3467r;
        if (mVar == null) {
            return B(y.i(rVar.f3463n), z10);
        }
        DefaultDrmSession defaultDrmSession = null;
        Object[] objArr = 0;
        if (this.f19971w == null) {
            listZ = z((J0.m) C1466a.e(mVar), this.f19950b, false);
            if (listZ.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f19950b);
                M0.m.d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.l(missingSchemeDataException);
                }
                return new l(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listZ = null;
        }
        if (this.f19954f) {
            for (DefaultDrmSession defaultDrmSession2 : this.f19961m) {
                if (G.c(defaultDrmSession2.f19917a, listZ)) {
                    defaultDrmSession = defaultDrmSession2;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f19967s;
        }
        if (defaultDrmSession != null) {
            defaultDrmSession.f(aVar);
            return defaultDrmSession;
        }
        DefaultDrmSession defaultDrmSessionY = y(listZ, false, aVar, z10);
        if (!this.f19954f) {
            this.f19967s = defaultDrmSessionY;
        }
        this.f19961m.add(defaultDrmSessionY);
        return defaultDrmSessionY;
    }

    private static boolean v(DrmSession drmSession) {
        if (drmSession.getState() != 1) {
            return false;
        }
        Throwable cause = ((DrmSession.DrmSessionException) C1466a.e(drmSession.d())).getCause();
        return (cause instanceof ResourceBusyException) || j.c(cause);
    }

    private boolean w(J0.m mVar) {
        if (this.f19971w != null) {
            return true;
        }
        if (z(mVar, this.f19950b, true).isEmpty()) {
            if (mVar.f3395d != 1 || !mVar.c(0).b(C0888g.f3353b)) {
                return false;
            }
            M0.m.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f19950b);
        }
        String str = mVar.f3394c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return G.f7399a >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession x(List<J0.m.b> list, boolean z10, h.a aVar) {
        C1466a.e(this.f19965q);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f19950b, this.f19965q, this.f19957i, this.f19959k, list, this.f19970v, this.f19956h | z10, z10, this.f19971w, this.f19953e, this.f19952d, (Looper) C1466a.e(this.f19968t), this.f19958j, (u1) C1466a.e(this.f19972x));
        defaultDrmSession.f(aVar);
        if (this.f19960l != -9223372036854775807L) {
            defaultDrmSession.f(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession y(List<J0.m.b> list, boolean z10, h.a aVar, boolean z11) {
        DefaultDrmSession defaultDrmSessionX = x(list, z10, aVar);
        if (v(defaultDrmSessionX) && !this.f19963o.isEmpty()) {
            E();
            H(defaultDrmSessionX, aVar);
            defaultDrmSessionX = x(list, z10, aVar);
        }
        if (!v(defaultDrmSessionX) || !z11 || this.f19962n.isEmpty()) {
            return defaultDrmSessionX;
        }
        F();
        if (!this.f19963o.isEmpty()) {
            E();
        }
        H(defaultDrmSessionX, aVar);
        return x(list, z10, aVar);
    }

    private static List<J0.m.b> z(J0.m mVar, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(mVar.f3395d);
        for (int i10 = 0; i10 < mVar.f3395d; i10++) {
            J0.m.b bVarC = mVar.c(i10);
            if ((bVarC.b(uuid) || (C0888g.f3354c.equals(uuid) && bVarC.b(C0888g.f3353b))) && (bVarC.f3400e != null || z10)) {
                arrayList.add(bVarC);
            }
        }
        return arrayList;
    }

    public void G(int i10, byte[] bArr) {
        C1466a.g(this.f19961m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            C1466a.e(bArr);
        }
        this.f19970v = i10;
        this.f19971w = bArr;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public final void a() {
        I(true);
        int i10 = this.f19964p - 1;
        this.f19964p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f19960l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f19961m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((DefaultDrmSession) arrayList.get(i11)).h(null);
            }
        }
        F();
        D();
    }

    @Override // androidx.media3.exoplayer.drm.i
    public int b(r rVar) {
        I(false);
        int iG = ((m) C1466a.e(this.f19965q)).g();
        J0.m mVar = rVar.f3467r;
        if (mVar == null) {
            if (G.I0(this.f19955g, y.i(rVar.f3463n)) == -1) {
                return 0;
            }
        } else if (!w(mVar)) {
            return 1;
        }
        return iG;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public i.b c(h.a aVar, r rVar) {
        C1466a.g(this.f19964p > 0);
        C1466a.i(this.f19968t);
        e eVar = new e(aVar);
        eVar.e(rVar);
        return eVar;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public void d(Looper looper, u1 u1Var) {
        A(looper);
        this.f19972x = u1Var;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public DrmSession e(h.a aVar, r rVar) {
        I(false);
        C1466a.g(this.f19964p > 0);
        C1466a.i(this.f19968t);
        return u(this.f19968t, aVar, rVar, true);
    }

    @Override // androidx.media3.exoplayer.drm.i
    public final void t() {
        I(true);
        int i10 = this.f19964p;
        this.f19964p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f19965q == null) {
            m mVarA = this.f19951c.a(this.f19950b);
            this.f19965q = mVarA;
            mVarA.m(new c());
        } else if (this.f19960l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f19961m.size(); i11++) {
                this.f19961m.get(i11).f(null);
            }
        }
    }

    private DefaultDrmSessionManager(UUID uuid, m.c cVar, p pVar, HashMap<String, String> map, boolean z10, int[] iArr, boolean z11, androidx.media3.exoplayer.upstream.b bVar, long j10) {
        C1466a.e(uuid);
        C1466a.b(!C0888g.f3353b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f19950b = uuid;
        this.f19951c = cVar;
        this.f19952d = pVar;
        this.f19953e = map;
        this.f19954f = z10;
        this.f19955g = iArr;
        this.f19956h = z11;
        this.f19958j = bVar;
        this.f19957i = new f();
        this.f19959k = new g();
        this.f19970v = 0;
        this.f19961m = new ArrayList();
        this.f19962n = U.h();
        this.f19963o = U.h();
        this.f19960l = j10;
    }
}
