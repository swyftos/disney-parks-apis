package com.snap.camerakit.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.os.Handler;
import android.util.SparseBooleanArray;
import android.view.Surface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class le2 extends zx {
    public final k80[] b;
    public final ff0 c;
    public final th3 d;
    public final CopyOnWriteArraySet e;
    public final rf4 f;
    public final zf2 g;
    public final d64 h;
    public final sg2 i;
    public final a30 j;
    public final vq3 k;
    public final long l;
    public AudioTrack m;
    public Surface n;
    public Surface o;
    public int p;
    public int q;
    public final int r;
    public float s;
    public boolean t;
    public boolean u;
    public y00 v;

    public le2(t22 t22Var) {
        int i;
        int i2;
        ff0 ff0Var = new ff0();
        this.c = ff0Var;
        try {
            Context applicationContext = t22Var.a.getApplicationContext();
            rf4 rf4Var = (rf4) t22Var.h.get();
            this.f = rf4Var;
            yv1 yv1Var = t22Var.j;
            int i3 = t22Var.k;
            this.t = false;
            this.l = t22Var.p;
            ju1 ju1Var = new ju1(this);
            Object v42Var = new v42();
            this.e = new CopyOnWriteArraySet();
            Handler handler = new Handler(t22Var.i);
            k80[] k80VarArrA = ((fw4) t22Var.c.get()).a(handler, ju1Var, ju1Var, ju1Var, ju1Var);
            this.b = k80VarArrA;
            this.s = 1.0f;
            if (up3.a < 21) {
                AudioTrack audioTrack = this.m;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.m.release();
                    this.m = null;
                }
                if (this.m == null) {
                    this.m = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.r = this.m.getAudioSessionId();
            } else {
                this.r = up3.c(applicationContext);
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {21, 22, 23, 24, 25, 26, 27, 28};
            for (int i4 = 0; i4 < 8; i4++) {
                sparseBooleanArray.append(iArr[i4], true);
            }
            fw3 fw3Var = new fw3(new x91(sparseBooleanArray));
            ve5 ve5Var = (ve5) t22Var.e.get();
            th3 th3Var = new th3(k80VarArrA, ve5Var, (x0) t22Var.f.get(), (rs4) t22Var.g.get(), rf4Var, t22Var.l, t22Var.m, t22Var.n, t22Var.o, t22Var.b, t22Var.i, this, fw3Var);
            this.d = th3Var;
            th3Var.y(ju1Var);
            th3Var.j.add(ju1Var);
            zf2 zf2Var = new zf2(t22Var.a, handler, ju1Var);
            this.g = zf2Var;
            if (zf2Var.c) {
                zf2Var.a.unregisterReceiver(zf2Var.b);
                i = 0;
                zf2Var.c = false;
            } else {
                i = 0;
            }
            d64 d64Var = new d64(t22Var.a, handler, ju1Var);
            this.h = d64Var;
            if (!up3.p(null, null)) {
                d64Var.e = i;
            }
            sg2 sg2Var = new sg2(t22Var.a, handler, new pl3(t22Var.a), ju1Var);
            this.i = sg2Var;
            int i5 = yv1Var.c;
            if (i5 != 13) {
                switch (i5) {
                    case 2:
                        i2 = i;
                        break;
                    case 3:
                        i2 = 8;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        i2 = 5;
                        break;
                    case 6:
                        i2 = 2;
                        break;
                    default:
                        i2 = 3;
                        break;
                }
            } else {
                i2 = 1;
            }
            sg2Var.a(i2);
            this.j = new a30(t22Var.a);
            this.k = new vq3(t22Var.a);
            this.v = new y00(i, sg2Var.d.a(sg2Var.f), sg2Var.d.a.getStreamMaxVolume(sg2Var.f));
            int i6 = in4.e;
            m(1, 10, Integer.valueOf(this.r));
            m(2, 10, Integer.valueOf(this.r));
            m(1, 3, yv1Var);
            m(2, 4, Integer.valueOf(i3));
            m(2, 5, Integer.valueOf(i));
            m(1, 9, Boolean.valueOf(this.t));
            m(2, 7, v42Var);
            m(6, 8, v42Var);
            ff0Var.b();
        } catch (Throwable th) {
            this.c.b();
            throw th;
        }
    }

    public static void q(le2 le2Var) {
        le2Var.v();
        int i = le2Var.d.A.e;
        if (i != 1) {
            if (i == 2 || i == 3) {
                le2Var.v();
                boolean z = le2Var.d.A.p;
                a30 a30Var = le2Var.j;
                le2Var.v();
                boolean z2 = le2Var.d.A.l;
                a30Var.getClass();
                vq3 vq3Var = le2Var.k;
                le2Var.v();
                boolean z3 = le2Var.d.A.l;
                vq3Var.getClass();
                return;
            }
            if (i != 4) {
                throw new IllegalStateException();
            }
        }
        le2Var.j.getClass();
        le2Var.k.getClass();
    }

    public static void r(le2 le2Var, SurfaceTexture surfaceTexture) {
        le2Var.getClass();
        Surface surface = new Surface(surfaceTexture);
        le2Var.o(surface);
        le2Var.o = surface;
    }

    @Override // com.snap.camerakit.internal.zx
    public final long a() {
        v();
        return this.d.a();
    }

    @Override // com.snap.camerakit.internal.zx
    public final void b(int i, long j) {
        v();
        this.f.S0();
        this.d.b(i, j);
    }

    @Override // com.snap.camerakit.internal.zx
    public final int c() {
        v();
        return this.d.c();
    }

    @Override // com.snap.camerakit.internal.zx
    public final int d() {
        v();
        return this.d.d();
    }

    @Override // com.snap.camerakit.internal.zx
    public final int e() {
        v();
        return this.d.e();
    }

    @Override // com.snap.camerakit.internal.zx
    public final int f() {
        v();
        return this.d.f();
    }

    @Override // com.snap.camerakit.internal.zx
    public final long g() {
        v();
        th3 th3Var = this.d;
        return up3.t(th3Var.l(th3Var.A));
    }

    @Override // com.snap.camerakit.internal.zx
    public final ps2 h() {
        v();
        return this.d.A.a;
    }

    @Override // com.snap.camerakit.internal.zx
    public final long i() {
        v();
        return up3.t(this.d.A.r);
    }

    @Override // com.snap.camerakit.internal.zx
    public final boolean k() {
        v();
        return this.d.A.b.a();
    }

    public final void l(int i, int i2) {
        if (i == this.p && i2 == this.q) {
            return;
        }
        this.p = i;
        this.q = i2;
        this.f.n(i, i2);
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((gj4) it.next()).n(i, i2);
        }
    }

    public final void m(int i, int i2, Object obj) {
        for (k80 k80Var : this.b) {
            if (k80Var.a == i) {
                th3 th3Var = this.d;
                cn5 cn5Var = new cn5(th3Var.h, k80Var, th3Var.A.a, th3Var.e(), th3Var.q, th3Var.h.j);
                boolean z = cn5Var.g;
                if (z) {
                    throw new IllegalStateException();
                }
                cn5Var.d = i2;
                if (z) {
                    throw new IllegalStateException();
                }
                cn5Var.e = obj;
                cn5Var.a();
            }
        }
    }

    public final void n(int i, int i2, boolean z) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        th3 th3Var = this.d;
        j13 j13Var = th3Var.A;
        if (j13Var.l == z2 && j13Var.m == i3) {
            return;
        }
        th3Var.s++;
        int i4 = i3;
        boolean z3 = z2;
        j13 j13Var2 = new j13(j13Var.a, j13Var.b, j13Var.c, j13Var.d, j13Var.e, j13Var.f, j13Var.g, j13Var.h, j13Var.i, j13Var.j, j13Var.k, z3, i4, j13Var.n, j13Var.q, j13Var.r, j13Var.s, j13Var.o, j13Var.p);
        c76 c76Var = th3Var.h.h;
        c76Var.getClass();
        ix5 ix5VarA = c76.a();
        ix5VarA.a = c76Var.a.obtainMessage(1, z3 ? 1 : 0, i4);
        ix5VarA.b();
        th3Var.u(j13Var2, 0, i2, false, false, 5, -9223372036854775807L, -1);
    }

    public final void o(Surface surface) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (k80 k80Var : this.b) {
            if (k80Var.a == 2) {
                th3 th3Var = this.d;
                cn5 cn5Var = new cn5(th3Var.h, k80Var, th3Var.A.a, th3Var.e(), th3Var.q, th3Var.h.j);
                boolean z2 = cn5Var.g;
                if (z2) {
                    throw new IllegalStateException();
                }
                cn5Var.d = 1;
                if (z2) {
                    throw new IllegalStateException();
                }
                cn5Var.e = surface;
                arrayList.add(cn5Var.a());
            }
        }
        Surface surface2 = this.n;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((cn5) it.next()).b(this.l);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Surface surface3 = this.n;
            Surface surface4 = this.o;
            if (surface3 == surface4) {
                surface4.release();
                this.o = null;
            }
        }
        this.n = surface;
        if (z) {
            this.d.t(new mi1(2, new fe0(3), 1003));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p(ln lnVar, boolean z) {
        int iE;
        v();
        List listSingletonList = Collections.singletonList(lnVar);
        v();
        th3 th3Var = this.d;
        if (th3Var.A.a.o()) {
            iE = th3Var.B;
        } else {
            j13 j13Var = th3Var.A;
            iE = j13Var.a.i(j13Var.b.a, th3Var.k).c;
        }
        long jT = up3.t(th3Var.l(th3Var.A));
        th3Var.s++;
        if (!th3Var.l.isEmpty()) {
            int size = th3Var.l.size();
            for (int i = size - 1; i >= 0; i--) {
                th3Var.l.remove(i);
            }
            th3Var.w = th3Var.w.b(size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < listSingletonList.size(); i2++) {
            xz1 xz1Var = new xz1((ln) listSingletonList.get(i2), th3Var.m);
            arrayList.add(xz1Var);
            th3Var.l.add(i2, new q63(xz1Var.b, xz1Var.a.n));
        }
        th3Var.w = th3Var.w.a(arrayList.size());
        hx5 hx5Var = new hx5(th3Var.l, th3Var.w);
        if (!hx5Var.o() && -1 >= hx5Var.d) {
            throw new bg1();
        }
        if (z) {
            iE = hx5Var.e(false);
            jT = -9223372036854775807L;
        }
        j13 j13VarN = th3Var.n(th3Var.A, hx5Var, th3Var.m(hx5Var, iE, jT));
        int i3 = j13VarN.e;
        if (iE != -1 && i3 != 1) {
            i3 = (hx5Var.o() || iE >= hx5Var.d) ? 4 : 2;
        }
        j13 j13VarA = j13VarN.a(i3);
        th3Var.h.h.b(17, new sc4(arrayList, th3Var.w, iE, up3.e(jT))).b();
        boolean z2 = (th3Var.A.b.a.equals(j13VarA.b.a) || th3Var.A.a.o()) ? false : true;
        th3Var.u(j13VarA, 0, 1, false, z2, 4, th3Var.l(j13VarA), -1);
        v();
        v();
        boolean z3 = this.d.A.l;
        int iA = this.h.a(2, z3);
        n(iA, (!z3 || iA == 1) ? 1 : 2, z3);
        th3 th3Var2 = this.d;
        j13 j13Var2 = th3Var2.A;
        if (j13Var2.e != 1) {
            return;
        }
        j13 j13VarD = j13Var2.d(null);
        j13 j13VarA2 = j13VarD.a(j13VarD.a.o() ? 4 : 2);
        th3Var2.s++;
        c76 c76Var = th3Var2.h.h;
        c76Var.getClass();
        ix5 ix5VarA = c76.a();
        ix5VarA.a = c76Var.a.obtainMessage(0);
        ix5VarA.b();
        th3Var2.u(j13VarA2, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public final void s(boolean z) {
        v();
        d64 d64Var = this.h;
        v();
        int iA = d64Var.a(this.d.A.e, z);
        int i = 1;
        if (z && iA != 1) {
            i = 2;
        }
        n(iA, i, z);
    }

    public final int t() {
        v();
        return this.d.r;
    }

    public final void u() {
        AudioTrack audioTrack;
        v();
        if (up3.a < 21 && (audioTrack = this.m) != null) {
            audioTrack.release();
            this.m = null;
        }
        zf2 zf2Var = this.g;
        if (zf2Var.c) {
            zf2Var.a.unregisterReceiver(zf2Var.b);
            zf2Var.c = false;
        }
        sg2 sg2Var = this.i;
        y62 y62Var = sg2Var.e;
        if (y62Var != null) {
            try {
                sg2Var.a.unregisterReceiver(y62Var);
            } catch (RuntimeException e) {
                LogInstrumentation.w("StreamVolumeManager", bn5.a("Error unregistering stream volume receiver", e));
            }
            sg2Var.e = null;
        }
        this.j.getClass();
        this.k.getClass();
        d64 d64Var = this.h;
        d64Var.c = null;
        d64Var.b();
        this.d.Q();
        this.f.T0();
        Surface surface = this.o;
        if (surface != null) {
            surface.release();
            this.o = null;
        }
    }

    public final void v() {
        ff0 ff0Var = this.c;
        synchronized (ff0Var) {
            boolean z = false;
            while (!ff0Var.a) {
                try {
                    ff0Var.wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.d.o.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.d.o.getThread().getName();
            int i = up3.a;
            Locale locale = Locale.US;
            LogInstrumentation.w("SimpleExoPlayer", bn5.a("Player is accessed on the wrong thread.\nCurrent thread: '" + name + "'\nExpected thread: '" + name2 + "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", this.u ? null : new IllegalStateException()));
            this.u = true;
        }
    }
}
