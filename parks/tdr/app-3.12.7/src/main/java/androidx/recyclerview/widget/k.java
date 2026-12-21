package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ThreadLocal<k> f21770e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Comparator<c> f21771f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f21773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f21774c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<RecyclerView> f21772a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<c> f21775d = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f21783d;
            if ((recyclerView == null) != (cVar2.f21783d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f21780a;
            if (z10 != cVar2.f21780a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f21781b - cVar.f21781b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f21782c - cVar2.f21782c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.p.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f21778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21779d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f21779d;
            int i13 = i12 * 2;
            int[] iArr = this.f21778c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f21778c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f21778c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f21778c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f21779d++;
        }

        void b() {
            int[] iArr = this.f21778c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f21779d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f21779d = 0;
            int[] iArr = this.f21778c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.p pVar = recyclerView.f21419n;
            if (recyclerView.f21417m == null || pVar == null || !pVar.B0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f21405e.p()) {
                    pVar.A(recyclerView.f21417m.getItemCount(), this);
                }
            } else if (!recyclerView.D0()) {
                pVar.z(this.f21776a, this.f21777b, recyclerView.f21372C0, this);
            }
            int i10 = this.f21779d;
            if (i10 > pVar.f21517m) {
                pVar.f21517m = i10;
                pVar.f21518n = z10;
                recyclerView.f21403c.P();
            }
        }

        boolean d(int i10) {
            if (this.f21778c != null) {
                int i11 = this.f21779d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f21778c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f21776a = i10;
            this.f21777b = i11;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f21780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f21783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21784e;

        c() {
        }

        public void a() {
            this.f21780a = false;
            this.f21781b = 0;
            this.f21782c = 0;
            this.f21783d = null;
            this.f21784e = 0;
        }
    }

    k() {
    }

    private void b() {
        c cVar;
        int size = this.f21772a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f21772a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f21370B0.c(recyclerView, false);
                i10 += recyclerView.f21370B0.f21779d;
            }
        }
        this.f21775d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f21772a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f21370B0;
                int iAbs = Math.abs(bVar.f21776a) + Math.abs(bVar.f21777b);
                for (int i14 = 0; i14 < bVar.f21779d * 2; i14 += 2) {
                    if (i12 >= this.f21775d.size()) {
                        cVar = new c();
                        this.f21775d.add(cVar);
                    } else {
                        cVar = this.f21775d.get(i12);
                    }
                    int[] iArr = bVar.f21778c;
                    int i15 = iArr[i14 + 1];
                    cVar.f21780a = i15 <= iAbs;
                    cVar.f21781b = iAbs;
                    cVar.f21782c = i15;
                    cVar.f21783d = recyclerView2;
                    cVar.f21784e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f21775d, f21771f);
    }

    private void c(c cVar, long j10) {
        RecyclerView.F fI = i(cVar.f21783d, cVar.f21784e, cVar.f21780a ? Long.MAX_VALUE : j10);
        if (fI == null || fI.mNestedRecyclerView == null || !fI.isBound() || fI.isInvalid()) {
            return;
        }
        h(fI.mNestedRecyclerView.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f21775d.size(); i10++) {
            c cVar = this.f21775d.get(i10);
            if (cVar.f21783d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.f21406f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.F fU0 = RecyclerView.u0(recyclerView.f21406f.i(i11));
            if (fU0.mPosition == i10 && !fU0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f21377F && recyclerView.f21406f.j() != 0) {
            recyclerView.o1();
        }
        b bVar = recyclerView.f21370B0;
        bVar.c(recyclerView, true);
        if (bVar.f21779d != 0) {
            try {
                p106i0.k.a("RV Nested Prefetch");
                recyclerView.f21372C0.f(recyclerView.f21417m);
                for (int i10 = 0; i10 < bVar.f21779d * 2; i10 += 2) {
                    i(recyclerView, bVar.f21778c[i10], j10);
                }
                p106i0.k.b();
            } catch (Throwable th) {
                p106i0.k.b();
                throw th;
            }
        }
    }

    private RecyclerView.F i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.w wVar = recyclerView.f21403c;
        try {
            recyclerView.Y0();
            RecyclerView.F fN = wVar.N(i10, false, j10);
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
        this.f21772a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f21773b == 0) {
            this.f21773b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f21370B0.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f21772a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            p106i0.k.a("RV Prefetch");
            if (!this.f21772a.isEmpty()) {
                int size = this.f21772a.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f21772a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f21774c);
                }
            }
        } finally {
            this.f21773b = 0L;
            p106i0.k.b();
        }
    }
}
