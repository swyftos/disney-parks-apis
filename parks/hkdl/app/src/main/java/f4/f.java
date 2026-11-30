package f4;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.collection.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f extends f4.d implements f4.c.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Comparator<d> f12424z = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<C0181f> f12425e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    l1<f4.d, C0181f> f12426f = new l1<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<d> f12427g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<C0181f> f12428h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f12429i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f12430j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f12431k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private w f12432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0181f f12433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f12435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f12436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f12437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f12438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12439s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f12440t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f12441u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f12442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12443w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f12444x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private f4.e f12445y;

    class a extends f4.e {
        a() {
        }

        @Override // f4.e, f4.d.a
        public void b(f4.d dVar) {
            if (f.this.f12426f.get(dVar) == null) {
                throw new AndroidRuntimeException("Error: animation ended is not in the node map");
            }
            f.this.f12426f.get(dVar).f12455c = true;
        }
    }

    class b extends f4.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f12447a;

        b(f fVar) {
            this.f12447a = fVar;
        }

        @Override // f4.e, f4.d.a
        public void b(f4.d dVar) {
            if (this.f12447a.f12426f.get(dVar) == null) {
                throw new AndroidRuntimeException("Error: animation ended is not in the node map");
            }
            this.f12447a.f12426f.get(dVar).f12455c = true;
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
                int i6 = dVar2.f12450b;
                int i7 = dVar.f12450b;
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
        final C0181f f12449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f12450b;

        d(C0181f c0181f, int i6) {
            this.f12449a = c0181f;
            this.f12450b = i6;
        }

        long a() {
            int i6 = this.f12450b;
            if (i6 == 0) {
                return this.f12449a.f12460h;
            }
            if (i6 != 1) {
                return this.f12449a.f12461i;
            }
            C0181f c0181f = this.f12449a;
            long j6 = c0181f.f12460h;
            if (j6 == -1) {
                return -1L;
            }
            return j6 + c0181f.f12453a.j();
        }

        public String toString() {
            String str;
            int i6 = this.f12450b;
            if (i6 == 0) {
                str = "start";
            } else {
                str = i6 == 1 ? "delay ended" : "end";
            }
            return str + " " + this.f12449a.f12453a.toString();
        }
    }

    @SuppressLint({"MissingBuildMethod"})
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0181f f12451a;

        e(f4.d dVar) {
            f.this.f12429i = true;
            this.f12451a = f.this.K(dVar);
        }

        public e a(f4.d dVar) {
            this.f12451a.d(f.this.K(dVar));
            return this;
        }
    }

    /* JADX INFO: renamed from: f4.f$f, reason: collision with other inner class name */
    private static class C0181f implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f4.d f12453a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<C0181f> f12456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ArrayList<C0181f> f12457e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<C0181f> f12454b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12455c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        C0181f f12458f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f12459g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f12460h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f12461i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f12462j = 0;

        C0181f(f4.d dVar) {
            this.f12453a = dVar;
        }

        void a(C0181f c0181f) {
            if (this.f12454b == null) {
                this.f12454b = new ArrayList<>();
            }
            if (this.f12454b.contains(c0181f)) {
                return;
            }
            this.f12454b.add(c0181f);
            c0181f.b(this);
        }

        public void b(C0181f c0181f) {
            if (this.f12457e == null) {
                this.f12457e = new ArrayList<>();
            }
            if (this.f12457e.contains(c0181f)) {
                return;
            }
            this.f12457e.add(c0181f);
            c0181f.a(this);
        }

        public void c(ArrayList<C0181f> arrayList) {
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                b(arrayList.get(i6));
            }
        }

        public void d(C0181f c0181f) {
            if (this.f12456d == null) {
                this.f12456d = new ArrayList<>();
            }
            if (this.f12456d.contains(c0181f)) {
                return;
            }
            this.f12456d.add(c0181f);
            c0181f.d(this);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0181f clone() {
            try {
                C0181f c0181f = (C0181f) super.clone();
                c0181f.f12453a = this.f12453a.clone();
                if (this.f12454b != null) {
                    c0181f.f12454b = new ArrayList<>(this.f12454b);
                }
                if (this.f12456d != null) {
                    c0181f.f12456d = new ArrayList<>(this.f12456d);
                }
                if (this.f12457e != null) {
                    c0181f.f12457e = new ArrayList<>(this.f12457e);
                }
                c0181f.f12455c = false;
                return c0181f;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f12463a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12464b = false;

        g() {
        }

        long a() {
            return this.f12463a;
        }

        long b() {
            f fVar = f.this;
            return fVar.f12440t ? (fVar.k() - f.this.f12431k) - this.f12463a : this.f12463a;
        }

        boolean c() {
            return this.f12463a != -1;
        }

        void d() {
            this.f12463a = -1L;
            this.f12464b = false;
        }

        void e(boolean z6) {
            if (z6 && f.this.k() == -1) {
                throw new UnsupportedOperationException("Error: Cannot reverse infinite animator set");
            }
            if (this.f12463a < 0 || z6 == this.f12464b) {
                return;
            }
            this.f12463a = (f.this.k() - f.this.f12431k) - this.f12463a;
            this.f12464b = z6;
        }
    }

    public f() {
        w wVarU = w.S(0.0f, 1.0f).u(0L);
        this.f12432l = wVarU;
        this.f12433m = new C0181f(wVarU);
        this.f12434n = -1L;
        this.f12435o = null;
        this.f12436p = 0L;
        this.f12437q = -1L;
        this.f12438r = -1L;
        this.f12439s = -1;
        this.f12440t = false;
        this.f12441u = true;
        this.f12442v = new g();
        this.f12443w = false;
        this.f12444x = -1L;
        this.f12445y = new a();
        this.f12426f.put(this.f12432l, this.f12433m);
        this.f12428h.add(this.f12433m);
    }

    private void E() {
        if (!this.f12429i) {
            for (int i6 = 0; i6 < this.f12428h.size(); i6++) {
                if (this.f12428h.get(i6).f12462j == this.f12428h.get(i6).f12453a.k()) {
                }
            }
            return;
        }
        this.f12429i = false;
        int size = this.f12428h.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f12428h.get(i7).f12459g = false;
        }
        for (int i8 = 0; i8 < size; i8++) {
            C0181f c0181f = this.f12428h.get(i8);
            if (!c0181f.f12459g) {
                c0181f.f12459g = true;
                ArrayList<C0181f> arrayList = c0181f.f12456d;
                if (arrayList != null) {
                    I(c0181f, arrayList);
                    c0181f.f12456d.remove(c0181f);
                    int size2 = c0181f.f12456d.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        c0181f.c(c0181f.f12456d.get(i9).f12457e);
                    }
                    for (int i10 = 0; i10 < size2; i10++) {
                        C0181f c0181f2 = c0181f.f12456d.get(i10);
                        c0181f2.c(c0181f.f12457e);
                        c0181f2.f12459g = true;
                    }
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            C0181f c0181f3 = this.f12428h.get(i11);
            C0181f c0181f4 = this.f12433m;
            if (c0181f3 != c0181f4 && c0181f3.f12457e == null) {
                c0181f3.b(c0181f4);
            }
        }
        ArrayList<C0181f> arrayList2 = new ArrayList<>(this.f12428h.size());
        C0181f c0181f5 = this.f12433m;
        c0181f5.f12460h = 0L;
        c0181f5.f12461i = this.f12432l.h();
        f0(this.f12433m, arrayList2);
        b0();
        ArrayList<d> arrayList3 = this.f12427g;
        this.f12436p = arrayList3.get(arrayList3.size() - 1).a();
    }

    private void G() {
        this.f12430j = false;
        this.f12437q = -1L;
        this.f12438r = -1L;
        this.f12439s = -1;
        this.f12423d = false;
        this.f12444x = -1L;
        this.f12442v.d();
        this.f12425e.clear();
        V();
        ArrayList<f4.d.a> arrayList = this.f12420a;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((f4.d.a) arrayList2.get(i6)).c(this, this.f12440t);
            }
        }
        Y();
        this.f12441u = true;
        this.f12440t = false;
    }

    private int H(long j6) {
        int size = this.f12427g.size();
        int i6 = this.f12439s;
        if (!this.f12440t) {
            for (int i7 = i6 + 1; i7 < size; i7++) {
                d dVar = this.f12427g.get(i7);
                if (dVar.a() != -1 && dVar.a() <= j6) {
                    i6 = i7;
                }
            }
            return i6;
        }
        long jK = k() - j6;
        int i8 = this.f12439s;
        if (i8 != -1) {
            size = i8;
        }
        this.f12439s = size;
        for (int i9 = size - 1; i9 >= 0; i9--) {
            if (this.f12427g.get(i9).a() >= jK) {
                i6 = i9;
            }
        }
        return i6;
    }

    private void I(C0181f c0181f, ArrayList<C0181f> arrayList) {
        if (arrayList.contains(c0181f)) {
            return;
        }
        arrayList.add(c0181f);
        if (c0181f.f12456d == null) {
            return;
        }
        for (int i6 = 0; i6 < c0181f.f12456d.size(); i6++) {
            I(c0181f.f12456d.get(i6), arrayList);
        }
    }

    private long L(long j6, C0181f c0181f) {
        return M(j6, c0181f, this.f12440t);
    }

    private long M(long j6, C0181f c0181f, boolean z6) {
        if (!z6) {
            return j6 - c0181f.f12460h;
        }
        return c0181f.f12461i - (k() - j6);
    }

    private void N(int i6, int i7, long j6) {
        if (!this.f12440t) {
            for (int i8 = i6 + 1; i8 <= i7; i8++) {
                d dVar = this.f12427g.get(i8);
                C0181f c0181f = dVar.f12449a;
                int i9 = dVar.f12450b;
                if (i9 == 0) {
                    this.f12425e.add(c0181f);
                    if (c0181f.f12453a.n()) {
                        c0181f.f12453a.cancel();
                    }
                    c0181f.f12455c = false;
                    c0181f.f12453a.y(false);
                    U(c0181f, 0L);
                } else if (i9 == 2 && !c0181f.f12455c) {
                    U(c0181f, L(j6, c0181f));
                }
            }
            return;
        }
        if (i6 == -1) {
            i6 = this.f12427g.size();
        }
        for (int i10 = i6 - 1; i10 >= i7; i10--) {
            d dVar2 = this.f12427g.get(i10);
            C0181f c0181f2 = dVar2.f12449a;
            int i11 = dVar2.f12450b;
            if (i11 == 2) {
                if (c0181f2.f12453a.n()) {
                    c0181f2.f12453a.cancel();
                }
                c0181f2.f12455c = false;
                this.f12425e.add(dVar2.f12449a);
                c0181f2.f12453a.y(true);
                U(c0181f2, 0L);
            } else if (i11 == 1 && !c0181f2.f12455c) {
                U(c0181f2, L(j6, c0181f2));
            }
        }
    }

    private void O() {
        if (this.f12435o != null) {
            for (int i6 = 0; i6 < this.f12428h.size(); i6++) {
                this.f12428h.get(i6).f12453a.v(this.f12435o);
            }
        }
        e0();
        E();
    }

    private void P() {
        if (l()) {
            return;
        }
        this.f12443w = true;
        w(false);
    }

    private static boolean Q(f fVar) {
        if (fVar.j() > 0) {
            return false;
        }
        for (int i6 = 0; i6 < fVar.J().size(); i6++) {
            f4.d dVar = fVar.J().get(i6);
            if (!(dVar instanceof f) || !Q((f) dVar)) {
                return false;
            }
        }
        return true;
    }

    private void R() {
        if (this.f12422c != null) {
            for (int i6 = 0; i6 < this.f12422c.size(); i6++) {
                this.f12422c.get(i6).a(this);
            }
        }
    }

    private void U(C0181f c0181f, long j6) {
        if (c0181f.f12455c) {
            return;
        }
        float fL = w.L();
        if (fL == 0.0f) {
            fL = 1.0f;
        }
        c0181f.f12455c = c0181f.f12453a.o((long) (j6 * fL));
    }

    private void V() {
        if (this.f12441u) {
            f4.c.g().k(this);
        }
    }

    private void Y() {
        for (int i6 = 1; i6 < this.f12428h.size(); i6++) {
            this.f12428h.get(i6).f12453a.s(this.f12445y);
        }
    }

    private void b0() {
        boolean z6;
        this.f12427g.clear();
        for (int i6 = 1; i6 < this.f12428h.size(); i6++) {
            C0181f c0181f = this.f12428h.get(i6);
            this.f12427g.add(new d(c0181f, 0));
            this.f12427g.add(new d(c0181f, 1));
            this.f12427g.add(new d(c0181f, 2));
        }
        Collections.sort(this.f12427g, f12424z);
        int size = this.f12427g.size();
        int i7 = 0;
        while (i7 < size) {
            d dVar = this.f12427g.get(i7);
            if (dVar.f12450b == 2) {
                C0181f c0181f2 = dVar.f12449a;
                long j6 = c0181f2.f12460h;
                long j7 = c0181f2.f12461i;
                if (j6 == j7) {
                    z6 = true;
                } else if (j7 == j6 + c0181f2.f12453a.j()) {
                    z6 = false;
                }
                int i8 = i7 + 1;
                int i9 = size;
                int i10 = i9;
                for (int i11 = i8; i11 < size && (i9 >= size || i10 >= size); i11++) {
                    if (this.f12427g.get(i11).f12449a == dVar.f12449a) {
                        if (this.f12427g.get(i11).f12450b == 0) {
                            i9 = i11;
                        } else if (this.f12427g.get(i11).f12450b == 1) {
                            i10 = i11;
                        }
                    }
                }
                if (z6 && i9 == this.f12427g.size()) {
                    throw new UnsupportedOperationException("Something went wrong, no start isfound after stop for an animation that has the same start and endtime.");
                }
                if (i10 == this.f12427g.size()) {
                    throw new UnsupportedOperationException("Something went wrong, no startdelay end is found after stop for an animation");
                }
                if (z6) {
                    this.f12427g.add(i7, this.f12427g.remove(i9));
                    i7 = i8;
                }
                this.f12427g.add(i7, this.f12427g.remove(i10));
                i7 += 2;
            }
            i7++;
        }
        if (!this.f12427g.isEmpty() && this.f12427g.get(0).f12450b != 0) {
            throw new UnsupportedOperationException("Sorting went bad, the start event should always be at index 0");
        }
        this.f12427g.add(0, new d(this.f12433m, 0));
        this.f12427g.add(1, new d(this.f12433m, 1));
        this.f12427g.add(2, new d(this.f12433m, 2));
        ArrayList<d> arrayList = this.f12427g;
        if (arrayList.get(arrayList.size() - 1).f12450b != 0) {
            ArrayList<d> arrayList2 = this.f12427g;
            if (arrayList2.get(arrayList2.size() - 1).f12450b != 1) {
                return;
            }
        }
        throw new UnsupportedOperationException("Something went wrong, the last event is not an end event");
    }

    private void c0(boolean z6, boolean z7) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f12430j = true;
        this.f12441u = z7;
        this.f12423d = false;
        this.f12444x = -1L;
        int size = this.f12428h.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f12428h.get(i6).f12455c = false;
        }
        O();
        if (z6 && !C()) {
            throw new UnsupportedOperationException("Cannot reverse infinite AnimatorSet");
        }
        this.f12440t = z6;
        boolean zQ = Q(this);
        if (!zQ) {
            d0();
        }
        ArrayList<f4.d.a> arrayList = this.f12420a;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((f4.d.a) arrayList2.get(i7)).e(this, z6);
            }
        }
        if (zQ) {
            g();
        }
    }

    private void d0() {
        z();
        long jA = 0;
        if (this.f12442v.b() == 0 && this.f12440t) {
            this.f12442v.d();
        }
        if (l()) {
            w(!this.f12440t);
        } else if (this.f12440t) {
            P();
            w(!this.f12440t);
        } else {
            for (int size = this.f12427g.size() - 1; size >= 0; size--) {
                if (this.f12427g.get(size).f12450b == 1) {
                    f4.d dVar = this.f12427g.get(size).f12449a.f12453a;
                    if (dVar.l()) {
                        dVar.w(true);
                    }
                }
            }
        }
        if (this.f12440t || this.f12431k == 0 || this.f12442v.c()) {
            if (this.f12442v.c()) {
                this.f12442v.e(this.f12440t);
                jA = this.f12442v.a();
            }
            int iH = H(jA);
            N(-1, iH, jA);
            for (int size2 = this.f12425e.size() - 1; size2 >= 0; size2--) {
                if (this.f12425e.get(size2).f12455c) {
                    this.f12425e.remove(size2);
                }
            }
            this.f12439s = iH;
        }
        if (this.f12441u) {
            f4.d.b(this);
        }
    }

    private void e0() {
        if (this.f12434n >= 0) {
            int size = this.f12428h.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f12428h.get(i6).f12453a.u(this.f12434n);
            }
        }
        this.f12432l.u(this.f12431k);
    }

    private void f0(C0181f c0181f, ArrayList<C0181f> arrayList) {
        int i6 = 0;
        if (c0181f.f12454b == null) {
            if (c0181f == this.f12433m) {
                while (i6 < this.f12428h.size()) {
                    C0181f c0181f2 = this.f12428h.get(i6);
                    if (c0181f2 != this.f12433m) {
                        c0181f2.f12460h = -1L;
                        c0181f2.f12461i = -1L;
                    }
                    i6++;
                }
                return;
            }
            return;
        }
        arrayList.add(c0181f);
        int size = c0181f.f12454b.size();
        while (i6 < size) {
            C0181f c0181f3 = c0181f.f12454b.get(i6);
            c0181f3.f12462j = c0181f3.f12453a.k();
            int iIndexOf = arrayList.indexOf(c0181f3);
            if (iIndexOf >= 0) {
                while (iIndexOf < arrayList.size()) {
                    arrayList.get(iIndexOf).f12458f = null;
                    arrayList.get(iIndexOf).f12460h = -1L;
                    arrayList.get(iIndexOf).f12461i = -1L;
                    iIndexOf++;
                }
                c0181f3.f12460h = -1L;
                c0181f3.f12461i = -1L;
                c0181f3.f12458f = null;
                toString();
            } else {
                long j6 = c0181f3.f12460h;
                if (j6 != -1) {
                    long j7 = c0181f.f12461i;
                    if (j7 == -1) {
                        c0181f3.f12458f = c0181f;
                        c0181f3.f12460h = -1L;
                        c0181f3.f12461i = -1L;
                    } else {
                        if (j7 >= j6) {
                            c0181f3.f12458f = c0181f;
                            c0181f3.f12460h = j7;
                        }
                        long j8 = c0181f3.f12462j;
                        c0181f3.f12461i = j8 == -1 ? -1L : c0181f3.f12460h + j8;
                    }
                }
                f0(c0181f3, arrayList);
            }
            i6++;
        }
        arrayList.remove(c0181f);
    }

    private void z() {
        for (int i6 = 1; i6 < this.f12428h.size(); i6++) {
            this.f12428h.get(i6).f12453a.c(this.f12445y);
        }
    }

    public boolean C() {
        return k() != -1;
    }

    @Override // f4.d
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public f clone() {
        f fVar = (f) super.clone();
        int size = this.f12428h.size();
        fVar.f12430j = false;
        fVar.f12437q = -1L;
        fVar.f12438r = -1L;
        fVar.f12439s = -1;
        fVar.f12423d = false;
        fVar.f12444x = -1L;
        fVar.f12442v = new g();
        fVar.f12441u = true;
        fVar.f12425e = new ArrayList<>();
        fVar.f12426f = new l1<>();
        fVar.f12428h = new ArrayList<>(size);
        fVar.f12427g = new ArrayList<>();
        fVar.f12445y = new b(fVar);
        fVar.f12440t = false;
        fVar.f12429i = true;
        HashMap map = new HashMap(size);
        for (int i6 = 0; i6 < size; i6++) {
            C0181f c0181f = this.f12428h.get(i6);
            C0181f c0181fClone = c0181f.clone();
            c0181fClone.f12453a.s(this.f12445y);
            map.put(c0181f, c0181fClone);
            fVar.f12428h.add(c0181fClone);
            fVar.f12426f.put(c0181fClone.f12453a, c0181fClone);
        }
        C0181f c0181f2 = (C0181f) map.get(this.f12433m);
        fVar.f12433m = c0181f2;
        fVar.f12432l = (w) c0181f2.f12453a;
        for (int i7 = 0; i7 < size; i7++) {
            C0181f c0181f3 = this.f12428h.get(i7);
            C0181f c0181f4 = (C0181f) map.get(c0181f3);
            C0181f c0181f5 = c0181f3.f12458f;
            c0181f4.f12458f = c0181f5 == null ? null : (C0181f) map.get(c0181f5);
            ArrayList<C0181f> arrayList = c0181f3.f12454b;
            int size2 = arrayList == null ? 0 : arrayList.size();
            for (int i8 = 0; i8 < size2; i8++) {
                c0181f4.f12454b.set(i8, (C0181f) map.get(c0181f3.f12454b.get(i8)));
            }
            ArrayList<C0181f> arrayList2 = c0181f3.f12456d;
            int size3 = arrayList2 == null ? 0 : arrayList2.size();
            for (int i9 = 0; i9 < size3; i9++) {
                c0181f4.f12456d.set(i9, (C0181f) map.get(c0181f3.f12456d.get(i9)));
            }
            ArrayList<C0181f> arrayList3 = c0181f3.f12457e;
            int size4 = arrayList3 == null ? 0 : arrayList3.size();
            for (int i10 = 0; i10 < size4; i10++) {
                c0181f4.f12457e.set(i10, (C0181f) map.get(c0181f3.f12457e.get(i10)));
            }
        }
        return fVar;
    }

    @SuppressLint({"ConcreteCollection"})
    public ArrayList<f4.d> J() {
        ArrayList<f4.d> arrayList = new ArrayList<>();
        int size = this.f12428h.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0181f c0181f = this.f12428h.get(i6);
            if (c0181f != this.f12433m) {
                arrayList.add(c0181f.f12453a);
            }
        }
        return arrayList;
    }

    C0181f K(f4.d dVar) {
        C0181f c0181f = this.f12426f.get(dVar);
        if (c0181f == null) {
            c0181f = new C0181f(dVar);
            this.f12426f.put(dVar, c0181f);
            this.f12428h.add(c0181f);
            if (dVar instanceof f) {
                ((f) dVar).f12441u = false;
            }
        }
        return c0181f;
    }

    public e S(f4.d dVar) {
        return new e(dVar);
    }

    public void T(f4.d... dVarArr) {
        if (dVarArr != null) {
            e eVarS = S(dVarArr[0]);
            for (int i6 = 1; i6 < dVarArr.length; i6++) {
                eVarS.a(dVarArr[i6]);
            }
        }
    }

    @Override // f4.d
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public f u(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException("duration must be a value of zero or greater");
        }
        this.f12429i = true;
        this.f12434n = j6;
        return this;
    }

    @Override // f4.c.b
    public boolean a(long j6) {
        float fL = w.L();
        if (fL == 0.0f) {
            g();
            return true;
        }
        if (this.f12438r < 0) {
            this.f12438r = j6;
        }
        if (this.f12423d) {
            if (this.f12444x == -1) {
                this.f12444x = j6;
            }
            V();
            return false;
        }
        long j7 = this.f12444x;
        if (j7 > 0) {
            this.f12438r += j6 - j7;
            this.f12444x = -1L;
        }
        if (this.f12442v.c()) {
            this.f12442v.e(this.f12440t);
            if (this.f12440t) {
                this.f12438r = j6 - ((long) (this.f12442v.a() * fL));
            } else {
                this.f12438r = j6 - ((long) ((this.f12442v.a() + this.f12431k) * fL));
            }
            w(!this.f12440t);
            this.f12425e.clear();
            for (int size = this.f12428h.size() - 1; size >= 0; size--) {
                this.f12428h.get(size).f12455c = false;
            }
            this.f12439s = -1;
            this.f12442v.d();
        }
        if (!this.f12440t && j6 < this.f12438r + ((long) (this.f12431k * fL))) {
            return false;
        }
        long j8 = (long) ((j6 - this.f12438r) / fL);
        this.f12437q = j6;
        int iH = H(j8);
        N(this.f12439s, iH, j8);
        this.f12439s = iH;
        for (int i6 = 0; i6 < this.f12425e.size(); i6++) {
            C0181f c0181f = this.f12425e.get(i6);
            if (!c0181f.f12455c) {
                U(c0181f, L(j8, c0181f));
            }
        }
        for (int size2 = this.f12425e.size() - 1; size2 >= 0; size2--) {
            if (this.f12425e.get(size2).f12455c) {
                this.f12425e.remove(size2);
            }
        }
        boolean z6 = !this.f12440t ? !(this.f12425e.isEmpty() && this.f12439s == this.f12427g.size() - 1) : !(this.f12425e.size() == 1 && this.f12425e.get(0) == this.f12433m) && (!this.f12425e.isEmpty() || this.f12439s >= 3);
        R();
        if (!z6) {
            return false;
        }
        G();
        return true;
    }

    @Override // f4.d
    public void cancel() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (n()) {
            ArrayList<f4.d.a> arrayList = this.f12420a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((f4.d.a) arrayList2.get(i6)).f(this);
                }
            }
            ArrayList arrayList3 = new ArrayList(this.f12425e);
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((C0181f) arrayList3.get(i7)).f12453a.cancel();
            }
            this.f12425e.clear();
            G();
        }
    }

    @Override // f4.d
    public void g() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (n()) {
            if (this.f12440t) {
                int size = this.f12439s;
                if (size == -1) {
                    size = this.f12427g.size();
                }
                this.f12439s = size;
                while (true) {
                    int i6 = this.f12439s;
                    if (i6 <= 0) {
                        break;
                    }
                    int i7 = i6 - 1;
                    this.f12439s = i7;
                    d dVar = this.f12427g.get(i7);
                    f4.d dVar2 = dVar.f12449a.f12453a;
                    if (!this.f12426f.get(dVar2).f12455c) {
                        int i8 = dVar.f12450b;
                        if (i8 == 2) {
                            dVar2.t();
                        } else if (i8 == 1 && dVar2.n()) {
                            dVar2.g();
                        }
                    }
                }
            } else {
                while (this.f12439s < this.f12427g.size() - 1) {
                    int i9 = this.f12439s + 1;
                    this.f12439s = i9;
                    d dVar3 = this.f12427g.get(i9);
                    f4.d dVar4 = dVar3.f12449a.f12453a;
                    if (!this.f12426f.get(dVar4).f12455c) {
                        int i10 = dVar3.f12450b;
                        if (i10 == 0) {
                            dVar4.x();
                        } else if (i10 == 2 && dVar4.n()) {
                            dVar4.g();
                        }
                    }
                }
            }
            this.f12425e.clear();
        }
        G();
    }

    @Override // f4.d
    public long h() {
        return this.f12434n;
    }

    @Override // f4.d
    public long j() {
        return this.f12431k;
    }

    @Override // f4.d
    public long k() {
        e0();
        E();
        return this.f12436p;
    }

    @Override // f4.d
    boolean l() {
        boolean z6 = true;
        if (this.f12443w) {
            return true;
        }
        for (int i6 = 0; i6 < this.f12428h.size(); i6++) {
            if (!this.f12428h.get(i6).f12453a.l()) {
                z6 = false;
                break;
            }
        }
        this.f12443w = z6;
        return z6;
    }

    @Override // f4.d
    public boolean m() {
        if (this.f12431k == 0) {
            return this.f12430j;
        }
        return this.f12437q > 0;
    }

    @Override // f4.d
    public boolean n() {
        return this.f12430j;
    }

    @Override // f4.d
    boolean o(long j6) {
        return a(j6);
    }

    @Override // f4.d
    public void t() {
        c0(true, true);
    }

    public String toString() {
        String str = "AnimatorSet@" + Integer.toHexString(hashCode()) + "{";
        int size = this.f12428h.size();
        for (int i6 = 0; i6 < size; i6++) {
            str = str + "\n    " + this.f12428h.get(i6).f12453a.toString();
        }
        return str + "\n}";
    }

    @Override // f4.d
    public void v(m mVar) {
        this.f12435o = mVar;
    }

    @Override // f4.d
    void w(boolean z6) {
        if (this.f12441u && !l()) {
            throw new UnsupportedOperationException("Children must be initialized.");
        }
        O();
        if (z6) {
            for (int size = this.f12427g.size() - 1; size >= 0; size--) {
                if (this.f12427g.get(size).f12450b == 1) {
                    this.f12427g.get(size).f12449a.f12453a.w(true);
                }
            }
            return;
        }
        for (int i6 = 0; i6 < this.f12427g.size(); i6++) {
            if (this.f12427g.get(i6).f12450b == 2) {
                this.f12427g.get(i6).f12449a.f12453a.w(false);
            }
        }
    }

    @Override // f4.d
    public void x() {
        c0(false, true);
    }

    @Override // f4.d
    void y(boolean z6) {
        c0(z6, false);
    }
}
