package l6;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.DrmInitData;
import com.google.common.collect.b2;
import com.google.common.collect.p0;
import com.google.common.collect.u1;
import g6.k2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h implements u {
    private final UUID b;
    private final a0.c c;
    private final j0 d;
    private final HashMap<String, String> e;
    private final boolean f;
    private final int[] g;
    private final boolean h;
    private final g i;
    private final androidx.media3.exoplayer.upstream.k j;
    private final C0209h k;
    private final long l;
    private final List<l6.g> m;
    private final Set<f> n;
    private final Set<l6.g> o;
    private int p;
    private a0 q;
    private l6.g r;
    private l6.g s;
    private Looper t;
    private Handler u;
    private int v;
    private byte[] w;
    private k2 x;
    volatile d y;

    public static final class b {
        private boolean d;
        private final HashMap<String, String> a = new HashMap<>();
        private UUID b = x5.f.d;
        private a0.c c = f0.d;
        private int[] e = new int[0];
        private boolean f = true;
        private androidx.media3.exoplayer.upstream.k g = new androidx.media3.exoplayer.upstream.j();
        private long h = androidx.media3.exoplayer.upstream.j.DEFAULT_LOCATION_EXCLUSION_MS;

        public h a(j0 j0Var) {
            return new h(this.b, this.c, j0Var, this.a, this.d, this.e, this.f, this.g, this.h);
        }

        public b b(Map<String, String> map) {
            this.a.clear();
            if (map != null) {
                this.a.putAll(map);
            }
            return this;
        }

        public b c(androidx.media3.exoplayer.upstream.k kVar) {
            this.g = (androidx.media3.exoplayer.upstream.k) com.google.common.base.p.s(kVar);
            return this;
        }

        public b d(boolean z) {
            this.d = z;
            return this;
        }

        public b e(boolean z) {
            this.f = z;
            return this;
        }

        public b f(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                com.google.common.base.p.d(z);
            }
            this.e = (int[]) iArr.clone();
            return this;
        }

        public b g(UUID uuid, a0.c cVar) {
            this.b = (UUID) com.google.common.base.p.s(uuid);
            this.c = (a0.c) com.google.common.base.p.s(cVar);
            return this;
        }
    }

    private class c implements a0.b {
        private c() {
        }

        @Override // l6.a0.b
        public void a(a0 a0Var, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((d) com.google.common.base.p.s(h.this.y)).obtainMessage(i, bArr).sendToTarget();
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
            for (l6.g gVar : h.this.m) {
                if (gVar.w(bArr)) {
                    gVar.C(message.what);
                    return;
                }
            }
        }
    }

    public static final class e extends Exception {
        private e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f implements u.b {
        private final t.a b;
        private m c;
        private boolean d;

        public f(t.a aVar) {
            this.b = aVar;
        }

        public static /* synthetic */ void b(f fVar, androidx.media3.common.a aVar) {
            if (h.this.p == 0 || fVar.d) {
                return;
            }
            h hVar = h.this;
            fVar.c = hVar.t((Looper) com.google.common.base.p.s(hVar.t), fVar.b, aVar, false);
            h.this.n.add(fVar);
        }

        public static /* synthetic */ void c(f fVar) {
            if (fVar.d) {
                return;
            }
            m mVar = fVar.c;
            if (mVar != null) {
                mVar.b(fVar.b);
            }
            h.this.n.remove(fVar);
            fVar.d = true;
        }

        public void d(final androidx.media3.common.a aVar) {
            ((Handler) com.google.common.base.p.s(h.this.u)).post(new Runnable() { // from class: l6.i
                @Override // java.lang.Runnable
                public final void run() {
                    h.f.b(this.a, aVar);
                }
            });
        }

        @Override // l6.u.b
        public void release() {
            t0.g1((Handler) com.google.common.base.p.s(h.this.u), new Runnable() { // from class: l6.j
                @Override // java.lang.Runnable
                public final void run() {
                    h.f.c(this.a);
                }
            });
        }
    }

    private class g implements l6.g.a {
        private final Set<l6.g> a = new HashSet();
        private l6.g b;

        public g() {
        }

        @Override // l6.g.a
        public void a(Exception exc, boolean z) {
            this.b = null;
            com.google.common.collect.j0 j0VarQ = com.google.common.collect.j0.q(this.a);
            this.a.clear();
            b2 b2VarH = j0VarQ.h();
            while (b2VarH.hasNext()) {
                ((l6.g) b2VarH.next()).E(exc, z);
            }
        }

        @Override // l6.g.a
        public void b() {
            this.b = null;
            com.google.common.collect.j0 j0VarQ = com.google.common.collect.j0.q(this.a);
            this.a.clear();
            b2 b2VarH = j0VarQ.h();
            while (b2VarH.hasNext()) {
                ((l6.g) b2VarH.next()).D();
            }
        }

        @Override // l6.g.a
        public void c(l6.g gVar) {
            this.a.add(gVar);
            if (this.b != null) {
                return;
            }
            this.b = gVar;
            gVar.I();
        }

        public void d(l6.g gVar) {
            this.a.remove(gVar);
            if (this.b == gVar) {
                this.b = null;
                if (this.a.isEmpty()) {
                    return;
                }
                l6.g next = this.a.iterator().next();
                this.b = next;
                next.I();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l6.h$h, reason: collision with other inner class name */
    class C0209h implements l6.g.b {
        private C0209h() {
        }

        @Override // l6.g.b
        public void a(final l6.g gVar, int i) {
            if (i == 1 && h.this.p > 0 && h.this.l != -9223372036854775807L) {
                h.this.o.add(gVar);
                ((Handler) com.google.common.base.p.s(h.this.u)).postAtTime(new Runnable() { // from class: l6.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        gVar.b(null);
                    }
                }, gVar, SystemClock.uptimeMillis() + h.this.l);
            } else if (i == 0) {
                h.this.m.remove(gVar);
                if (h.this.r == gVar) {
                    h.this.r = null;
                }
                if (h.this.s == gVar) {
                    h.this.s = null;
                }
                h.this.i.d(gVar);
                if (h.this.l != -9223372036854775807L) {
                    ((Handler) com.google.common.base.p.s(h.this.u)).removeCallbacksAndMessages(gVar);
                    h.this.o.remove(gVar);
                }
            }
            h.this.C();
        }

        @Override // l6.g.b
        public void b(l6.g gVar, int i) {
            if (h.this.l != -9223372036854775807L) {
                h.this.o.remove(gVar);
                ((Handler) com.google.common.base.p.s(h.this.u)).removeCallbacksAndMessages(gVar);
            }
        }
    }

    private m A(int i, boolean z) {
        a0 a0Var = (a0) com.google.common.base.p.s(this.q);
        if ((a0Var.i() == 2 && b0.d) || t0.Q0(this.g, i) == -1 || a0Var.i() == 1) {
            return null;
        }
        l6.g gVar = this.r;
        if (gVar == null) {
            l6.g gVarX = x(com.google.common.collect.j0.w(), true, null, z);
            this.m.add(gVarX);
            this.r = gVarX;
        } else {
            gVar.g(null);
        }
        return this.r;
    }

    private void B(Looper looper) {
        if (this.y == null) {
            this.y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            ((a0) com.google.common.base.p.s(this.q)).release();
            this.q = null;
        }
    }

    private void D() {
        b2 b2VarH = p0.q(this.o).h();
        while (b2VarH.hasNext()) {
            ((m) b2VarH.next()).b(null);
        }
    }

    private void E() {
        b2 b2VarH = p0.q(this.n).h();
        while (b2VarH.hasNext()) {
            ((f) b2VarH.next()).release();
        }
    }

    private void G(m mVar, t.a aVar) {
        mVar.b(aVar);
        if (this.l != -9223372036854775807L) {
            mVar.b(null);
        }
    }

    private void H(boolean z) {
        if (z && this.t == null) {
            z5.v.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) com.google.common.base.p.s(this.t)).getThread()) {
            z5.v.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public m t(Looper looper, t.a aVar, androidx.media3.common.a aVar2, boolean z) {
        List<DrmInitData.SchemeData> listY;
        B(looper);
        DrmInitData drmInitData = aVar2.s;
        if (drmInitData == null) {
            return A(x5.v.k(aVar2.o), z);
        }
        l6.g gVar = null;
        Object[] objArr = 0;
        if (this.w == null) {
            listY = y((DrmInitData) com.google.common.base.p.s(drmInitData), this.b, false);
            if (listY.isEmpty()) {
                e eVar = new e(this.b);
                z5.v.d("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.l(eVar);
                }
                return new z(new m.a(eVar, 6003));
            }
        } else {
            listY = null;
        }
        if (this.f) {
            for (l6.g gVar2 : this.m) {
                if (Objects.equals(gVar2.a, listY)) {
                    gVar = gVar2;
                    break;
                }
            }
        } else {
            gVar = this.s;
        }
        if (gVar != null) {
            gVar.g(aVar);
            return gVar;
        }
        l6.g gVarX = x(listY, false, aVar, z);
        if (!this.f) {
            this.s = gVarX;
        }
        this.m.add(gVarX);
        return gVarX;
    }

    private static boolean u(m mVar) {
        if (mVar.getState() != 1) {
            return false;
        }
        Throwable cause = ((m.a) com.google.common.base.p.s(mVar.getError())).getCause();
        return (cause instanceof ResourceBusyException) || x.e(cause);
    }

    private boolean v(DrmInitData drmInitData) {
        if (this.w != null) {
            return true;
        }
        if (y(drmInitData, this.b, true).isEmpty()) {
            if (drmInitData.d != 1 || !drmInitData.e(0).d(x5.f.b)) {
                return false;
            }
            z5.v.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.b);
        }
        String str = drmInitData.c;
        if (str == null || "cenc".equals(str) || "cbcs".equals(str)) {
            return true;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private l6.g w(List<DrmInitData.SchemeData> list, boolean z, t.a aVar) {
        com.google.common.base.p.s(this.q);
        l6.g gVar = new l6.g(this.b, this.q, this.i, this.k, list, this.v, this.h | z, z, this.w, this.e, this.d, (Looper) com.google.common.base.p.s(this.t), this.j, (k2) com.google.common.base.p.s(this.x));
        gVar.g(aVar);
        if (this.l != -9223372036854775807L) {
            gVar.g(null);
        }
        return gVar;
    }

    private l6.g x(List<DrmInitData.SchemeData> list, boolean z, t.a aVar, boolean z2) {
        l6.g gVarW = w(list, z, aVar);
        if (u(gVarW) && !this.o.isEmpty()) {
            D();
            G(gVarW, aVar);
            gVarW = w(list, z, aVar);
        }
        if (!u(gVarW) || !z2 || this.n.isEmpty()) {
            return gVarW;
        }
        E();
        if (!this.o.isEmpty()) {
            D();
        }
        G(gVarW, aVar);
        return w(list, z, aVar);
    }

    private static List<DrmInitData.SchemeData> y(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.d);
        for (int i = 0; i < drmInitData.d; i++) {
            DrmInitData.SchemeData schemeDataE = drmInitData.e(i);
            if ((schemeDataE.d(uuid) || (x5.f.c.equals(uuid) && schemeDataE.d(x5.f.b))) && (schemeDataE.e != null || z)) {
                arrayList.add(schemeDataE);
            }
        }
        return arrayList;
    }

    private synchronized void z(Looper looper) {
        try {
            Looper looper2 = this.t;
            if (looper2 == null) {
                this.t = looper;
                this.u = new Handler(looper);
            } else {
                com.google.common.base.p.y(looper2 == looper);
                com.google.common.base.p.s(this.u);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void F(int i, byte[] bArr) {
        com.google.common.base.p.y(this.m.isEmpty());
        if (i == 1 || i == 3) {
            com.google.common.base.p.s(bArr);
        }
        this.v = i;
        this.w = bArr;
    }

    @Override // l6.u
    public final void f() {
        H(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            a0 a0VarA = this.c.a(this.b);
            this.q = a0VarA;
            a0VarA.c(new c());
        } else if (this.l != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                this.m.get(i2).g(null);
            }
        }
    }

    @Override // l6.u
    public m g(t.a aVar, androidx.media3.common.a aVar2) {
        H(false);
        com.google.common.base.p.y(this.p > 0);
        com.google.common.base.p.s(this.t);
        return t(this.t, aVar, aVar2, true);
    }

    @Override // l6.u
    public u.b h(t.a aVar, androidx.media3.common.a aVar2) {
        com.google.common.base.p.y(this.p > 0);
        com.google.common.base.p.s(this.t);
        f fVar = new f(aVar);
        fVar.d(aVar2);
        return fVar;
    }

    @Override // l6.u
    public int i(androidx.media3.common.a aVar) {
        H(false);
        int i = ((a0) com.google.common.base.p.s(this.q)).i();
        DrmInitData drmInitData = aVar.s;
        if (drmInitData == null) {
            if (t0.Q0(this.g, x5.v.k(aVar.o)) == -1) {
                return 0;
            }
        } else if (!v(drmInitData)) {
            return 1;
        }
        return i;
    }

    @Override // l6.u
    public void j(Looper looper, k2 k2Var) {
        z(looper);
        this.x = k2Var;
    }

    @Override // l6.u
    public final void release() {
        H(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((l6.g) arrayList.get(i2)).b(null);
            }
        }
        E();
        C();
    }

    private h(UUID uuid, a0.c cVar, j0 j0Var, HashMap<String, String> map, boolean z, int[] iArr, boolean z2, androidx.media3.exoplayer.upstream.k kVar, long j) {
        com.google.common.base.p.s(uuid);
        com.google.common.base.p.e(!x5.f.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.b = uuid;
        this.c = cVar;
        this.d = j0Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = kVar;
        this.i = new g();
        this.k = new C0209h();
        this.v = 0;
        this.m = new ArrayList();
        this.n = u1.i();
        this.o = u1.i();
        this.l = j;
    }
}
