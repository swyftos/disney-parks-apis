package p098u;

import B.k;
import G.a0;
import J.c;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p062m0.h;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: UseCase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private D<?> f20068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private D<?> f20069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private D<?> f20070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x f20071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private D<?> f20072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f20073i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC1464z f20075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC1464z f20076l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC1389j f20077m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f20078n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f20065a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f20066b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f20067c = a.INACTIVE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Matrix f20074j = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private w f20079o = w.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private w f20080p = w.b();

    /* JADX INFO: compiled from: UseCase.java */
    enum a {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: compiled from: UseCase.java */
    public interface b {
        void c(o0 o0Var);

        void g(o0 o0Var);

        void h(o0 o0Var);

        void o(o0 o0Var);
    }

    protected o0(D<?> d5) {
        this.f20069e = d5;
        this.f20070f = d5;
    }

    private void Q(b bVar) {
        this.f20065a.remove(bVar);
    }

    private void a(b bVar) {
        this.f20065a.add(bVar);
    }

    public Rect A() {
        return this.f20073i;
    }

    public boolean B(int i5) {
        Iterator<Integer> it = x().iterator();
        while (it.hasNext()) {
            if (a0.c(i5, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean C(InterfaceC1464z interfaceC1464z) {
        int iN = n();
        if (iN == -1 || iN == 0) {
            return false;
        }
        if (iN == 1) {
            return true;
        }
        if (iN == 2) {
            return interfaceC1464z.l();
        }
        throw new AssertionError("Unknown mirrorMode: " + iN);
    }

    public D<?> D(InterfaceC1463y interfaceC1463y, D<?> d5, D<?> d6) {
        s sVarB0;
        if (d6 != null) {
            sVarB0 = s.c0(d6);
            sVarB0.d0(k.f154b);
        } else {
            sVarB0 = s.b0();
        }
        if (this.f20069e.b(q.f7520n) || this.f20069e.b(q.f7524r)) {
            androidx.camera.core.impl.k.a<c> aVar = q.f7528v;
            if (sVarB0.b(aVar)) {
                sVarB0.d0(aVar);
            }
        }
        D<?> d7 = this.f20069e;
        androidx.camera.core.impl.k.a<c> aVar2 = q.f7528v;
        if (d7.b(aVar2)) {
            androidx.camera.core.impl.k.a<Size> aVar3 = q.f7526t;
            if (sVarB0.b(aVar3) && ((c) this.f20069e.a(aVar2)).d() != null) {
                sVarB0.d0(aVar3);
            }
        }
        Iterator<androidx.camera.core.impl.k.a<?>> it = this.f20069e.e().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.k.H(sVarB0, sVarB0, this.f20069e, it.next());
        }
        if (d5 != null) {
            for (androidx.camera.core.impl.k.a<?> aVar4 : d5.e()) {
                if (!aVar4.c().equals(k.f154b.c())) {
                    androidx.camera.core.impl.k.H(sVarB0, sVarB0, d5, aVar4);
                }
            }
        }
        if (sVarB0.b(q.f7524r)) {
            androidx.camera.core.impl.k.a<Integer> aVar5 = q.f7520n;
            if (sVarB0.b(aVar5)) {
                sVarB0.d0(aVar5);
            }
        }
        androidx.camera.core.impl.k.a<c> aVar6 = q.f7528v;
        if (sVarB0.b(aVar6) && ((c) sVarB0.a(aVar6)).a() != 0) {
            sVarB0.r(D.f7391D, Boolean.TRUE);
        }
        return K(interfaceC1463y, z(sVarB0));
    }

    protected final void E() {
        this.f20067c = a.ACTIVE;
        H();
    }

    protected final void F() {
        this.f20067c = a.INACTIVE;
        H();
    }

    protected final void G() {
        Iterator<b> it = this.f20065a.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
    }

    public final void H() {
        int iOrdinal = this.f20067c.ordinal();
        if (iOrdinal == 0) {
            Iterator<b> it = this.f20065a.iterator();
            while (it.hasNext()) {
                it.next().g(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<b> it2 = this.f20065a.iterator();
            while (it2.hasNext()) {
                it2.next().h(this);
            }
        }
    }

    protected D<?> K(InterfaceC1463y interfaceC1463y, D.a<?, ?, ?> aVar) {
        return aVar.b();
    }

    protected x N(androidx.camera.core.impl.k kVar) {
        x xVar = this.f20071g;
        if (xVar != null) {
            return xVar.g().d(kVar).a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    public void R(AbstractC1389j abstractC1389j) {
        h.a(abstractC1389j == null || B(abstractC1389j.g()));
        this.f20077m = abstractC1389j;
    }

    public void S(Matrix matrix) {
        this.f20074j = new Matrix(matrix);
    }

    public void T(Rect rect) {
        this.f20073i = rect;
    }

    public final void U(InterfaceC1464z interfaceC1464z) {
        P();
        synchronized (this.f20066b) {
            try {
                InterfaceC1464z interfaceC1464z2 = this.f20075k;
                if (interfaceC1464z == interfaceC1464z2) {
                    Q(interfaceC1464z2);
                    this.f20075k = null;
                }
                InterfaceC1464z interfaceC1464z3 = this.f20076l;
                if (interfaceC1464z == interfaceC1464z3) {
                    Q(interfaceC1464z3);
                    this.f20076l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f20071g = null;
        this.f20073i = null;
        this.f20070f = this.f20069e;
        this.f20068d = null;
        this.f20072h = null;
    }

    protected void V(List<w> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f20079o = list.get(0);
        if (list.size() > 1) {
            this.f20080p = list.get(1);
        }
        Iterator<w> it = list.iterator();
        while (it.hasNext()) {
            for (DeferrableSurface deferrableSurface : it.next().o()) {
                if (deferrableSurface.g() == null) {
                    deferrableSurface.p(getClass());
                }
            }
        }
    }

    public void W(x xVar, x xVar2) {
        this.f20071g = O(xVar, xVar2);
    }

    public void X(androidx.camera.core.impl.k kVar) {
        this.f20071g = N(kVar);
    }

    @SuppressLint({"WrongConstant"})
    public final void b(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, D<?> d5, D<?> d6) {
        synchronized (this.f20066b) {
            try {
                this.f20075k = interfaceC1464z;
                this.f20076l = interfaceC1464z2;
                a(interfaceC1464z);
                if (interfaceC1464z2 != null) {
                    a(interfaceC1464z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f20068d = d5;
        this.f20072h = d6;
        this.f20070f = D(interfaceC1464z.k(), this.f20068d, this.f20072h);
        I();
    }

    protected D<?> c() {
        return this.f20069e;
    }

    protected int d() {
        return ((q) this.f20070f).t(-1);
    }

    public x e() {
        return this.f20071g;
    }

    public Size f() {
        x xVar = this.f20071g;
        if (xVar != null) {
            return xVar.e();
        }
        return null;
    }

    public InterfaceC1464z g() {
        InterfaceC1464z interfaceC1464z;
        synchronized (this.f20066b) {
            interfaceC1464z = this.f20075k;
        }
        return interfaceC1464z;
    }

    protected CameraControlInternal h() {
        synchronized (this.f20066b) {
            try {
                InterfaceC1464z interfaceC1464z = this.f20075k;
                if (interfaceC1464z == null) {
                    return CameraControlInternal.f7383a;
                }
                return interfaceC1464z.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected String i() {
        return ((InterfaceC1464z) h.h(g(), "No camera attached to use case: " + this)).k().b();
    }

    public D<?> j() {
        return this.f20070f;
    }

    public abstract D<?> k(boolean z4, E e5);

    public AbstractC1389j l() {
        return this.f20077m;
    }

    public int m() {
        return this.f20070f.n();
    }

    protected int n() {
        return ((q) this.f20070f).X(-1);
    }

    public String o() {
        String strU = this.f20070f.u("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strU);
        return strU;
    }

    public String p() {
        return this.f20078n;
    }

    protected int q(InterfaceC1464z interfaceC1464z) {
        return r(interfaceC1464z, false);
    }

    protected int r(InterfaceC1464z interfaceC1464z, boolean z4) {
        int iK = interfaceC1464z.k().k(y());
        return (interfaceC1464z.p() || !z4) ? iK : p117y.q.u(-iK);
    }

    public InterfaceC1464z s() {
        InterfaceC1464z interfaceC1464z;
        synchronized (this.f20066b) {
            interfaceC1464z = this.f20076l;
        }
        return interfaceC1464z;
    }

    protected String t() {
        if (s() == null) {
            return null;
        }
        return s().k().b();
    }

    public w u() {
        return this.f20080p;
    }

    public Matrix v() {
        return this.f20074j;
    }

    public w w() {
        return this.f20079o;
    }

    protected Set<Integer> x() {
        return Collections.EMPTY_SET;
    }

    @SuppressLint({"WrongConstant"})
    protected int y() {
        return ((q) this.f20070f).G(0);
    }

    public abstract D.a<?, ?, ?> z(androidx.camera.core.impl.k kVar);

    public void I() {
    }

    public void J() {
    }

    public void L() {
    }

    public void M() {
    }

    public void P() {
    }

    protected x O(x xVar, x xVar2) {
        return xVar;
    }
}
