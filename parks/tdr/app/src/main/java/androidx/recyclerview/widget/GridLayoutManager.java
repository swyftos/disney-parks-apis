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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f11948I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int f11949J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int[] f11950V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    View[] f11951W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    final SparseIntArray f11952X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    final SparseIntArray f11953Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    c f11954Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    final Rect f11955i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f11956j0;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i5, int i6) {
            return i5 % i6;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i5) {
            return 1;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f11959a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f11960b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11961c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11962d = false;

        static int a(SparseIntArray sparseIntArray, int i5) {
            int size = sparseIntArray.size() - 1;
            int i6 = 0;
            while (i6 <= size) {
                int i7 = (i6 + size) >>> 1;
                if (sparseIntArray.keyAt(i7) < i5) {
                    i6 = i7 + 1;
                } else {
                    size = i7 - 1;
                }
            }
            int i8 = i6 - 1;
            if (i8 < 0 || i8 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i8);
        }

        int b(int i5, int i6) {
            if (!this.f11962d) {
                return d(i5, i6);
            }
            int i7 = this.f11960b.get(i5, -1);
            if (i7 != -1) {
                return i7;
            }
            int iD = d(i5, i6);
            this.f11960b.put(i5, iD);
            return iD;
        }

        int c(int i5, int i6) {
            if (!this.f11961c) {
                return e(i5, i6);
            }
            int i7 = this.f11959a.get(i5, -1);
            if (i7 != -1) {
                return i7;
            }
            int iE = e(i5, i6);
            this.f11959a.put(i5, iE);
            return iE;
        }

        public int d(int i5, int i6) {
            int i7;
            int i8;
            int iC;
            int iA;
            if (!this.f11962d || (iA = a(this.f11960b, i5)) == -1) {
                i7 = 0;
                i8 = 0;
                iC = 0;
            } else {
                i7 = this.f11960b.get(iA);
                i8 = iA + 1;
                iC = c(iA, i6) + f(iA);
                if (iC == i6) {
                    i7++;
                    iC = 0;
                }
            }
            int iF = f(i5);
            while (i8 < i5) {
                int iF2 = f(i8);
                iC += iF2;
                if (iC == i6) {
                    i7++;
                    iC = 0;
                } else if (iC > i6) {
                    i7++;
                    iC = iF2;
                }
                i8++;
            }
            return iC + iF > i6 ? i7 + 1 : i7;
        }

        public abstract int e(int i5, int i6);

        public abstract int f(int i5);

        public void g() {
            this.f11960b.clear();
        }

        public void h() {
            this.f11959a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f11948I = false;
        this.f11949J = -1;
        this.f11952X = new SparseIntArray();
        this.f11953Y = new SparseIntArray();
        this.f11954Z = new a();
        this.f11955i0 = new Rect();
        m3(RecyclerView.p.p0(context, attributeSet, i5, i6).f12174b);
    }

    private void V2(RecyclerView.w wVar, RecyclerView.B b5, int i5, boolean z4) {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        if (z4) {
            i8 = 1;
            i7 = i5;
            i6 = 0;
        } else {
            i6 = i5 - 1;
            i7 = -1;
            i8 = -1;
        }
        while (i6 != i7) {
            View view = this.f11951W[i6];
            b bVar = (b) view.getLayoutParams();
            int iI3 = i3(wVar, b5, o0(view));
            bVar.f11958f = iI3;
            bVar.f11957e = i9;
            i9 += iI3;
            i6 += i8;
        }
    }

    private void W2() {
        int iU = U();
        for (int i5 = 0; i5 < iU; i5++) {
            b bVar = (b) T(i5).getLayoutParams();
            int iA = bVar.a();
            this.f11952X.put(iA, bVar.f());
            this.f11953Y.put(iA, bVar.e());
        }
    }

    private void X2(int i5) {
        this.f11950V = Y2(this.f11950V, this.f11949J, i5);
    }

    static int[] Y2(int[] iArr, int i5, int i6) {
        int i7;
        if (iArr == null || iArr.length != i5 + 1 || iArr[iArr.length - 1] != i6) {
            iArr = new int[i5 + 1];
        }
        int i8 = 0;
        iArr[0] = 0;
        int i9 = i6 / i5;
        int i10 = i6 % i5;
        int i11 = 0;
        for (int i12 = 1; i12 <= i5; i12++) {
            i8 += i10;
            if (i8 <= 0 || i5 - i8 >= i10) {
                i7 = i9;
            } else {
                i7 = i9 + 1;
                i8 -= i5;
            }
            i11 += i7;
            iArr[i12] = i11;
        }
        return iArr;
    }

    private void Z2() {
        this.f11952X.clear();
        this.f11953Y.clear();
    }

    private int a3(RecyclerView.B b5) {
        if (U() != 0 && b5.b() != 0) {
            c2();
            boolean zY2 = y2();
            View viewH2 = h2(!zY2, true);
            View viewG2 = g2(!zY2, true);
            if (viewH2 != null && viewG2 != null) {
                int iB = this.f11954Z.b(o0(viewH2), this.f11949J);
                int iB2 = this.f11954Z.b(o0(viewG2), this.f11949J);
                int iMax = this.f11976x ? Math.max(0, ((this.f11954Z.b(b5.b() - 1, this.f11949J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zY2) {
                    return Math.round((iMax * (Math.abs(this.f11973u.d(viewG2) - this.f11973u.g(viewH2)) / ((this.f11954Z.b(o0(viewG2), this.f11949J) - this.f11954Z.b(o0(viewH2), this.f11949J)) + 1))) + (this.f11973u.m() - this.f11973u.g(viewH2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int b3(RecyclerView.B b5) {
        if (U() != 0 && b5.b() != 0) {
            c2();
            View viewH2 = h2(!y2(), true);
            View viewG2 = g2(!y2(), true);
            if (viewH2 != null && viewG2 != null) {
                if (!y2()) {
                    return this.f11954Z.b(b5.b() - 1, this.f11949J) + 1;
                }
                return (int) (((this.f11973u.d(viewG2) - this.f11973u.g(viewH2)) / ((this.f11954Z.b(o0(viewG2), this.f11949J) - this.f11954Z.b(o0(viewH2), this.f11949J)) + 1)) * (this.f11954Z.b(b5.b() - 1, this.f11949J) + 1));
            }
        }
        return 0;
    }

    private void c3(RecyclerView.w wVar, RecyclerView.B b5, LinearLayoutManager.a aVar, int i5) {
        boolean z4 = i5 == 1;
        int iH3 = h3(wVar, b5, aVar.f11980b);
        if (z4) {
            while (iH3 > 0) {
                int i6 = aVar.f11980b;
                if (i6 <= 0) {
                    return;
                }
                int i7 = i6 - 1;
                aVar.f11980b = i7;
                iH3 = h3(wVar, b5, i7);
            }
            return;
        }
        int iB = b5.b() - 1;
        int i8 = aVar.f11980b;
        while (i8 < iB) {
            int i9 = i8 + 1;
            int iH4 = h3(wVar, b5, i9);
            if (iH4 <= iH3) {
                break;
            }
            i8 = i9;
            iH3 = iH4;
        }
        aVar.f11980b = i8;
    }

    private void d3() {
        View[] viewArr = this.f11951W;
        if (viewArr == null || viewArr.length != this.f11949J) {
            this.f11951W = new View[this.f11949J];
        }
    }

    private int g3(RecyclerView.w wVar, RecyclerView.B b5, int i5) {
        if (!b5.e()) {
            return this.f11954Z.b(i5, this.f11949J);
        }
        int iF = wVar.f(i5);
        if (iF != -1) {
            return this.f11954Z.b(iF, this.f11949J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i5);
        return 0;
    }

    private int h3(RecyclerView.w wVar, RecyclerView.B b5, int i5) {
        if (!b5.e()) {
            return this.f11954Z.c(i5, this.f11949J);
        }
        int i6 = this.f11953Y.get(i5, -1);
        if (i6 != -1) {
            return i6;
        }
        int iF = wVar.f(i5);
        if (iF != -1) {
            return this.f11954Z.c(iF, this.f11949J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i5);
        return 0;
    }

    private int i3(RecyclerView.w wVar, RecyclerView.B b5, int i5) {
        if (!b5.e()) {
            return this.f11954Z.f(i5);
        }
        int i6 = this.f11952X.get(i5, -1);
        if (i6 != -1) {
            return i6;
        }
        int iF = wVar.f(i5);
        if (iF != -1) {
            return this.f11954Z.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i5);
        return 1;
    }

    private void j3(float f5, int i5) {
        X2(Math.max(Math.round(f5 * this.f11949J), i5));
    }

    private void k3(View view, int i5, boolean z4) {
        int iV;
        int iV2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f12178b;
        int i6 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i7 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iE3 = e3(bVar.f11957e, bVar.f11958f);
        if (this.f11971s == 1) {
            iV2 = RecyclerView.p.V(iE3, i5, i7, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iV = RecyclerView.p.V(this.f11973u.n(), i0(), i6, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iV3 = RecyclerView.p.V(iE3, i5, i6, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iV4 = RecyclerView.p.V(this.f11973u.n(), w0(), i7, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iV = iV3;
            iV2 = iV4;
        }
        l3(view, iV2, iV, z4);
    }

    private void l3(View view, int i5, int i6, boolean z4) {
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        if (z4 ? Q1(view, i5, i6, qVar) : O1(view, i5, i6, qVar)) {
            view.measure(i5, i6);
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
    void B2(RecyclerView.w wVar, RecyclerView.B b5, LinearLayoutManager.a aVar, int i5) {
        super.B2(wVar, b5, aVar, i5);
        n3();
        if (b5.b() > 0 && !b5.e()) {
            c3(wVar, b5, aVar, i5);
        }
        d3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int C(RecyclerView.B b5) {
        return this.f11956j0 ? a3(b5) : super.C(b5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int D(RecyclerView.B b5) {
        return this.f11956j0 ? b3(b5) : super.D(b5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int F(RecyclerView.B b5) {
        return this.f11956j0 ? a3(b5) : super.F(b5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int F1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        n3();
        d3();
        return super.F1(i5, wVar, b5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int G(RecyclerView.B b5) {
        return this.f11956j0 ? b3(b5) : super.G(b5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int H1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        n3();
        d3();
        return super.H1(i5, wVar, b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void L1(Rect rect, int i5, int i6) {
        int iY;
        int iY2;
        if (this.f11950V == null) {
            super.L1(rect, i5, i6);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f11971s == 1) {
            iY2 = RecyclerView.p.y(i6, rect.height() + paddingTop, m0());
            int[] iArr = this.f11950V;
            iY = RecyclerView.p.y(i5, iArr[iArr.length - 1] + paddingLeft, n0());
        } else {
            iY = RecyclerView.p.y(i5, rect.width() + paddingLeft, n0());
            int[] iArr2 = this.f11950V;
            iY2 = RecyclerView.p.y(i6, iArr2[iArr2.length - 1] + paddingTop, m0());
        }
        K1(iY, iY2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void M2(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.M2(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q O() {
        return this.f11971s == 0 ? new b(-2, -1) : new b(-1, -2);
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
    public View R0(View view, int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        int iU;
        int i6;
        int iU2;
        View view2;
        View view3;
        View view4;
        int i7;
        int i8;
        int i9;
        RecyclerView.w wVar2 = wVar;
        RecyclerView.B b6 = b5;
        View viewM = M(view);
        View view5 = null;
        if (viewM == null) {
            return null;
        }
        b bVar = (b) viewM.getLayoutParams();
        int i10 = bVar.f11957e;
        int i11 = bVar.f11958f + i10;
        if (super.R0(view, i5, wVar, b5) == null) {
            return null;
        }
        if ((a2(i5) == 1) != this.f11976x) {
            iU2 = U() - 1;
            iU = -1;
            i6 = -1;
        } else {
            iU = U();
            i6 = 1;
            iU2 = 0;
        }
        boolean z4 = this.f11971s == 1 && x2();
        int iG3 = g3(wVar2, b6, iU2);
        int i12 = -1;
        int i13 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i14 = iU2;
        View view6 = null;
        while (i14 != iU) {
            int iG4 = g3(wVar2, b6, i14);
            View viewT = T(i14);
            if (viewT == viewM) {
                break;
            }
            if (!viewT.hasFocusable() || iG4 == iG3) {
                b bVar2 = (b) viewT.getLayoutParams();
                int i15 = bVar2.f11957e;
                view2 = viewM;
                int i16 = bVar2.f11958f + i15;
                if (viewT.hasFocusable() && i15 == i10 && i16 == i11) {
                    return viewT;
                }
                if (!(viewT.hasFocusable() && view5 == null) && (viewT.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i16, i11) - Math.max(i15, i10);
                    if (!viewT.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i7 = iMin;
                            if (G0(viewT, false, true)) {
                                i8 = iMin2;
                                if (iMin3 > i8) {
                                    i9 = i13;
                                } else if (iMin3 == i8) {
                                    i9 = i13;
                                    if (z4 == (i15 > i9)) {
                                    }
                                    iMin = i7;
                                    view5 = view3;
                                    i14 += i6;
                                    wVar2 = wVar;
                                    b6 = b5;
                                    viewM = view2;
                                } else {
                                    i9 = i13;
                                }
                                if (viewT.hasFocusable()) {
                                    i13 = i9;
                                    iMin2 = i8;
                                    i12 = bVar2.f11957e;
                                    view6 = view4;
                                    view5 = viewT;
                                    iMin = Math.min(i16, i11) - Math.max(i15, i10);
                                } else {
                                    int i17 = bVar2.f11957e;
                                    iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                                    view6 = viewT;
                                    i13 = i17;
                                    iMin = i7;
                                    view5 = view3;
                                }
                                i14 += i6;
                                wVar2 = wVar;
                                b6 = b5;
                                viewM = view2;
                            }
                            i13 = i9;
                            iMin2 = i8;
                            view6 = view4;
                            iMin = i7;
                            view5 = view3;
                            i14 += i6;
                            wVar2 = wVar;
                            b6 = b5;
                            viewM = view2;
                        }
                        i9 = i13;
                        i8 = iMin2;
                        i13 = i9;
                        iMin2 = i8;
                        view6 = view4;
                        iMin = i7;
                        view5 = view3;
                        i14 += i6;
                        wVar2 = wVar;
                        b6 = b5;
                        viewM = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i7 = iMin;
                i9 = i13;
                i8 = iMin2;
                if (viewT.hasFocusable()) {
                    i13 = i9;
                    iMin2 = i8;
                    i12 = bVar2.f11957e;
                    view6 = view4;
                    view5 = viewT;
                    iMin = Math.min(i16, i11) - Math.max(i15, i10);
                } else {
                    int i18 = bVar2.f11957e;
                    iMin2 = Math.min(i16, i11) - Math.max(i15, i10);
                    view6 = viewT;
                    i13 = i18;
                    iMin = i7;
                    view5 = view3;
                }
                i14 += i6;
                wVar2 = wVar;
                b6 = b5;
                viewM = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewM;
                view3 = view5;
            }
            view4 = view6;
            i7 = iMin;
            i9 = i13;
            i8 = iMin2;
            i13 = i9;
            iMin2 = i8;
            view6 = view4;
            iMin = i7;
            view5 = view3;
            i14 += i6;
            wVar2 = wVar;
            b6 = b5;
            viewM = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void U0(RecyclerView.w wVar, RecyclerView.B b5, p071o0.h hVar) {
        super.U0(wVar, b5, hVar);
        hVar.d0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public boolean U1() {
        return this.f11966D == null && !this.f11948I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void W1(RecyclerView.B b5, LinearLayoutManager.c cVar, RecyclerView.p.c cVar2) {
        int iF = this.f11949J;
        for (int i5 = 0; i5 < this.f11949J && cVar.c(b5) && iF > 0; i5++) {
            int i6 = cVar.f11991d;
            cVar2.a(i6, Math.max(0, cVar.f11994g));
            iF -= this.f11954Z.f(i6);
            cVar.f11991d += cVar.f11992e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView.w wVar, RecyclerView.B b5, View view, p071o0.h hVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.W0(view, hVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iG3 = g3(wVar, b5, bVar.a());
        if (this.f11971s == 0) {
            hVar.g0(o0.h.f.a(bVar.e(), bVar.f(), iG3, 1, false, false));
        } else {
            hVar.g0(o0.h.f.a(iG3, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int Y(RecyclerView.w wVar, RecyclerView.B b5) {
        if (this.f11971s == 1) {
            return this.f11949J;
        }
        if (b5.b() < 1) {
            return 0;
        }
        return g3(wVar, b5, b5.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Z0(RecyclerView recyclerView, int i5, int i6) {
        this.f11954Z.h();
        this.f11954Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView) {
        this.f11954Z.h();
        this.f11954Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView recyclerView, int i5, int i6, int i7) {
        this.f11954Z.h();
        this.f11954Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView recyclerView, int i5, int i6) {
        this.f11954Z.h();
        this.f11954Z.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView recyclerView, int i5, int i6, Object obj) {
        this.f11954Z.h();
        this.f11954Z.g();
    }

    int e3(int i5, int i6) {
        if (this.f11971s != 1 || !x2()) {
            int[] iArr = this.f11950V;
            return iArr[i6 + i5] - iArr[i5];
        }
        int[] iArr2 = this.f11950V;
        int i7 = this.f11949J;
        return iArr2[i7 - i5] - iArr2[(i7 - i5) - i6];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void f1(RecyclerView.w wVar, RecyclerView.B b5) {
        if (b5.e()) {
            W2();
        }
        super.f1(wVar, b5);
        Z2();
    }

    public int f3() {
        return this.f11949J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void g1(RecyclerView.B b5) {
        super.g1(b5);
        this.f11948I = false;
    }

    public void m3(int i5) {
        if (i5 == this.f11949J) {
            return;
        }
        this.f11948I = true;
        if (i5 >= 1) {
            this.f11949J = i5;
            this.f11954Z.h();
            C1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i5);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View q2(RecyclerView.w wVar, RecyclerView.B b5, boolean z4, boolean z5) {
        int i5;
        int iU;
        int iU2 = U();
        int i6 = 1;
        if (z5) {
            iU = U() - 1;
            i5 = -1;
            i6 = -1;
        } else {
            i5 = iU2;
            iU = 0;
        }
        int iB = b5.b();
        c2();
        int iM = this.f11973u.m();
        int i7 = this.f11973u.i();
        View view = null;
        View view2 = null;
        while (iU != i5) {
            View viewT = T(iU);
            int iO0 = o0(viewT);
            if (iO0 >= 0 && iO0 < iB && h3(wVar, b5, iO0) == 0) {
                if (((RecyclerView.q) viewT.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewT;
                    }
                } else {
                    if (this.f11973u.g(viewT) < i7 && this.f11973u.d(viewT) >= iM) {
                        return viewT;
                    }
                    if (view == null) {
                        view = viewT;
                    }
                }
            }
            iU += i6;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int r0(RecyclerView.w wVar, RecyclerView.B b5) {
        if (this.f11971s == 0) {
            return this.f11949J;
        }
        if (b5.b() < 1) {
            return 0;
        }
        return g3(wVar, b5, b5.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x(RecyclerView.q qVar) {
        return qVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void z2(RecyclerView.w wVar, RecyclerView.B b5, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i5;
        int i6;
        int paddingLeft;
        int paddingTop;
        int iF;
        int iF2;
        int i7;
        int iV;
        int iV2;
        View viewD;
        int iL = this.f11973u.l();
        boolean z4 = iL != 1073741824;
        int i8 = U() > 0 ? this.f11950V[this.f11949J] : 0;
        if (z4) {
            n3();
        }
        boolean z5 = cVar.f11992e == 1;
        int iH3 = this.f11949J;
        if (!z5) {
            iH3 = h3(wVar, b5, cVar.f11991d) + i3(wVar, b5, cVar.f11991d);
        }
        int i9 = 0;
        while (i9 < this.f11949J && cVar.c(b5) && iH3 > 0) {
            int i10 = cVar.f11991d;
            int iI3 = i3(wVar, b5, i10);
            if (iI3 > this.f11949J) {
                throw new IllegalArgumentException("Item at position " + i10 + " requires " + iI3 + " spans but GridLayoutManager has only " + this.f11949J + " spans.");
            }
            iH3 -= iI3;
            if (iH3 < 0 || (viewD = cVar.d(wVar)) == null) {
                break;
            }
            this.f11951W[i9] = viewD;
            i9++;
        }
        if (i9 == 0) {
            bVar.f11985b = true;
            return;
        }
        V2(wVar, b5, i9, z5);
        float f5 = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            View view = this.f11951W[i12];
            if (cVar.f11999l == null) {
                if (z5) {
                    o(view);
                } else {
                    p(view, 0);
                }
            } else if (z5) {
                m(view);
            } else {
                n(view, 0);
            }
            u(view, this.f11955i0);
            k3(view, iL, false);
            int iE = this.f11973u.e(view);
            if (iE > i11) {
                i11 = iE;
            }
            float f6 = (this.f11973u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f11958f;
            if (f6 > f5) {
                f5 = f6;
            }
        }
        if (z4) {
            j3(f5, i8);
            i11 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                View view2 = this.f11951W[i13];
                k3(view2, 1073741824, true);
                int iE2 = this.f11973u.e(view2);
                if (iE2 > i11) {
                    i11 = iE2;
                }
            }
        }
        for (int i14 = 0; i14 < i9; i14++) {
            View view3 = this.f11951W[i14];
            if (this.f11973u.e(view3) != i11) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f12178b;
                int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iE3 = e3(bVar2.f11957e, bVar2.f11958f);
                if (this.f11971s == 1) {
                    iV2 = RecyclerView.p.V(iE3, 1073741824, i16, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iV = View.MeasureSpec.makeMeasureSpec(i11 - i15, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, 1073741824);
                    iV = RecyclerView.p.V(iE3, 1073741824, i15, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iV2 = iMakeMeasureSpec;
                }
                l3(view3, iV2, iV, true);
            }
        }
        bVar.f11984a = i11;
        if (this.f11971s == 1) {
            if (cVar.f11993f == -1) {
                iF2 = cVar.f11989b;
                i7 = iF2 - i11;
            } else {
                i7 = cVar.f11989b;
                iF2 = i7 + i11;
            }
            paddingTop = i7;
            iF = 0;
            paddingLeft = 0;
        } else {
            if (cVar.f11993f == -1) {
                i6 = cVar.f11989b;
                i5 = i6 - i11;
            } else {
                i5 = cVar.f11989b;
                i6 = i5 + i11;
            }
            paddingLeft = i5;
            paddingTop = 0;
            iF = i6;
            iF2 = 0;
        }
        for (int i17 = 0; i17 < i9; i17++) {
            View view4 = this.f11951W[i17];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f11971s != 1) {
                paddingTop = this.f11950V[bVar3.f11957e] + getPaddingTop();
                iF2 = this.f11973u.f(view4) + paddingTop;
            } else if (x2()) {
                iF = getPaddingLeft() + this.f11950V[this.f11949J - bVar3.f11957e];
                paddingLeft = iF - this.f11973u.f(view4);
            } else {
                paddingLeft = this.f11950V[bVar3.f11957e] + getPaddingLeft();
                iF = this.f11973u.f(view4) + paddingLeft;
            }
            int i18 = iF2;
            int i19 = paddingTop;
            int i20 = iF;
            int i21 = paddingLeft;
            H0(view4, i21, i19, i20, i18);
            iF2 = i18;
            paddingLeft = i21;
            iF = i20;
            paddingTop = i19;
            if (bVar3.c() || bVar3.b()) {
                bVar.f11986c = true;
            }
            bVar.f11987d = view4.hasFocusable() | bVar.f11987d;
        }
        Arrays.fill(this.f11951W, (Object) null);
    }

    public static class b extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f11958f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f11957e = -1;
            this.f11958f = 0;
        }

        public int e() {
            return this.f11957e;
        }

        public int f() {
            return this.f11958f;
        }

        public b(int i5, int i6) {
            super(i5, i6);
            this.f11957e = -1;
            this.f11958f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f11957e = -1;
            this.f11958f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f11957e = -1;
            this.f11958f = 0;
        }
    }

    public GridLayoutManager(Context context, int i5, int i6, boolean z4) {
        super(context, i6, z4);
        this.f11948I = false;
        this.f11949J = -1;
        this.f11952X = new SparseIntArray();
        this.f11953Y = new SparseIntArray();
        this.f11954Z = new a();
        this.f11955i0 = new Rect();
        m3(i5);
    }
}
