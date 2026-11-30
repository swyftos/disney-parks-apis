package androidx.media3.exoplayer.offline;

import a7.o;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.i2;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.m;
import androidx.media3.exoplayer.trackselection.n;
import androidx.media3.exoplayer.trackselection.u;
import androidx.media3.exoplayer.trackselection.x;
import androidx.media3.exoplayer.trackselection.y;
import com.google.common.base.p;
import com.google.common.base.w;
import com.google.common.collect.b2;
import e7.n0;
import e7.v;
import f6.h0;
import f6.j0;
import g6.k2;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x5.e0;
import x5.f0;
import x5.g0;
import x5.r;
import z5.t0;
import z6.c0;
import z6.d0;
import z6.l1;
import z6.w0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d {
    public static final n.e r;

    @Deprecated
    public static final n.e s;
    private final r.h a;
    private final d0 b;
    private final int c;
    private final n d;
    private final h0 e;
    private final boolean f;
    private final SparseIntArray g;
    private final Handler h;
    private final x5.d0.c i;
    private boolean j;
    private boolean k;
    private b l;
    private g m;
    private l1[] n;
    private u.a[] o;
    private List<androidx.media3.exoplayer.trackselection.r>[][] p;
    private List<androidx.media3.exoplayer.trackselection.r>[][] q;

    public interface b {
        void onPrepareError(d dVar, IOException iOException);

        void onPrepared(d dVar, boolean z);
    }

    private static final class c extends androidx.media3.exoplayer.trackselection.c {

        private static final class a implements androidx.media3.exoplayer.trackselection.r.b {
            private a() {
            }

            @Override // androidx.media3.exoplayer.trackselection.r.b
            public androidx.media3.exoplayer.trackselection.r[] createTrackSelections(androidx.media3.exoplayer.trackselection.r.a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, d0.b bVar, x5.d0 d0Var) {
                androidx.media3.exoplayer.trackselection.r[] rVarArr = new androidx.media3.exoplayer.trackselection.r[aVarArr.length];
                for (int i = 0; i < aVarArr.length; i++) {
                    androidx.media3.exoplayer.trackselection.r.a aVar = aVarArr[i];
                    rVarArr[i] = aVar == null ? null : new c(aVar.a, aVar.b);
                }
                return rVarArr;
            }
        }

        public c(e0 e0Var, int[] iArr) {
            super(e0Var, iArr);
        }

        @Override // androidx.media3.exoplayer.trackselection.r
        public int getSelectedIndex() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.r
        public Object getSelectionData() {
            return null;
        }

        @Override // androidx.media3.exoplayer.trackselection.r
        public int getSelectionReason() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.r
        public void updateSelectedTrack(long j, long j2, long j3, List<? extends a7.n> list, o[] oVarArr) {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.d$d, reason: collision with other inner class name */
    public static final class C0019d {
        private c6.g.a a;
        private j0 b;
        private l6.u d;
        private boolean f;
        private g0 c = d.r;
        private w<androidx.media3.exoplayer.util.b> e = null;

        public d a(r rVar) {
            boolean zV = d.v((r.h) p.s(rVar.b));
            p.d(zV || this.a != null);
            d0 d0VarO = (zV && this.a == null) ? null : d.o(rVar, (c6.g.a) t0.i(this.a), this.d, this.e);
            g0 g0Var = this.c;
            j0 j0Var = this.b;
            return new d(rVar, d0VarO, g0Var, j0Var != null ? new f6.e.b(j0Var).c() : new h(new i2[0]), this.f);
        }

        public C0019d b(c6.g.a aVar) {
            this.a = aVar;
            return this;
        }

        public C0019d c(j0 j0Var) {
            this.b = j0Var;
            return this;
        }

        public C0019d d(g0 g0Var) {
            this.c = g0Var;
            return this;
        }
    }

    private static final class e implements androidx.media3.exoplayer.upstream.d {
        private e() {
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public void a(androidx.media3.exoplayer.upstream.d.a aVar) {
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public long b() {
            return 0L;
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public void g(Handler handler, androidx.media3.exoplayer.upstream.d.a aVar) {
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public c6.d0 h() {
            return null;
        }
    }

    public static class f extends IOException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class g implements d0.c, w0.c, c0.a, Handler.Callback {
        private final d0 a;
        private final d b;
        private final androidx.media3.exoplayer.upstream.b c = new androidx.media3.exoplayer.upstream.g(true, 65536);
        private final ArrayList<c0> d = new ArrayList<>();
        private final Handler e = t0.C(new Handler.Callback() { // from class: androidx.media3.exoplayer.offline.e
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.e(message);
            }
        });
        private final HandlerThread f;
        private final Handler g;
        public x5.d0 h;
        public n0 i;
        public c0[] j;
        private boolean k;

        public g(d0 d0Var, d dVar) {
            this.a = d0Var;
            this.b = dVar;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
            this.f = handlerThread;
            handlerThread.start();
            Handler handlerY = t0.y(handlerThread.getLooper(), this);
            this.g = handlerY;
            handlerY.sendEmptyMessage(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e(Message message) {
            if (this.k) {
                return false;
            }
            int i = message.what;
            if (i == 1) {
                try {
                    this.b.y();
                } catch (m e) {
                    this.e.obtainMessage(2, new IOException((Throwable) e)).sendToTarget();
                }
                return true;
            }
            if (i != 2) {
                return false;
            }
            g();
            this.b.x((IOException) t0.i(message.obj));
            return true;
        }

        @Override // z6.w0.c
        public void b(d0 d0Var, n0 n0Var) {
            this.i = n0Var;
        }

        @Override // z6.d0.c
        public void c(d0 d0Var, x5.d0 d0Var2) {
            c0[] c0VarArr;
            if (this.h != null) {
                return;
            }
            if (d0Var2.n(0, new x5.d0.c()).f()) {
                this.e.obtainMessage(2, new f()).sendToTarget();
                return;
            }
            this.h = d0Var2;
            this.j = new c0[d0Var2.i()];
            int i = 0;
            while (true) {
                c0VarArr = this.j;
                if (i >= c0VarArr.length) {
                    break;
                }
                c0 c0VarC = this.a.c(new d0.b(d0Var2.m(i)), this.c, 0L);
                this.j[i] = c0VarC;
                this.d.add(c0VarC);
                i++;
            }
            for (c0 c0Var : c0VarArr) {
                c0Var.s(this, 0L);
            }
        }

        @Override // z6.c1.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void k(c0 c0Var) {
            if (this.d.contains(c0Var)) {
                this.g.obtainMessage(3, c0Var).sendToTarget();
            }
        }

        public void g() {
            if (this.k) {
                return;
            }
            this.k = true;
            this.g.sendEmptyMessage(4);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                d0 d0Var = this.a;
                if (d0Var instanceof w0) {
                    ((w0) d0Var).J(this);
                }
                this.a.j(this, null, k2.c);
                this.g.sendEmptyMessage(2);
                return true;
            }
            int i2 = 0;
            if (i == 2) {
                try {
                    if (this.j == null) {
                        this.a.g();
                    } else {
                        while (i2 < this.d.size()) {
                            this.d.get(i2).u();
                            i2++;
                        }
                    }
                    this.g.sendEmptyMessageDelayed(2, 100L);
                } catch (IOException e) {
                    this.e.obtainMessage(2, e).sendToTarget();
                }
                return true;
            }
            if (i == 3) {
                c0 c0Var = (c0) message.obj;
                if (this.d.contains(c0Var)) {
                    c0Var.g(new k1.b().f(0L).d());
                }
                return true;
            }
            if (i != 4) {
                return false;
            }
            c0[] c0VarArr = this.j;
            if (c0VarArr != null) {
                int length = c0VarArr.length;
                while (i2 < length) {
                    this.a.b(c0VarArr[i2]);
                    i2++;
                }
            }
            d0 d0Var2 = this.a;
            if (d0Var2 instanceof w0) {
                ((w0) d0Var2).G();
            }
            this.a.f(this);
            this.g.removeCallbacksAndMessages(null);
            this.f.quit();
            return true;
        }

        @Override // z6.c0.a
        public void i(c0 c0Var) {
            this.d.remove(c0Var);
            if (this.d.isEmpty()) {
                this.g.removeMessages(2);
                this.e.sendEmptyMessage(1);
            }
        }
    }

    private static final class h implements h0 {
        private final i2[] a;

        @Override // f6.h0
        public i2[] a() {
            return this.a;
        }

        @Override // f6.h0
        public void release() {
        }

        @Override // f6.h0
        public int size() {
            return this.a.length;
        }

        private h(i2[] i2VarArr) {
            this.a = i2VarArr;
        }
    }

    static {
        n.e eVarJ = n.e.O0.a().x0(true).v0(false).J();
        r = eVarJ;
        s = eVarJ;
    }

    public d(r rVar, d0 d0Var, g0 g0Var, h0 h0Var, boolean z) {
        this.a = (r.h) p.s(rVar.b);
        this.b = d0Var;
        this.c = d0Var == null ? 0 : d0Var instanceof w0 ? 1 : 2;
        n nVar = new n(g0Var, new c.a());
        this.d = nVar;
        this.e = h0Var;
        this.f = z;
        this.g = new SparseIntArray();
        nVar.e(new x.a() { // from class: s6.e
            @Override // androidx.media3.exoplayer.trackselection.x.a
            public final void c() {
                androidx.media3.exoplayer.offline.d.a();
            }
        }, new e());
        this.h = t0.B();
        this.i = new x5.d0.c();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private y B(int i) {
        y yVarK = this.d.k(this.e.a(), this.n[i], new d0.b(this.m.h.m(i)), this.m.h);
        for (int i2 = 0; i2 < yVarK.a; i2++) {
            androidx.media3.exoplayer.trackselection.r rVar = yVarK.c[i2];
            if (rVar != null) {
                List<androidx.media3.exoplayer.trackselection.r> list = this.p[i][i2];
                int i3 = 0;
                while (true) {
                    if (i3 >= list.size()) {
                        list.add(rVar);
                        break;
                    }
                    androidx.media3.exoplayer.trackselection.r rVar2 = list.get(i3);
                    if (rVar2.getTrackGroup().equals(rVar.getTrackGroup())) {
                        this.g.clear();
                        for (int i4 = 0; i4 < rVar2.length(); i4++) {
                            this.g.put(rVar2.getIndexInTrackGroup(i4), 0);
                        }
                        for (int i5 = 0; i5 < rVar.length(); i5++) {
                            this.g.put(rVar.getIndexInTrackGroup(i5), 0);
                        }
                        int[] iArr = new int[this.g.size()];
                        for (int i10 = 0; i10 < this.g.size(); i10++) {
                            iArr[i10] = this.g.keyAt(i10);
                        }
                        list.set(i3, new c(rVar2.getTrackGroup(), iArr));
                        break;
                    }
                    i3++;
                }
            }
        }
        if (this.f) {
            w(i, yVarK);
        }
        return yVarK;
    }

    private void C() {
        this.j = true;
        this.k = true;
    }

    private void D() {
        this.j = true;
    }

    public static /* synthetic */ void a() {
    }

    public static /* synthetic */ l6.u c(l6.u uVar, r rVar) {
        return uVar;
    }

    public static /* synthetic */ void e(d dVar, b bVar) {
        dVar.getClass();
        bVar.onPrepared(dVar, false);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void k(int i, g0 g0Var) {
        this.d.m(g0Var);
        B(i);
        b2 b2VarH = g0Var.H.t().h();
        while (b2VarH.hasNext()) {
            this.d.m(g0Var.a().S((f0) b2VarH.next()).J());
            B(i);
        }
    }

    private void l() {
        p.y(this.c != 0);
        p.y(this.j);
    }

    private void m() {
        p.y(this.c == 2);
        p.y(this.j);
        p.y(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d0 o(r rVar, c6.g.a aVar, final l6.u uVar, w<androidx.media3.exoplayer.util.b> wVar) {
        d0.a bVar = v((r.h) p.s(rVar.b)) ? new w0.b(aVar) : new z6.r(aVar, v.a);
        if (wVar != null) {
            bVar.h(wVar);
        }
        if (uVar != null) {
            bVar.d(new l6.w() { // from class: s6.c
                @Override // l6.w
                public final l6.u get(x5.r rVar2) {
                    return androidx.media3.exoplayer.offline.d.c(uVar, rVar2);
                }
            });
        }
        return bVar.g(rVar);
    }

    @Deprecated
    public static d p(r rVar, g0 g0Var, j0 j0Var, c6.g.a aVar) {
        return new C0019d().b(aVar).d(g0Var).c(j0Var).a(rVar);
    }

    @Deprecated
    public static n.e q(Context context) {
        return r;
    }

    private DownloadRequest.b s(String str, byte[] bArr) {
        DownloadRequest.b bVarE = new DownloadRequest.b(str, this.a.a).e(this.a.b);
        r.f fVar = this.a.c;
        DownloadRequest.b bVarC = bVarE.d(fVar != null ? fVar.c() : null).b(this.a.e).c(bArr);
        if (this.c == 2) {
            m();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int length = this.p.length;
            for (int i = 0; i < length; i++) {
                arrayList2.clear();
                int length2 = this.p[i].length;
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList2.addAll(this.p[i][i2]);
                }
                arrayList.addAll(this.m.j[i].j(arrayList2));
            }
            bVarC.f(arrayList);
        }
        return bVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v(r.h hVar) {
        return t0.D0(hVar.a, hVar.b) == 4;
    }

    private static void w(int i, y yVar) {
        z5.v.b("DownloadHelper", "Track selections changed, period index: " + i + ", tracks [");
        com.google.common.collect.j0 j0VarA = yVar.d.a();
        for (int i2 = 0; i2 < j0VarA.size(); i2++) {
            x5.h0.a aVar = (x5.h0.a) j0VarA.get(i2);
            z5.v.b("DownloadHelper", "  group [");
            for (int i3 = 0; i3 < aVar.a; i3++) {
                String str = aVar.h(i3) ? "[X]" : "[ ]";
                z5.v.b("DownloadHelper", "    " + str + " Track:" + i3 + ", " + androidx.media3.common.a.h(aVar.b(i3)) + ", supported=" + t0.e0(aVar.c(i3)));
            }
            z5.v.b("DownloadHelper", "  ]");
        }
        z5.v.b("DownloadHelper", "]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(final IOException iOException) {
        ((Handler) p.s(this.h)).post(new Runnable() { // from class: s6.g
            @Override // java.lang.Runnable
            public final void run() {
                androidx.media3.exoplayer.offline.d dVar = this.a;
                ((androidx.media3.exoplayer.offline.d.b) com.google.common.base.p.s(dVar.l)).onPrepareError(dVar, iOException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    public void y() {
        p.s(this.m);
        p.s(this.m.j);
        p.s(this.m.h);
        int i = this.c;
        final boolean z = false;
        if (i == 2) {
            int length = this.m.j.length;
            int size = this.e.size();
            this.p = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            this.q = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            for (int i2 = 0; i2 < length; i2++) {
                for (int i3 = 0; i3 < size; i3++) {
                    this.p[i2][i3] = new ArrayList();
                    this.q[i2][i3] = Collections.unmodifiableList(this.p[i2][i3]);
                }
            }
            this.n = new l1[length];
            this.o = new u.a[length];
            for (int i4 = 0; i4 < length; i4++) {
                this.n[i4] = this.m.j[i4].q();
                this.d.i(B(i4).e);
                this.o[i4] = (u.a) p.s(this.d.o());
            }
            C();
            z = true;
        } else {
            p.y(i == 1);
            p.s(this.m.i);
            D();
        }
        ((Handler) p.s(this.h)).post(new Runnable() { // from class: s6.f
            @Override // java.lang.Runnable
            public final void run() {
                androidx.media3.exoplayer.offline.d dVar = this.a;
                ((androidx.media3.exoplayer.offline.d.b) com.google.common.base.p.s(dVar.l)).onPrepared(dVar, z);
            }
        });
    }

    public void A() {
        g gVar = this.m;
        if (gVar != null) {
            gVar.g();
        }
        this.d.j();
        this.e.release();
    }

    public void j(int i, int i2, n.e eVar, List<n.g> list) {
        try {
            m();
            n.e.a aVarA = eVar.a();
            int i3 = 0;
            while (i3 < this.o[i].d()) {
                aVarA.D0(i3, i3 != i2);
                i3++;
            }
            if (list.isEmpty()) {
                k(i, aVarA.J());
                return;
            }
            l1 l1VarF = this.o[i].f(i2);
            for (int i4 = 0; i4 < list.size(); i4++) {
                aVarA.E0(i2, l1VarF, list.get(i4));
                k(i, aVarA.J());
            }
        } catch (m e2) {
            throw new IllegalStateException((Throwable) e2);
        }
    }

    public void n(int i) {
        m();
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            this.p[i][i2].clear();
        }
    }

    public DownloadRequest r(String str, byte[] bArr) {
        return s(str, bArr).a();
    }

    public u.a t(int i) {
        m();
        return this.o[i];
    }

    public int u() {
        if (this.c == 0) {
            return 0;
        }
        l();
        return this.m.j.length;
    }

    public void z(final b bVar) {
        p.y(this.l == null);
        this.l = bVar;
        if (this.c != 0) {
            this.m = new g((d0) p.s(this.b), this);
        } else {
            this.h.post(new Runnable() { // from class: s6.d
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.media3.exoplayer.offline.d.e(this.a, bVar);
                }
            });
        }
    }
}
