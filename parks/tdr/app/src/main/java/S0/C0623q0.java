package S0;

import N0.C0574a;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: S0.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0623q0 implements t1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u5.r<String> f4092i = new u5.r() { // from class: S0.p0
        public final Object get() {
            return C0623q0.m();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f4093j = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K0.E.c f4094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K0.E.b f4095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, a> f4096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u5.r<String> f4097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t1.a f4098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private K0.E f4099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f4100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4101h;

    /* JADX INFO: renamed from: S0.q0$a */
    /* JADX INFO: compiled from: DefaultPlaybackSessionManager.java */
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.exoplayer.source.r.b f4105d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4106e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4107f;

        public a(String str, int i5, androidx.media3.exoplayer.source.r.b bVar) {
            this.f4102a = str;
            this.f4103b = i5;
            this.f4104c = bVar == null ? -1L : bVar.f11315d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f4105d = bVar;
        }

        private int l(K0.E e5, K0.E e6, int i5) {
            if (i5 >= e5.p()) {
                if (i5 < e6.p()) {
                    return i5;
                }
                return -1;
            }
            e5.n(i5, C0623q0.this.f4094a);
            for (int i6 = C0623q0.this.f4094a.f1606n; i6 <= C0623q0.this.f4094a.f1607o; i6++) {
                int iB = e6.b(e5.m(i6));
                if (iB != -1) {
                    return e6.f(iB, C0623q0.this.f4095b).f1572c;
                }
            }
            return -1;
        }

        public boolean i(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            if (bVar == null) {
                return i5 == this.f4103b;
            }
            androidx.media3.exoplayer.source.r.b bVar2 = this.f4105d;
            if (bVar2 == null) {
                return !bVar.b() && bVar.f11315d == this.f4104c;
            }
            return bVar.f11315d == bVar2.f11315d && bVar.f11313b == bVar2.f11313b && bVar.f11314c == bVar2.f11314c;
        }

        public boolean j(InterfaceC0592b.a aVar) {
            androidx.media3.exoplayer.source.r.b bVar = aVar.f4009d;
            if (bVar == null) {
                return this.f4103b != aVar.f4008c;
            }
            long j5 = this.f4104c;
            if (j5 == -1) {
                return false;
            }
            if (bVar.f11315d > j5) {
                return true;
            }
            if (this.f4105d == null) {
                return false;
            }
            int iB = aVar.f4007b.b(bVar.f11312a);
            int iB2 = aVar.f4007b.b(this.f4105d.f11312a);
            androidx.media3.exoplayer.source.r.b bVar2 = aVar.f4009d;
            if (bVar2.f11315d < this.f4105d.f11315d || iB < iB2) {
                return false;
            }
            if (iB > iB2) {
                return true;
            }
            if (!bVar2.b()) {
                int i5 = aVar.f4009d.f11316e;
                return i5 == -1 || i5 > this.f4105d.f11313b;
            }
            androidx.media3.exoplayer.source.r.b bVar3 = aVar.f4009d;
            int i6 = bVar3.f11313b;
            int i7 = bVar3.f11314c;
            androidx.media3.exoplayer.source.r.b bVar4 = this.f4105d;
            int i8 = bVar4.f11313b;
            return i6 > i8 || (i6 == i8 && i7 > bVar4.f11314c);
        }

        public void k(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            if (this.f4104c != -1 || i5 != this.f4103b || bVar == null || bVar.f11315d < C0623q0.this.n()) {
                return;
            }
            this.f4104c = bVar.f11315d;
        }

        public boolean m(K0.E e5, K0.E e6) {
            int iL = l(e5, e6, this.f4103b);
            this.f4103b = iL;
            if (iL == -1) {
                return false;
            }
            androidx.media3.exoplayer.source.r.b bVar = this.f4105d;
            return bVar == null || e6.b(bVar.f11312a) != -1;
        }
    }

    public C0623q0() {
        this(f4092i);
    }

    private void l(a aVar) {
        if (aVar.f4104c != -1) {
            this.f4101h = aVar.f4104c;
        }
        this.f4100g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m() {
        byte[] bArr = new byte[12];
        f4093j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long n() {
        a aVar = this.f4096c.get(this.f4100g);
        return (aVar == null || aVar.f4104c == -1) ? this.f4101h + 1 : aVar.f4104c;
    }

    private a o(int i5, androidx.media3.exoplayer.source.r.b bVar) {
        a aVar = null;
        long j5 = Long.MAX_VALUE;
        for (a aVar2 : this.f4096c.values()) {
            aVar2.k(i5, bVar);
            if (aVar2.i(i5, bVar)) {
                long j6 = aVar2.f4104c;
                if (j6 == -1 || j6 < j5) {
                    aVar = aVar2;
                    j5 = j6;
                } else if (j6 == j5 && ((a) N0.G.h(aVar)).f4105d != null && aVar2.f4105d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.f4097d.get();
        a aVar3 = new a(str, i5, bVar);
        this.f4096c.put(str, aVar3);
        return aVar3;
    }

    @RequiresNonNull({"listener"})
    private void p(InterfaceC0592b.a aVar) {
        if (aVar.f4007b.q()) {
            String str = this.f4100g;
            if (str != null) {
                l((a) C0574a.e(this.f4096c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = this.f4096c.get(this.f4100g);
        a aVarO = o(aVar.f4008c, aVar.f4009d);
        this.f4100g = aVarO.f4102a;
        d(aVar);
        androidx.media3.exoplayer.source.r.b bVar = aVar.f4009d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f4104c == aVar.f4009d.f11315d && aVar2.f4105d != null && aVar2.f4105d.f11313b == aVar.f4009d.f11313b && aVar2.f4105d.f11314c == aVar.f4009d.f11314c) {
            return;
        }
        androidx.media3.exoplayer.source.r.b bVar2 = aVar.f4009d;
        this.f4098e.k0(aVar, o(aVar.f4008c, new androidx.media3.exoplayer.source.r.b(bVar2.f11312a, bVar2.f11315d)).f4102a, aVarO.f4102a);
    }

    @Override // S0.t1
    public synchronized String a() {
        return this.f4100g;
    }

    @Override // S0.t1
    public synchronized String b(K0.E e5, androidx.media3.exoplayer.source.r.b bVar) {
        return o(e5.h(bVar.f11312a, this.f4095b).f1572c, bVar).f4102a;
    }

    @Override // S0.t1
    public synchronized void c(InterfaceC0592b.a aVar) {
        t1.a aVar2;
        try {
            String str = this.f4100g;
            if (str != null) {
                l((a) C0574a.e(this.f4096c.get(str)));
            }
            Iterator<a> it = this.f4096c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.f4106e && (aVar2 = this.f4098e) != null) {
                    aVar2.m0(aVar, next.f4102a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // S0.t1
    public synchronized void d(InterfaceC0592b.a aVar) {
        C0574a.e(this.f4098e);
        if (aVar.f4007b.q()) {
            return;
        }
        androidx.media3.exoplayer.source.r.b bVar = aVar.f4009d;
        if (bVar != null) {
            if (bVar.f11315d < n()) {
                return;
            }
            a aVar2 = this.f4096c.get(this.f4100g);
            if (aVar2 != null && aVar2.f4104c == -1 && aVar2.f4103b != aVar.f4008c) {
                return;
            }
        }
        a aVarO = o(aVar.f4008c, aVar.f4009d);
        if (this.f4100g == null) {
            this.f4100g = aVarO.f4102a;
        }
        androidx.media3.exoplayer.source.r.b bVar2 = aVar.f4009d;
        if (bVar2 != null && bVar2.b()) {
            androidx.media3.exoplayer.source.r.b bVar3 = aVar.f4009d;
            androidx.media3.exoplayer.source.r.b bVar4 = new androidx.media3.exoplayer.source.r.b(bVar3.f11312a, bVar3.f11315d, bVar3.f11313b);
            a aVarO2 = o(aVar.f4008c, bVar4);
            if (!aVarO2.f4106e) {
                aVarO2.f4106e = true;
                aVar.f4007b.h(aVar.f4009d.f11312a, this.f4095b);
                this.f4098e.V(new InterfaceC0592b.a(aVar.f4006a, aVar.f4007b, aVar.f4008c, bVar4, Math.max(0L, N0.G.h1(this.f4095b.f(aVar.f4009d.f11313b)) + this.f4095b.m()), aVar.f4011f, aVar.f4012g, aVar.f4013h, aVar.f4014i, aVar.f4015j), aVarO2.f4102a);
            }
        }
        if (!aVarO.f4106e) {
            aVarO.f4106e = true;
            this.f4098e.V(aVar, aVarO.f4102a);
        }
        if (aVarO.f4102a.equals(this.f4100g) && !aVarO.f4107f) {
            aVarO.f4107f = true;
            this.f4098e.q(aVar, aVarO.f4102a);
        }
    }

    @Override // S0.t1
    public void e(t1.a aVar) {
        this.f4098e = aVar;
    }

    @Override // S0.t1
    public synchronized void f(InterfaceC0592b.a aVar) {
        try {
            C0574a.e(this.f4098e);
            K0.E e5 = this.f4099f;
            this.f4099f = aVar.f4007b;
            Iterator<a> it = this.f4096c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m(e5, this.f4099f) || next.j(aVar)) {
                    it.remove();
                    if (next.f4106e) {
                        if (next.f4102a.equals(this.f4100g)) {
                            l(next);
                        }
                        this.f4098e.m0(aVar, next.f4102a, false);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // S0.t1
    public synchronized void g(InterfaceC0592b.a aVar, int i5) {
        try {
            C0574a.e(this.f4098e);
            boolean z4 = i5 == 0;
            Iterator<a> it = this.f4096c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.j(aVar)) {
                    it.remove();
                    if (next.f4106e) {
                        boolean zEquals = next.f4102a.equals(this.f4100g);
                        boolean z5 = z4 && zEquals && next.f4107f;
                        if (zEquals) {
                            l(next);
                        }
                        this.f4098e.m0(aVar, next.f4102a, z5);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0623q0(u5.r<String> rVar) {
        this.f4097d = rVar;
        this.f4094a = new K0.E.c();
        this.f4095b = new K0.E.b();
        this.f4096c = new HashMap<>();
        this.f4099f = K0.E.f1561a;
        this.f4101h = -1L;
    }
}
