package p261u;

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
import p146l0.h;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: UseCase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private D<?> f54749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private D<?> f54750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private D<?> f54751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x f54752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private D<?> f54753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f54754i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC5677z f54756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC5677z f54757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC5138j f54758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f54759n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f54746a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f54747b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f54748c = a.INACTIVE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Matrix f54755j = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private w f54760o = w.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private w f54761p = w.b();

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

    protected o0(D<?> d10) {
        this.f54750e = d10;
        this.f54751f = d10;
    }

    private void Q(b bVar) {
        this.f54746a.remove(bVar);
    }

    private void a(b bVar) {
        this.f54746a.add(bVar);
    }

    public Rect A() {
        return this.f54754i;
    }

    public boolean B(int i10) {
        Iterator<Integer> it = x().iterator();
        while (it.hasNext()) {
            if (a0.c(i10, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean C(InterfaceC5677z interfaceC5677z) {
        int iN = n();
        if (iN == -1 || iN == 0) {
            return false;
        }
        if (iN == 1) {
            return true;
        }
        if (iN == 2) {
            return interfaceC5677z.l();
        }
        throw new AssertionError("Unknown mirrorMode: " + iN);
    }

    public D<?> D(InterfaceC5676y interfaceC5676y, D<?> d10, D<?> d11) {
        s sVarB0;
        if (d11 != null) {
            sVarB0 = s.c0(d11);
            sVarB0.d0(k.f428b);
        } else {
            sVarB0 = s.b0();
        }
        if (this.f54750e.b(q.f16872n) || this.f54750e.b(q.f16876r)) {
            androidx.camera.core.impl.k.a<c> aVar = q.f16880v;
            if (sVarB0.b(aVar)) {
                sVarB0.d0(aVar);
            }
        }
        D<?> d12 = this.f54750e;
        androidx.camera.core.impl.k.a<c> aVar2 = q.f16880v;
        if (d12.b(aVar2)) {
            androidx.camera.core.impl.k.a<Size> aVar3 = q.f16878t;
            if (sVarB0.b(aVar3) && ((c) this.f54750e.a(aVar2)).d() != null) {
                sVarB0.d0(aVar3);
            }
        }
        Iterator<androidx.camera.core.impl.k.a<?>> it = this.f54750e.e().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.k.H(sVarB0, sVarB0, this.f54750e, it.next());
        }
        if (d10 != null) {
            for (androidx.camera.core.impl.k.a<?> aVar4 : d10.e()) {
                if (!aVar4.c().equals(k.f428b.c())) {
                    androidx.camera.core.impl.k.H(sVarB0, sVarB0, d10, aVar4);
                }
            }
        }
        if (sVarB0.b(q.f16876r)) {
            androidx.camera.core.impl.k.a<Integer> aVar5 = q.f16872n;
            if (sVarB0.b(aVar5)) {
                sVarB0.d0(aVar5);
            }
        }
        androidx.camera.core.impl.k.a<c> aVar6 = q.f16880v;
        if (sVarB0.b(aVar6) && ((c) sVarB0.a(aVar6)).a() != 0) {
            sVarB0.r(D.f16743D, Boolean.TRUE);
        }
        return K(interfaceC5676y, z(sVarB0));
    }

    protected final void E() {
        this.f54748c = a.ACTIVE;
        H();
    }

    protected final void F() {
        this.f54748c = a.INACTIVE;
        H();
    }

    protected final void G() {
        Iterator<b> it = this.f54746a.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
    }

    public final void H() {
        int iOrdinal = this.f54748c.ordinal();
        if (iOrdinal == 0) {
            Iterator<b> it = this.f54746a.iterator();
            while (it.hasNext()) {
                it.next().g(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<b> it2 = this.f54746a.iterator();
            while (it2.hasNext()) {
                it2.next().h(this);
            }
        }
    }

    protected D<?> K(InterfaceC5676y interfaceC5676y, D.a<?, ?, ?> aVar) {
        return aVar.b();
    }

    protected x N(androidx.camera.core.impl.k kVar) {
        x xVar = this.f54752g;
        if (xVar != null) {
            return xVar.g().d(kVar).a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    public void R(AbstractC5138j abstractC5138j) {
        h.a(abstractC5138j == null || B(abstractC5138j.g()));
        this.f54758m = abstractC5138j;
    }

    public void S(Matrix matrix) {
        this.f54755j = new Matrix(matrix);
    }

    public void T(Rect rect) {
        this.f54754i = rect;
    }

    public final void U(InterfaceC5677z interfaceC5677z) {
        P();
        synchronized (this.f54747b) {
            try {
                InterfaceC5677z interfaceC5677z2 = this.f54756k;
                if (interfaceC5677z == interfaceC5677z2) {
                    Q(interfaceC5677z2);
                    this.f54756k = null;
                }
                InterfaceC5677z interfaceC5677z3 = this.f54757l;
                if (interfaceC5677z == interfaceC5677z3) {
                    Q(interfaceC5677z3);
                    this.f54757l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f54752g = null;
        this.f54754i = null;
        this.f54751f = this.f54750e;
        this.f54749d = null;
        this.f54753h = null;
    }

    protected void V(List<w> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f54760o = list.get(0);
        if (list.size() > 1) {
            this.f54761p = list.get(1);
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
        this.f54752g = O(xVar, xVar2);
    }

    public void X(androidx.camera.core.impl.k kVar) {
        this.f54752g = N(kVar);
    }

    @SuppressLint({"WrongConstant"})
    public final void b(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, D<?> d10, D<?> d11) {
        synchronized (this.f54747b) {
            try {
                this.f54756k = interfaceC5677z;
                this.f54757l = interfaceC5677z2;
                a(interfaceC5677z);
                if (interfaceC5677z2 != null) {
                    a(interfaceC5677z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f54749d = d10;
        this.f54753h = d11;
        this.f54751f = D(interfaceC5677z.k(), this.f54749d, this.f54753h);
        I();
    }

    protected D<?> c() {
        return this.f54750e;
    }

    protected int d() {
        return ((q) this.f54751f).t(-1);
    }

    public x e() {
        return this.f54752g;
    }

    public Size f() {
        x xVar = this.f54752g;
        if (xVar != null) {
            return xVar.e();
        }
        return null;
    }

    public InterfaceC5677z g() {
        InterfaceC5677z interfaceC5677z;
        synchronized (this.f54747b) {
            interfaceC5677z = this.f54756k;
        }
        return interfaceC5677z;
    }

    protected CameraControlInternal h() {
        synchronized (this.f54747b) {
            try {
                InterfaceC5677z interfaceC5677z = this.f54756k;
                if (interfaceC5677z == null) {
                    return CameraControlInternal.f16735a;
                }
                return interfaceC5677z.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected String i() {
        return ((InterfaceC5677z) h.h(g(), "No camera attached to use case: " + this)).k().b();
    }

    public D<?> j() {
        return this.f54751f;
    }

    public abstract D<?> k(boolean z10, E e10);

    public AbstractC5138j l() {
        return this.f54758m;
    }

    public int m() {
        return this.f54751f.n();
    }

    protected int n() {
        return ((q) this.f54751f).X(-1);
    }

    public String o() {
        String strU = this.f54751f.u("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strU);
        return strU;
    }

    public String p() {
        return this.f54759n;
    }

    protected int q(InterfaceC5677z interfaceC5677z) {
        return r(interfaceC5677z, false);
    }

    protected int r(InterfaceC5677z interfaceC5677z, boolean z10) {
        int iK = interfaceC5677z.k().k(y());
        return (interfaceC5677z.p() || !z10) ? iK : p313y.q.u(-iK);
    }

    public InterfaceC5677z s() {
        InterfaceC5677z interfaceC5677z;
        synchronized (this.f54747b) {
            interfaceC5677z = this.f54757l;
        }
        return interfaceC5677z;
    }

    protected String t() {
        if (s() == null) {
            return null;
        }
        return s().k().b();
    }

    public w u() {
        return this.f54761p;
    }

    public Matrix v() {
        return this.f54755j;
    }

    public w w() {
        return this.f54760o;
    }

    protected Set<Integer> x() {
        return Collections.EMPTY_SET;
    }

    @SuppressLint({"WrongConstant"})
    protected int y() {
        return ((q) this.f54751f).G(0);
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
