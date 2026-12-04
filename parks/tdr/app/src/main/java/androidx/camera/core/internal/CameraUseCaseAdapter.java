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
import androidx.camera.core.impl.AbstractC0799a;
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
import p062m0.h;
import p098u.AbstractC1389j;
import p098u.C1402x;
import p098u.G;
import p098u.InterfaceC1388i;
import p098u.InterfaceC1393n;
import p098u.N;
import p098u.O;
import p098u.X;
import p098u.o0;
import p098u.p0;
import p112x.InterfaceC1461w;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.Q;
import p112x.m0;
import p112x.n0;
import p117y.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class CameraUseCaseAdapter implements InterfaceC1388i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1464z f7567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1464z f7568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1461w f7569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E f7570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f7571e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p103v.a f7574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p0 f7575i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f7577k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o0 f7581o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e f7582p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m0 f7583q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n0 f7584r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n0 f7585s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final N f7586t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final N f7587u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<o0> f7572f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<o0> f7573g = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<AbstractC1389j> f7576j = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f7578l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7579m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f7580n = null;

    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(Throwable th) {
            super(th);
        }
    }

    public static abstract class a {
        public static a a(String str, Q q5) {
            return new androidx.camera.core.internal.a(str, q5);
        }

        public abstract Q b();

        public abstract String c();
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        D<?> f7588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        D<?> f7589b;

        b(D<?> d5, D<?> d6) {
            this.f7588a = d5;
            this.f7589b = d6;
        }
    }

    public CameraUseCaseAdapter(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, n0 n0Var, n0 n0Var2, N n5, N n6, p103v.a aVar, InterfaceC1461w interfaceC1461w, E e5) {
        this.f7567a = interfaceC1464z;
        this.f7568b = interfaceC1464z2;
        this.f7586t = n5;
        this.f7587u = n6;
        this.f7574h = aVar;
        this.f7569c = interfaceC1461w;
        this.f7570d = e5;
        f fVarM = n0Var.m();
        this.f7577k = fVarM;
        this.f7583q = new m0(interfaceC1464z.d(), fVarM.A(null));
        this.f7584r = n0Var;
        this.f7585s = n0Var2;
        this.f7571e = B(n0Var, n0Var2);
    }

    public static a B(n0 n0Var, n0 n0Var2) {
        StringBuilder sb = new StringBuilder();
        sb.append(n0Var.b());
        sb.append(n0Var2 == null ? "" : n0Var2.b());
        return a.a(sb.toString(), n0Var.m().S());
    }

    private static D<?> C(E e5, e eVar) {
        D<?> dK = new X.a().c().k(false, e5);
        if (dK == null) {
            return null;
        }
        s sVarC0 = s.c0(dK);
        sVarC0.d0(B.k.f155c);
        return eVar.z(sVarC0).b();
    }

    private int E() {
        synchronized (this.f7578l) {
            try {
                return this.f7574h.b() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Map<o0, b> F(Collection<o0> collection, E e5, E e6) {
        HashMap map = new HashMap();
        for (o0 o0Var : collection) {
            map.put(o0Var, new b(e.r0(o0Var) ? C(e5, (e) o0Var) : o0Var.k(false, e5), o0Var.k(true, e6)));
        }
        return map;
    }

    private int H(boolean z4) {
        int iG;
        synchronized (this.f7578l) {
            try {
                Iterator<AbstractC1389j> it = this.f7576j.iterator();
                AbstractC1389j abstractC1389j = null;
                while (true) {
                    iG = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC1389j next = it.next();
                    if (a0.b(next.g()) > 1) {
                        h.j(abstractC1389j == null, "Can only have one sharing effect.");
                        abstractC1389j = next;
                    }
                }
                if (abstractC1389j != null) {
                    iG = abstractC1389j.g();
                }
                if (z4) {
                    iG |= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iG;
    }

    private Set<o0> I(Collection<o0> collection, boolean z4) {
        HashSet hashSet = new HashSet();
        int iH = H(z4);
        for (o0 o0Var : collection) {
            h.b(!e.r0(o0Var), "Only support one level of sharing for now.");
            if (o0Var.B(iH)) {
                hashSet.add(o0Var);
            }
        }
        return hashSet;
    }

    private boolean K() {
        boolean z4;
        synchronized (this.f7578l) {
            z4 = this.f7577k.A(null) != null;
        }
        return z4;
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
                k.a<?> aVar = o.f7508N;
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
        boolean z4;
        synchronized (this.f7578l) {
            z4 = true;
            if (this.f7577k.v() != 1) {
                z4 = false;
            }
        }
        return z4;
    }

    private static boolean Q(Collection<o0> collection) {
        boolean z4 = false;
        boolean z5 = false;
        for (o0 o0Var : collection) {
            if (U(o0Var) || e.r0(o0Var)) {
                z4 = true;
            } else if (S(o0Var)) {
                z5 = true;
            }
        }
        return z4 && !z5;
    }

    private static boolean R(Collection<o0> collection) {
        boolean z4 = false;
        boolean z5 = false;
        for (o0 o0Var : collection) {
            if (U(o0Var) || e.r0(o0Var)) {
                z5 = true;
            } else if (S(o0Var)) {
                z4 = true;
            }
        }
        return z4 && !z5;
    }

    private static boolean S(o0 o0Var) {
        return o0Var instanceof G;
    }

    private static boolean T(C1402x c1402x) {
        return (c1402x.a() == 10) || (c1402x.b() != 1 && c1402x.b() != 0);
    }

    private static boolean U(o0 o0Var) {
        return o0Var instanceof X;
    }

    static boolean V(Collection<o0> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (o0 o0Var : collection) {
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = iArr[i5];
                if (o0Var.B(i6)) {
                    if (hashSet.contains(Integer.valueOf(i6))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i6));
                }
            }
        }
        return true;
    }

    private static boolean W(o0 o0Var) {
        if (o0Var != null) {
            if (o0Var.j().b(D.f7393F)) {
                return o0Var.j().P() == E.b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", o0Var + " UseCase does not have capture type.");
        }
        return false;
    }

    private void Y() {
        synchronized (this.f7578l) {
            try {
                if (this.f7580n != null) {
                    this.f7567a.d().h(this.f7580n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static List<AbstractC1389j> a0(List<AbstractC1389j> list, Collection<o0> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (o0 o0Var : collection) {
            o0Var.R(null);
            for (AbstractC1389j abstractC1389j : list) {
                if (o0Var.B(abstractC1389j.g())) {
                    h.j(o0Var.l() == null, o0Var + " already has effect" + o0Var.l());
                    o0Var.R(abstractC1389j);
                    arrayList.remove(abstractC1389j);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void c(p098u.n0 n0Var) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(n0Var.o().getWidth(), n0Var.o().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        n0Var.s(surface, p122z.a.a(), new p062m0.a() { // from class: B.d
            @Override // p062m0.a
            public final void accept(Object obj) {
                CameraUseCaseAdapter.g(surface, surfaceTexture, (u.n0.g) obj);
            }
        });
    }

    static void c0(List<AbstractC1389j> list, Collection<o0> collection, Collection<o0> collection2) {
        List<AbstractC1389j> listA0 = a0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<AbstractC1389j> listA1 = a0(listA0, arrayList);
        if (listA1.size() > 0) {
            O.l("CameraUseCaseAdapter", "Unused effects: " + listA1);
        }
    }

    private void e0(Map<o0, x> map, Collection<o0> collection) {
        Map<o0, x> map2;
        synchronized (this.f7578l) {
            try {
                if (this.f7575i == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map<o0, Rect> mapA = m.a(this.f7567a.d().d(), this.f7567a.k().d() == 0, this.f7575i.a(), this.f7567a.k().k(this.f7575i.c()), this.f7575i.d(), this.f7575i.b(), map2);
                    for (o0 o0Var : collection) {
                        o0Var.T((Rect) h.g(mapA.get(o0Var)));
                    }
                }
                for (o0 o0Var2 : collection) {
                    o0Var2.S(u(this.f7567a.d().d(), ((x) h.g(map2.get(o0Var2))).e()));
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
        synchronized (this.f7578l) {
            CameraControlInternal cameraControlInternalD = this.f7567a.d();
            this.f7580n = cameraControlInternalD.f();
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
        synchronized (this.f7578l) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (eVar != null) {
                    arrayList.add(eVar);
                    arrayList.removeAll(eVar.i0());
                }
                if (!P()) {
                    o0VarX = null;
                } else if (R(arrayList)) {
                    o0VarX = U(this.f7581o) ? this.f7581o : y();
                } else if (Q(arrayList)) {
                    o0VarX = S(this.f7581o) ? this.f7581o : x();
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

    private Map<o0, x> v(int i5, InterfaceC1463y interfaceC1463y, Collection<o0> collection, Collection<o0> collection2, Map<o0, b> map) {
        Rect rectD;
        i iVar;
        Iterator<o0> it;
        boolean z4;
        ArrayList arrayList = new ArrayList();
        String strB = interfaceC1463y.b();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator<o0> it2 = collection2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            o0 next = it2.next();
            AbstractC0799a abstractC0799aA = AbstractC0799a.a(this.f7569c.b(i5, strB, next.m(), next.f()), next.m(), next.f(), ((x) h.g(next.e())).b(), e.g0(next), next.e().d(), next.j().z(null));
            arrayList.add(abstractC0799aA);
            map3.put(abstractC0799aA, next);
            map2.put(next, next.e());
        }
        if (!collection.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectD = this.f7567a.d().d();
                loop1: while (true) {
                    z4 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            break loop1;
                        }
                        o0 next2 = it.next();
                        b bVar = map.get(next2);
                        D<?> D4 = next2.D(interfaceC1463y, bVar.f7588a, bVar.f7589b);
                        map4.put(D4, next2);
                        map5.put(D4, iVar.m(D4));
                        if (next2.j() instanceof u) {
                            if (((u) next2.j()).F() == 2) {
                                z4 = true;
                            }
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectD = null;
            }
            iVar = new i(interfaceC1463y, rectD != null ? q.m(rectD) : null);
            it = collection.iterator();
            Pair<Map<D<?>, x>, Map<AbstractC0799a, x>> pairA = this.f7569c.a(i5, strB, arrayList, map5, z4, O(collection));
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
        synchronized (this.f7578l) {
            try {
                if (!this.f7576j.isEmpty() && N(collection)) {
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
            public final void a(p098u.n0 n0Var) {
                CameraUseCaseAdapter.c(n0Var);
            }
        });
        return xC;
    }

    private e z(Collection<o0> collection, boolean z4) {
        synchronized (this.f7578l) {
            try {
                Set<o0> setI = I(collection, z4);
                if (setI.size() >= 2 || (K() && O(setI))) {
                    e eVar = this.f7582p;
                    if (eVar != null && eVar.i0().equals(setI)) {
                        e eVar2 = this.f7582p;
                        Objects.requireNonNull(eVar2);
                        return eVar2;
                    }
                    if (!V(setI)) {
                        return null;
                    }
                    return new e(this.f7567a, this.f7568b, this.f7586t, this.f7587u, setI, this.f7570d);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A() {
        synchronized (this.f7578l) {
            try {
                if (this.f7579m) {
                    this.f7567a.j(new ArrayList(this.f7573g));
                    InterfaceC1464z interfaceC1464z = this.f7568b;
                    if (interfaceC1464z != null) {
                        interfaceC1464z.j(new ArrayList(this.f7573g));
                    }
                    r();
                    this.f7579m = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public a D() {
        return this.f7571e;
    }

    public InterfaceC1393n G() {
        return this.f7585s;
    }

    public List<o0> J() {
        ArrayList arrayList;
        synchronized (this.f7578l) {
            arrayList = new ArrayList(this.f7572f);
        }
        return arrayList;
    }

    public void X(Collection<o0> collection) {
        synchronized (this.f7578l) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f7572f);
            linkedHashSet.removeAll(collection);
            InterfaceC1464z interfaceC1464z = this.f7568b;
            d0(linkedHashSet, interfaceC1464z != null, interfaceC1464z != null);
        }
    }

    public void Z(List<AbstractC1389j> list) {
        synchronized (this.f7578l) {
            this.f7576j = list;
        }
    }

    @Override // p098u.InterfaceC1388i
    public CameraControl a() {
        return this.f7583q;
    }

    @Override // p098u.InterfaceC1388i
    public InterfaceC1393n b() {
        return this.f7584r;
    }

    public void b0(p0 p0Var) {
        synchronized (this.f7578l) {
            this.f7575i = p0Var;
        }
    }

    void d0(Collection<o0> collection, boolean z4, boolean z5) {
        x xVar;
        k kVarD;
        synchronized (this.f7578l) {
            try {
                w(collection);
                if (!z4 && K() && O(collection)) {
                    d0(collection, true, z5);
                    return;
                }
                e eVarZ = z(collection, z4);
                o0 o0VarT = t(collection, eVarZ);
                Collection<o0> collectionS = s(collection, o0VarT, eVarZ);
                ArrayList<o0> arrayList = new ArrayList(collectionS);
                arrayList.removeAll(this.f7573g);
                ArrayList<o0> arrayList2 = new ArrayList(collectionS);
                arrayList2.retainAll(this.f7573g);
                ArrayList<o0> arrayList3 = new ArrayList(this.f7573g);
                arrayList3.removeAll(collectionS);
                Map<o0, b> mapF = F(arrayList, this.f7577k.j(), this.f7570d);
                Map<o0, x> mapV = Collections.EMPTY_MAP;
                try {
                    Map<o0, x> mapV2 = v(E(), this.f7567a.k(), arrayList, arrayList2, mapF);
                    if (this.f7568b != null) {
                        int iE = E();
                        InterfaceC1464z interfaceC1464z = this.f7568b;
                        Objects.requireNonNull(interfaceC1464z);
                        mapV = v(iE, interfaceC1464z.k(), arrayList, arrayList2, mapF);
                    }
                    e0(mapV2, collectionS);
                    c0(this.f7576j, collectionS, collection);
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((o0) it.next()).U(this.f7567a);
                    }
                    this.f7567a.j(arrayList3);
                    if (this.f7568b != null) {
                        for (o0 o0Var : arrayList3) {
                            InterfaceC1464z interfaceC1464z2 = this.f7568b;
                            Objects.requireNonNull(interfaceC1464z2);
                            o0Var.U(interfaceC1464z2);
                        }
                        InterfaceC1464z interfaceC1464z3 = this.f7568b;
                        Objects.requireNonNull(interfaceC1464z3);
                        interfaceC1464z3.j(arrayList3);
                    }
                    if (arrayList3.isEmpty()) {
                        for (o0 o0Var2 : arrayList2) {
                            if (mapV2.containsKey(o0Var2) && (kVarD = (xVar = mapV2.get(o0Var2)).d()) != null && L(xVar, o0Var2.w())) {
                                o0Var2.X(kVarD);
                                if (this.f7579m) {
                                    this.f7567a.o(o0Var2);
                                    InterfaceC1464z interfaceC1464z4 = this.f7568b;
                                    if (interfaceC1464z4 != null) {
                                        Objects.requireNonNull(interfaceC1464z4);
                                        interfaceC1464z4.o(o0Var2);
                                    }
                                }
                            }
                        }
                    }
                    for (o0 o0Var3 : arrayList) {
                        b bVar = mapF.get(o0Var3);
                        Objects.requireNonNull(bVar);
                        InterfaceC1464z interfaceC1464z5 = this.f7568b;
                        if (interfaceC1464z5 != null) {
                            InterfaceC1464z interfaceC1464z6 = this.f7567a;
                            Objects.requireNonNull(interfaceC1464z5);
                            o0Var3.b(interfaceC1464z6, interfaceC1464z5, bVar.f7588a, bVar.f7589b);
                            o0Var3.W((x) h.g(mapV2.get(o0Var3)), mapV.get(o0Var3));
                        } else {
                            o0Var3.b(this.f7567a, null, bVar.f7588a, bVar.f7589b);
                            o0Var3.W((x) h.g(mapV2.get(o0Var3)), null);
                        }
                    }
                    if (this.f7579m) {
                        this.f7567a.i(arrayList);
                        InterfaceC1464z interfaceC1464z7 = this.f7568b;
                        if (interfaceC1464z7 != null) {
                            Objects.requireNonNull(interfaceC1464z7);
                            interfaceC1464z7.i(arrayList);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((o0) it2.next()).H();
                    }
                    this.f7572f.clear();
                    this.f7572f.addAll(collection);
                    this.f7573g.clear();
                    this.f7573g.addAll(collectionS);
                    this.f7581o = o0VarT;
                    this.f7582p = eVarZ;
                } catch (IllegalArgumentException e5) {
                    if (z4 || K() || this.f7574h.b() == 2) {
                        throw e5;
                    }
                    d0(collection, true, z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(boolean z4) {
        this.f7567a.f(z4);
    }

    public void h(Collection<o0> collection) throws CameraException {
        synchronized (this.f7578l) {
            try {
                this.f7567a.m(this.f7577k);
                InterfaceC1464z interfaceC1464z = this.f7568b;
                if (interfaceC1464z != null) {
                    interfaceC1464z.m(this.f7577k);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f7572f);
                linkedHashSet.addAll(collection);
                try {
                    InterfaceC1464z interfaceC1464z2 = this.f7568b;
                    d0(linkedHashSet, interfaceC1464z2 != null, interfaceC1464z2 != null);
                } catch (IllegalArgumentException e5) {
                    throw new CameraException(e5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this.f7578l) {
            try {
                if (!this.f7579m) {
                    if (!this.f7573g.isEmpty()) {
                        this.f7567a.m(this.f7577k);
                        InterfaceC1464z interfaceC1464z = this.f7568b;
                        if (interfaceC1464z != null) {
                            interfaceC1464z.m(this.f7577k);
                        }
                    }
                    this.f7567a.i(this.f7573g);
                    InterfaceC1464z interfaceC1464z2 = this.f7568b;
                    if (interfaceC1464z2 != null) {
                        interfaceC1464z2.i(this.f7573g);
                    }
                    Y();
                    Iterator<o0> it = this.f7573g.iterator();
                    while (it.hasNext()) {
                        it.next().H();
                    }
                    this.f7579m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
