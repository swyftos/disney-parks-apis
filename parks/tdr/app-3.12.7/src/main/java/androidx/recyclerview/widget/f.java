package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f21649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f21650b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f21651c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f21652a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f21653b;

        a() {
        }

        private void c() {
            if (this.f21653b == null) {
                this.f21653b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f21652a &= ~(1 << i10);
                return;
            }
            a aVar = this.f21653b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f21653b;
            if (aVar == null) {
                if (i10 >= 64) {
                    return Long.bitCount(this.f21652a);
                }
                return Long.bitCount(((1 << i10) - 1) & this.f21652a);
            }
            if (i10 >= 64) {
                return aVar.b(i10 - 64) + Long.bitCount(this.f21652a);
            }
            return Long.bitCount(((1 << i10) - 1) & this.f21652a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return ((1 << i10) & this.f21652a) != 0;
            }
            c();
            return this.f21653b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f21653b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f21652a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f21652a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f21653b != null) {
                c();
                this.f21653b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f21653b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f21652a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f21652a = j12;
            long j13 = j10 - 1;
            this.f21652a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f21653b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f21653b.f(0);
            }
            return z10;
        }

        void g() {
            this.f21652a = 0L;
            a aVar = this.f21653b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f21652a |= 1 << i10;
            } else {
                c();
                this.f21653b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f21653b == null) {
                return Long.toBinaryString(this.f21652a);
            }
            return this.f21653b.toString() + "xx" + Long.toBinaryString(this.f21652a);
        }
    }

    /* JADX INFO: compiled from: ChildHelper.java */
    interface b {
        View a(int i10);

        void b(View view);

        int c();

        RecyclerView.F d(View view);

        void e(int i10);

        void f(View view, int i10);

        void g();

        int h(View view);

        void i(View view);

        void j(int i10);

        void k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    f(b bVar) {
        this.f21649a = bVar;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iC = this.f21649a.c();
        int i11 = i10;
        while (i11 < iC) {
            int iB = i10 - (i11 - this.f21650b.b(i11));
            if (iB == 0) {
                while (this.f21650b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f21651c.add(view);
        this.f21649a.b(view);
    }

    private boolean t(View view) {
        if (!this.f21651c.remove(view)) {
            return false;
        }
        this.f21649a.i(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int iC = i10 < 0 ? this.f21649a.c() : h(i10);
        this.f21650b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f21649a.f(view, iC);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iC = i10 < 0 ? this.f21649a.c() : h(i10);
        this.f21650b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f21649a.k(view, iC, layoutParams);
    }

    void d(int i10) {
        int iH = h(i10);
        this.f21650b.f(iH);
        this.f21649a.e(iH);
    }

    View e(int i10) {
        int size = this.f21651c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f21651c.get(i11);
            RecyclerView.F fD = this.f21649a.d(view);
            if (fD.getLayoutPosition() == i10 && !fD.isInvalid() && !fD.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f21649a.a(h(i10));
    }

    int g() {
        return this.f21649a.c() - this.f21651c.size();
    }

    View i(int i10) {
        return this.f21649a.a(i10);
    }

    int j() {
        return this.f21649a.c();
    }

    void k(View view) {
        int iH = this.f21649a.h(view);
        if (iH >= 0) {
            this.f21650b.h(iH);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iH = this.f21649a.h(view);
        if (iH == -1 || this.f21650b.d(iH)) {
            return -1;
        }
        return iH - this.f21650b.b(iH);
    }

    boolean n(View view) {
        return this.f21651c.contains(view);
    }

    void o() {
        this.f21650b.g();
        for (int size = this.f21651c.size() - 1; size >= 0; size--) {
            this.f21649a.i(this.f21651c.get(size));
            this.f21651c.remove(size);
        }
        this.f21649a.g();
    }

    void p(View view) {
        int iH = this.f21649a.h(view);
        if (iH < 0) {
            return;
        }
        if (this.f21650b.f(iH)) {
            t(view);
        }
        this.f21649a.j(iH);
    }

    void q(int i10) {
        int iH = h(i10);
        View viewA = this.f21649a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f21650b.f(iH)) {
            t(viewA);
        }
        this.f21649a.j(iH);
    }

    boolean r(View view) {
        int iH = this.f21649a.h(view);
        if (iH == -1) {
            t(view);
            return true;
        }
        if (!this.f21650b.d(iH)) {
            return false;
        }
        this.f21650b.f(iH);
        t(view);
        this.f21649a.j(iH);
        return true;
    }

    void s(View view) {
        int iH = this.f21649a.h(view);
        if (iH < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f21650b.d(iH)) {
            this.f21650b.a(iH);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f21650b.toString() + ", hidden list:" + this.f21651c.size();
    }
}
