package androidx.camera.core.internal;

import B.i;
import B.m;
import G.a0;
import K.e;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.AbstractC2272a;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.f;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p146l0.h;
import p261u.AbstractC5138j;
import p261u.C5151x;
import p261u.G;
import p261u.InterfaceC5137i;
import p261u.InterfaceC5142n;
import p261u.N;
import p261u.O;
import p261u.X;
import p261u.o0;
import p261u.p0;
import p300x.InterfaceC5674w;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p300x.Q;
import p300x.m0;
import p300x.n0;
import p313y.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class CameraUseCaseAdapter implements InterfaceC5137i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC5677z f16919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC5677z f16920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC5674w f16921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E f16922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f16923e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p274v.a f16926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p0 f16927i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f16929k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o0 f16933o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e f16934p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m0 f16935q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n0 f16936r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n0 f16937s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final N f16938t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final N f16939u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<o0> f16924f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<o0> f16925g = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<AbstractC5138j> f16928j = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f16930l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16931m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f16932n = null;

    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(Throwable th) {
            super(th);
        }
    }

    public static abstract class a {
        public static a a(String str, Q q10) {
            return new androidx.camera.core.internal.a(str, q10);
        }

        public abstract Q b();

        public abstract String c();
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        D<?> f16940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        D<?> f16941b;

        b(D<?> d10, D<?> d11) {
            this.f16940a = d10;
            this.f16941b = d11;
        }
    }

    public CameraUseCaseAdapter(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, n0 n0Var, n0 n0Var2, N n10, N n11, p274v.a aVar, InterfaceC5674w interfaceC5674w, E e10) {
        this.f16919a = interfaceC5677z;
        this.f16920b = interfaceC5677z2;
        this.f16938t = n10;
        this.f16939u = n11;
        this.f16926h = aVar;
        this.f16921c = interfaceC5674w;
        this.f16922d = e10;
        f fVarM = n0Var.m();
        this.f16929k = fVarM;
        this.f16935q = new m0(interfaceC5677z.d(), fVarM.A(null));
        this.f16936r = n0Var;
        this.f16937s = n0Var2;
        this.f16923e = B(n0Var, n0Var2);
    }

    public static a B(n0 n0Var, n0 n0Var2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n0Var.b());
        sb2.append(n0Var2 == null ? "" : n0Var2.b());
        return a.a(sb2.toString(), n0Var.m().S());
    }

    private static D<?> C(E e10, e eVar) {
        D<?> dK = new X.a().c().k(false, e10);
        if (dK == null) {
            return null;
        }
        s sVarC0 = s.c0(dK);
        sVarC0.d0(B.k.f429c);
        return eVar.z(sVarC0).b();
    }

    private int E() {
        synchronized (this.f16930l) {
            try {
                return this.f16926h.b() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Map<o0, b> F(Collection<o0> collection, E e10, E e11) {
        HashMap map = new HashMap();
        for (o0 o0Var : collection) {
            map.put(o0Var, new b(e.r0(o0Var) ? C(e10, (e) o0Var) : o0Var.k(false, e10), o0Var.k(true, e11)));
        }
        return map;
    }

    private int H(boolean z10) {
        int iG;
        synchronized (this.f16930l) {
            try {
                Iterator<AbstractC5138j> it = this.f16928j.iterator();
                AbstractC5138j abstractC5138j = null;
                while (true) {
                    iG = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC5138j next = it.next();
                    if (a0.b(next.g()) > 1) {
                        h.j(abstractC5138j == null, "Can only have one sharing effect.");
                        abstractC5138j = next;
                    }
                }
                if (abstractC5138j != null) {
                    iG = abstractC5138j.g();
                }
                if (z10) {
                    iG |= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iG;
    }

    private Set<o0> I(Collection<o0> collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int iH = H(z10);
        for (o0 o0Var : collection) {
            h.b(!e.r0(o0Var), "Only support one level of sharing for now.");
            if (o0Var.B(iH)) {
                hashSet.add(o0Var);
            }
        }
        return hashSet;
    }

    private boolean K() {
        boolean z10;
        synchronized (this.f16930l) {
            z10 = this.f16929k.A(null) != null;
        }
        return z10;
    }

    private static boolean L(x xVar, w wVar) {
        k kVarD = xVar.d();
        k kVarF = wVar.f();
        if (kVarD.e().size() != wVar.f().e().size()) {
            return true;
        }
        for (k.a<?> aVar : kVarD.e()) {
            if (!kVarF.b(aVar) || !Objects.equals(kVarF.a(aVar), kVarD.a(aVar))) {
                return true;
            }
        }
        return false;
    }

    private static boolean M(Collection<o0> collection) {
        Iterator<o0> it = collection.iterator();
        while (it.hasNext()) {
            if (T(it.next().j().I())) {
                return true;
            }
        }
        return false;
    }

    private static boolean N(Collection<o0> collection) {
        for (o0 o0Var : collection) {
            if (S(o0Var)) {
                D<?> dJ = o0Var.j();
                k.a<?> aVar = o.f16860N;
                if (dJ.b(aVar) && ((Integer) h.g((Integer) dJ.a(aVar))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean O(Collection<o0> collection) {
        Iterator<o0> it = collection.iterator();
        while (it.hasNext()) {
            if (W(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean P() {
        boolean z10;
        synchronized (this.f16930l) {
            z10 = true;
            if (this.f16929k.v() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private static boolean Q(Collection<o0> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (o0 o0Var : collection) {
            if (U(o0Var) || e.r0(o0Var)) {
                z10 = true;
            } else if (S(o0Var)) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    private static boolean R(Collection<o0> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (o0 o0Var : collection) {
            if (U(o0Var) || e.r0(o0Var)) {
                z11 = true;
            } else if (S(o0Var)) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    private static boolean S(o0 o0Var) {
        return o0Var instanceof G;
    }

    private static boolean T(C5151x c5151x) {
        return (c5151x.a() == 10) || (c5151x.b() != 1 && c5151x.b() != 0);
    }

    private static boolean U(o0 o0Var) {
        return o0Var instanceof X;
    }

    static boolean V(Collection<o0> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (o0 o0Var : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (o0Var.B(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    private static boolean W(o0 o0Var) {
        if (o0Var != null) {
            if (o0Var.j().b(D.f16745F)) {
                return o0Var.j().P() == E.b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", o0Var + " UseCase does not have capture type.");
        }
        return false;
    }

    private void Y() {
        synchronized (this.f16930l) {
            try {
                if (this.f16932n != null) {
                    this.f16919a.d().h(this.f16932n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static List<AbstractC5138j> a0(List<AbstractC5138j> list, Collection<o0> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (o0 o0Var : collection) {
            o0Var.R(null);
            for (AbstractC5138j abstractC5138j : list) {
                if (o0Var.B(abstractC5138j.g())) {
                    h.j(o0Var.l() == null, o0Var + " already has effect" + o0Var.l());
                    o0Var.R(abstractC5138j);
                    arrayList.remove(abstractC5138j);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void c(p261u.n0 n0Var) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(n0Var.o().getWidth(), n0Var.o().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        n0Var.s(surface, p326z.a.a(), new p146l0.a() { // from class: B.d
            @Override // p146l0.a
            public final void accept(Object obj) {
                CameraUseCaseAdapter.g(surface, surfaceTexture, (u.n0.g) obj);
            }
        });
    }

    static void c0(List<AbstractC5138j> list, Collection<o0> collection, Collection<o0> collection2) {
        List<AbstractC5138j> listA0 = a0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<AbstractC5138j> listA1 = a0(listA0, arrayList);
        if (listA1.size() > 0) {
            O.l("CameraUseCaseAdapter", "Unused effects: " + listA1);
        }
    }

    private void e0(Map<o0, x> map, Collection<o0> collection) {
        Map<o0, x> map2;
        synchronized (this.f16930l) {
            try {
                if (this.f16927i == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map<o0, Rect> mapA = m.a(this.f16919a.d().d(), this.f16919a.k().d() == 0, this.f16927i.a(), this.f16919a.k().k(this.f16927i.c()), this.f16927i.d(), this.f16927i.b(), map2);
                    for (o0 o0Var : collection) {
                        o0Var.T((Rect) h.g(mapA.get(o0Var)));
                    }
                }
                for (o0 o0Var2 : collection) {
                    o0Var2.S(u(this.f16919a.d().d(), ((x) h.g(map2.get(o0Var2))).e()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void g(Surface surface, SurfaceTexture surfaceTexture, u.n0.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    private void r() {
        synchronized (this.f16930l) {
            CameraControlInternal cameraControlInternalD = this.f16919a.d();
            this.f16932n = cameraControlInternalD.f();
            cameraControlInternalD.j();
        }
    }

    static Collection<o0> s(Collection<o0> collection, o0 o0Var, e eVar) {
        ArrayList arrayList = new ArrayList(collection);
        if (o0Var != null) {
            arrayList.add(o0Var);
        }
        if (eVar != null) {
            arrayList.add(eVar);
            arrayList.removeAll(eVar.i0());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    private o0 t(Collection<o0> collection, e eVar) {
        o0 o0VarX;
        synchronized (this.f16930l) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (eVar != null) {
                    arrayList.add(eVar);
                    arrayList.removeAll(eVar.i0());
                }
                if (!P()) {
                    o0VarX = null;
                } else if (R(arrayList)) {
                    o0VarX = U(this.f16933o) ? this.f16933o : y();
                } else if (Q(arrayList)) {
                    o0VarX = S(this.f16933o) ? this.f16933o : x();
                } else {
                    o0VarX = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0VarX;
    }

    private static Matrix u(Rect rect, Size size) {
        h.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private Map<o0, x> v(int i10, InterfaceC5676y interfaceC5676y, Collection<o0> collection, Collection<o0> collection2, Map<o0, b> map) {
        Rect rectD;
        i iVar;
        Iterator<o0> it;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        String strB = interfaceC5676y.b();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator<o0> it2 = collection2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            o0 next = it2.next();
            AbstractC2272a abstractC2272aA = AbstractC2272a.a(this.f16921c.b(i10, strB, next.m(), next.f()), next.m(), next.f(), ((x) h.g(next.e())).b(), e.g0(next), next.e().d(), next.j().z(null));
            arrayList.add(abstractC2272aA);
            map3.put(abstractC2272aA, next);
            map2.put(next, next.e());
        }
        if (!collection.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectD = this.f16919a.d().d();
                loop1: while (true) {
                    z10 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            break loop1;
                        }
                        o0 next2 = it.next();
                        b bVar = map.get(next2);
                        D<?> D10 = next2.D(interfaceC5676y, bVar.f16940a, bVar.f16941b);
                        map4.put(D10, next2);
                        map5.put(D10, iVar.m(D10));
                        if (next2.j() instanceof u) {
                            if (((u) next2.j()).F() == 2) {
                                z10 = true;
                            }
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectD = null;
            }
            iVar = new i(interfaceC5676y, rectD != null ? q.m(rectD) : null);
            it = collection.iterator();
            Pair<Map<D<?>, x>, Map<AbstractC2272a, x>> pairA = this.f16921c.a(i10, strB, arrayList, map5, z10, O(collection));
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((o0) entry.getValue(), (x) ((Map) pairA.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairA.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((o0) map3.get(entry2.getKey()), (x) entry2.getValue());
                }
            }
        }
        return map2;
    }

    private void w(Collection<o0> collection) throws IllegalArgumentException {
        if (K()) {
            if (M(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (N(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Ultra HDR image capture.");
            }
        }
        synchronized (this.f16930l) {
            try {
                if (!this.f16928j.isEmpty() && N(collection)) {
                    throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private G x() {
        return new G.b().m("ImageCapture-Extra").c();
    }

    private X y() {
        X xC = new X.a().l("Preview-Extra").c();
        xC.j0(new X.c() { // from class: B.c
            @Override // u.X.c
            public final void a(p261u.n0 n0Var) {
                CameraUseCaseAdapter.c(n0Var);
            }
        });
        return xC;
    }

    private e z(Collection<o0> collection, boolean z10) {
        synchronized (this.f16930l) {
            try {
                Set<o0> setI = I(collection, z10);
                if (setI.size() >= 2 || (K() && O(setI))) {
                    e eVar = this.f16934p;
                    if (eVar != null && eVar.i0().equals(setI)) {
                        e eVar2 = this.f16934p;
                        Objects.requireNonNull(eVar2);
                        return eVar2;
                    }
                    if (!V(setI)) {
                        return null;
                    }
                    return new e(this.f16919a, this.f16920b, this.f16938t, this.f16939u, setI, this.f16922d);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A() {
        synchronized (this.f16930l) {
            try {
                if (this.f16931m) {
                    this.f16919a.j(new ArrayList(this.f16925g));
                    InterfaceC5677z interfaceC5677z = this.f16920b;
                    if (interfaceC5677z != null) {
                        interfaceC5677z.j(new ArrayList(this.f16925g));
                    }
                    r();
                    this.f16931m = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public a D() {
        return this.f16923e;
    }

    public InterfaceC5142n G() {
        return this.f16937s;
    }

    public List<o0> J() {
        ArrayList arrayList;
        synchronized (this.f16930l) {
            arrayList = new ArrayList(this.f16924f);
        }
        return arrayList;
    }

    public void X(Collection<o0> collection) {
        synchronized (this.f16930l) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f16924f);
            linkedHashSet.removeAll(collection);
            InterfaceC5677z interfaceC5677z = this.f16920b;
            d0(linkedHashSet, interfaceC5677z != null, interfaceC5677z != null);
        }
    }

    public void Z(List<AbstractC5138j> list) {
        synchronized (this.f16930l) {
            this.f16928j = list;
        }
    }

    @Override // p261u.InterfaceC5137i
    public CameraControl a() {
        return this.f16935q;
    }

    @Override // p261u.InterfaceC5137i
    public InterfaceC5142n b() {
        return this.f16936r;
    }

    public void b0(p0 p0Var) {
        synchronized (this.f16930l) {
            this.f16927i = p0Var;
        }
    }

    void d0(Collection<o0> collection, boolean z10, boolean z11) {
        x xVar;
        k kVarD;
        synchronized (this.f16930l) {
            try {
                w(collection);
                if (!z10 && K() && O(collection)) {
                    d0(collection, true, z11);
                    return;
                }
                e eVarZ = z(collection, z10);
                o0 o0VarT = t(collection, eVarZ);
                Collection<o0> collectionS = s(collection, o0VarT, eVarZ);
                ArrayList<o0> arrayList = new ArrayList(collectionS);
                arrayList.removeAll(this.f16925g);
                ArrayList<o0> arrayList2 = new ArrayList(collectionS);
                arrayList2.retainAll(this.f16925g);
                ArrayList<o0> arrayList3 = new ArrayList(this.f16925g);
                arrayList3.removeAll(collectionS);
                Map<o0, b> mapF = F(arrayList, this.f16929k.j(), this.f16922d);
                Map<o0, x> mapV = Collections.EMPTY_MAP;
                try {
                    Map<o0, x> mapV2 = v(E(), this.f16919a.k(), arrayList, arrayList2, mapF);
                    if (this.f16920b != null) {
                        int iE = E();
                        InterfaceC5677z interfaceC5677z = this.f16920b;
                        Objects.requireNonNull(interfaceC5677z);
                        mapV = v(iE, interfaceC5677z.k(), arrayList, arrayList2, mapF);
                    }
                    e0(mapV2, collectionS);
                    c0(this.f16928j, collectionS, collection);
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((o0) it.next()).U(this.f16919a);
                    }
                    this.f16919a.j(arrayList3);
                    if (this.f16920b != null) {
                        for (o0 o0Var : arrayList3) {
                            InterfaceC5677z interfaceC5677z2 = this.f16920b;
                            Objects.requireNonNull(interfaceC5677z2);
                            o0Var.U(interfaceC5677z2);
                        }
                        InterfaceC5677z interfaceC5677z3 = this.f16920b;
                        Objects.requireNonNull(interfaceC5677z3);
                        interfaceC5677z3.j(arrayList3);
                    }
                    if (arrayList3.isEmpty()) {
                        for (o0 o0Var2 : arrayList2) {
                            if (mapV2.containsKey(o0Var2) && (kVarD = (xVar = mapV2.get(o0Var2)).d()) != null && L(xVar, o0Var2.w())) {
                                o0Var2.X(kVarD);
                                if (this.f16931m) {
                                    this.f16919a.o(o0Var2);
                                    InterfaceC5677z interfaceC5677z4 = this.f16920b;
                                    if (interfaceC5677z4 != null) {
                                        Objects.requireNonNull(interfaceC5677z4);
                                        interfaceC5677z4.o(o0Var2);
                                    }
                                }
                            }
                        }
                    }
                    for (o0 o0Var3 : arrayList) {
                        b bVar = mapF.get(o0Var3);
                        Objects.requireNonNull(bVar);
                        InterfaceC5677z interfaceC5677z5 = this.f16920b;
                        if (interfaceC5677z5 != null) {
                            InterfaceC5677z interfaceC5677z6 = this.f16919a;
                            Objects.requireNonNull(interfaceC5677z5);
                            o0Var3.b(interfaceC5677z6, interfaceC5677z5, bVar.f16940a, bVar.f16941b);
                            o0Var3.W((x) h.g(mapV2.get(o0Var3)), mapV.get(o0Var3));
                        } else {
                            o0Var3.b(this.f16919a, null, bVar.f16940a, bVar.f16941b);
                            o0Var3.W((x) h.g(mapV2.get(o0Var3)), null);
                        }
                    }
                    if (this.f16931m) {
                        this.f16919a.i(arrayList);
                        InterfaceC5677z interfaceC5677z7 = this.f16920b;
                        if (interfaceC5677z7 != null) {
                            Objects.requireNonNull(interfaceC5677z7);
                            interfaceC5677z7.i(arrayList);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((o0) it2.next()).H();
                    }
                    this.f16924f.clear();
                    this.f16924f.addAll(collection);
                    this.f16925g.clear();
                    this.f16925g.addAll(collectionS);
                    this.f16933o = o0VarT;
                    this.f16934p = eVarZ;
                } catch (IllegalArgumentException e10) {
                    if (z10 || K() || this.f16926h.b() == 2) {
                        throw e10;
                    }
                    d0(collection, true, z11);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(boolean z10) {
        this.f16919a.f(z10);
    }

    public void h(Collection<o0> collection) throws CameraException {
        synchronized (this.f16930l) {
            try {
                this.f16919a.m(this.f16929k);
                InterfaceC5677z interfaceC5677z = this.f16920b;
                if (interfaceC5677z != null) {
                    interfaceC5677z.m(this.f16929k);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f16924f);
                linkedHashSet.addAll(collection);
                try {
                    InterfaceC5677z interfaceC5677z2 = this.f16920b;
                    d0(linkedHashSet, interfaceC5677z2 != null, interfaceC5677z2 != null);
                } catch (IllegalArgumentException e10) {
                    throw new CameraException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this.f16930l) {
            try {
                if (!this.f16931m) {
                    if (!this.f16925g.isEmpty()) {
                        this.f16919a.m(this.f16929k);
                        InterfaceC5677z interfaceC5677z = this.f16920b;
                        if (interfaceC5677z != null) {
                            interfaceC5677z.m(this.f16929k);
                        }
                    }
                    this.f16919a.i(this.f16925g);
                    InterfaceC5677z interfaceC5677z2 = this.f16920b;
                    if (interfaceC5677z2 != null) {
                        interfaceC5677z2.i(this.f16925g);
                    }
                    Y();
                    Iterator<o0> it = this.f16925g.iterator();
                    while (it.hasNext()) {
                        it.next().H();
                    }
                    this.f16931m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
