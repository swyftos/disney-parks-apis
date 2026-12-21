package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f21878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f21879b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21880a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f21884e;

        a() {
        }

        void a(int i10) {
            this.f21880a = i10 | this.f21880a;
        }

        boolean b() {
            int i10 = this.f21880a;
            if ((i10 & 7) != 0 && (i10 & c(this.f21883d, this.f21881b)) == 0) {
                return false;
            }
            int i11 = this.f21880a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f21883d, this.f21882c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f21880a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f21884e, this.f21881b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f21880a;
            return (i13 & 28672) == 0 || ((c(this.f21884e, this.f21882c) << 12) & i13) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f21880a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f21881b = i10;
            this.f21882c = i11;
            this.f21883d = i12;
            this.f21884e = i13;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    z(b bVar) {
        this.f21878a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iC = this.f21878a.c();
        int iD = this.f21878a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewA = this.f21878a.a(i10);
            this.f21879b.e(iC, iD, this.f21878a.b(viewA), this.f21878a.e(viewA));
            if (i12 != 0) {
                this.f21879b.d();
                this.f21879b.a(i12);
                if (this.f21879b.b()) {
                    return viewA;
                }
            }
            if (i13 != 0) {
                this.f21879b.d();
                this.f21879b.a(i13);
                if (this.f21879b.b()) {
                    view = viewA;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f21879b.e(this.f21878a.c(), this.f21878a.d(), this.f21878a.b(view), this.f21878a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f21879b.d();
        this.f21879b.a(i10);
        return this.f21879b.b();
    }
}
