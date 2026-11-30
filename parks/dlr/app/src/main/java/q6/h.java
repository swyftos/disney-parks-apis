package q6;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.DrmInitData;
import com.google.common.collect.d3;
import com.google.common.collect.e1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import h6.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class h implements u {
    private final UUID b;
    private final a0.c c;
    private final j0 d;
    private final HashMap<String, String> e;
    private final boolean f;
    private final int[] g;
    private final boolean h;
    private final g i;
    private final f7.k j;
    private final C0286h k;
    private final long l;
    private final List<q6.g> m;
    private final Set<f> n;
    private final Set<q6.g> o;
    private int p;
    private a0 q;
    private q6.g r;
    private q6.g s;
    private Looper t;
    private Handler u;
    private int v;
    private byte[] w;
    private k2 x;
    volatile d y;

    public static final class b {
        private boolean d;
        private final HashMap<String, String> a = new HashMap<>();
        private UUID b = e6.f.d;
        private a0.c c = f0.d;
        private int[] e = new int[0];
        private boolean f = true;
        private f7.k g = new f7.j();
        private long h = 300000;

        public h a(j0 j0Var) {
            return new h(this.b, this.c, j0Var, this.a, this.d, this.e, this.f, this.g, this.h);
        }

        public b b(f7.k kVar) {
            this.g = (f7.k) com.google.common.base.s.s(kVar);
            return this;
        }

        public b c(boolean z) {
            this.d = z;
            return this;
        }

        public b d(boolean z) {
            this.f = z;
            return this;
        }

        public b e(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                com.google.common.base.s.d(z);
            }
            this.e = (int[]) iArr.clone();
            return this;
        }

        public b f(UUID uuid, a0.c cVar) {
            this.b = (UUID) com.google.common.base.s.s(uuid);
            this.c = (a0.c) com.google.common.base.s.s(cVar);
            return this;
        }
    }

    private class c implements a0.b {
        private c() {
        }

        @Override // q6.a0.b
        public void a(a0 a0Var, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((d) com.google.common.base.s.s(h.this.y)).obtainMessage(i, bArr).sendToTarget();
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
            for (q6.g gVar : h.this.m) {
                if (gVar.r(bArr)) {
                    gVar.x(message.what);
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
            fVar.c = hVar.s((Looper) com.google.common.base.s.s(hVar.t), fVar.b, aVar, false);
            h.this.n.add(fVar);
        }

        public static /* synthetic */ void c(f fVar) {
            if (fVar.d) {
                return;
            }
            m mVar = fVar.c;
            if (mVar != null) {
                mVar.c(fVar.b);
            }
            h.this.n.remove(fVar);
            fVar.d = true;
        }

        public void d(final androidx.media3.common.a aVar) {
            ((Handler) com.google.common.base.s.s(h.this.u)).post(new Runnable() { // from class: q6.i
                @Override // java.lang.Runnable
                public final void run() {
                    h.f.b(this.a, aVar);
                }
            });
        }

        @Override // q6.u.b
        public void release() {
            q0.f1((Handler) com.google.common.base.s.s(h.this.u), new Runnable() { // from class: q6.j
                @Override // java.lang.Runnable
                public final void run() {
                    h.f.c(this.a);
                }
            });
        }
    }

    private class g implements q6.g.a {
        private final Set<q6.g> a = new HashSet();
        private q6.g b;

        public g() {
        }

        @Override // q6.g.a
        public void a(q6.g gVar) {
            this.a.add(gVar);
            if (this.b != null) {
                return;
            }
            this.b = gVar;
            gVar.D();
        }

        public void b(q6.g gVar) {
            this.a.remove(gVar);
            if (this.b == gVar) {
                this.b = null;
                if (this.a.isEmpty()) {
                    return;
                }
                q6.g next = this.a.iterator().next();
                this.b = next;
                next.D();
            }
        }

        @Override // q6.g.a
        public void onProvisionCompleted() {
            this.b = null;
            v0 v0VarR = v0.r(this.a);
            this.a.clear();
            d3 d3VarJ = v0VarR.j();
            while (d3VarJ.hasNext()) {
                ((q6.g) d3VarJ.next()).y();
            }
        }

        @Override // q6.g.a
        public void onProvisionError(Exception exc, boolean z) {
            this.b = null;
            v0 v0VarR = v0.r(this.a);
            this.a.clear();
            d3 d3VarJ = v0VarR.j();
            while (d3VarJ.hasNext()) {
                ((q6.g) d3VarJ.next()).z(exc, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q6.h$h, reason: collision with other inner class name */
    class C0286h implements q6.g.b {
        private C0286h() {
        }

        @Override // q6.g.b
        public void a(q6.g gVar, int i) {
            if (h.this.l != -9223372036854775807L) {
                h.this.o.remove(gVar);
                ((Handler) com.google.common.base.s.s(h.this.u)).removeCallbacksAndMessages(gVar);
            }
        }

        @Override // q6.g.b
        public void b(final q6.g gVar, int i) {
            if (i == 1 && h.this.p > 0 && h.this.l != -9223372036854775807L) {
                h.this.o.add(gVar);
                ((Handler) com.google.common.base.s.s(h.this.u)).postAtTime(new Runnable() { // from class: q6.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        gVar.c(null);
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
                h.this.i.b(gVar);
                if (h.this.l != -9223372036854775807L) {
                    ((Handler) com.google.common.base.s.s(h.this.u)).removeCallbacksAndMessages(gVar);
                    h.this.o.remove(gVar);
                }
            }
            h.this.B();
        }
    }

    private void A(Looper looper) {
        if (this.y == null) {
            this.y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            ((a0) com.google.common.base.s.s(this.q)).release();
            this.q = null;
        }
    }

    private void C() {
        d3 d3VarJ = e1.s(this.o).j();
        while (d3VarJ.hasNext()) {
            ((m) d3VarJ.next()).c(null);
        }
    }

    private void D() {
        d3 d3VarJ = e1.s(this.n).j();
        while (d3VarJ.hasNext()) {
            ((f) d3VarJ.next()).release();
        }
    }

    private void F(m mVar, t.a aVar) {
        mVar.c(aVar);
        if (this.l != -9223372036854775807L) {
            mVar.c(null);
        }
    }

    private void G(boolean z) {
        if (z && this.t == null) {
            h6.t.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) com.google.common.base.s.s(this.t)).getThread()) {
            h6.t.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public m s(Looper looper, t.a aVar, androidx.media3.common.a aVar2, boolean z) {
        List<DrmInitData.SchemeData> listX;
        A(looper);
        DrmInitData drmInitData = aVar2.s;
        if (drmInitData == null) {
            return z(e6.v.k(aVar2.o), z);
        }
        q6.g gVar = null;
        Object[] objArr = 0;
        if (this.w == null) {
            listX = x((DrmInitData) com.google.common.base.s.s(drmInitData), this.b, false);
            if (listX.isEmpty()) {
                e eVar = new e(this.b);
                h6.t.d("DefaultDrmSessionMgr", "DRM error", eVar);
                if (aVar != null) {
                    aVar.l(eVar);
                }
                return new z(new m.a(eVar, 6003));
            }
        } else {
            listX = null;
        }
        if (this.f) {
            for (q6.g gVar2 : this.m) {
                if (Objects.equals(gVar2.a, listX)) {
                    gVar = gVar2;
                    break;
                }
            }
        } else {
            gVar = this.s;
        }
        if (gVar != null) {
            gVar.a(aVar);
            return gVar;
        }
        q6.g gVarW = w(listX, false, aVar, z);
        if (!this.f) {
            this.s = gVarW;
        }
        this.m.add(gVarW);
        return gVarW;
    }

    private static boolean t(m mVar) {
        if (mVar.getState() != 1) {
            return false;
        }
        Throwable cause = ((m.a) com.google.common.base.s.s(mVar.getError())).getCause();
        return (cause instanceof ResourceBusyException) || x.e(cause);
    }

    private boolean u(DrmInitData drmInitData) {
        if (this.w != null) {
            return true;
        }
        if (x(drmInitData, this.b, true).isEmpty()) {
            if (drmInitData.d != 1 || !drmInitData.e(0).d(e6.f.b)) {
                return false;
            }
            h6.t.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.b);
        }
        String str = drmInitData.c;
        if (str == null || "cenc".equals(str) || "cbcs".equals(str)) {
            return true;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private q6.g v(List<DrmInitData.SchemeData> list, boolean z, t.a aVar) {
        com.google.common.base.s.s(this.q);
        q6.g gVar = new q6.g(this.b, this.q, this.i, this.k, list, this.v, this.h | z, z, this.w, this.e, this.d, (Looper) com.google.common.base.s.s(this.t), this.j, (k2) com.google.common.base.s.s(this.x));
        gVar.a(aVar);
        if (this.l != -9223372036854775807L) {
            gVar.a(null);
        }
        return gVar;
    }

    private q6.g w(List<DrmInitData.SchemeData> list, boolean z, t.a aVar, boolean z2) {
        q6.g gVarV = v(list, z, aVar);
        if (t(gVarV) && !this.o.isEmpty()) {
            C();
            F(gVarV, aVar);
            gVarV = v(list, z, aVar);
        }
        if (!t(gVarV) || !z2 || this.n.isEmpty()) {
            return gVarV;
        }
        D();
        if (!this.o.isEmpty()) {
            C();
        }
        F(gVarV, aVar);
        return v(list, z, aVar);
    }

    private static List<DrmInitData.SchemeData> x(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.d);
        for (int i = 0; i < drmInitData.d; i++) {
            DrmInitData.SchemeData schemeDataE = drmInitData.e(i);
            if ((schemeDataE.d(uuid) || (e6.f.c.equals(uuid) && schemeDataE.d(e6.f.b))) && (schemeDataE.e != null || z)) {
                arrayList.add(schemeDataE);
            }
        }
        return arrayList;
    }

    private synchronized void y(Looper looper) {
        try {
            Looper looper2 = this.t;
            if (looper2 == null) {
                this.t = looper;
                this.u = new Handler(looper);
            } else {
                com.google.common.base.s.y(looper2 == looper);
                com.google.common.base.s.s(this.u);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private m z(int i, boolean z) {
        a0 a0Var = (a0) com.google.common.base.s.s(this.q);
        if ((a0Var.getCryptoType() == 2 && b0.d) || q0.Q0(this.g, i) == -1 || a0Var.getCryptoType() == 1) {
            return null;
        }
        q6.g gVar = this.r;
        if (gVar == null) {
            q6.g gVarW = w(v0.y(), true, null, z);
            this.m.add(gVarW);
            this.r = gVarW;
        } else {
            gVar.a(null);
        }
        return this.r;
    }

    public void E(int i, byte[] bArr) {
        com.google.common.base.s.y(this.m.isEmpty());
        if (i == 1 || i == 3) {
            com.google.common.base.s.s(bArr);
        }
        this.v = i;
        this.w = bArr;
    }

    @Override // q6.u
    public u.b a(t.a aVar, androidx.media3.common.a aVar2) {
        com.google.common.base.s.y(this.p > 0);
        com.google.common.base.s.s(this.t);
        f fVar = new f(aVar);
        fVar.d(aVar2);
        return fVar;
    }

    @Override // q6.u
    public int b(androidx.media3.common.a aVar) {
        G(false);
        int cryptoType = ((a0) com.google.common.base.s.s(this.q)).getCryptoType();
        DrmInitData drmInitData = aVar.s;
        if (drmInitData == null) {
            if (q0.Q0(this.g, e6.v.k(aVar.o)) == -1) {
                return 0;
            }
        } else if (!u(drmInitData)) {
            return 1;
        }
        return cryptoType;
    }

    @Override // q6.u
    public void c(Looper looper, k2 k2Var) {
        y(looper);
        this.x = k2Var;
    }

    @Override // q6.u
    public m d(t.a aVar, androidx.media3.common.a aVar2) {
        G(false);
        com.google.common.base.s.y(this.p > 0);
        com.google.common.base.s.s(this.t);
        return s(this.t, aVar, aVar2, true);
    }

    @Override // q6.u
    public final void prepare() {
        G(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            a0 a0VarAcquireExoMediaDrm = this.c.acquireExoMediaDrm(this.b);
            this.q = a0VarAcquireExoMediaDrm;
            a0VarAcquireExoMediaDrm.b(new c());
        } else if (this.l != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                this.m.get(i2).a(null);
            }
        }
    }

    @Override // q6.u
    public final void release() {
        G(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((q6.g) arrayList.get(i2)).c(null);
            }
        }
        D();
        B();
    }

    private h(UUID uuid, a0.c cVar, j0 j0Var, HashMap<String, String> map, boolean z, int[] iArr, boolean z2, f7.k kVar, long j) {
        com.google.common.base.s.s(uuid);
        com.google.common.base.s.e(!e6.f.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.b = uuid;
        this.c = cVar;
        this.d = j0Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = kVar;
        this.i = new g();
        this.k = new C0286h();
        this.v = 0;
        this.m = new ArrayList();
        this.n = t2.l();
        this.o = t2.l();
        this.l = j;
    }
}
