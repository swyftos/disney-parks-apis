package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p159m0.C4526v;

/* JADX INFO: compiled from: FlexboxHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.flexbox.a f26245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f26246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f26247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long[] f26248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long[] f26249e;

    /* JADX INFO: compiled from: FlexboxHelper.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<com.google.android.flexbox.c> f26250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26251b;

        b() {
        }

        void a() {
            this.f26250a = null;
            this.f26251b = 0;
        }
    }

    /* JADX INFO: compiled from: FlexboxHelper.java */
    private static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26253b;

        private c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i10 = this.f26253b;
            int i11 = cVar.f26253b;
            return i10 != i11 ? i10 - i11 : this.f26252a - cVar.f26252a;
        }

        public String toString() {
            return "Order{order=" + this.f26253b + ", index=" + this.f26252a + '}';
        }
    }

    d(com.google.android.flexbox.a aVar) {
        this.f26245a = aVar;
    }

    private int A(int i10, com.google.android.flexbox.b bVar, int i11) {
        com.google.android.flexbox.a aVar = this.f26245a;
        int iC = aVar.c(i10, aVar.getPaddingLeft() + this.f26245a.getPaddingRight() + bVar.K() + bVar.Q() + i11, bVar.j());
        int size = View.MeasureSpec.getSize(iC);
        if (size > bVar.B()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.B(), View.MeasureSpec.getMode(iC));
        }
        return size < bVar.r() ? View.MeasureSpec.makeMeasureSpec(bVar.r(), View.MeasureSpec.getMode(iC)) : iC;
    }

    private int B(com.google.android.flexbox.b bVar, boolean z10) {
        return z10 ? bVar.J() : bVar.Q();
    }

    private int C(com.google.android.flexbox.b bVar, boolean z10) {
        return z10 ? bVar.Q() : bVar.J();
    }

    private int D(com.google.android.flexbox.b bVar, boolean z10) {
        return z10 ? bVar.s() : bVar.K();
    }

    private int E(com.google.android.flexbox.b bVar, boolean z10) {
        return z10 ? bVar.K() : bVar.s();
    }

    private int F(com.google.android.flexbox.b bVar, boolean z10) {
        return z10 ? bVar.g() : bVar.j();
    }

    private int G(com.google.android.flexbox.b bVar, boolean z10) {
        return z10 ? bVar.j() : bVar.g();
    }

    private int H(boolean z10) {
        return z10 ? this.f26245a.getPaddingBottom() : this.f26245a.getPaddingEnd();
    }

    private int I(boolean z10) {
        return z10 ? this.f26245a.getPaddingEnd() : this.f26245a.getPaddingBottom();
    }

    private int J(boolean z10) {
        return z10 ? this.f26245a.getPaddingTop() : this.f26245a.getPaddingStart();
    }

    private int K(boolean z10) {
        return z10 ? this.f26245a.getPaddingStart() : this.f26245a.getPaddingTop();
    }

    private int L(View view, boolean z10) {
        return z10 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int M(View view, boolean z10) {
        return z10 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean N(int i10, int i11, com.google.android.flexbox.c cVar) {
        return i10 == i11 - 1 && cVar.c() != 0;
    }

    private boolean P(View view, int i10, int i11, int i12, int i13, com.google.android.flexbox.b bVar, int i14, int i15, int i16) {
        if (this.f26245a.getFlexWrap() == 0) {
            return false;
        }
        if (bVar.y()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.f26245a.getMaxLine();
        if (maxLine != -1 && maxLine <= i16 + 1) {
            return false;
        }
        int iK = this.f26245a.k(view, i14, i15);
        if (iK > 0) {
            i13 += iK;
        }
        return i11 < i12 + i13;
    }

    private void T(int i10, int i11, com.google.android.flexbox.c cVar, int i12, int i13, boolean z10) {
        float f10;
        float f11;
        int iMax;
        int i14 = cVar.f26231e;
        float f12 = cVar.f26237k;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i12 > i14) {
            return;
        }
        float f14 = (i14 - i12) / f12;
        cVar.f26231e = i13 + cVar.f26232f;
        if (!z10) {
            cVar.f26233g = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f15 = 0.0f;
        while (i15 < cVar.f26234h) {
            int i17 = cVar.f26241o + i15;
            View viewI = this.f26245a.i(i17);
            if (viewI == null || viewI.getVisibility() == 8) {
                f10 = f13;
                f11 = f14;
                z11 = z11;
            } else {
                com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewI.getLayoutParams();
                int flexDirection = this.f26245a.getFlexDirection();
                f10 = f13;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.f26249e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i17]);
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.f26249e;
                    f11 = f14;
                    boolean z12 = z11;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i17]);
                    }
                    if (this.f26246b[i17] || bVar.k() <= f10) {
                        z11 = z12;
                    } else {
                        float fK = measuredWidth - (f11 * bVar.k());
                        if (i15 == cVar.f26234h - 1) {
                            fK += f15;
                            f15 = f10;
                        }
                        int iRound = Math.round(fK);
                        if (iRound < bVar.r()) {
                            iRound = bVar.r();
                            this.f26246b[i17] = true;
                            cVar.f26237k -= bVar.k();
                            z11 = true;
                        } else {
                            f15 += fK - iRound;
                            double d10 = f15;
                            if (d10 > 1.0d) {
                                iRound++;
                                f15 -= 1.0f;
                            } else if (d10 < -1.0d) {
                                iRound--;
                                f15 += 1.0f;
                            }
                            z11 = z12;
                        }
                        int iZ = z(i11, bVar, cVar.f26239m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewI.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        Z(i17, iMakeMeasureSpec, iZ, viewI);
                        this.f26245a.j(i17, viewI);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, measuredHeight + bVar.s() + bVar.J() + this.f26245a.g(viewI));
                    cVar.f26231e += measuredWidth + bVar.K() + bVar.Q();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.f26249e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i17]);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.f26249e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i17]);
                    }
                    if (!this.f26246b[i17] && bVar.k() > f10) {
                        float fK2 = measuredHeight3 - (bVar.k() * f14);
                        if (i15 == cVar.f26234h - 1) {
                            fK2 += f15;
                            f15 = f10;
                        }
                        int iRound2 = Math.round(fK2);
                        if (iRound2 < bVar.S()) {
                            iRound2 = bVar.S();
                            this.f26246b[i17] = true;
                            cVar.f26237k -= bVar.k();
                            z11 = true;
                        } else {
                            f15 += fK2 - iRound2;
                            double d11 = f15;
                            if (d11 > 1.0d) {
                                iRound2++;
                                f15 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iRound2--;
                                f15 += 1.0f;
                            }
                        }
                        int iA = A(i10, bVar, cVar.f26239m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewI.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        Z(i17, iA, iMakeMeasureSpec2, viewI);
                        this.f26245a.j(i17, viewI);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, measuredWidth3 + bVar.K() + bVar.Q() + this.f26245a.g(viewI));
                    cVar.f26231e += measuredHeight3 + bVar.s() + bVar.J();
                    f11 = f14;
                }
                cVar.f26233g = Math.max(cVar.f26233g, iMax);
                i16 = iMax;
            }
            i15++;
            f14 = f11;
            f13 = f10;
        }
        if (!z11 || i14 == cVar.f26231e) {
            return;
        }
        T(i10, i11, cVar, i12, i13, true);
    }

    private int[] U(int i10, List<c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        int i11 = 0;
        for (c cVar : list) {
            int i12 = cVar.f26252a;
            iArr[i11] = i12;
            sparseIntArray.append(i12, cVar.f26253b);
            i11++;
        }
        return iArr;
    }

    private void V(View view, int i10, int i11) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i10 - bVar.K()) - bVar.Q()) - this.f26245a.g(view), bVar.r()), bVar.B());
        long[] jArr = this.f26249e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i11]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        Z(i11, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f26245a.j(i11, view);
    }

    private void W(View view, int i10, int i11) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i10 - bVar.s()) - bVar.J()) - this.f26245a.g(view), bVar.S()), bVar.T());
        long[] jArr = this.f26249e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? y(jArr[i11]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Z(i11, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f26245a.j(i11, view);
    }

    private void Z(int i10, int i11, int i12, View view) {
        long[] jArr = this.f26248d;
        if (jArr != null) {
            jArr[i10] = S(i11, i12);
        }
        long[] jArr2 = this.f26249e;
        if (jArr2 != null) {
            jArr2[i10] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<com.google.android.flexbox.c> list, com.google.android.flexbox.c cVar, int i10, int i11) {
        cVar.f26239m = i11;
        this.f26245a.h(cVar);
        cVar.f26242p = i10;
        list.add(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    private void i(View view, int i10) {
        boolean z10;
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z11 = true;
        if (measuredWidth >= bVar.r()) {
            if (measuredWidth > bVar.B()) {
                measuredWidth = bVar.B();
            } else {
                z10 = false;
            }
            if (measuredHeight < bVar.S()) {
                measuredHeight = bVar.S();
            } else if (measuredHeight > bVar.T()) {
                measuredHeight = bVar.T();
            } else {
                z11 = z10;
            }
            if (z11) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                Z(i10, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f26245a.j(i10, view);
            }
        }
        measuredWidth = bVar.r();
        z10 = true;
        if (measuredHeight < bVar.S()) {
            measuredHeight = bVar.S();
        } else if (measuredHeight > bVar.T()) {
            measuredHeight = bVar.T();
        } else {
            z11 = z10;
        }
        if (z11) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            Z(i10, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.f26245a.j(i10, view);
        }
    }

    private List<com.google.android.flexbox.c> k(List<com.google.android.flexbox.c> list, int i10, int i11) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.c cVar = new com.google.android.flexbox.c();
        cVar.f26233g = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add(list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private List<c> l(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f26245a.e(i11).getLayoutParams();
            c cVar = new c();
            cVar.f26253b = bVar.getOrder();
            cVar.f26252a = i11;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void r(int i10) {
        boolean[] zArr = this.f26246b;
        if (zArr == null) {
            this.f26246b = new boolean[Math.max(i10, 10)];
        } else if (zArr.length < i10) {
            this.f26246b = new boolean[Math.max(zArr.length * 2, i10)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void v(CompoundButton compoundButton) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) compoundButton.getLayoutParams();
        int iR = bVar.r();
        int iS = bVar.S();
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        int minimumWidth = drawableA == null ? 0 : drawableA.getMinimumWidth();
        int minimumHeight = drawableA != null ? drawableA.getMinimumHeight() : 0;
        if (iR == -1) {
            iR = minimumWidth;
        }
        bVar.I(iR);
        if (iS == -1) {
            iS = minimumHeight;
        }
        bVar.t(iS);
    }

    private void w(int i10, int i11, com.google.android.flexbox.c cVar, int i12, int i13, boolean z10) {
        int i14;
        float f10;
        float f11;
        boolean z11;
        int i15;
        int iMax;
        double d10;
        double d11;
        float f12 = cVar.f26236j;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i12 < (i14 = cVar.f26231e)) {
            return;
        }
        float f14 = (i12 - i14) / f12;
        cVar.f26231e = i13 + cVar.f26232f;
        if (!z10) {
            cVar.f26233g = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z12 = false;
        int i17 = 0;
        float f15 = 0.0f;
        while (i16 < cVar.f26234h) {
            int i18 = cVar.f26241o + i16;
            View viewI = this.f26245a.i(i18);
            if (viewI == null || viewI.getVisibility() == 8) {
                f10 = f13;
                f11 = f14;
                z11 = z12;
                i15 = i16;
            } else {
                com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewI.getLayoutParams();
                int flexDirection = this.f26245a.getFlexDirection();
                f10 = f13;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.f26249e;
                    f11 = f14;
                    z11 = z12;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i18]);
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.f26249e;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i18]);
                    }
                    if (this.f26246b[i18] || bVar.u() <= f10) {
                        i15 = i16;
                    } else {
                        float fU = measuredWidth + (bVar.u() * f11);
                        if (i16 == cVar.f26234h - 1) {
                            fU += f15;
                            f15 = f10;
                        }
                        int iRound = Math.round(fU);
                        if (iRound > bVar.B()) {
                            iRound = bVar.B();
                            this.f26246b[i18] = true;
                            cVar.f26236j -= bVar.u();
                            z11 = true;
                            i15 = i16;
                        } else {
                            f15 += fU - iRound;
                            i15 = i16;
                            double d12 = f15;
                            if (d12 > 1.0d) {
                                iRound++;
                                d10 = d12 - 1.0d;
                            } else if (d12 < -1.0d) {
                                iRound--;
                                d10 = d12 + 1.0d;
                            }
                            f15 = (float) d10;
                        }
                        int iZ = z(i11, bVar, cVar.f26239m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewI.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        Z(i18, iMakeMeasureSpec, iZ, viewI);
                        this.f26245a.j(i18, viewI);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i17, measuredHeight + bVar.s() + bVar.J() + this.f26245a.g(viewI));
                    cVar.f26231e += measuredWidth + bVar.K() + bVar.Q();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.f26249e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i18]);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.f26249e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i18]);
                    }
                    if (!this.f26246b[i18] && bVar.u() > f10) {
                        float fU2 = measuredHeight3 + (bVar.u() * f14);
                        if (i16 == cVar.f26234h - 1) {
                            fU2 += f15;
                            f15 = f10;
                        }
                        int iRound2 = Math.round(fU2);
                        if (iRound2 > bVar.T()) {
                            iRound2 = bVar.T();
                            this.f26246b[i18] = true;
                            cVar.f26236j -= bVar.u();
                            z12 = true;
                        } else {
                            f15 += fU2 - iRound2;
                            double d13 = f15;
                            if (d13 > 1.0d) {
                                iRound2++;
                                d11 = d13 - 1.0d;
                            } else if (d13 < -1.0d) {
                                iRound2--;
                                d11 = d13 + 1.0d;
                            }
                            f15 = (float) d11;
                        }
                        int iA = A(i10, bVar, cVar.f26239m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewI.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        Z(i18, iA, iMakeMeasureSpec2, viewI);
                        this.f26245a.j(i18, viewI);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i17, measuredWidth3 + bVar.K() + bVar.Q() + this.f26245a.g(viewI));
                    cVar.f26231e += measuredHeight3 + bVar.s() + bVar.J();
                    f11 = f14;
                    z11 = z12;
                    i15 = i16;
                }
                cVar.f26233g = Math.max(cVar.f26233g, iMax);
                i17 = iMax;
            }
            i16 = i15 + 1;
            f14 = f11;
            z12 = z11;
            f13 = f10;
        }
        if (!z12 || i14 == cVar.f26231e) {
            return;
        }
        w(i10, i11, cVar, i12, i13, true);
    }

    private int z(int i10, com.google.android.flexbox.b bVar, int i11) {
        com.google.android.flexbox.a aVar = this.f26245a;
        int iF = aVar.f(i10, aVar.getPaddingTop() + this.f26245a.getPaddingBottom() + bVar.s() + bVar.J() + i11, bVar.g());
        int size = View.MeasureSpec.getSize(iF);
        if (size > bVar.T()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.T(), View.MeasureSpec.getMode(iF));
        }
        return size < bVar.S() ? View.MeasureSpec.makeMeasureSpec(bVar.S(), View.MeasureSpec.getMode(iF)) : iF;
    }

    boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f26245a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View viewE = this.f26245a.e(i10);
            if (viewE != null && ((com.google.android.flexbox.b) viewE.getLayoutParams()).getOrder() != sparseIntArray.get(i10)) {
                return true;
            }
        }
        return false;
    }

    void Q(View view, com.google.android.flexbox.c cVar, int i10, int i11, int i12, int i13) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int alignItems = this.f26245a.getAlignItems();
        if (bVar.i() != -1) {
            alignItems = bVar.i();
        }
        int i14 = cVar.f26233g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f26245a.getFlexWrap() == 2) {
                    view.layout(i10, (i11 - i14) + view.getMeasuredHeight() + bVar.s(), i12, (i13 - i14) + view.getMeasuredHeight() + bVar.s());
                    return;
                } else {
                    int i15 = i11 + i14;
                    view.layout(i10, (i15 - view.getMeasuredHeight()) - bVar.J(), i12, i15 - bVar.J());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i14 - view.getMeasuredHeight()) + bVar.s()) - bVar.J()) / 2;
                if (this.f26245a.getFlexWrap() != 2) {
                    int i16 = i11 + measuredHeight;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                } else {
                    int i17 = i11 - measuredHeight;
                    view.layout(i10, i17, i12, view.getMeasuredHeight() + i17);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f26245a.getFlexWrap() != 2) {
                    int iMax = Math.max(cVar.f26238l - view.getBaseline(), bVar.s());
                    view.layout(i10, i11 + iMax, i12, i13 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((cVar.f26238l - view.getMeasuredHeight()) + view.getBaseline(), bVar.J());
                    view.layout(i10, i11 - iMax2, i12, i13 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f26245a.getFlexWrap() != 2) {
            view.layout(i10, i11 + bVar.s(), i12, i13 + bVar.s());
        } else {
            view.layout(i10, i11 - bVar.J(), i12, i13 - bVar.J());
        }
    }

    void R(View view, com.google.android.flexbox.c cVar, boolean z10, int i10, int i11, int i12, int i13) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int alignItems = this.f26245a.getAlignItems();
        if (bVar.i() != -1) {
            alignItems = bVar.i();
        }
        int i14 = cVar.f26233g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z10) {
                    view.layout((i10 - i14) + view.getMeasuredWidth() + bVar.K(), i11, (i12 - i14) + view.getMeasuredWidth() + bVar.K(), i13);
                    return;
                } else {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - bVar.Q(), i11, ((i12 + i14) - view.getMeasuredWidth()) - bVar.Q(), i13);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i14 - view.getMeasuredWidth()) + C4526v.b(marginLayoutParams)) - C4526v.a(marginLayoutParams)) / 2;
                if (z10) {
                    view.layout(i10 - measuredWidth, i11, i12 - measuredWidth, i13);
                    return;
                } else {
                    view.layout(i10 + measuredWidth, i11, i12 + measuredWidth, i13);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z10) {
            view.layout(i10 - bVar.Q(), i11, i12 - bVar.Q(), i13);
        } else {
            view.layout(i10 + bVar.K(), i11, i12 + bVar.K(), i13);
        }
    }

    long S(int i10, int i11) {
        return (((long) i10) & 4294967295L) | (((long) i11) << 32);
    }

    void X() {
        Y(0);
    }

    void Y(int i10) {
        View viewI;
        if (i10 >= this.f26245a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f26245a.getFlexDirection();
        if (this.f26245a.getAlignItems() != 4) {
            for (com.google.android.flexbox.c cVar : this.f26245a.getFlexLinesInternal()) {
                for (Integer num : cVar.f26240n) {
                    View viewI2 = this.f26245a.i(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        W(viewI2, cVar.f26233g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        V(viewI2, cVar.f26233g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f26247c;
        List<com.google.android.flexbox.c> flexLinesInternal = this.f26245a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
            com.google.android.flexbox.c cVar2 = flexLinesInternal.get(i11);
            int i12 = cVar2.f26234h;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = cVar2.f26241o + i13;
                if (i13 < this.f26245a.getFlexItemCount() && (viewI = this.f26245a.i(i14)) != null && viewI.getVisibility() != 8) {
                    com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewI.getLayoutParams();
                    if (bVar.i() == -1 || bVar.i() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            W(viewI, cVar2.f26233g, i14);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            V(viewI, cVar2.f26233g, i14);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(b bVar, int i10, int i11, int i12, int i13, int i14, List<com.google.android.flexbox.c> list) {
        int i15;
        int i16;
        int i17;
        int i18;
        int iC;
        int i19;
        int i20;
        com.google.android.flexbox.c cVar;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = i10;
        boolean zL = this.f26245a.l();
        int mode = View.MeasureSpec.getMode(i26);
        int size = View.MeasureSpec.getSize(i26);
        List<com.google.android.flexbox.c> arrayList = list == null ? new ArrayList() : list;
        bVar.f26250a = arrayList;
        boolean z10 = i14 == -1;
        int iK = K(zL);
        int I10 = I(zL);
        int iJ = J(zL);
        int iH = H(zL);
        com.google.android.flexbox.c cVar2 = new com.google.android.flexbox.c();
        int i27 = i13;
        cVar2.f26241o = i27;
        int i28 = iK + I10;
        cVar2.f26231e = i28;
        int flexItemCount = this.f26245a.getFlexItemCount();
        boolean z11 = z10;
        com.google.android.flexbox.c cVar3 = cVar2;
        int i29 = Integer.MIN_VALUE;
        int i30 = 0;
        int iCombineMeasuredStates = 0;
        int i31 = 0;
        while (i27 < flexItemCount) {
            View viewI = this.f26245a.i(i27);
            if (viewI == null) {
                if (N(i27, flexItemCount, cVar3)) {
                    a(arrayList, cVar3, i27, i30);
                }
                i16 = i28;
            } else {
                i16 = i28;
                if (viewI.getVisibility() == 8) {
                    cVar3.f26235i++;
                    cVar3.f26234h++;
                    if (N(i27, flexItemCount, cVar3)) {
                        a(arrayList, cVar3, i27, i30);
                    }
                } else {
                    if (viewI instanceof CompoundButton) {
                        v((CompoundButton) viewI);
                    }
                    com.google.android.flexbox.b bVar2 = (com.google.android.flexbox.b) viewI.getLayoutParams();
                    int i32 = flexItemCount;
                    if (bVar2.i() == 4) {
                        cVar3.f26240n.add(Integer.valueOf(i27));
                    }
                    int iG = G(bVar2, zL);
                    if (bVar2.x() != -1.0f && mode == 1073741824) {
                        iG = Math.round(size * bVar2.x());
                    }
                    if (zL) {
                        iC = this.f26245a.c(i26, i16 + E(bVar2, true) + C(bVar2, true), iG);
                        i17 = i30;
                        int iF = this.f26245a.f(i11, iJ + iH + D(bVar2, true) + B(bVar2, true) + i30, F(bVar2, true));
                        viewI.measure(iC, iF);
                        Z(i27, iC, iF, viewI);
                        i18 = 0;
                    } else {
                        i17 = i30;
                        i18 = 0;
                        int iC2 = this.f26245a.c(i11, iJ + iH + D(bVar2, false) + B(bVar2, false) + i17, F(bVar2, false));
                        int iF2 = this.f26245a.f(i26, i16 + E(bVar2, false) + C(bVar2, false), iG);
                        viewI.measure(iC2, iF2);
                        Z(i27, iC2, iF2, viewI);
                        iC = iF2;
                    }
                    this.f26245a.j(i27, viewI);
                    i(viewI, i27);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewI.getMeasuredState());
                    int i33 = i18;
                    i19 = i27;
                    int i34 = iC;
                    com.google.android.flexbox.c cVar4 = cVar3;
                    int i35 = i31;
                    i20 = i17;
                    size = size;
                    if (P(viewI, mode, size, cVar3.f26231e, M(viewI, zL) + E(bVar2, zL) + C(bVar2, zL), bVar2, i19, i35, arrayList.size())) {
                        if (cVar4.c() > 0) {
                            a(arrayList, cVar4, i19 > 0 ? i19 - 1 : i33, i20);
                            i25 = i20 + cVar4.f26233g;
                        } else {
                            i25 = i20;
                        }
                        if (zL) {
                            if (bVar2.g() == -1) {
                                com.google.android.flexbox.a aVar = this.f26245a;
                                viewI.measure(i34, aVar.f(i11, aVar.getPaddingTop() + this.f26245a.getPaddingBottom() + bVar2.s() + bVar2.J() + i25, bVar2.g()));
                                i(viewI, i19);
                            }
                        } else if (bVar2.j() == -1) {
                            com.google.android.flexbox.a aVar2 = this.f26245a;
                            viewI.measure(aVar2.c(i11, aVar2.getPaddingLeft() + this.f26245a.getPaddingRight() + bVar2.K() + bVar2.Q() + i25, bVar2.j()), i34);
                            i(viewI, i19);
                        }
                        com.google.android.flexbox.c cVar5 = new com.google.android.flexbox.c();
                        cVar5.f26234h = 1;
                        i21 = i16;
                        cVar5.f26231e = i21;
                        cVar5.f26241o = i19;
                        i20 = i25;
                        i23 = Integer.MIN_VALUE;
                        cVar = cVar5;
                        i22 = i33;
                    } else {
                        cVar = cVar4;
                        i21 = i16;
                        cVar.f26234h++;
                        i22 = i35 + 1;
                        i23 = i29;
                    }
                    cVar.f26243q = (cVar.f26243q ? 1 : 0) | (bVar2.u() != 0.0f ? 1 : i33);
                    cVar.f26244r = (cVar.f26244r ? 1 : 0) | (bVar2.k() != 0.0f ? 1 : i33);
                    int[] iArr = this.f26247c;
                    if (iArr != null) {
                        iArr[i19] = arrayList.size();
                    }
                    cVar.f26231e += M(viewI, zL) + E(bVar2, zL) + C(bVar2, zL);
                    cVar.f26236j += bVar2.u();
                    cVar.f26237k += bVar2.k();
                    this.f26245a.b(viewI, i19, i22, cVar);
                    int iMax = Math.max(i23, L(viewI, zL) + D(bVar2, zL) + B(bVar2, zL) + this.f26245a.g(viewI));
                    cVar.f26233g = Math.max(cVar.f26233g, iMax);
                    if (zL) {
                        if (this.f26245a.getFlexWrap() != 2) {
                            cVar.f26238l = Math.max(cVar.f26238l, viewI.getBaseline() + bVar2.s());
                        } else {
                            cVar.f26238l = Math.max(cVar.f26238l, (viewI.getMeasuredHeight() - viewI.getBaseline()) + bVar2.J());
                        }
                    }
                    i24 = i32;
                    if (N(i19, i24, cVar)) {
                        a(arrayList, cVar, i19, i20);
                        i20 += cVar.f26233g;
                    }
                    if (i14 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).f26242p >= i14 && i19 >= i14 && !z11) {
                            i20 = -cVar.a();
                            z11 = true;
                        }
                    }
                    if (i20 > i12 && z11) {
                        i15 = iCombineMeasuredStates;
                        bVar.f26251b = i15;
                    } else {
                        i31 = i22;
                        i29 = iMax;
                    }
                }
                flexItemCount = i24;
                i27 = i19 + 1;
                i28 = i21;
                cVar3 = cVar;
                i30 = i20;
                mode = mode;
                i26 = i10;
            }
            i19 = i27;
            mode = mode;
            i24 = flexItemCount;
            i20 = i30;
            i21 = i16;
            cVar = cVar3;
            flexItemCount = i24;
            i27 = i19 + 1;
            i28 = i21;
            cVar3 = cVar;
            i30 = i20;
            mode = mode;
            i26 = i10;
        }
        i15 = iCombineMeasuredStates;
        bVar.f26251b = i15;
    }

    void c(b bVar, int i10, int i11) {
        b(bVar, i10, i11, Integer.MAX_VALUE, 0, -1, null);
    }

    void d(b bVar, int i10, int i11, int i12, int i13, List<com.google.android.flexbox.c> list) {
        b(bVar, i10, i11, i12, i13, -1, list);
    }

    void e(b bVar, int i10, int i11, int i12, int i13, List<com.google.android.flexbox.c> list) {
        b(bVar, i10, i11, i12, 0, i13, list);
    }

    void f(b bVar, int i10, int i11) {
        b(bVar, i11, i10, Integer.MAX_VALUE, 0, -1, null);
    }

    void g(b bVar, int i10, int i11, int i12, int i13, List<com.google.android.flexbox.c> list) {
        b(bVar, i11, i10, i12, i13, -1, list);
    }

    void h(b bVar, int i10, int i11, int i12, int i13, List<com.google.android.flexbox.c> list) {
        b(bVar, i11, i10, i12, 0, i13, list);
    }

    void j(List<com.google.android.flexbox.c> list, int i10) {
        int i11 = this.f26247c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.f26247c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.f26248d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }

    int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f26245a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] n(View view, int i10, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f26245a.getFlexItemCount();
        List<c> listL = l(flexItemCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof com.google.android.flexbox.b)) {
            cVar.f26253b = 1;
        } else {
            cVar.f26253b = ((com.google.android.flexbox.b) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= this.f26245a.getFlexItemCount()) {
            cVar.f26252a = flexItemCount;
        } else {
            cVar.f26252a = i10;
            while (i10 < flexItemCount) {
                listL.get(i10).f26252a++;
                i10++;
            }
        }
        listL.add(cVar);
        return U(flexItemCount + 1, listL, sparseIntArray);
    }

    void o(int i10, int i11, int i12) {
        int mode;
        int size;
        int flexDirection = this.f26245a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        }
        List<com.google.android.flexbox.c> flexLinesInternal = this.f26245a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f26245a.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f26233g = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f26245a.getAlignContent();
                if (alignContent == 1) {
                    com.google.android.flexbox.c cVar = new com.google.android.flexbox.c();
                    cVar.f26233g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, cVar);
                    return;
                }
                if (alignContent == 2) {
                    this.f26245a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f10 = 0.0f;
                    while (i13 < size4) {
                        arrayList.add(flexLinesInternal.get(i13));
                        if (i13 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.c cVar2 = new com.google.android.flexbox.c();
                            if (i13 == flexLinesInternal.size() - 2) {
                                cVar2.f26233g = Math.round(f10 + size3);
                                f10 = 0.0f;
                            } else {
                                cVar2.f26233g = Math.round(size3);
                            }
                            int i14 = cVar2.f26233g;
                            f10 += size3 - i14;
                            if (f10 > 1.0f) {
                                cVar2.f26233g = i14 + 1;
                                f10 -= 1.0f;
                            } else if (f10 < -1.0f) {
                                cVar2.f26233g = i14 - 1;
                                f10 += 1.0f;
                            }
                            arrayList.add(cVar2);
                        }
                        i13++;
                    }
                    this.f26245a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f26245a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.c cVar3 = new com.google.android.flexbox.c();
                    cVar3.f26233g = size5;
                    for (com.google.android.flexbox.c cVar4 : flexLinesInternal) {
                        arrayList2.add(cVar3);
                        arrayList2.add(cVar4);
                        arrayList2.add(cVar3);
                    }
                    this.f26245a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i13 < size7) {
                        com.google.android.flexbox.c cVar5 = flexLinesInternal.get(i13);
                        float f12 = cVar5.f26233g + size6;
                        if (i13 == flexLinesInternal.size() - 1) {
                            f12 += f11;
                            f11 = 0.0f;
                        }
                        int iRound = Math.round(f12);
                        f11 += f12 - iRound;
                        if (f11 > 1.0f) {
                            iRound++;
                            f11 -= 1.0f;
                        } else if (f11 < -1.0f) {
                            iRound--;
                            f11 += 1.0f;
                        }
                        cVar5.f26233g = iRound;
                        i13++;
                    }
                }
            }
        }
    }

    void p(int i10, int i11) {
        q(i10, i11, 0);
    }

    void q(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i13;
        int i14;
        d dVar;
        r(this.f26245a.getFlexItemCount());
        if (i12 >= this.f26245a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f26245a.getFlexDirection();
        int flexDirection2 = this.f26245a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = this.f26245a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f26245a.getPaddingLeft();
            paddingRight = this.f26245a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                size = this.f26245a.getLargestMainSize();
            }
            paddingLeft = this.f26245a.getPaddingTop();
            paddingRight = this.f26245a.getPaddingBottom();
        }
        int i15 = paddingLeft + paddingRight;
        int i16 = size;
        int[] iArr = this.f26247c;
        int i17 = iArr != null ? iArr[i12] : 0;
        List<com.google.android.flexbox.c> flexLinesInternal = this.f26245a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i17 < size2) {
            com.google.android.flexbox.c cVar = flexLinesInternal.get(i17);
            int i18 = cVar.f26231e;
            if (i18 >= i16 || !cVar.f26243q) {
                i13 = i10;
                i14 = i11;
                if (i18 <= i16 || !cVar.f26244r) {
                    dVar = this;
                } else {
                    dVar = this;
                    dVar.T(i13, i14, cVar, i16, i15, false);
                }
            } else {
                dVar = this;
                i13 = i10;
                i14 = i11;
                dVar.w(i13, i14, cVar, i16, i15, false);
            }
            i17++;
            this = dVar;
            i10 = i13;
            i11 = i14;
        }
    }

    void s(int i10) {
        int[] iArr = this.f26247c;
        if (iArr == null) {
            this.f26247c = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.f26247c = Arrays.copyOf(this.f26247c, Math.max(iArr.length * 2, i10));
        }
    }

    void t(int i10) {
        long[] jArr = this.f26248d;
        if (jArr == null) {
            this.f26248d = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f26248d = Arrays.copyOf(this.f26248d, Math.max(jArr.length * 2, i10));
        }
    }

    void u(int i10) {
        long[] jArr = this.f26249e;
        if (jArr == null) {
            this.f26249e = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f26249e = Arrays.copyOf(this.f26249e, Math.max(jArr.length * 2, i10));
        }
    }

    int x(long j10) {
        return (int) (j10 >> 32);
    }

    int y(long j10) {
        return (int) j10;
    }
}
