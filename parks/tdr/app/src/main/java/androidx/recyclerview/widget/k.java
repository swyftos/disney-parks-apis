package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ThreadLocal<k> f12418e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Comparator<c> f12419f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f12421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12422c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<RecyclerView> f12420a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<c> f12423d = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f12431d;
            if ((recyclerView == null) != (cVar2.f12431d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z4 = cVar.f12428a;
            if (z4 != cVar2.f12428a) {
                return z4 ? -1 : 1;
            }
            int i5 = cVar2.f12429b - cVar.f12429b;
            if (i5 != 0) {
                return i5;
            }
            int i6 = cVar.f12430c - cVar2.f12430c;
            if (i6 != 0) {
                return i6;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.p.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f12426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12427d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p.c
        public void a(int i5, int i6) {
            if (i5 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i6 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i7 = this.f12427d;
            int i8 = i7 * 2;
            int[] iArr = this.f12426c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f12426c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i8 >= iArr.length) {
                int[] iArr3 = new int[i7 * 4];
                this.f12426c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f12426c;
            iArr4[i8] = i5;
            iArr4[i8 + 1] = i6;
            this.f12427d++;
        }

        void b() {
            int[] iArr = this.f12426c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f12427d = 0;
        }

        void c(RecyclerView recyclerView, boolean z4) {
            this.f12427d = 0;
            int[] iArr = this.f12426c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.p pVar = recyclerView.f12067n;
            if (recyclerView.f12065m == null || pVar == null || !pVar.B0()) {
                return;
            }
            if (z4) {
                if (!recyclerView.f12053e.p()) {
                    pVar.A(recyclerView.f12065m.getItemCount(), this);
                }
            } else if (!recyclerView.D0()) {
                pVar.z(this.f12424a, this.f12425b, recyclerView.f12020C0, this);
            }
            int i5 = this.f12427d;
            if (i5 > pVar.f12165m) {
                pVar.f12165m = i5;
                pVar.f12166n = z4;
                recyclerView.f12051c.P();
            }
        }

        boolean d(int i5) {
            if (this.f12426c != null) {
                int i6 = this.f12427d * 2;
                for (int i7 = 0; i7 < i6; i7 += 2) {
                    if (this.f12426c[i7] == i5) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i5, int i6) {
            this.f12424a = i5;
            this.f12425b = i6;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f12431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12432e;

        c() {
        }

        public void a() {
            this.f12428a = false;
            this.f12429b = 0;
            this.f12430c = 0;
            this.f12431d = null;
            this.f12432e = 0;
        }
    }

    k() {
    }

    private void b() {
        c cVar;
        int size = this.f12420a.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView = this.f12420a.get(i6);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f12018B0.c(recyclerView, false);
                i5 += recyclerView.f12018B0.f12427d;
            }
        }
        this.f12423d.ensureCapacity(i5);
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView recyclerView2 = this.f12420a.get(i8);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f12018B0;
                int iAbs = Math.abs(bVar.f12424a) + Math.abs(bVar.f12425b);
                for (int i9 = 0; i9 < bVar.f12427d * 2; i9 += 2) {
                    if (i7 >= this.f12423d.size()) {
                        cVar = new c();
                        this.f12423d.add(cVar);
                    } else {
                        cVar = this.f12423d.get(i7);
                    }
                    int[] iArr = bVar.f12426c;
                    int i10 = iArr[i9 + 1];
                    cVar.f12428a = i10 <= iAbs;
                    cVar.f12429b = iAbs;
                    cVar.f12430c = i10;
                    cVar.f12431d = recyclerView2;
                    cVar.f12432e = iArr[i9];
                    i7++;
                }
            }
        }
        Collections.sort(this.f12423d, f12419f);
    }

    private void c(c cVar, long j5) {
        RecyclerView.F fI = i(cVar.f12431d, cVar.f12432e, cVar.f12428a ? Long.MAX_VALUE : j5);
        if (fI == null || fI.mNestedRecyclerView == null || !fI.isBound() || fI.isInvalid()) {
            return;
        }
        h(fI.mNestedRecyclerView.get(), j5);
    }

    private void d(long j5) {
        for (int i5 = 0; i5 < this.f12423d.size(); i5++) {
            c cVar = this.f12423d.get(i5);
            if (cVar.f12431d == null) {
                return;
            }
            c(cVar, j5);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i5) {
        int iJ = recyclerView.f12054f.j();
        for (int i6 = 0; i6 < iJ; i6++) {
            RecyclerView.F fS0 = RecyclerView.s0(recyclerView.f12054f.i(i6));
            if (fS0.mPosition == i5 && !fS0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j5) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f12025F && recyclerView.f12054f.j() != 0) {
            recyclerView.o1();
        }
        b bVar = recyclerView.f12018B0;
        bVar.c(recyclerView, true);
        if (bVar.f12427d != 0) {
            try {
                p047j0.k.a("RV Nested Prefetch");
                recyclerView.f12020C0.f(recyclerView.f12065m);
                for (int i5 = 0; i5 < bVar.f12427d * 2; i5 += 2) {
                    i(recyclerView, bVar.f12426c[i5], j5);
                }
                p047j0.k.b();
            } catch (Throwable th) {
                p047j0.k.b();
                throw th;
            }
        }
    }

    private RecyclerView.F i(RecyclerView recyclerView, int i5, long j5) {
        if (e(recyclerView, i5)) {
            return null;
        }
        RecyclerView.w wVar = recyclerView.f12051c;
        try {
            recyclerView.Y0();
            RecyclerView.F fN = wVar.N(i5, false, j5);
            if (fN != null) {
                if (!fN.isBound() || fN.isInvalid()) {
                    wVar.a(fN, false);
                } else {
                    wVar.G(fN.itemView);
                }
            }
            return fN;
        } finally {
            recyclerView.a1(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f12420a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i5, int i6) {
        if (recyclerView.isAttachedToWindow() && this.f12421b == 0) {
            this.f12421b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f12018B0.e(i5, i6);
    }

    void g(long j5) {
        b();
        d(j5);
    }

    public void j(RecyclerView recyclerView) {
        this.f12420a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            p047j0.k.a("RV Prefetch");
            if (!this.f12420a.isEmpty()) {
                int size = this.f12420a.size();
                long jMax = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    RecyclerView recyclerView = this.f12420a.get(i5);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f12422c);
                }
            }
        } finally {
            this.f12421b = 0L;
            p047j0.k.b();
        }
    }
}
