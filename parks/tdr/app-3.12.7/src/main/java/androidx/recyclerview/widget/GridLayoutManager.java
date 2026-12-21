package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f21300I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int f21301J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int[] f21302V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    View[] f21303W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    final SparseIntArray f21304X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    final SparseIntArray f21305Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    c f21306Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    final Rect f21307i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f21308j0;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f21311a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f21312b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f21313c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21314d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int b(int i10, int i11) {
            if (!this.f21314d) {
                return d(i10, i11);
            }
            int i12 = this.f21312b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iD = d(i10, i11);
            this.f21312b.put(i10, iD);
            return iD;
        }

        int c(int i10, int i11) {
            if (!this.f21313c) {
                return e(i10, i11);
            }
            int i12 = this.f21311a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iE = e(i10, i11);
            this.f21311a.put(i10, iE);
            return iE;
        }

        public int d(int i10, int i11) {
            int i12;
            int i13;
            int iC;
            int iA;
            if (!this.f21314d || (iA = a(this.f21312b, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                iC = 0;
            } else {
                i12 = this.f21312b.get(iA);
                i13 = iA + 1;
                iC = c(iA, i11) + f(iA);
                if (iC == i11) {
                    i12++;
                    iC = 0;
                }
            }
            int iF = f(i10);
            while (i13 < i10) {
                int iF2 = f(i13);
                iC += iF2;
                if (iC == i11) {
                    i12++;
                    iC = 0;
                } else if (iC > i11) {
                    i12++;
                    iC = iF2;
                }
                i13++;
            }
            return iC + iF > i11 ? i12 + 1 : i12;
        }

        public abstract int e(int i10, int i11);

        public abstract int f(int i10);

        public void g() {
            this.f21312b.clear();
        }

        public void h() {
            this.f21311a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f21300I = false;
        this.f21301J = -1;
        this.f21304X = new SparseIntArray();
        this.f21305Y = new SparseIntArray();
        this.f21306Z = new a();
        this.f21307i0 = new Rect();
        m3(RecyclerView.p.p0(context, attributeSet, i10, i11).f21526b);
    }

    private void V2(RecyclerView.w wVar, RecyclerView.B b10, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f21303W[i11];
            b bVar = (b) view.getLayoutParams();
            int iI3 = i3(wVar, b10, o0(view));
            bVar.f21310f = iI3;
            bVar.f21309e = i14;
            i14 += iI3;
            i11 += i13;
        }
    }

    private void W2() {
        int iU = U();
        for (int i10 = 0; i10 < iU; i10++) {
            b bVar = (b) T(i10).getLayoutParams();
            int iA = bVar.a();
            this.f21304X.put(iA, bVar.f());
            this.f21305Y.put(iA, bVar.e());
        }
    }

    private void X2(int i10) {
        this.f21302V = Y2(this.f21302V, this.f21301J, i10);
    }

    static int[] Y2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void Z2() {
        this.f21304X.clear();
        this.f21305Y.clear();
    }

    private int a3(RecyclerView.B b10) {
        if (U() != 0 && b10.b() != 0) {
            c2();
            boolean zY2 = y2();
            View viewH2 = h2(!zY2, true);
            View viewG2 = g2(!zY2, true);
            if (viewH2 != null && viewG2 != null) {
                int iB = this.f21306Z.b(o0(viewH2), this.f21301J);
                int iB2 = this.f21306Z.b(o0(viewG2), this.f21301J);
                int iMax = this.f21328x ? Math.max(0, ((this.f21306Z.b(b10.b() - 1, this.f21301J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zY2) {
                    return Math.round((iMax * (Math.abs(this.f21325u.d(viewG2) - this.f21325u.g(viewH2)) / ((this.f21306Z.b(o0(viewG2), this.f21301J) - this.f21306Z.b(o0(viewH2), this.f21301J)) + 1))) + (this.f21325u.m() - this.f21325u.g(viewH2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int b3(RecyclerView.B b10) {
        if (U() != 0 && b10.b() != 0) {
            c2();
            View viewH2 = h2(!y2(), true);
            View viewG2 = g2(!y2(), true);
            if (viewH2 != null && viewG2 != null) {
                if (!y2()) {
                    return this.f21306Z.b(b10.b() - 1, this.f21301J) + 1;
                }
                return (int) (((this.f21325u.d(viewG2) - this.f21325u.g(viewH2)) / ((this.f21306Z.b(o0(viewG2), this.f21301J) - this.f21306Z.b(o0(viewH2), this.f21301J)) + 1)) * (this.f21306Z.b(b10.b() - 1, this.f21301J) + 1));
            }
        }
        return 0;
    }

    private void c3(RecyclerView.w wVar, RecyclerView.B b10, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int iH3 = h3(wVar, b10, aVar.f21332b);
        if (z10) {
            while (iH3 > 0) {
                int i11 = aVar.f21332b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f21332b = i12;
                iH3 = h3(wVar, b10, i12);
            }
            return;
        }
        int iB = b10.b() - 1;
        int i13 = aVar.f21332b;
        while (i13 < iB) {
            int i14 = i13 + 1;
            int iH4 = h3(wVar, b10, i14);
            if (iH4 <= iH3) {
                break;
            }
            i13 = i14;
            iH3 = iH4;
        }
        aVar.f21332b = i13;
    }

    private void d3() {
        View[] viewArr = this.f21303W;
        if (viewArr == null || viewArr.length != this.f21301J) {
            this.f21303W = new View[this.f21301J];
        }
    }

    private int g3(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        if (!b10.e()) {
            return this.f21306Z.b(i10, this.f21301J);
        }
        int iF = wVar.f(i10);
        if (iF != -1) {
            return this.f21306Z.b(iF, this.f21301J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int h3(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        if (!b10.e()) {
            return this.f21306Z.c(i10, this.f21301J);
        }
        int i11 = this.f21305Y.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = wVar.f(i10);
        if (iF != -1) {
            return this.f21306Z.c(iF, this.f21301J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int i3(RecyclerView.w wVar, RecyclerView.B b10, int i10) {
        if (!b10.e()) {
            return this.f21306Z.f(i10);
        }
        int i11 = this.f21304X.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = wVar.f(i10);
        if (iF != -1) {
            return this.f21306Z.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    private void j3(float f10, int i10) {
        X2(Math.max(Math.round(f10 * this.f21301J), i10));
    }

    private void k3(View view, int i10, boolean z10) {
        int iV;
        int iV2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f21530b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iE3 = e3(bVar.f21309e, bVar.f21310f);
        if (this.f21323s == 1) {
            iV2 = RecyclerView.p.V(iE3, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iV = RecyclerView.p.V(this.f21325u.n(), i0(), i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iV3 = RecyclerView.p.V(iE3, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iV4 = RecyclerView.p.V(this.f21325u.n(), w0(), i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iV = iV3;
            iV2 = iV4;
        }
        l3(view, iV2, iV, z10);
    }

    private void l3(View view, int i10, int i11, boolean z10) {
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        if (z10 ? Q1(view, i10, i11, qVar) : O1(view, i10, i11, qVar)) {
            view.measure(i10, i11);
        }
    }

    private void n3() {
        int iH0;
        int paddingTop;
        if (w2() == 1) {
            iH0 = v0() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            iH0 = h0() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        X2(iH0 - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void B2(RecyclerView.w wVar, RecyclerView.B b10, LinearLayoutManager.a aVar, int i10) {
        super.B2(wVar, b10, aVar, i10);
        n3();
        if (b10.b() > 0 && !b10.e()) {
            c3(wVar, b10, aVar, i10);
        }
        d3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int C(RecyclerView.B b10) {
        return this.f21308j0 ? a3(b10) : super.C(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int D(RecyclerView.B b10) {
        return this.f21308j0 ? b3(b10) : super.D(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int F(RecyclerView.B b10) {
        return this.f21308j0 ? a3(b10) : super.F(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int F1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        n3();
        d3();
        return super.F1(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int G(RecyclerView.B b10) {
        return this.f21308j0 ? b3(b10) : super.G(b10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int H1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        n3();
        d3();
        return super.H1(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void L1(Rect rect, int i10, int i11) {
        int iY;
        int iY2;
        if (this.f21302V == null) {
            super.L1(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f21323s == 1) {
            iY2 = RecyclerView.p.y(i11, rect.height() + paddingTop, m0());
            int[] iArr = this.f21302V;
            iY = RecyclerView.p.y(i10, iArr[iArr.length - 1] + paddingLeft, n0());
        } else {
            iY = RecyclerView.p.y(i10, rect.width() + paddingLeft, n0());
            int[] iArr2 = this.f21302V;
            iY2 = RecyclerView.p.y(i11, iArr2[iArr2.length - 1] + paddingTop, m0());
        }
        K1(iY, iY2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void M2(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.M2(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q O() {
        return this.f21323s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q P(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View R0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        int iU;
        int i11;
        int iU2;
        View view2;
        View view3;
        View view4;
        int i12;
        int i13;
        int i14;
        RecyclerView.w wVar2 = wVar;
        RecyclerView.B b11 = b10;
        View viewM = M(view);
        View view5 = null;
        if (viewM == null) {
            return null;
        }
        b bVar = (b) viewM.getLayoutParams();
        int i15 = bVar.f21309e;
        int i16 = bVar.f21310f + i15;
        if (super.R0(view, i10, wVar, b10) == null) {
            return null;
        }
        if ((a2(i10) == 1) != this.f21328x) {
            iU2 = U() - 1;
            iU = -1;
            i11 = -1;
        } else {
            iU = U();
            i11 = 1;
            iU2 = 0;
        }
        boolean z10 = this.f21323s == 1 && x2();
        int iG3 = g3(wVar2, b11, iU2);
        int i17 = -1;
        int i18 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i19 = iU2;
        View view6 = null;
        while (i19 != iU) {
            int iG4 = g3(wVar2, b11, i19);
            View viewT = T(i19);
            if (viewT == viewM) {
                break;
            }
            if (!viewT.hasFocusable() || iG4 == iG3) {
                b bVar2 = (b) viewT.getLayoutParams();
                int i20 = bVar2.f21309e;
                view2 = viewM;
                int i21 = bVar2.f21310f + i20;
                if (viewT.hasFocusable() && i20 == i15 && i21 == i16) {
                    return viewT;
                }
                if (!(viewT.hasFocusable() && view5 == null) && (viewT.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i21, i16) - Math.max(i20, i15);
                    if (!viewT.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i12 = iMin;
                            if (G0(viewT, false, true)) {
                                i13 = iMin2;
                                if (iMin3 > i13) {
                                    i14 = i18;
                                } else if (iMin3 == i13) {
                                    i14 = i18;
                                    if (z10 == (i20 > i14)) {
                                    }
                                    iMin = i12;
                                    view5 = view3;
                                    i19 += i11;
                                    wVar2 = wVar;
                                    b11 = b10;
                                    viewM = view2;
                                } else {
                                    i14 = i18;
                                }
                                if (viewT.hasFocusable()) {
                                    i18 = i14;
                                    iMin2 = i13;
                                    i17 = bVar2.f21309e;
                                    view6 = view4;
                                    view5 = viewT;
                                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                                } else {
                                    int i22 = bVar2.f21309e;
                                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                                    view6 = viewT;
                                    i18 = i22;
                                    iMin = i12;
                                    view5 = view3;
                                }
                                i19 += i11;
                                wVar2 = wVar;
                                b11 = b10;
                                viewM = view2;
                            }
                            i18 = i14;
                            iMin2 = i13;
                            view6 = view4;
                            iMin = i12;
                            view5 = view3;
                            i19 += i11;
                            wVar2 = wVar;
                            b11 = b10;
                            viewM = view2;
                        }
                        i14 = i18;
                        i13 = iMin2;
                        i18 = i14;
                        iMin2 = i13;
                        view6 = view4;
                        iMin = i12;
                        view5 = view3;
                        i19 += i11;
                        wVar2 = wVar;
                        b11 = b10;
                        viewM = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i12 = iMin;
                i14 = i18;
                i13 = iMin2;
                if (viewT.hasFocusable()) {
                    i18 = i14;
                    iMin2 = i13;
                    i17 = bVar2.f21309e;
                    view6 = view4;
                    view5 = viewT;
                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                } else {
                    int i23 = bVar2.f21309e;
                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                    view6 = viewT;
                    i18 = i23;
                    iMin = i12;
                    view5 = view3;
                }
                i19 += i11;
                wVar2 = wVar;
                b11 = b10;
                viewM = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewM;
                view3 = view5;
            }
            view4 = view6;
            i12 = iMin;
            i14 = i18;
            i13 = iMin2;
            i18 = i14;
            iMin2 = i13;
            view6 = view4;
            iMin = i12;
            view5 = view3;
            i19 += i11;
            wVar2 = wVar;
            b11 = b10;
            viewM = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void U0(RecyclerView.w wVar, RecyclerView.B b10, p172n0.h hVar) {
        super.U0(wVar, b10, hVar);
        hVar.d0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public boolean U1() {
        return this.f21318D == null && !this.f21300I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void W1(RecyclerView.B b10, LinearLayoutManager.c cVar, RecyclerView.p.c cVar2) {
        int iF = this.f21301J;
        for (int i10 = 0; i10 < this.f21301J && cVar.c(b10) && iF > 0; i10++) {
            int i11 = cVar.f21343d;
            cVar2.a(i11, Math.max(0, cVar.f21346g));
            iF -= this.f21306Z.f(i11);
            cVar.f21343d += cVar.f21344e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView.w wVar, RecyclerView.B b10, View view, p172n0.h hVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.W0(view, hVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iG3 = g3(wVar, b10, bVar.a());
        if (this.f21323s == 0) {
            hVar.g0(n0.h.f.a(bVar.e(), bVar.f(), iG3, 1, false, false));
        } else {
            hVar.g0(n0.h.f.a(iG3, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int Y(RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f21323s == 1) {
            return this.f21301J;
        }
        if (b10.b() < 1) {
            return 0;
        }
        return g3(wVar, b10, b10.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Z0(RecyclerView recyclerView, int i10, int i11) {
        this.f21306Z.h();
        this.f21306Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView) {
        this.f21306Z.h();
        this.f21306Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f21306Z.h();
        this.f21306Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView recyclerView, int i10, int i11) {
        this.f21306Z.h();
        this.f21306Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f21306Z.h();
        this.f21306Z.g();
    }

    int e3(int i10, int i11) {
        if (this.f21323s != 1 || !x2()) {
            int[] iArr = this.f21302V;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f21302V;
        int i12 = this.f21301J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void f1(RecyclerView.w wVar, RecyclerView.B b10) {
        if (b10.e()) {
            W2();
        }
        super.f1(wVar, b10);
        Z2();
    }

    public int f3() {
        return this.f21301J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void g1(RecyclerView.B b10) {
        super.g1(b10);
        this.f21300I = false;
    }

    public void m3(int i10) {
        if (i10 == this.f21301J) {
            return;
        }
        this.f21300I = true;
        if (i10 >= 1) {
            this.f21301J = i10;
            this.f21306Z.h();
            C1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View q2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10, boolean z11) {
        int i10;
        int iU;
        int iU2 = U();
        int i11 = 1;
        if (z11) {
            iU = U() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iU2;
            iU = 0;
        }
        int iB = b10.b();
        c2();
        int iM = this.f21325u.m();
        int i12 = this.f21325u.i();
        View view = null;
        View view2 = null;
        while (iU != i10) {
            View viewT = T(iU);
            int iO0 = o0(viewT);
            if (iO0 >= 0 && iO0 < iB && h3(wVar, b10, iO0) == 0) {
                if (((RecyclerView.q) viewT.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewT;
                    }
                } else {
                    if (this.f21325u.g(viewT) < i12 && this.f21325u.d(viewT) >= iM) {
                        return viewT;
                    }
                    if (view == null) {
                        view = viewT;
                    }
                }
            }
            iU += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int r0(RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f21323s == 0) {
            return this.f21301J;
        }
        if (b10.b() < 1) {
            return 0;
        }
        return g3(wVar, b10, b10.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x(RecyclerView.q qVar) {
        return qVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void z2(RecyclerView.w wVar, RecyclerView.B b10, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int paddingLeft;
        int paddingTop;
        int iF;
        int iF2;
        int i12;
        int iV;
        int iV2;
        View viewD;
        int iL = this.f21325u.l();
        boolean z10 = iL != 1073741824;
        int i13 = U() > 0 ? this.f21302V[this.f21301J] : 0;
        if (z10) {
            n3();
        }
        boolean z11 = cVar.f21344e == 1;
        int iH3 = this.f21301J;
        if (!z11) {
            iH3 = h3(wVar, b10, cVar.f21343d) + i3(wVar, b10, cVar.f21343d);
        }
        int i14 = 0;
        while (i14 < this.f21301J && cVar.c(b10) && iH3 > 0) {
            int i15 = cVar.f21343d;
            int iI3 = i3(wVar, b10, i15);
            if (iI3 > this.f21301J) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iI3 + " spans but GridLayoutManager has only " + this.f21301J + " spans.");
            }
            iH3 -= iI3;
            if (iH3 < 0 || (viewD = cVar.d(wVar)) == null) {
                break;
            }
            this.f21303W[i14] = viewD;
            i14++;
        }
        if (i14 == 0) {
            bVar.f21337b = true;
            return;
        }
        V2(wVar, b10, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.f21303W[i17];
            if (cVar.f21351l == null) {
                if (z11) {
                    o(view);
                } else {
                    p(view, 0);
                }
            } else if (z11) {
                m(view);
            } else {
                n(view, 0);
            }
            u(view, this.f21307i0);
            k3(view, iL, false);
            int iE = this.f21325u.e(view);
            if (iE > i16) {
                i16 = iE;
            }
            float f11 = (this.f21325u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f21310f;
            if (f11 > f10) {
                f10 = f11;
            }
        }
        if (z10) {
            j3(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.f21303W[i18];
                k3(view2, 1073741824, true);
                int iE2 = this.f21325u.e(view2);
                if (iE2 > i16) {
                    i16 = iE2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.f21303W[i19];
            if (this.f21325u.e(view3) != i16) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f21530b;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iE3 = e3(bVar2.f21309e, bVar2.f21310f);
                if (this.f21323s == 1) {
                    iV2 = RecyclerView.p.V(iE3, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iV = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iV = RecyclerView.p.V(iE3, 1073741824, i20, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iV2 = iMakeMeasureSpec;
                }
                l3(view3, iV2, iV, true);
            }
        }
        bVar.f21336a = i16;
        if (this.f21323s == 1) {
            if (cVar.f21345f == -1) {
                iF2 = cVar.f21341b;
                i12 = iF2 - i16;
            } else {
                i12 = cVar.f21341b;
                iF2 = i12 + i16;
            }
            paddingTop = i12;
            iF = 0;
            paddingLeft = 0;
        } else {
            if (cVar.f21345f == -1) {
                i11 = cVar.f21341b;
                i10 = i11 - i16;
            } else {
                i10 = cVar.f21341b;
                i11 = i10 + i16;
            }
            paddingLeft = i10;
            paddingTop = 0;
            iF = i11;
            iF2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.f21303W[i22];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f21323s != 1) {
                paddingTop = this.f21302V[bVar3.f21309e] + getPaddingTop();
                iF2 = this.f21325u.f(view4) + paddingTop;
            } else if (x2()) {
                iF = getPaddingLeft() + this.f21302V[this.f21301J - bVar3.f21309e];
                paddingLeft = iF - this.f21325u.f(view4);
            } else {
                paddingLeft = this.f21302V[bVar3.f21309e] + getPaddingLeft();
                iF = this.f21325u.f(view4) + paddingLeft;
            }
            int i23 = iF2;
            int i24 = paddingTop;
            int i25 = iF;
            int i26 = paddingLeft;
            H0(view4, i26, i24, i25, i23);
            iF2 = i23;
            paddingLeft = i26;
            iF = i25;
            paddingTop = i24;
            if (bVar3.c() || bVar3.b()) {
                bVar.f21338c = true;
            }
            bVar.f21339d = view4.hasFocusable() | bVar.f21339d;
        }
        Arrays.fill(this.f21303W, (Object) null);
    }

    public static class b extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f21309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f21310f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21309e = -1;
            this.f21310f = 0;
        }

        public int e() {
            return this.f21309e;
        }

        public int f() {
            return this.f21310f;
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f21309e = -1;
            this.f21310f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21309e = -1;
            this.f21310f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21309e = -1;
            this.f21310f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f21300I = false;
        this.f21301J = -1;
        this.f21304X = new SparseIntArray();
        this.f21305Y = new SparseIntArray();
        this.f21306Z = new a();
        this.f21307i0 = new Rect();
        m3(i10);
    }
}
