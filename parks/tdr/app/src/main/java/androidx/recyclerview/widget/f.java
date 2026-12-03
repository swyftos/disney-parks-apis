package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f12297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f12298b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f12299c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f12300a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f12301b;

        a() {
        }

        private void c() {
            if (this.f12301b == null) {
                this.f12301b = new a();
            }
        }

        void a(int i5) {
            if (i5 < 64) {
                this.f12300a &= ~(1 << i5);
                return;
            }
            a aVar = this.f12301b;
            if (aVar != null) {
                aVar.a(i5 - 64);
            }
        }

        int b(int i5) {
            a aVar = this.f12301b;
            if (aVar == null) {
                if (i5 >= 64) {
                    return Long.bitCount(this.f12300a);
                }
                return Long.bitCount(((1 << i5) - 1) & this.f12300a);
            }
            if (i5 >= 64) {
                return aVar.b(i5 - 64) + Long.bitCount(this.f12300a);
            }
            return Long.bitCount(((1 << i5) - 1) & this.f12300a);
        }

        boolean d(int i5) {
            if (i5 < 64) {
                return ((1 << i5) & this.f12300a) != 0;
            }
            c();
            return this.f12301b.d(i5 - 64);
        }

        void e(int i5, boolean z4) {
            if (i5 >= 64) {
                c();
                this.f12301b.e(i5 - 64, z4);
                return;
            }
            long j5 = this.f12300a;
            boolean z5 = (Long.MIN_VALUE & j5) != 0;
            long j6 = (1 << i5) - 1;
            this.f12300a = ((j5 & (~j6)) << 1) | (j5 & j6);
            if (z4) {
                h(i5);
            } else {
                a(i5);
            }
            if (z5 || this.f12301b != null) {
                c();
                this.f12301b.e(0, z5);
            }
        }

        boolean f(int i5) {
            if (i5 >= 64) {
                c();
                return this.f12301b.f(i5 - 64);
            }
            long j5 = 1 << i5;
            long j6 = this.f12300a;
            boolean z4 = (j6 & j5) != 0;
            long j7 = j6 & (~j5);
            this.f12300a = j7;
            long j8 = j5 - 1;
            this.f12300a = (j7 & j8) | Long.rotateRight((~j8) & j7, 1);
            a aVar = this.f12301b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f12301b.f(0);
            }
            return z4;
        }

        void g() {
            this.f12300a = 0L;
            a aVar = this.f12301b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i5) {
            if (i5 < 64) {
                this.f12300a |= 1 << i5;
            } else {
                c();
                this.f12301b.h(i5 - 64);
            }
        }

        public String toString() {
            if (this.f12301b == null) {
                return Long.toBinaryString(this.f12300a);
            }
            return this.f12301b.toString() + "xx" + Long.toBinaryString(this.f12300a);
        }
    }

    /* JADX INFO: compiled from: ChildHelper.java */
    interface b {
        View a(int i5);

        void b(View view);

        int c();

        RecyclerView.F d(View view);

        void e(int i5);

        void f(View view, int i5);

        void g();

        int h(View view);

        void i(View view);

        void j(int i5);

        void k(View view, int i5, ViewGroup.LayoutParams layoutParams);
    }

    f(b bVar) {
        this.f12297a = bVar;
    }

    private int h(int i5) {
        if (i5 < 0) {
            return -1;
        }
        int iC = this.f12297a.c();
        int i6 = i5;
        while (i6 < iC) {
            int iB = i5 - (i6 - this.f12298b.b(i6));
            if (iB == 0) {
                while (this.f12298b.d(i6)) {
                    i6++;
                }
                return i6;
            }
            i6 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f12299c.add(view);
        this.f12297a.b(view);
    }

    private boolean t(View view) {
        if (!this.f12299c.remove(view)) {
            return false;
        }
        this.f12297a.i(view);
        return true;
    }

    void a(View view, int i5, boolean z4) {
        int iC = i5 < 0 ? this.f12297a.c() : h(i5);
        this.f12298b.e(iC, z4);
        if (z4) {
            l(view);
        }
        this.f12297a.f(view, iC);
    }

    void b(View view, boolean z4) {
        a(view, -1, z4);
    }

    void c(View view, int i5, ViewGroup.LayoutParams layoutParams, boolean z4) {
        int iC = i5 < 0 ? this.f12297a.c() : h(i5);
        this.f12298b.e(iC, z4);
        if (z4) {
            l(view);
        }
        this.f12297a.k(view, iC, layoutParams);
    }

    void d(int i5) {
        int iH = h(i5);
        this.f12298b.f(iH);
        this.f12297a.e(iH);
    }

    View e(int i5) {
        int size = this.f12299c.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = this.f12299c.get(i6);
            RecyclerView.F fD = this.f12297a.d(view);
            if (fD.getLayoutPosition() == i5 && !fD.isInvalid() && !fD.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    View f(int i5) {
        return this.f12297a.a(h(i5));
    }

    int g() {
        return this.f12297a.c() - this.f12299c.size();
    }

    View i(int i5) {
        return this.f12297a.a(i5);
    }

    int j() {
        return this.f12297a.c();
    }

    void k(View view) {
        int iH = this.f12297a.h(view);
        if (iH >= 0) {
            this.f12298b.h(iH);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iH = this.f12297a.h(view);
        if (iH == -1 || this.f12298b.d(iH)) {
            return -1;
        }
        return iH - this.f12298b.b(iH);
    }

    boolean n(View view) {
        return this.f12299c.contains(view);
    }

    void o() {
        this.f12298b.g();
        for (int size = this.f12299c.size() - 1; size >= 0; size--) {
            this.f12297a.i(this.f12299c.get(size));
            this.f12299c.remove(size);
        }
        this.f12297a.g();
    }

    void p(View view) {
        int iH = this.f12297a.h(view);
        if (iH < 0) {
            return;
        }
        if (this.f12298b.f(iH)) {
            t(view);
        }
        this.f12297a.j(iH);
    }

    void q(int i5) {
        int iH = h(i5);
        View viewA = this.f12297a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f12298b.f(iH)) {
            t(viewA);
        }
        this.f12297a.j(iH);
    }

    boolean r(View view) {
        int iH = this.f12297a.h(view);
        if (iH == -1) {
            t(view);
            return true;
        }
        if (!this.f12298b.d(iH)) {
            return false;
        }
        this.f12298b.f(iH);
        t(view);
        this.f12297a.j(iH);
        return true;
    }

    void s(View view) {
        int iH = this.f12297a.h(view);
        if (iH < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f12298b.d(iH)) {
            this.f12298b.a(iH);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f12298b.toString() + ", hidden list:" + this.f12299c.size();
    }
}
