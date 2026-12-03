package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f12526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f12527b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12528a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12532e;

        a() {
        }

        void a(int i5) {
            this.f12528a = i5 | this.f12528a;
        }

        boolean b() {
            int i5 = this.f12528a;
            if ((i5 & 7) != 0 && (i5 & c(this.f12531d, this.f12529b)) == 0) {
                return false;
            }
            int i6 = this.f12528a;
            if ((i6 & 112) != 0 && (i6 & (c(this.f12531d, this.f12530c) << 4)) == 0) {
                return false;
            }
            int i7 = this.f12528a;
            if ((i7 & 1792) != 0 && (i7 & (c(this.f12532e, this.f12529b) << 8)) == 0) {
                return false;
            }
            int i8 = this.f12528a;
            return (i8 & 28672) == 0 || ((c(this.f12532e, this.f12530c) << 12) & i8) != 0;
        }

        int c(int i5, int i6) {
            if (i5 > i6) {
                return 1;
            }
            return i5 == i6 ? 2 : 4;
        }

        void d() {
            this.f12528a = 0;
        }

        void e(int i5, int i6, int i7, int i8) {
            this.f12529b = i5;
            this.f12530c = i6;
            this.f12531d = i7;
            this.f12532e = i8;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        View a(int i5);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    z(b bVar) {
        this.f12526a = bVar;
    }

    View a(int i5, int i6, int i7, int i8) {
        int iC = this.f12526a.c();
        int iD = this.f12526a.d();
        int i9 = i6 > i5 ? 1 : -1;
        View view = null;
        while (i5 != i6) {
            View viewA = this.f12526a.a(i5);
            this.f12527b.e(iC, iD, this.f12526a.b(viewA), this.f12526a.e(viewA));
            if (i7 != 0) {
                this.f12527b.d();
                this.f12527b.a(i7);
                if (this.f12527b.b()) {
                    return viewA;
                }
            }
            if (i8 != 0) {
                this.f12527b.d();
                this.f12527b.a(i8);
                if (this.f12527b.b()) {
                    view = viewA;
                }
            }
            i5 += i9;
        }
        return view;
    }

    boolean b(View view, int i5) {
        this.f12527b.e(this.f12526a.c(), this.f12526a.d(), this.f12526a.b(view), this.f12526a.e(view));
        if (i5 == 0) {
            return false;
        }
        this.f12527b.d();
        this.f12527b.a(i5);
        return this.f12527b.b();
    }
}
