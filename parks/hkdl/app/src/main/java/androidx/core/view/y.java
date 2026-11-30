package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewParent f7639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewParent f7640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f7641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f7643e;

    public y(View view) {
        this.f7641c = view;
    }

    private boolean g(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent viewParentH;
        int i11;
        int i12;
        int[] iArr3;
        if (!l() || (viewParentH = h(i10)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f7641c.getLocationInWindow(iArr);
            i11 = iArr[0];
            i12 = iArr[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr2 == null) {
            int[] iArrI = i();
            iArrI[0] = 0;
            iArrI[1] = 0;
            iArr3 = iArrI;
        } else {
            iArr3 = iArr2;
        }
        y0.d(viewParentH, this.f7641c, i6, i7, i8, i9, i10, iArr3);
        if (iArr != null) {
            this.f7641c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i11;
            iArr[1] = iArr[1] - i12;
        }
        return true;
    }

    private ViewParent h(int i6) {
        if (i6 == 0) {
            return this.f7639a;
        }
        if (i6 != 1) {
            return null;
        }
        return this.f7640b;
    }

    private int[] i() {
        if (this.f7643e == null) {
            this.f7643e = new int[2];
        }
        return this.f7643e;
    }

    private void n(int i6, ViewParent viewParent) {
        if (i6 == 0) {
            this.f7639a = viewParent;
        } else {
            if (i6 != 1) {
                return;
            }
            this.f7640b = viewParent;
        }
    }

    public boolean a(float f6, float f7, boolean z6) {
        ViewParent viewParentH;
        if (!l() || (viewParentH = h(0)) == null) {
            return false;
        }
        return y0.a(viewParentH, this.f7641c, f6, f7, z6);
    }

    public boolean b(float f6, float f7) {
        ViewParent viewParentH;
        if (!l() || (viewParentH = h(0)) == null) {
            return false;
        }
        return y0.b(viewParentH, this.f7641c, f6, f7);
    }

    public boolean c(int i6, int i7, int[] iArr, int[] iArr2) {
        return d(i6, i7, iArr, iArr2, 0);
    }

    public boolean d(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        ViewParent viewParentH;
        int i9;
        int i10;
        if (!l() || (viewParentH = h(i8)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f7641c.getLocationInWindow(iArr2);
            i9 = iArr2[0];
            i10 = iArr2[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr == null) {
            iArr = i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        y0.c(viewParentH, this.f7641c, i6, i7, iArr3, i8);
        if (iArr2 != null) {
            this.f7641c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i9;
            iArr2[1] = iArr2[1] - i10;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public void e(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        g(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    public boolean f(int i6, int i7, int i8, int i9, int[] iArr) {
        return g(i6, i7, i8, i9, iArr, 0, null);
    }

    public boolean j() {
        return k(0);
    }

    public boolean k(int i6) {
        return h(i6) != null;
    }

    public boolean l() {
        return this.f7642d;
    }

    public void m(boolean z6) {
        if (this.f7642d) {
            q0.J0(this.f7641c);
        }
        this.f7642d = z6;
    }

    public boolean o(int i6) {
        return p(i6, 0);
    }

    public boolean p(int i6, int i7) {
        if (k(i7)) {
            return true;
        }
        if (!l()) {
            return false;
        }
        View view = this.f7641c;
        for (ViewParent parent = this.f7641c.getParent(); parent != null; parent = parent.getParent()) {
            if (y0.f(parent, view, this.f7641c, i6, i7)) {
                n(i7, parent);
                y0.e(parent, view, this.f7641c, i6, i7);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void q() {
        r(0);
    }

    public void r(int i6) {
        ViewParent viewParentH = h(i6);
        if (viewParentH != null) {
            y0.g(viewParentH, this.f7641c, i6);
            n(i6, null);
        }
    }
}
