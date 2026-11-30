package j4;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.collection.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class f extends j4.d implements j4.c.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Comparator<d> f17112z = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<C0209f> f17113e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    l1<j4.d, C0209f> f17114f = new l1<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<d> f17115g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<C0209f> f17116h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17117i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f17118j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f17119k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private w f17120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0209f f17121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f17122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f17123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f17124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f17125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f17126r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f17127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f17128t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f17129u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f17130v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f17132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private j4.e f17133y;

    class a extends j4.e {
        a() {
        }

        @Override // j4.e, j4.d.a
        public void onAnimationEnd(j4.d dVar) {
            if (f.this.f17114f.get(dVar) == null) {
                throw new AndroidRuntimeException("Error: animation ended is not in the node map");
            }
            f.this.f17114f.get(dVar).f17143c = true;
        }
    }

    class b extends j4.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f17135a;

        b(f fVar) {
            this.f17135a = fVar;
        }

        @Override // j4.e, j4.d.a
        public void onAnimationEnd(j4.d dVar) {
            if (this.f17135a.f17114f.get(dVar) == null) {
                throw new AndroidRuntimeException("Error: animation ended is not in the node map");
            }
            this.f17135a.f17114f.get(dVar).f17143c = true;
        }
    }

    class c implements Comparator<d> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            long jA = dVar.a();
            long jA2 = dVar2.a();
            if (jA == jA2) {
                int i6 = dVar2.f17138b;
                int i7 = dVar.f17138b;
                return i6 + i7 == 1 ? i7 - i6 : i6 - i7;
            }
            if (jA2 == -1) {
                return -1;
            }
            return (jA != -1 && jA - jA2 <= 0) ? -1 : 1;
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C0209f f17137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f17138b;

        d(C0209f c0209f, int i6) {
            this.f17137a = c0209f;
            this.f17138b = i6;
        }

        long a() {
            int i6 = this.f17138b;
            if (i6 == 0) {
                return this.f17137a.f17148h;
            }
            if (i6 != 1) {
                return this.f17137a.f17149i;
            }
            C0209f c0209f = this.f17137a;
            long j6 = c0209f.f17148h;
            if (j6 == -1) {
                return -1L;
            }
            return j6 + c0209f.f17141a.h();
        }

        public String toString() {
            String str;
            int i6 = this.f17138b;
            if (i6 == 0) {
                str = "start";
            } else {
                str = i6 == 1 ? "delay ended" : "end";
            }
            return str + " " + this.f17137a.f17141a.toString();
        }
    }

    @SuppressLint({"MissingBuildMethod"})
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0209f f17139a;

        e(j4.d dVar) {
            f.this.f17117i = true;
            this.f17139a = f.this.I(dVar);
        }

        public e a(j4.d dVar) {
            this.f17139a.d(f.this.I(dVar));
            return this;
        }
    }

    /* JADX INFO: renamed from: j4.f$f, reason: collision with other inner class name */
    private static class C0209f implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        j4.d f17141a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<C0209f> f17144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ArrayList<C0209f> f17145e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0209f> f17142b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f17143c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        C0209f f17146f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f17147g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f17148h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f17149i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f17150j = 0;

        C0209f(j4.d dVar) {
            this.f17141a = dVar;
        }

        void a(C0209f c0209f) {
            if (this.f17142b == null) {
                this.f17142b = new ArrayList<>();
            }
            if (this.f17142b.contains(c0209f)) {
                return;
            }
            this.f17142b.add(c0209f);
            c0209f.b(this);
        }

        public void b(C0209f c0209f) {
            if (this.f17145e == null) {
                this.f17145e = new ArrayList<>();
            }
            if (this.f17145e.contains(c0209f)) {
                return;
            }
            this.f17145e.add(c0209f);
            c0209f.a(this);
        }

        public void c(ArrayList<C0209f> arrayList) {
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                b(arrayList.get(i6));
            }
        }

        public void d(C0209f c0209f) {
            if (this.f17144d == null) {
                this.f17144d = new ArrayList<>();
            }
            if (this.f17144d.contains(c0209f)) {
                return;
            }
            this.f17144d.add(c0209f);
            c0209f.d(this);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0209f clone() {
            try {
                C0209f c0209f = (C0209f) super.clone();
                c0209f.f17141a = this.f17141a.clone();
                if (this.f17142b != null) {
                    c0209f.f17142b = new ArrayList<>(this.f17142b);
                }
                if (this.f17144d != null) {
                    c0209f.f17144d = new ArrayList<>(this.f17144d);
                }
                if (this.f17145e != null) {
                    c0209f.f17145e = new ArrayList<>(this.f17145e);
                }
                c0209f.f17143c = false;
                return c0209f;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f17151a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17152b = false;

        g() {
        }

        long a() {
            return this.f17151a;
        }

        long b() {
            f fVar = f.this;
            return fVar.f17128t ? (fVar.i() - f.this.f17119k) - this.f17151a : this.f17151a;
        }

        boolean c() {
            return this.f17151a != -1;
        }

        void d() {
            this.f17151a = -1L;
            this.f17152b = false;
        }

        void e(boolean z5) {
            if (z5 && f.this.i() == -1) {
                throw new UnsupportedOperationException("Error: Cannot reverse infinite animator set");
            }
            if (this.f17151a < 0 || z5 == this.f17152b) {
                return;
            }
            this.f17151a = (f.this.i() - f.this.f17119k) - this.f17151a;
            this.f17152b = z5;
        }
    }

    public f() {
        w wVarT = w.Q(0.0f, 1.0f).t(0L);
        this.f17120l = wVarT;
        this.f17121m = new C0209f(wVarT);
        this.f17122n = -1L;
        this.f17123o = null;
        this.f17124p = 0L;
        this.f17125q = -1L;
        this.f17126r = -1L;
        this.f17127s = -1;
        this.f17128t = false;
        this.f17129u = true;
        this.f17130v = new g();
        this.f17131w = false;
        this.f17132x = -1L;
        this.f17133y = new a();
        this.f17114f.put(this.f17120l, this.f17121m);
        this.f17116h.add(this.f17121m);
    }

    private void B() {
        if (!this.f17117i) {
            for (int i6 = 0; i6 < this.f17116h.size(); i6++) {
                if (this.f17116h.get(i6).f17150j == this.f17116h.get(i6).f17141a.i()) {
                }
            }
            return;
        }
        this.f17117i = false;
        int size = this.f17116h.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f17116h.get(i7).f17147g = false;
        }
        for (int i8 = 0; i8 < size; i8++) {
            C0209f c0209f = this.f17116h.get(i8);
            if (!c0209f.f17147g) {
                c0209f.f17147g = true;
                ArrayList<C0209f> arrayList = c0209f.f17144d;
                if (arrayList != null) {
                    F(c0209f, arrayList);
                    c0209f.f17144d.remove(c0209f);
                    int size2 = c0209f.f17144d.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        c0209f.c(c0209f.f17144d.get(i9).f17145e);
                    }
                    for (int i10 = 0; i10 < size2; i10++) {
                        C0209f c0209f2 = c0209f.f17144d.get(i10);
                        c0209f2.c(c0209f.f17145e);
                        c0209f2.f17147g = true;
                    }
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            C0209f c0209f3 = this.f17116h.get(i11);
            C0209f c0209f4 = this.f17121m;
            if (c0209f3 != c0209f4 && c0209f3.f17145e == null) {
                c0209f3.b(c0209f4);
            }
        }
        ArrayList<C0209f> arrayList2 = new ArrayList<>(this.f17116h.size());
        C0209f c0209f5 = this.f17121m;
        c0209f5.f17148h = 0L;
        c0209f5.f17149i = this.f17120l.g();
        a0(this.f17121m, arrayList2);
        W();
        ArrayList<d> arrayList3 = this.f17115g;
        this.f17124p = arrayList3.get(arrayList3.size() - 1).a();
    }

    private void C() {
        this.f17118j = false;
        this.f17125q = -1L;
        this.f17126r = -1L;
        this.f17127s = -1;
        this.f17111d = false;
        this.f17132x = -1L;
        this.f17130v.d();
        this.f17113e.clear();
        T();
        ArrayList<j4.d.a> arrayList = this.f17108a;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((j4.d.a) arrayList2.get(i6)).onAnimationEnd(this, this.f17128t);
            }
        }
        U();
        this.f17129u = true;
        this.f17128t = false;
    }

    private int E(long j6) {
        int size = this.f17115g.size();
        int i6 = this.f17127s;
        if (!this.f17128t) {
            for (int i7 = i6 + 1; i7 < size; i7++) {
                d dVar = this.f17115g.get(i7);
                if (dVar.a() != -1 && dVar.a() <= j6) {
                    i6 = i7;
                }
            }
            return i6;
        }
        long jI = i() - j6;
        int i8 = this.f17127s;
        if (i8 != -1) {
            size = i8;
        }
        this.f17127s = size;
        for (int i9 = size - 1; i9 >= 0; i9--) {
            if (this.f17115g.get(i9).a() >= jI) {
                i6 = i9;
            }
        }
        return i6;
    }

    private void F(C0209f c0209f, ArrayList<C0209f> arrayList) {
        if (arrayList.contains(c0209f)) {
            return;
        }
        arrayList.add(c0209f);
        if (c0209f.f17144d == null) {
            return;
        }
        for (int i6 = 0; i6 < c0209f.f17144d.size(); i6++) {
            F(c0209f.f17144d.get(i6), arrayList);
        }
    }

    private long J(long j6, C0209f c0209f) {
        return K(j6, c0209f, this.f17128t);
    }

    private long K(long j6, C0209f c0209f, boolean z5) {
        if (!z5) {
            return j6 - c0209f.f17148h;
        }
        return c0209f.f17149i - (i() - j6);
    }

    private void L(int i6, int i7, long j6) {
        if (!this.f17128t) {
            for (int i8 = i6 + 1; i8 <= i7; i8++) {
                d dVar = this.f17115g.get(i8);
                C0209f c0209f = dVar.f17137a;
                int i9 = dVar.f17138b;
                if (i9 == 0) {
                    this.f17113e.add(c0209f);
                    if (c0209f.f17141a.l()) {
                        c0209f.f17141a.cancel();
                    }
                    c0209f.f17143c = false;
                    c0209f.f17141a.x(false);
                    S(c0209f, 0L);
                } else if (i9 == 2 && !c0209f.f17143c) {
                    S(c0209f, J(j6, c0209f));
                }
            }
            return;
        }
        if (i6 == -1) {
            i6 = this.f17115g.size();
        }
        for (int i10 = i6 - 1; i10 >= i7; i10--) {
            d dVar2 = this.f17115g.get(i10);
            C0209f c0209f2 = dVar2.f17137a;
            int i11 = dVar2.f17138b;
            if (i11 == 2) {
                if (c0209f2.f17141a.l()) {
                    c0209f2.f17141a.cancel();
                }
                c0209f2.f17143c = false;
                this.f17113e.add(dVar2.f17137a);
                c0209f2.f17141a.x(true);
                S(c0209f2, 0L);
            } else if (i11 == 1 && !c0209f2.f17143c) {
                S(c0209f2, J(j6, c0209f2));
            }
        }
    }

    private void M() {
        if (this.f17123o != null) {
            for (int i6 = 0; i6 < this.f17116h.size(); i6++) {
                this.f17116h.get(i6).f17141a.u(this.f17123o);
            }
        }
        Z();
        B();
    }

    private void N() {
        if (j()) {
            return;
        }
        this.f17131w = true;
        v(false);
    }

    private static boolean O(f fVar) {
        if (fVar.h() > 0) {
            return false;
        }
        for (int i6 = 0; i6 < fVar.G().size(); i6++) {
            j4.d dVar = fVar.G().get(i6);
            if (!(dVar instanceof f) || !O((f) dVar)) {
                return false;
            }
        }
        return true;
    }

    private void P() {
        if (this.f17110c != null) {
            for (int i6 = 0; i6 < this.f17110c.size(); i6++) {
                this.f17110c.get(i6).a(this);
            }
        }
    }

    private void S(C0209f c0209f, long j6) {
        if (c0209f.f17143c) {
            return;
        }
        float fJ = w.J();
        if (fJ == 0.0f) {
            fJ = 1.0f;
        }
        c0209f.f17143c = c0209f.f17141a.n((long) (j6 * fJ));
    }

    private void T() {
        if (this.f17129u) {
            j4.c.g().k(this);
        }
    }

    private void U() {
        for (int i6 = 1; i6 < this.f17116h.size(); i6++) {
            this.f17116h.get(i6).f17141a.r(this.f17133y);
        }
    }

    private void W() {
        boolean z5;
        this.f17115g.clear();
        for (int i6 = 1; i6 < this.f17116h.size(); i6++) {
            C0209f c0209f = this.f17116h.get(i6);
            this.f17115g.add(new d(c0209f, 0));
            this.f17115g.add(new d(c0209f, 1));
            this.f17115g.add(new d(c0209f, 2));
        }
        Collections.sort(this.f17115g, f17112z);
        int size = this.f17115g.size();
        int i7 = 0;
        while (i7 < size) {
            d dVar = this.f17115g.get(i7);
            if (dVar.f17138b == 2) {
                C0209f c0209f2 = dVar.f17137a;
                long j6 = c0209f2.f17148h;
                long j7 = c0209f2.f17149i;
                if (j6 == j7) {
                    z5 = true;
                } else if (j7 == j6 + c0209f2.f17141a.h()) {
                    z5 = false;
                }
                int i8 = i7 + 1;
                int i9 = size;
                int i10 = i9;
                for (int i11 = i8; i11 < size && (i9 >= size || i10 >= size); i11++) {
                    if (this.f17115g.get(i11).f17137a == dVar.f17137a) {
                        if (this.f17115g.get(i11).f17138b == 0) {
                            i9 = i11;
                        } else if (this.f17115g.get(i11).f17138b == 1) {
                            i10 = i11;
                        }
                    }
                }
                if (z5 && i9 == this.f17115g.size()) {
                    throw new UnsupportedOperationException("Something went wrong, no start isfound after stop for an animation that has the same start and endtime.");
                }
                if (i10 == this.f17115g.size()) {
                    throw new UnsupportedOperationException("Something went wrong, no startdelay end is found after stop for an animation");
                }
                if (z5) {
                    this.f17115g.add(i7, this.f17115g.remove(i9));
                    i7 = i8;
                }
                this.f17115g.add(i7, this.f17115g.remove(i10));
                i7 += 2;
            }
            i7++;
        }
        if (!this.f17115g.isEmpty() && this.f17115g.get(0).f17138b != 0) {
            throw new UnsupportedOperationException("Sorting went bad, the start event should always be at index 0");
        }
        this.f17115g.add(0, new d(this.f17121m, 0));
        this.f17115g.add(1, new d(this.f17121m, 1));
        this.f17115g.add(2, new d(this.f17121m, 2));
        ArrayList<d> arrayList = this.f17115g;
        if (arrayList.get(arrayList.size() - 1).f17138b != 0) {
            ArrayList<d> arrayList2 = this.f17115g;
            if (arrayList2.get(arrayList2.size() - 1).f17138b != 1) {
                return;
            }
        }
        throw new UnsupportedOperationException("Something went wrong, the last event is not an end event");
    }

    private void X(boolean z5, boolean z6) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f17118j = true;
        this.f17129u = z6;
        this.f17111d = false;
        this.f17132x = -1L;
        int size = this.f17116h.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f17116h.get(i6).f17143c = false;
        }
        M();
        if (z5 && !z()) {
            throw new UnsupportedOperationException("Cannot reverse infinite AnimatorSet");
        }
        this.f17128t = z5;
        boolean zO = O(this);
        if (!zO) {
            Y();
        }
        ArrayList<j4.d.a> arrayList = this.f17108a;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((j4.d.a) arrayList2.get(i7)).onAnimationStart(this, z5);
            }
        }
        if (zO) {
            f();
        }
    }

    private void Y() {
        y();
        long jA = 0;
        if (this.f17130v.b() == 0 && this.f17128t) {
            this.f17130v.d();
        }
        if (j()) {
            v(!this.f17128t);
        } else if (this.f17128t) {
            N();
            v(!this.f17128t);
        } else {
            for (int size = this.f17115g.size() - 1; size >= 0; size--) {
                if (this.f17115g.get(size).f17138b == 1) {
                    j4.d dVar = this.f17115g.get(size).f17137a.f17141a;
                    if (dVar.j()) {
                        dVar.v(true);
                    }
                }
            }
        }
        if (this.f17128t || this.f17119k == 0 || this.f17130v.c()) {
            if (this.f17130v.c()) {
                this.f17130v.e(this.f17128t);
                jA = this.f17130v.a();
            }
            int iE = E(jA);
            L(-1, iE, jA);
            for (int size2 = this.f17113e.size() - 1; size2 >= 0; size2--) {
                if (this.f17113e.get(size2).f17143c) {
                    this.f17113e.remove(size2);
                }
            }
            this.f17127s = iE;
        }
        if (this.f17129u) {
            j4.d.b(this);
        }
    }

    private void Z() {
        if (this.f17122n >= 0) {
            int size = this.f17116h.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f17116h.get(i6).f17141a.t(this.f17122n);
            }
        }
        this.f17120l.t(this.f17119k);
    }

    private void a0(C0209f c0209f, ArrayList<C0209f> arrayList) {
        int i6 = 0;
        if (c0209f.f17142b == null) {
            if (c0209f == this.f17121m) {
                while (i6 < this.f17116h.size()) {
                    C0209f c0209f2 = this.f17116h.get(i6);
                    if (c0209f2 != this.f17121m) {
                        c0209f2.f17148h = -1L;
                        c0209f2.f17149i = -1L;
                    }
                    i6++;
                }
                return;
            }
            return;
        }
        arrayList.add(c0209f);
        int size = c0209f.f17142b.size();
        while (i6 < size) {
            C0209f c0209f3 = c0209f.f17142b.get(i6);
            c0209f3.f17150j = c0209f3.f17141a.i();
            int iIndexOf = arrayList.indexOf(c0209f3);
            if (iIndexOf >= 0) {
                while (iIndexOf < arrayList.size()) {
                    arrayList.get(iIndexOf).f17146f = null;
                    arrayList.get(iIndexOf).f17148h = -1L;
                    arrayList.get(iIndexOf).f17149i = -1L;
                    iIndexOf++;
                }
                c0209f3.f17148h = -1L;
                c0209f3.f17149i = -1L;
                c0209f3.f17146f = null;
                toString();
            } else {
                long j6 = c0209f3.f17148h;
                if (j6 != -1) {
                    long j7 = c0209f.f17149i;
                    if (j7 == -1) {
                        c0209f3.f17146f = c0209f;
                        c0209f3.f17148h = -1L;
                        c0209f3.f17149i = -1L;
                    } else {
                        if (j7 >= j6) {
                            c0209f3.f17146f = c0209f;
                            c0209f3.f17148h = j7;
                        }
                        long j8 = c0209f3.f17150j;
                        c0209f3.f17149i = j8 == -1 ? -1L : c0209f3.f17148h + j8;
                    }
                }
                a0(c0209f3, arrayList);
            }
            i6++;
        }
        arrayList.remove(c0209f);
    }

    private void y() {
        for (int i6 = 1; i6 < this.f17116h.size(); i6++) {
            this.f17116h.get(i6).f17141a.c(this.f17133y);
        }
    }

    @Override // j4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public f clone() {
        f fVar = (f) super.clone();
        int size = this.f17116h.size();
        fVar.f17118j = false;
        fVar.f17125q = -1L;
        fVar.f17126r = -1L;
        fVar.f17127s = -1;
        fVar.f17111d = false;
        fVar.f17132x = -1L;
        fVar.f17130v = new g();
        fVar.f17129u = true;
        fVar.f17113e = new ArrayList<>();
        fVar.f17114f = new l1<>();
        fVar.f17116h = new ArrayList<>(size);
        fVar.f17115g = new ArrayList<>();
        fVar.f17133y = new b(fVar);
        fVar.f17128t = false;
        fVar.f17117i = true;
        HashMap map = new HashMap(size);
        for (int i6 = 0; i6 < size; i6++) {
            C0209f c0209f = this.f17116h.get(i6);
            C0209f c0209fClone = c0209f.clone();
            c0209fClone.f17141a.r(this.f17133y);
            map.put(c0209f, c0209fClone);
            fVar.f17116h.add(c0209fClone);
            fVar.f17114f.put(c0209fClone.f17141a, c0209fClone);
        }
        C0209f c0209f2 = (C0209f) map.get(this.f17121m);
        fVar.f17121m = c0209f2;
        fVar.f17120l = (w) c0209f2.f17141a;
        for (int i7 = 0; i7 < size; i7++) {
            C0209f c0209f3 = this.f17116h.get(i7);
            C0209f c0209f4 = (C0209f) map.get(c0209f3);
            C0209f c0209f5 = c0209f3.f17146f;
            c0209f4.f17146f = c0209f5 == null ? null : (C0209f) map.get(c0209f5);
            ArrayList<C0209f> arrayList = c0209f3.f17142b;
            int size2 = arrayList == null ? 0 : arrayList.size();
            for (int i8 = 0; i8 < size2; i8++) {
                c0209f4.f17142b.set(i8, (C0209f) map.get(c0209f3.f17142b.get(i8)));
            }
            ArrayList<C0209f> arrayList2 = c0209f3.f17144d;
            int size3 = arrayList2 == null ? 0 : arrayList2.size();
            for (int i9 = 0; i9 < size3; i9++) {
                c0209f4.f17144d.set(i9, (C0209f) map.get(c0209f3.f17144d.get(i9)));
            }
            ArrayList<C0209f> arrayList3 = c0209f3.f17145e;
            int size4 = arrayList3 == null ? 0 : arrayList3.size();
            for (int i10 = 0; i10 < size4; i10++) {
                c0209f4.f17145e.set(i10, (C0209f) map.get(c0209f3.f17145e.get(i10)));
            }
        }
        return fVar;
    }

    @SuppressLint({"ConcreteCollection"})
    public ArrayList<j4.d> G() {
        ArrayList<j4.d> arrayList = new ArrayList<>();
        int size = this.f17116h.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0209f c0209f = this.f17116h.get(i6);
            if (c0209f != this.f17121m) {
                arrayList.add(c0209f.f17141a);
            }
        }
        return arrayList;
    }

    C0209f I(j4.d dVar) {
        C0209f c0209f = this.f17114f.get(dVar);
        if (c0209f == null) {
            c0209f = new C0209f(dVar);
            this.f17114f.put(dVar, c0209f);
            this.f17116h.add(c0209f);
            if (dVar instanceof f) {
                ((f) dVar).f17129u = false;
            }
        }
        return c0209f;
    }

    public e Q(j4.d dVar) {
        return new e(dVar);
    }

    public void R(j4.d... dVarArr) {
        if (dVarArr != null) {
            e eVarQ = Q(dVarArr[0]);
            for (int i6 = 1; i6 < dVarArr.length; i6++) {
                eVarQ.a(dVarArr[i6]);
            }
        }
    }

    @Override // j4.d
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public f t(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException("duration must be a value of zero or greater");
        }
        this.f17117i = true;
        this.f17122n = j6;
        return this;
    }

    @Override // j4.c.b
    public boolean a(long j6) {
        float fJ = w.J();
        if (fJ == 0.0f) {
            f();
            return true;
        }
        if (this.f17126r < 0) {
            this.f17126r = j6;
        }
        if (this.f17111d) {
            if (this.f17132x == -1) {
                this.f17132x = j6;
            }
            T();
            return false;
        }
        long j7 = this.f17132x;
        if (j7 > 0) {
            this.f17126r += j6 - j7;
            this.f17132x = -1L;
        }
        if (this.f17130v.c()) {
            this.f17130v.e(this.f17128t);
            if (this.f17128t) {
                this.f17126r = j6 - ((long) (this.f17130v.a() * fJ));
            } else {
                this.f17126r = j6 - ((long) ((this.f17130v.a() + this.f17119k) * fJ));
            }
            v(!this.f17128t);
            this.f17113e.clear();
            for (int size = this.f17116h.size() - 1; size >= 0; size--) {
                this.f17116h.get(size).f17143c = false;
            }
            this.f17127s = -1;
            this.f17130v.d();
        }
        if (!this.f17128t && j6 < this.f17126r + ((long) (this.f17119k * fJ))) {
            return false;
        }
        long j8 = (long) ((j6 - this.f17126r) / fJ);
        this.f17125q = j6;
        int iE = E(j8);
        L(this.f17127s, iE, j8);
        this.f17127s = iE;
        for (int i6 = 0; i6 < this.f17113e.size(); i6++) {
            C0209f c0209f = this.f17113e.get(i6);
            if (!c0209f.f17143c) {
                S(c0209f, J(j8, c0209f));
            }
        }
        for (int size2 = this.f17113e.size() - 1; size2 >= 0; size2--) {
            if (this.f17113e.get(size2).f17143c) {
                this.f17113e.remove(size2);
            }
        }
        boolean z5 = !this.f17128t ? !(this.f17113e.isEmpty() && this.f17127s == this.f17115g.size() - 1) : !(this.f17113e.size() == 1 && this.f17113e.get(0) == this.f17121m) && (!this.f17113e.isEmpty() || this.f17127s >= 3);
        P();
        if (!z5) {
            return false;
        }
        C();
        return true;
    }

    @Override // j4.d
    public void cancel() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (l()) {
            ArrayList<j4.d.a> arrayList = this.f17108a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((j4.d.a) arrayList2.get(i6)).onAnimationCancel(this);
                }
            }
            ArrayList arrayList3 = new ArrayList(this.f17113e);
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((C0209f) arrayList3.get(i7)).f17141a.cancel();
            }
            this.f17113e.clear();
            C();
        }
    }

    @Override // j4.d
    public void f() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (l()) {
            if (this.f17128t) {
                int size = this.f17127s;
                if (size == -1) {
                    size = this.f17115g.size();
                }
                this.f17127s = size;
                while (true) {
                    int i6 = this.f17127s;
                    if (i6 <= 0) {
                        break;
                    }
                    int i7 = i6 - 1;
                    this.f17127s = i7;
                    d dVar = this.f17115g.get(i7);
                    j4.d dVar2 = dVar.f17137a.f17141a;
                    if (!this.f17114f.get(dVar2).f17143c) {
                        int i8 = dVar.f17138b;
                        if (i8 == 2) {
                            dVar2.s();
                        } else if (i8 == 1 && dVar2.l()) {
                            dVar2.f();
                        }
                    }
                }
            } else {
                while (this.f17127s < this.f17115g.size() - 1) {
                    int i9 = this.f17127s + 1;
                    this.f17127s = i9;
                    d dVar3 = this.f17115g.get(i9);
                    j4.d dVar4 = dVar3.f17137a.f17141a;
                    if (!this.f17114f.get(dVar4).f17143c) {
                        int i10 = dVar3.f17138b;
                        if (i10 == 0) {
                            dVar4.w();
                        } else if (i10 == 2 && dVar4.l()) {
                            dVar4.f();
                        }
                    }
                }
            }
            this.f17113e.clear();
        }
        C();
    }

    @Override // j4.d
    public long g() {
        return this.f17122n;
    }

    @Override // j4.d
    public long h() {
        return this.f17119k;
    }

    @Override // j4.d
    public long i() {
        Z();
        B();
        return this.f17124p;
    }

    @Override // j4.d
    boolean j() {
        boolean z5 = true;
        if (this.f17131w) {
            return true;
        }
        for (int i6 = 0; i6 < this.f17116h.size(); i6++) {
            if (!this.f17116h.get(i6).f17141a.j()) {
                z5 = false;
                break;
            }
        }
        this.f17131w = z5;
        return z5;
    }

    @Override // j4.d
    public boolean k() {
        if (this.f17119k == 0) {
            return this.f17118j;
        }
        return this.f17125q > 0;
    }

    @Override // j4.d
    public boolean l() {
        return this.f17118j;
    }

    @Override // j4.d
    boolean n(long j6) {
        return a(j6);
    }

    @Override // j4.d
    public void s() {
        X(true, true);
    }

    public String toString() {
        String str = "AnimatorSet@" + Integer.toHexString(hashCode()) + "{";
        int size = this.f17116h.size();
        for (int i6 = 0; i6 < size; i6++) {
            str = str + "\n    " + this.f17116h.get(i6).f17141a.toString();
        }
        return str + "\n}";
    }

    @Override // j4.d
    public void u(m mVar) {
        this.f17123o = mVar;
    }

    @Override // j4.d
    void v(boolean z5) {
        if (this.f17129u && !j()) {
            throw new UnsupportedOperationException("Children must be initialized.");
        }
        M();
        if (z5) {
            for (int size = this.f17115g.size() - 1; size >= 0; size--) {
                if (this.f17115g.get(size).f17138b == 1) {
                    this.f17115g.get(size).f17137a.f17141a.v(true);
                }
            }
            return;
        }
        for (int i6 = 0; i6 < this.f17115g.size(); i6++) {
            if (this.f17115g.get(i6).f17138b == 2) {
                this.f17115g.get(i6).f17137a.f17141a.v(false);
            }
        }
    }

    @Override // j4.d
    public void w() {
        X(false, true);
    }

    @Override // j4.d
    void x(boolean z5) {
        X(z5, false);
    }

    public boolean z() {
        return i() != -1;
    }
}
