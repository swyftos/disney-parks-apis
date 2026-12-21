package R0;

import M0.C1466a;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: R0.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C1724q0 implements t1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p254t5.r<String> f10398i = new p254t5.r() { // from class: R0.p0
        @Override // p254t5.r
        public final Object get() {
            return C1724q0.m();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f10399j = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J0.E.c f10400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final J0.E.b f10401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, a> f10402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p254t5.r<String> f10403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t1.a f10404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J0.E f10405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f10406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f10407h;

    /* JADX INFO: renamed from: R0.q0$a */
    /* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f10410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.exoplayer.source.r.b f10411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f10412e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10413f;

        public a(String str, int i10, androidx.media3.exoplayer.source.r.b bVar) {
            this.f10408a = str;
            this.f10409b = i10;
            this.f10410c = bVar == null ? -1L : bVar.f20667d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f10411d = bVar;
        }

        private int l(J0.E e10, J0.E e11, int i10) {
            if (i10 >= e10.p()) {
                if (i10 < e11.p()) {
                    return i10;
                }
                return -1;
            }
            e10.n(i10, C1724q0.this.f10400a);
            for (int i11 = C1724q0.this.f10400a.f3161n; i11 <= C1724q0.this.f10400a.f3162o; i11++) {
                int iB = e11.b(e10.m(i11));
                if (iB != -1) {
                    return e11.f(iB, C1724q0.this.f10401b).f3127c;
                }
            }
            return -1;
        }

        public boolean i(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            if (bVar == null) {
                return i10 == this.f10409b;
            }
            androidx.media3.exoplayer.source.r.b bVar2 = this.f10411d;
            if (bVar2 == null) {
                return !bVar.b() && bVar.f20667d == this.f10410c;
            }
            return bVar.f20667d == bVar2.f20667d && bVar.f20665b == bVar2.f20665b && bVar.f20666c == bVar2.f20666c;
        }

        public boolean j(InterfaceC1693b.a aVar) {
            androidx.media3.exoplayer.source.r.b bVar = aVar.f10315d;
            if (bVar == null) {
                return this.f10409b != aVar.f10314c;
            }
            long j10 = this.f10410c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f20667d > j10) {
                return true;
            }
            if (this.f10411d == null) {
                return false;
            }
            int iB = aVar.f10313b.b(bVar.f20664a);
            int iB2 = aVar.f10313b.b(this.f10411d.f20664a);
            androidx.media3.exoplayer.source.r.b bVar2 = aVar.f10315d;
            if (bVar2.f20667d < this.f10411d.f20667d || iB < iB2) {
                return false;
            }
            if (iB > iB2) {
                return true;
            }
            if (!bVar2.b()) {
                int i10 = aVar.f10315d.f20668e;
                return i10 == -1 || i10 > this.f10411d.f20665b;
            }
            androidx.media3.exoplayer.source.r.b bVar3 = aVar.f10315d;
            int i11 = bVar3.f20665b;
            int i12 = bVar3.f20666c;
            androidx.media3.exoplayer.source.r.b bVar4 = this.f10411d;
            int i13 = bVar4.f20665b;
            return i11 > i13 || (i11 == i13 && i12 > bVar4.f20666c);
        }

        public void k(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            if (this.f10410c != -1 || i10 != this.f10409b || bVar == null || bVar.f20667d < C1724q0.this.n()) {
                return;
            }
            this.f10410c = bVar.f20667d;
        }

        public boolean m(J0.E e10, J0.E e11) {
            int iL = l(e10, e11, this.f10409b);
            this.f10409b = iL;
            if (iL == -1) {
                return false;
            }
            androidx.media3.exoplayer.source.r.b bVar = this.f10411d;
            return bVar == null || e11.b(bVar.f20664a) != -1;
        }
    }

    public C1724q0() {
        this(f10398i);
    }

    private void l(a aVar) {
        if (aVar.f10410c != -1) {
            this.f10407h = aVar.f10410c;
        }
        this.f10406g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m() {
        byte[] bArr = new byte[12];
        f10399j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long n() {
        a aVar = this.f10402c.get(this.f10406g);
        return (aVar == null || aVar.f10410c == -1) ? this.f10407h + 1 : aVar.f10410c;
    }

    private a o(int i10, androidx.media3.exoplayer.source.r.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f10402c.values()) {
            aVar2.k(i10, bVar);
            if (aVar2.i(i10, bVar)) {
                long j11 = aVar2.f10410c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) M0.G.h(aVar)).f10411d != null && aVar2.f10411d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f10403d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f10402c.put(str, aVar3);
        return aVar3;
    }

    @RequiresNonNull({"listener"})
    private void p(InterfaceC1693b.a aVar) {
        if (aVar.f10313b.q()) {
            String str = this.f10406g;
            if (str != null) {
                l((a) C1466a.e(this.f10402c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = this.f10402c.get(this.f10406g);
        a aVarO = o(aVar.f10314c, aVar.f10315d);
        this.f10406g = aVarO.f10408a;
        g(aVar);
        androidx.media3.exoplayer.source.r.b bVar = aVar.f10315d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f10410c == aVar.f10315d.f20667d && aVar2.f10411d != null && aVar2.f10411d.f20665b == aVar.f10315d.f20665b && aVar2.f10411d.f20666c == aVar.f10315d.f20666c) {
            return;
        }
        androidx.media3.exoplayer.source.r.b bVar2 = aVar.f10315d;
        this.f10404e.l(aVar, o(aVar.f10314c, new androidx.media3.exoplayer.source.r.b(bVar2.f20664a, bVar2.f20667d)).f10408a, aVarO.f10408a);
    }

    @Override // R0.t1
    public synchronized String a() {
        return this.f10406g;
    }

    @Override // R0.t1
    public synchronized void b(InterfaceC1693b.a aVar) {
        try {
            C1466a.e(this.f10404e);
            J0.E e10 = this.f10405f;
            this.f10405f = aVar.f10313b;
            Iterator<a> it = this.f10402c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m(e10, this.f10405f) || next.j(aVar)) {
                    it.remove();
                    if (next.f10412e) {
                        if (next.f10408a.equals(this.f10406g)) {
                            l(next);
                        }
                        this.f10404e.d0(aVar, next.f10408a, false);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // R0.t1
    public synchronized void c(InterfaceC1693b.a aVar) {
        t1.a aVar2;
        try {
            String str = this.f10406g;
            if (str != null) {
                l((a) C1466a.e(this.f10402c.get(str)));
            }
            Iterator<a> it = this.f10402c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.f10412e && (aVar2 = this.f10404e) != null) {
                    aVar2.d0(aVar, next.f10408a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // R0.t1
    public void d(t1.a aVar) {
        this.f10404e = aVar;
    }

    @Override // R0.t1
    public synchronized String e(J0.E e10, androidx.media3.exoplayer.source.r.b bVar) {
        return o(e10.h(bVar.f20664a, this.f10401b).f3127c, bVar).f10408a;
    }

    @Override // R0.t1
    public synchronized void f(InterfaceC1693b.a aVar, int i10) {
        try {
            C1466a.e(this.f10404e);
            boolean z10 = i10 == 0;
            Iterator<a> it = this.f10402c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.j(aVar)) {
                    it.remove();
                    if (next.f10412e) {
                        boolean zEquals = next.f10408a.equals(this.f10406g);
                        boolean z11 = z10 && zEquals && next.f10413f;
                        if (zEquals) {
                            l(next);
                        }
                        this.f10404e.d0(aVar, next.f10408a, z11);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // R0.t1
    public synchronized void g(InterfaceC1693b.a aVar) {
        C1466a.e(this.f10404e);
        if (aVar.f10313b.q()) {
            return;
        }
        androidx.media3.exoplayer.source.r.b bVar = aVar.f10315d;
        if (bVar != null) {
            if (bVar.f20667d < n()) {
                return;
            }
            a aVar2 = this.f10402c.get(this.f10406g);
            if (aVar2 != null && aVar2.f10410c == -1 && aVar2.f10409b != aVar.f10314c) {
                return;
            }
        }
        a aVarO = o(aVar.f10314c, aVar.f10315d);
        if (this.f10406g == null) {
            this.f10406g = aVarO.f10408a;
        }
        androidx.media3.exoplayer.source.r.b bVar2 = aVar.f10315d;
        if (bVar2 != null && bVar2.b()) {
            androidx.media3.exoplayer.source.r.b bVar3 = aVar.f10315d;
            androidx.media3.exoplayer.source.r.b bVar4 = new androidx.media3.exoplayer.source.r.b(bVar3.f20664a, bVar3.f20667d, bVar3.f20665b);
            a aVarO2 = o(aVar.f10314c, bVar4);
            if (!aVarO2.f10412e) {
                aVarO2.f10412e = true;
                aVar.f10313b.h(aVar.f10315d.f20664a, this.f10401b);
                this.f10404e.Z(new InterfaceC1693b.a(aVar.f10312a, aVar.f10313b, aVar.f10314c, bVar4, Math.max(0L, M0.G.h1(this.f10401b.f(aVar.f10315d.f20665b)) + this.f10401b.m()), aVar.f10317f, aVar.f10318g, aVar.f10319h, aVar.f10320i, aVar.f10321j), aVarO2.f10408a);
            }
        }
        if (!aVarO.f10412e) {
            aVarO.f10412e = true;
            this.f10404e.Z(aVar, aVarO.f10408a);
        }
        if (aVarO.f10408a.equals(this.f10406g) && !aVarO.f10413f) {
            aVarO.f10413f = true;
            this.f10404e.m(aVar, aVarO.f10408a);
        }
    }

    public C1724q0(p254t5.r<String> rVar) {
        this.f10403d = rVar;
        this.f10400a = new J0.E.c();
        this.f10401b = new J0.E.b();
        this.f10402c = new HashMap<>();
        this.f10405f = J0.E.f3116a;
        this.f10407h = -1L;
    }
}
