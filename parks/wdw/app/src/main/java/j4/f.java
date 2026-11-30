package j4;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.collection.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j4.d implements j4.c.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Comparator<d> f16467z = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<C0209f> f16468e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    l1<j4.d, C0209f> f16469f = new l1<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<d> f16470g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<C0209f> f16471h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f16472i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16473j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f16474k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private w f16475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0209f f16476m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f16477n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f16478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f16479p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f16480q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f16481r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f16483t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16484u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f16485v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f16486w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f16487x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private j4.e f16488y;

    class a extends j4.e {
        a() {
        }

        @Override // j4.e, j4.d.a
        public void onAnimationEnd(j4.d dVar) {
            if (f.this.f16469f.get(dVar) == null) {
                throw new AndroidRuntimeException("Error: animation ended is not in the node map");
            }
            f.this.f16469f.get(dVar).f16498c = true;
        }
    }

    class b extends j4.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f16490a;

        b(f fVar) {
            this.f16490a = fVar;
        }

        @Override // j4.e, j4.d.a
        public void onAnimationEnd(j4.d dVar) {
            if (this.f16490a.f16469f.get(dVar) == null) {
                throw new AndroidRuntimeException("Error: animation ended is not in the node map");
            }
            this.f16490a.f16469f.get(dVar).f16498c = true;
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
                int i6 = dVar2.f16493b;
                int i7 = dVar.f16493b;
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
        final C0209f f16492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f16493b;

        d(C0209f c0209f, int i6) {
            this.f16492a = c0209f;
            this.f16493b = i6;
        }

        long a() {
            int i6 = this.f16493b;
            if (i6 == 0) {
                return this.f16492a.f16503h;
            }
            if (i6 != 1) {
                return this.f16492a.f16504i;
            }
            C0209f c0209f = this.f16492a;
            long j6 = c0209f.f16503h;
            if (j6 == -1) {
                return -1L;
            }
            return j6 + c0209f.f16496a.h();
        }

        public String toString() {
            String str;
            int i6 = this.f16493b;
            if (i6 == 0) {
                str = "start";
            } else {
                str = i6 == 1 ? "delay ended" : "end";
            }
            return str + " " + this.f16492a.f16496a.toString();
        }
    }

    @SuppressLint({"MissingBuildMethod"})
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0209f f16494a;

        e(j4.d dVar) {
            f.this.f16472i = true;
            this.f16494a = f.this.G(dVar);
        }

        public e a(j4.d dVar) {
            this.f16494a.d(f.this.G(dVar));
            return this;
        }
    }

    /* JADX INFO: renamed from: j4.f$f, reason: collision with other inner class name */
    private static class C0209f implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        j4.d f16496a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<C0209f> f16499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ArrayList<C0209f> f16500e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0209f> f16497b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f16498c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        C0209f f16501f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f16502g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f16503h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f16504i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f16505j = 0;

        C0209f(j4.d dVar) {
            this.f16496a = dVar;
        }

        void a(C0209f c0209f) {
            if (this.f16497b == null) {
                this.f16497b = new ArrayList<>();
            }
            if (this.f16497b.contains(c0209f)) {
                return;
            }
            this.f16497b.add(c0209f);
            c0209f.b(this);
        }

        public void b(C0209f c0209f) {
            if (this.f16500e == null) {
                this.f16500e = new ArrayList<>();
            }
            if (this.f16500e.contains(c0209f)) {
                return;
            }
            this.f16500e.add(c0209f);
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
            if (this.f16499d == null) {
                this.f16499d = new ArrayList<>();
            }
            if (this.f16499d.contains(c0209f)) {
                return;
            }
            this.f16499d.add(c0209f);
            c0209f.d(this);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0209f clone() {
            try {
                C0209f c0209f = (C0209f) super.clone();
                c0209f.f16496a = this.f16496a.clone();
                if (this.f16497b != null) {
                    c0209f.f16497b = new ArrayList<>(this.f16497b);
                }
                if (this.f16499d != null) {
                    c0209f.f16499d = new ArrayList<>(this.f16499d);
                }
                if (this.f16500e != null) {
                    c0209f.f16500e = new ArrayList<>(this.f16500e);
                }
                c0209f.f16498c = false;
                return c0209f;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f16506a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16507b = false;

        g() {
        }

        long a() {
            return this.f16506a;
        }

        long b() {
            f fVar = f.this;
            return fVar.f16483t ? (fVar.i() - f.this.f16474k) - this.f16506a : this.f16506a;
        }

        boolean c() {
            return this.f16506a != -1;
        }

        void d() {
            this.f16506a = -1L;
            this.f16507b = false;
        }

        void e(boolean z5) {
            if (z5 && f.this.i() == -1) {
                throw new UnsupportedOperationException("Error: Cannot reverse infinite animator set");
            }
            if (this.f16506a < 0 || z5 == this.f16507b) {
                return;
            }
            this.f16506a = (f.this.i() - f.this.f16474k) - this.f16506a;
            this.f16507b = z5;
        }
    }

    public f() {
        w wVarT = w.Q(0.0f, 1.0f).t(0L);
        this.f16475l = wVarT;
        this.f16476m = new C0209f(wVarT);
        this.f16477n = -1L;
        this.f16478o = null;
        this.f16479p = 0L;
        this.f16480q = -1L;
        this.f16481r = -1L;
        this.f16482s = -1;
        this.f16483t = false;
        this.f16484u = true;
        this.f16485v = new g();
        this.f16486w = false;
        this.f16487x = -1L;
        this.f16488y = new a();
        this.f16469f.put(this.f16475l, this.f16476m);
        this.f16471h.add(this.f16476m);
    }

    private void B() {
        if (!this.f16472i) {
            for (int i6 = 0; i6 < this.f16471h.size(); i6++) {
                if (this.f16471h.get(i6).f16505j == this.f16471h.get(i6).f16496a.i()) {
                }
            }
            return;
        }
        this.f16472i = false;
        int size = this.f16471h.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f16471h.get(i7).f16502g = false;
        }
        for (int i8 = 0; i8 < size; i8++) {
            C0209f c0209f = this.f16471h.get(i8);
            if (!c0209f.f16502g) {
                c0209f.f16502g = true;
                ArrayList<C0209f> arrayList = c0209f.f16499d;
                if (arrayList != null) {
                    E(c0209f, arrayList);
                    c0209f.f16499d.remove(c0209f);
                    int size2 = c0209f.f16499d.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        c0209f.c(c0209f.f16499d.get(i9).f16500e);
                    }
                    for (int i10 = 0; i10 < size2; i10++) {
                        C0209f c0209f2 = c0209f.f16499d.get(i10);
                        c0209f2.c(c0209f.f16500e);
                        c0209f2.f16502g = true;
                    }
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            C0209f c0209f3 = this.f16471h.get(i11);
            C0209f c0209f4 = this.f16476m;
            if (c0209f3 != c0209f4 && c0209f3.f16500e == null) {
                c0209f3.b(c0209f4);
            }
        }
        ArrayList<C0209f> arrayList2 = new ArrayList<>(this.f16471h.size());
        C0209f c0209f5 = this.f16476m;
        c0209f5.f16503h = 0L;
        c0209f5.f16504i = this.f16475l.g();
        a0(this.f16476m, arrayList2);
        W();
        ArrayList<d> arrayList3 = this.f16470g;
        this.f16479p = arrayList3.get(arrayList3.size() - 1).a();
    }

    private void C() {
        this.f16473j = false;
        this.f16480q = -1L;
        this.f16481r = -1L;
        this.f16482s = -1;
        this.f16466d = false;
        this.f16487x = -1L;
        this.f16485v.d();
        this.f16468e.clear();
        T();
        ArrayList<j4.d.a> arrayList = this.f16463a;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((j4.d.a) arrayList2.get(i6)).onAnimationEnd(this, this.f16483t);
            }
        }
        U();
        this.f16484u = true;
        this.f16483t = false;
    }

    private int D(long j6) {
        int size = this.f16470g.size();
        int i6 = this.f16482s;
        if (!this.f16483t) {
            for (int i7 = i6 + 1; i7 < size; i7++) {
                d dVar = this.f16470g.get(i7);
                if (dVar.a() != -1 && dVar.a() <= j6) {
                    i6 = i7;
                }
            }
            return i6;
        }
        long jI = i() - j6;
        int i8 = this.f16482s;
        if (i8 != -1) {
            size = i8;
        }
        this.f16482s = size;
        for (int i9 = size - 1; i9 >= 0; i9--) {
            if (this.f16470g.get(i9).a() >= jI) {
                i6 = i9;
            }
        }
        return i6;
    }

    private void E(C0209f c0209f, ArrayList<C0209f> arrayList) {
        if (arrayList.contains(c0209f)) {
            return;
        }
        arrayList.add(c0209f);
        if (c0209f.f16499d == null) {
            return;
        }
        for (int i6 = 0; i6 < c0209f.f16499d.size(); i6++) {
            E(c0209f.f16499d.get(i6), arrayList);
        }
    }

    private long I(long j6, C0209f c0209f) {
        return J(j6, c0209f, this.f16483t);
    }

    private long J(long j6, C0209f c0209f, boolean z5) {
        if (!z5) {
            return j6 - c0209f.f16503h;
        }
        return c0209f.f16504i - (i() - j6);
    }

    private void L(int i6, int i7, long j6) {
        if (!this.f16483t) {
            for (int i8 = i6 + 1; i8 <= i7; i8++) {
                d dVar = this.f16470g.get(i8);
                C0209f c0209f = dVar.f16492a;
                int i9 = dVar.f16493b;
                if (i9 == 0) {
                    this.f16468e.add(c0209f);
                    if (c0209f.f16496a.m()) {
                        c0209f.f16496a.cancel();
                    }
                    c0209f.f16498c = false;
                    c0209f.f16496a.x(false);
                    S(c0209f, 0L);
                } else if (i9 == 2 && !c0209f.f16498c) {
                    S(c0209f, I(j6, c0209f));
                }
            }
            return;
        }
        if (i6 == -1) {
            i6 = this.f16470g.size();
        }
        for (int i10 = i6 - 1; i10 >= i7; i10--) {
            d dVar2 = this.f16470g.get(i10);
            C0209f c0209f2 = dVar2.f16492a;
            int i11 = dVar2.f16493b;
            if (i11 == 2) {
                if (c0209f2.f16496a.m()) {
                    c0209f2.f16496a.cancel();
                }
                c0209f2.f16498c = false;
                this.f16468e.add(dVar2.f16492a);
                c0209f2.f16496a.x(true);
                S(c0209f2, 0L);
            } else if (i11 == 1 && !c0209f2.f16498c) {
                S(c0209f2, I(j6, c0209f2));
            }
        }
    }

    private void M() {
        if (this.f16478o != null) {
            for (int i6 = 0; i6 < this.f16471h.size(); i6++) {
                this.f16471h.get(i6).f16496a.u(this.f16478o);
            }
        }
        Z();
        B();
    }

    private void N() {
        if (j()) {
            return;
        }
        this.f16486w = true;
        v(false);
    }

    private static boolean O(f fVar) {
        if (fVar.h() > 0) {
            return false;
        }
        for (int i6 = 0; i6 < fVar.F().size(); i6++) {
            j4.d dVar = fVar.F().get(i6);
            if (!(dVar instanceof f) || !O((f) dVar)) {
                return false;
            }
        }
        return true;
    }

    private void P() {
        if (this.f16465c != null) {
            for (int i6 = 0; i6 < this.f16465c.size(); i6++) {
                this.f16465c.get(i6).a(this);
            }
        }
    }

    private void S(C0209f c0209f, long j6) {
        if (c0209f.f16498c) {
            return;
        }
        float fI = w.I();
        if (fI == 0.0f) {
            fI = 1.0f;
        }
        c0209f.f16498c = c0209f.f16496a.n((long) (j6 * fI));
    }

    private void T() {
        if (this.f16484u) {
            j4.c.g().k(this);
        }
    }

    private void U() {
        for (int i6 = 1; i6 < this.f16471h.size(); i6++) {
            this.f16471h.get(i6).f16496a.r(this.f16488y);
        }
    }

    private void W() {
        boolean z5;
        this.f16470g.clear();
        for (int i6 = 1; i6 < this.f16471h.size(); i6++) {
            C0209f c0209f = this.f16471h.get(i6);
            this.f16470g.add(new d(c0209f, 0));
            this.f16470g.add(new d(c0209f, 1));
            this.f16470g.add(new d(c0209f, 2));
        }
        Collections.sort(this.f16470g, f16467z);
        int size = this.f16470g.size();
        int i7 = 0;
        while (i7 < size) {
            d dVar = this.f16470g.get(i7);
            if (dVar.f16493b == 2) {
                C0209f c0209f2 = dVar.f16492a;
                long j6 = c0209f2.f16503h;
                long j7 = c0209f2.f16504i;
                if (j6 == j7) {
                    z5 = true;
                } else if (j7 == j6 + c0209f2.f16496a.h()) {
                    z5 = false;
                }
                int i8 = i7 + 1;
                int i9 = size;
                int i10 = i9;
                for (int i11 = i8; i11 < size && (i9 >= size || i10 >= size); i11++) {
                    if (this.f16470g.get(i11).f16492a == dVar.f16492a) {
                        if (this.f16470g.get(i11).f16493b == 0) {
                            i9 = i11;
                        } else if (this.f16470g.get(i11).f16493b == 1) {
                            i10 = i11;
                        }
                    }
                }
                if (z5 && i9 == this.f16470g.size()) {
                    throw new UnsupportedOperationException("Something went wrong, no start isfound after stop for an animation that has the same start and endtime.");
                }
                if (i10 == this.f16470g.size()) {
                    throw new UnsupportedOperationException("Something went wrong, no startdelay end is found after stop for an animation");
                }
                if (z5) {
                    this.f16470g.add(i7, this.f16470g.remove(i9));
                    i7 = i8;
                }
                this.f16470g.add(i7, this.f16470g.remove(i10));
                i7 += 2;
            }
            i7++;
        }
        if (!this.f16470g.isEmpty() && this.f16470g.get(0).f16493b != 0) {
            throw new UnsupportedOperationException("Sorting went bad, the start event should always be at index 0");
        }
        this.f16470g.add(0, new d(this.f16476m, 0));
        this.f16470g.add(1, new d(this.f16476m, 1));
        this.f16470g.add(2, new d(this.f16476m, 2));
        ArrayList<d> arrayList = this.f16470g;
        if (arrayList.get(arrayList.size() - 1).f16493b != 0) {
            ArrayList<d> arrayList2 = this.f16470g;
            if (arrayList2.get(arrayList2.size() - 1).f16493b != 1) {
                return;
            }
        }
        throw new UnsupportedOperationException("Something went wrong, the last event is not an end event");
    }

    private void X(boolean z5, boolean z6) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f16473j = true;
        this.f16484u = z6;
        this.f16466d = false;
        this.f16487x = -1L;
        int size = this.f16471h.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f16471h.get(i6).f16498c = false;
        }
        M();
        if (z5 && !z()) {
            throw new UnsupportedOperationException("Cannot reverse infinite AnimatorSet");
        }
        this.f16483t = z5;
        boolean zO = O(this);
        if (!zO) {
            Y();
        }
        ArrayList<j4.d.a> arrayList = this.f16463a;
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
        if (this.f16485v.b() == 0 && this.f16483t) {
            this.f16485v.d();
        }
        if (j()) {
            v(!this.f16483t);
        } else if (this.f16483t) {
            N();
            v(!this.f16483t);
        } else {
            for (int size = this.f16470g.size() - 1; size >= 0; size--) {
                if (this.f16470g.get(size).f16493b == 1) {
                    j4.d dVar = this.f16470g.get(size).f16492a.f16496a;
                    if (dVar.j()) {
                        dVar.v(true);
                    }
                }
            }
        }
        if (this.f16483t || this.f16474k == 0 || this.f16485v.c()) {
            if (this.f16485v.c()) {
                this.f16485v.e(this.f16483t);
                jA = this.f16485v.a();
            }
            int iD = D(jA);
            L(-1, iD, jA);
            for (int size2 = this.f16468e.size() - 1; size2 >= 0; size2--) {
                if (this.f16468e.get(size2).f16498c) {
                    this.f16468e.remove(size2);
                }
            }
            this.f16482s = iD;
        }
        if (this.f16484u) {
            j4.d.b(this);
        }
    }

    private void Z() {
        if (this.f16477n >= 0) {
            int size = this.f16471h.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f16471h.get(i6).f16496a.t(this.f16477n);
            }
        }
        this.f16475l.t(this.f16474k);
    }

    private void a0(C0209f c0209f, ArrayList<C0209f> arrayList) {
        int i6 = 0;
        if (c0209f.f16497b == null) {
            if (c0209f == this.f16476m) {
                while (i6 < this.f16471h.size()) {
                    C0209f c0209f2 = this.f16471h.get(i6);
                    if (c0209f2 != this.f16476m) {
                        c0209f2.f16503h = -1L;
                        c0209f2.f16504i = -1L;
                    }
                    i6++;
                }
                return;
            }
            return;
        }
        arrayList.add(c0209f);
        int size = c0209f.f16497b.size();
        while (i6 < size) {
            C0209f c0209f3 = c0209f.f16497b.get(i6);
            c0209f3.f16505j = c0209f3.f16496a.i();
            int iIndexOf = arrayList.indexOf(c0209f3);
            if (iIndexOf >= 0) {
                while (iIndexOf < arrayList.size()) {
                    arrayList.get(iIndexOf).f16501f = null;
                    arrayList.get(iIndexOf).f16503h = -1L;
                    arrayList.get(iIndexOf).f16504i = -1L;
                    iIndexOf++;
                }
                c0209f3.f16503h = -1L;
                c0209f3.f16504i = -1L;
                c0209f3.f16501f = null;
                toString();
            } else {
                long j6 = c0209f3.f16503h;
                if (j6 != -1) {
                    long j7 = c0209f.f16504i;
                    if (j7 == -1) {
                        c0209f3.f16501f = c0209f;
                        c0209f3.f16503h = -1L;
                        c0209f3.f16504i = -1L;
                    } else {
                        if (j7 >= j6) {
                            c0209f3.f16501f = c0209f;
                            c0209f3.f16503h = j7;
                        }
                        long j8 = c0209f3.f16505j;
                        c0209f3.f16504i = j8 == -1 ? -1L : c0209f3.f16503h + j8;
                    }
                }
                a0(c0209f3, arrayList);
            }
            i6++;
        }
        arrayList.remove(c0209f);
    }

    private void y() {
        for (int i6 = 1; i6 < this.f16471h.size(); i6++) {
            this.f16471h.get(i6).f16496a.c(this.f16488y);
        }
    }

    @Override // j4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public f clone() {
        f fVar = (f) super.clone();
        int size = this.f16471h.size();
        fVar.f16473j = false;
        fVar.f16480q = -1L;
        fVar.f16481r = -1L;
        fVar.f16482s = -1;
        fVar.f16466d = false;
        fVar.f16487x = -1L;
        fVar.f16485v = new g();
        fVar.f16484u = true;
        fVar.f16468e = new ArrayList<>();
        fVar.f16469f = new l1<>();
        fVar.f16471h = new ArrayList<>(size);
        fVar.f16470g = new ArrayList<>();
        fVar.f16488y = new b(fVar);
        fVar.f16483t = false;
        fVar.f16472i = true;
        HashMap map = new HashMap(size);
        for (int i6 = 0; i6 < size; i6++) {
            C0209f c0209f = this.f16471h.get(i6);
            C0209f c0209fClone = c0209f.clone();
            c0209fClone.f16496a.r(this.f16488y);
            map.put(c0209f, c0209fClone);
            fVar.f16471h.add(c0209fClone);
            fVar.f16469f.put(c0209fClone.f16496a, c0209fClone);
        }
        C0209f c0209f2 = (C0209f) map.get(this.f16476m);
        fVar.f16476m = c0209f2;
        fVar.f16475l = (w) c0209f2.f16496a;
        for (int i7 = 0; i7 < size; i7++) {
            C0209f c0209f3 = this.f16471h.get(i7);
            C0209f c0209f4 = (C0209f) map.get(c0209f3);
            C0209f c0209f5 = c0209f3.f16501f;
            c0209f4.f16501f = c0209f5 == null ? null : (C0209f) map.get(c0209f5);
            ArrayList<C0209f> arrayList = c0209f3.f16497b;
            int size2 = arrayList == null ? 0 : arrayList.size();
            for (int i8 = 0; i8 < size2; i8++) {
                c0209f4.f16497b.set(i8, (C0209f) map.get(c0209f3.f16497b.get(i8)));
            }
            ArrayList<C0209f> arrayList2 = c0209f3.f16499d;
            int size3 = arrayList2 == null ? 0 : arrayList2.size();
            for (int i9 = 0; i9 < size3; i9++) {
                c0209f4.f16499d.set(i9, (C0209f) map.get(c0209f3.f16499d.get(i9)));
            }
            ArrayList<C0209f> arrayList3 = c0209f3.f16500e;
            int size4 = arrayList3 == null ? 0 : arrayList3.size();
            for (int i10 = 0; i10 < size4; i10++) {
                c0209f4.f16500e.set(i10, (C0209f) map.get(c0209f3.f16500e.get(i10)));
            }
        }
        return fVar;
    }

    @SuppressLint({"ConcreteCollection"})
    public ArrayList<j4.d> F() {
        ArrayList<j4.d> arrayList = new ArrayList<>();
        int size = this.f16471h.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0209f c0209f = this.f16471h.get(i6);
            if (c0209f != this.f16476m) {
                arrayList.add(c0209f.f16496a);
            }
        }
        return arrayList;
    }

    C0209f G(j4.d dVar) {
        C0209f c0209f = this.f16469f.get(dVar);
        if (c0209f == null) {
            c0209f = new C0209f(dVar);
            this.f16469f.put(dVar, c0209f);
            this.f16471h.add(c0209f);
            if (dVar instanceof f) {
                ((f) dVar).f16484u = false;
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
        this.f16472i = true;
        this.f16477n = j6;
        return this;
    }

    @Override // j4.c.b
    public boolean a(long j6) {
        float fI = w.I();
        if (fI == 0.0f) {
            f();
            return true;
        }
        if (this.f16481r < 0) {
            this.f16481r = j6;
        }
        if (this.f16466d) {
            if (this.f16487x == -1) {
                this.f16487x = j6;
            }
            T();
            return false;
        }
        long j7 = this.f16487x;
        if (j7 > 0) {
            this.f16481r += j6 - j7;
            this.f16487x = -1L;
        }
        if (this.f16485v.c()) {
            this.f16485v.e(this.f16483t);
            if (this.f16483t) {
                this.f16481r = j6 - ((long) (this.f16485v.a() * fI));
            } else {
                this.f16481r = j6 - ((long) ((this.f16485v.a() + this.f16474k) * fI));
            }
            v(!this.f16483t);
            this.f16468e.clear();
            for (int size = this.f16471h.size() - 1; size >= 0; size--) {
                this.f16471h.get(size).f16498c = false;
            }
            this.f16482s = -1;
            this.f16485v.d();
        }
        if (!this.f16483t && j6 < this.f16481r + ((long) (this.f16474k * fI))) {
            return false;
        }
        long j8 = (long) ((j6 - this.f16481r) / fI);
        this.f16480q = j6;
        int iD = D(j8);
        L(this.f16482s, iD, j8);
        this.f16482s = iD;
        for (int i6 = 0; i6 < this.f16468e.size(); i6++) {
            C0209f c0209f = this.f16468e.get(i6);
            if (!c0209f.f16498c) {
                S(c0209f, I(j8, c0209f));
            }
        }
        for (int size2 = this.f16468e.size() - 1; size2 >= 0; size2--) {
            if (this.f16468e.get(size2).f16498c) {
                this.f16468e.remove(size2);
            }
        }
        boolean z5 = !this.f16483t ? !(this.f16468e.isEmpty() && this.f16482s == this.f16470g.size() - 1) : !(this.f16468e.size() == 1 && this.f16468e.get(0) == this.f16476m) && (!this.f16468e.isEmpty() || this.f16482s >= 3);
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
        if (m()) {
            ArrayList<j4.d.a> arrayList = this.f16463a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((j4.d.a) arrayList2.get(i6)).onAnimationCancel(this);
                }
            }
            ArrayList arrayList3 = new ArrayList(this.f16468e);
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((C0209f) arrayList3.get(i7)).f16496a.cancel();
            }
            this.f16468e.clear();
            C();
        }
    }

    @Override // j4.d
    public void f() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (m()) {
            if (this.f16483t) {
                int size = this.f16482s;
                if (size == -1) {
                    size = this.f16470g.size();
                }
                this.f16482s = size;
                while (true) {
                    int i6 = this.f16482s;
                    if (i6 <= 0) {
                        break;
                    }
                    int i7 = i6 - 1;
                    this.f16482s = i7;
                    d dVar = this.f16470g.get(i7);
                    j4.d dVar2 = dVar.f16492a.f16496a;
                    if (!this.f16469f.get(dVar2).f16498c) {
                        int i8 = dVar.f16493b;
                        if (i8 == 2) {
                            dVar2.s();
                        } else if (i8 == 1 && dVar2.m()) {
                            dVar2.f();
                        }
                    }
                }
            } else {
                while (this.f16482s < this.f16470g.size() - 1) {
                    int i9 = this.f16482s + 1;
                    this.f16482s = i9;
                    d dVar3 = this.f16470g.get(i9);
                    j4.d dVar4 = dVar3.f16492a.f16496a;
                    if (!this.f16469f.get(dVar4).f16498c) {
                        int i10 = dVar3.f16493b;
                        if (i10 == 0) {
                            dVar4.w();
                        } else if (i10 == 2 && dVar4.m()) {
                            dVar4.f();
                        }
                    }
                }
            }
            this.f16468e.clear();
        }
        C();
    }

    @Override // j4.d
    public long g() {
        return this.f16477n;
    }

    @Override // j4.d
    public long h() {
        return this.f16474k;
    }

    @Override // j4.d
    public long i() {
        Z();
        B();
        return this.f16479p;
    }

    @Override // j4.d
    boolean j() {
        boolean z5 = true;
        if (this.f16486w) {
            return true;
        }
        for (int i6 = 0; i6 < this.f16471h.size(); i6++) {
            if (!this.f16471h.get(i6).f16496a.j()) {
                z5 = false;
                break;
            }
        }
        this.f16486w = z5;
        return z5;
    }

    @Override // j4.d
    public boolean k() {
        if (this.f16474k == 0) {
            return this.f16473j;
        }
        return this.f16480q > 0;
    }

    @Override // j4.d
    public boolean m() {
        return this.f16473j;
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
        int size = this.f16471h.size();
        for (int i6 = 0; i6 < size; i6++) {
            str = str + "\n    " + this.f16471h.get(i6).f16496a.toString();
        }
        return str + "\n}";
    }

    @Override // j4.d
    public void u(m mVar) {
        this.f16478o = mVar;
    }

    @Override // j4.d
    void v(boolean z5) {
        if (this.f16484u && !j()) {
            throw new UnsupportedOperationException("Children must be initialized.");
        }
        M();
        if (z5) {
            for (int size = this.f16470g.size() - 1; size >= 0; size--) {
                if (this.f16470g.get(size).f16493b == 1) {
                    this.f16470g.get(size).f16492a.f16496a.v(true);
                }
            }
            return;
        }
        for (int i6 = 0; i6 < this.f16470g.size(); i6++) {
            if (this.f16470g.get(i6).f16493b == 2) {
                this.f16470g.get(i6).f16492a.f16496a.v(false);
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
