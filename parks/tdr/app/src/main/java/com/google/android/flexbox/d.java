package com.google.android.flexbox;

import Ta.C1312v;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlexboxHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.flexbox.a f16767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f16768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f16769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long[] f16770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long[] f16771e;

    /* JADX INFO: compiled from: FlexboxHelper.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<com.google.android.flexbox.c> f16772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16773b;

        b() {
        }

        void a() {
            this.f16772a = null;
            this.f16773b = 0;
        }
    }

    /* JADX INFO: compiled from: FlexboxHelper.java */
    private static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16775b;

        private c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i5 = this.f16775b;
            int i6 = cVar.f16775b;
            return i5 != i6 ? i5 - i6 : this.f16774a - cVar.f16774a;
        }

        public String toString() {
            return "Order{order=" + this.f16775b + ", index=" + this.f16774a + '}';
        }
    }

    d(com.google.android.flexbox.a aVar) {
        this.f16767a = aVar;
    }

    private int A(int i5, com.google.android.flexbox.b bVar, int i6) {
        com.google.android.flexbox.a aVar = this.f16767a;
        int iC = aVar.c(i5, aVar.getPaddingLeft() + this.f16767a.getPaddingRight() + bVar.K() + bVar.P() + i6, bVar.j());
        int size = View.MeasureSpec.getSize(iC);
        if (size > bVar.C()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.C(), View.MeasureSpec.getMode(iC));
        }
        return size < bVar.r() ? View.MeasureSpec.makeMeasureSpec(bVar.r(), View.MeasureSpec.getMode(iC)) : iC;
    }

    private int B(com.google.android.flexbox.b bVar, boolean z4) {
        return z4 ? bVar.J() : bVar.P();
    }

    private int C(com.google.android.flexbox.b bVar, boolean z4) {
        return z4 ? bVar.P() : bVar.J();
    }

    private int D(com.google.android.flexbox.b bVar, boolean z4) {
        return z4 ? bVar.t() : bVar.K();
    }

    private int E(com.google.android.flexbox.b bVar, boolean z4) {
        return z4 ? bVar.K() : bVar.t();
    }

    private int F(com.google.android.flexbox.b bVar, boolean z4) {
        return z4 ? bVar.g() : bVar.j();
    }

    private int G(com.google.android.flexbox.b bVar, boolean z4) {
        return z4 ? bVar.j() : bVar.g();
    }

    private int H(boolean z4) {
        return z4 ? this.f16767a.getPaddingBottom() : this.f16767a.getPaddingEnd();
    }

    private int I(boolean z4) {
        return z4 ? this.f16767a.getPaddingEnd() : this.f16767a.getPaddingBottom();
    }

    private int J(boolean z4) {
        return z4 ? this.f16767a.getPaddingTop() : this.f16767a.getPaddingStart();
    }

    private int K(boolean z4) {
        return z4 ? this.f16767a.getPaddingStart() : this.f16767a.getPaddingTop();
    }

    private int L(View view, boolean z4) {
        return z4 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int M(View view, boolean z4) {
        return z4 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean N(int i5, int i6, com.google.android.flexbox.c cVar) {
        return i5 == i6 - 1 && cVar.c() != 0;
    }

    private boolean P(View view, int i5, int i6, int i7, int i8, com.google.android.flexbox.b bVar, int i9, int i10, int i11) {
        if (this.f16767a.getFlexWrap() == 0) {
            return false;
        }
        if (bVar.z()) {
            return true;
        }
        if (i5 == 0) {
            return false;
        }
        int maxLine = this.f16767a.getMaxLine();
        if (maxLine != -1 && maxLine <= i11 + 1) {
            return false;
        }
        int iK = this.f16767a.k(view, i9, i10);
        if (iK > 0) {
            i8 += iK;
        }
        return i6 < i7 + i8;
    }

    private void T(int i5, int i6, com.google.android.flexbox.c cVar, int i7, int i8, boolean z4) {
        float f5;
        float f6;
        int iMax;
        int i9 = cVar.f16753e;
        float f7 = cVar.f16759k;
        float f8 = 0.0f;
        if (f7 <= 0.0f || i7 > i9) {
            return;
        }
        float f9 = (i9 - i7) / f7;
        cVar.f16753e = i8 + cVar.f16754f;
        if (!z4) {
            cVar.f16755g = Integer.MIN_VALUE;
        }
        int i10 = 0;
        boolean z5 = false;
        int i11 = 0;
        float f10 = 0.0f;
        while (i10 < cVar.f16756h) {
            int i12 = cVar.f16763o + i10;
            View viewI = this.f16767a.i(i12);
            if (viewI == null || viewI.getVisibility() == 8) {
                f5 = f8;
                f6 = f9;
                z5 = z5;
            } else {
                com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewI.getLayoutParams();
                int flexDirection = this.f16767a.getFlexDirection();
                f5 = f8;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.f16771e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i12]);
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.f16771e;
                    f6 = f9;
                    boolean z6 = z5;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i12]);
                    }
                    if (this.f16768b[i12] || bVar.k() <= f5) {
                        z5 = z6;
                    } else {
                        float fK = measuredWidth - (f6 * bVar.k());
                        if (i10 == cVar.f16756h - 1) {
                            fK += f10;
                            f10 = f5;
                        }
                        int iRound = Math.round(fK);
                        if (iRound < bVar.r()) {
                            iRound = bVar.r();
                            this.f16768b[i12] = true;
                            cVar.f16759k -= bVar.k();
                            z5 = true;
                        } else {
                            f10 += fK - iRound;
                            double d5 = f10;
                            if (d5 > 1.0d) {
                                iRound++;
                                f10 -= 1.0f;
                            } else if (d5 < -1.0d) {
                                iRound--;
                                f10 += 1.0f;
                            }
                            z5 = z6;
                        }
                        int iZ = z(i6, bVar, cVar.f16761m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewI.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        Z(i12, iMakeMeasureSpec, iZ, viewI);
                        this.f16767a.j(i12, viewI);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i11, measuredHeight + bVar.t() + bVar.J() + this.f16767a.g(viewI));
                    cVar.f16753e += measuredWidth + bVar.K() + bVar.P();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.f16771e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i12]);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.f16771e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i12]);
                    }
                    if (!this.f16768b[i12] && bVar.k() > f5) {
                        float fK2 = measuredHeight3 - (bVar.k() * f9);
                        if (i10 == cVar.f16756h - 1) {
                            fK2 += f10;
                            f10 = f5;
                        }
                        int iRound2 = Math.round(fK2);
                        if (iRound2 < bVar.R()) {
                            iRound2 = bVar.R();
                            this.f16768b[i12] = true;
                            cVar.f16759k -= bVar.k();
                            z5 = true;
                        } else {
                            f10 += fK2 - iRound2;
                            double d6 = f10;
                            if (d6 > 1.0d) {
                                iRound2++;
                                f10 -= 1.0f;
                            } else if (d6 < -1.0d) {
                                iRound2--;
                                f10 += 1.0f;
                            }
                        }
                        int iA = A(i5, bVar, cVar.f16761m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewI.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        Z(i12, iA, iMakeMeasureSpec2, viewI);
                        this.f16767a.j(i12, viewI);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i11, measuredWidth3 + bVar.K() + bVar.P() + this.f16767a.g(viewI));
                    cVar.f16753e += measuredHeight3 + bVar.t() + bVar.J();
                    f6 = f9;
                }
                cVar.f16755g = Math.max(cVar.f16755g, iMax);
                i11 = iMax;
            }
            i10++;
            f9 = f6;
            f8 = f5;
        }
        if (!z5 || i9 == cVar.f16753e) {
            return;
        }
        T(i5, i6, cVar, i7, i8, true);
    }

    private int[] U(int i5, List<c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i5];
        int i6 = 0;
        for (c cVar : list) {
            int i7 = cVar.f16774a;
            iArr[i6] = i7;
            sparseIntArray.append(i7, cVar.f16775b);
            i6++;
        }
        return iArr;
    }

    private void V(View view, int i5, int i6) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i5 - bVar.K()) - bVar.P()) - this.f16767a.g(view), bVar.r()), bVar.C());
        long[] jArr = this.f16771e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i6]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        Z(i6, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f16767a.j(i6, view);
    }

    private void W(View view, int i5, int i6) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i5 - bVar.t()) - bVar.J()) - this.f16767a.g(view), bVar.R()), bVar.T());
        long[] jArr = this.f16771e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? y(jArr[i6]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Z(i6, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f16767a.j(i6, view);
    }

    private void Z(int i5, int i6, int i7, View view) {
        long[] jArr = this.f16770d;
        if (jArr != null) {
            jArr[i5] = S(i6, i7);
        }
        long[] jArr2 = this.f16771e;
        if (jArr2 != null) {
            jArr2[i5] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<com.google.android.flexbox.c> list, com.google.android.flexbox.c cVar, int i5, int i6) {
        cVar.f16761m = i6;
        this.f16767a.h(cVar);
        cVar.f16764p = i5;
        list.add(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    private void i(View view, int i5) {
        boolean z4;
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z5 = true;
        if (measuredWidth >= bVar.r()) {
            if (measuredWidth > bVar.C()) {
                measuredWidth = bVar.C();
            } else {
                z4 = false;
            }
            if (measuredHeight < bVar.R()) {
                measuredHeight = bVar.R();
            } else if (measuredHeight > bVar.T()) {
                measuredHeight = bVar.T();
            } else {
                z5 = z4;
            }
            if (z5) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                Z(i5, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f16767a.j(i5, view);
            }
        }
        measuredWidth = bVar.r();
        z4 = true;
        if (measuredHeight < bVar.R()) {
            measuredHeight = bVar.R();
        } else if (measuredHeight > bVar.T()) {
            measuredHeight = bVar.T();
        } else {
            z5 = z4;
        }
        if (z5) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            Z(i5, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.f16767a.j(i5, view);
        }
    }

    private List<com.google.android.flexbox.c> k(List<com.google.android.flexbox.c> list, int i5, int i6) {
        int i7 = (i5 - i6) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.c cVar = new com.google.android.flexbox.c();
        cVar.f16755g = i7;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add(list.get(i8));
            if (i8 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private List<c> l(int i5) {
        ArrayList arrayList = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) this.f16767a.e(i6).getLayoutParams();
            c cVar = new c();
            cVar.f16775b = bVar.getOrder();
            cVar.f16774a = i6;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void r(int i5) {
        boolean[] zArr = this.f16768b;
        if (zArr == null) {
            this.f16768b = new boolean[Math.max(i5, 10)];
        } else if (zArr.length < i5) {
            this.f16768b = new boolean[Math.max(zArr.length * 2, i5)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void v(CompoundButton compoundButton) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) compoundButton.getLayoutParams();
        int iR = bVar.r();
        int iR2 = bVar.R();
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        int minimumWidth = drawableA == null ? 0 : drawableA.getMinimumWidth();
        int minimumHeight = drawableA != null ? drawableA.getMinimumHeight() : 0;
        if (iR == -1) {
            iR = minimumWidth;
        }
        bVar.G(iR);
        if (iR2 == -1) {
            iR2 = minimumHeight;
        }
        bVar.u(iR2);
    }

    private void w(int i5, int i6, com.google.android.flexbox.c cVar, int i7, int i8, boolean z4) {
        int i9;
        float f5;
        float f6;
        boolean z5;
        int i10;
        int iMax;
        double d5;
        double d6;
        float f7 = cVar.f16758j;
        float f8 = 0.0f;
        if (f7 <= 0.0f || i7 < (i9 = cVar.f16753e)) {
            return;
        }
        float f9 = (i7 - i9) / f7;
        cVar.f16753e = i8 + cVar.f16754f;
        if (!z4) {
            cVar.f16755g = Integer.MIN_VALUE;
        }
        int i11 = 0;
        boolean z6 = false;
        int i12 = 0;
        float f10 = 0.0f;
        while (i11 < cVar.f16756h) {
            int i13 = cVar.f16763o + i11;
            View viewI = this.f16767a.i(i13);
            if (viewI == null || viewI.getVisibility() == 8) {
                f5 = f8;
                f6 = f9;
                z5 = z6;
                i10 = i11;
            } else {
                com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewI.getLayoutParams();
                int flexDirection = this.f16767a.getFlexDirection();
                f5 = f8;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.f16771e;
                    f6 = f9;
                    z5 = z6;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i13]);
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.f16771e;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i13]);
                    }
                    if (this.f16768b[i13] || bVar.v() <= f5) {
                        i10 = i11;
                    } else {
                        float fV = measuredWidth + (bVar.v() * f6);
                        if (i11 == cVar.f16756h - 1) {
                            fV += f10;
                            f10 = f5;
                        }
                        int iRound = Math.round(fV);
                        if (iRound > bVar.C()) {
                            iRound = bVar.C();
                            this.f16768b[i13] = true;
                            cVar.f16758j -= bVar.v();
                            z5 = true;
                            i10 = i11;
                        } else {
                            f10 += fV - iRound;
                            i10 = i11;
                            double d7 = f10;
                            if (d7 > 1.0d) {
                                iRound++;
                                d5 = d7 - 1.0d;
                            } else if (d7 < -1.0d) {
                                iRound--;
                                d5 = d7 + 1.0d;
                            }
                            f10 = (float) d5;
                        }
                        int iZ = z(i6, bVar, cVar.f16761m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewI.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        Z(i13, iMakeMeasureSpec, iZ, viewI);
                        this.f16767a.j(i13, viewI);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i12, measuredHeight + bVar.t() + bVar.J() + this.f16767a.g(viewI));
                    cVar.f16753e += measuredWidth + bVar.K() + bVar.P();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.f16771e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i13]);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.f16771e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i13]);
                    }
                    if (!this.f16768b[i13] && bVar.v() > f5) {
                        float fV2 = measuredHeight3 + (bVar.v() * f9);
                        if (i11 == cVar.f16756h - 1) {
                            fV2 += f10;
                            f10 = f5;
                        }
                        int iRound2 = Math.round(fV2);
                        if (iRound2 > bVar.T()) {
                            iRound2 = bVar.T();
                            this.f16768b[i13] = true;
                            cVar.f16758j -= bVar.v();
                            z6 = true;
                        } else {
                            f10 += fV2 - iRound2;
                            double d8 = f10;
                            if (d8 > 1.0d) {
                                iRound2++;
                                d6 = d8 - 1.0d;
                            } else if (d8 < -1.0d) {
                                iRound2--;
                                d6 = d8 + 1.0d;
                            }
                            f10 = (float) d6;
                        }
                        int iA = A(i5, bVar, cVar.f16761m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewI.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        Z(i13, iA, iMakeMeasureSpec2, viewI);
                        this.f16767a.j(i13, viewI);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i12, measuredWidth3 + bVar.K() + bVar.P() + this.f16767a.g(viewI));
                    cVar.f16753e += measuredHeight3 + bVar.t() + bVar.J();
                    f6 = f9;
                    z5 = z6;
                    i10 = i11;
                }
                cVar.f16755g = Math.max(cVar.f16755g, iMax);
                i12 = iMax;
            }
            i11 = i10 + 1;
            f9 = f6;
            z6 = z5;
            f8 = f5;
        }
        if (!z6 || i9 == cVar.f16753e) {
            return;
        }
        w(i5, i6, cVar, i7, i8, true);
    }

    private int z(int i5, com.google.android.flexbox.b bVar, int i6) {
        com.google.android.flexbox.a aVar = this.f16767a;
        int iF = aVar.f(i5, aVar.getPaddingTop() + this.f16767a.getPaddingBottom() + bVar.t() + bVar.J() + i6, bVar.g());
        int size = View.MeasureSpec.getSize(iF);
        if (size > bVar.T()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.T(), View.MeasureSpec.getMode(iF));
        }
        return size < bVar.R() ? View.MeasureSpec.makeMeasureSpec(bVar.R(), View.MeasureSpec.getMode(iF)) : iF;
    }

    boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f16767a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i5 = 0; i5 < flexItemCount; i5++) {
            View viewE = this.f16767a.e(i5);
            if (viewE != null && ((com.google.android.flexbox.b) viewE.getLayoutParams()).getOrder() != sparseIntArray.get(i5)) {
                return true;
            }
        }
        return false;
    }

    void Q(View view, com.google.android.flexbox.c cVar, int i5, int i6, int i7, int i8) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int alignItems = this.f16767a.getAlignItems();
        if (bVar.i() != -1) {
            alignItems = bVar.i();
        }
        int i9 = cVar.f16755g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f16767a.getFlexWrap() == 2) {
                    view.layout(i5, (i6 - i9) + view.getMeasuredHeight() + bVar.t(), i7, (i8 - i9) + view.getMeasuredHeight() + bVar.t());
                    return;
                } else {
                    int i10 = i6 + i9;
                    view.layout(i5, (i10 - view.getMeasuredHeight()) - bVar.J(), i7, i10 - bVar.J());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i9 - view.getMeasuredHeight()) + bVar.t()) - bVar.J()) / 2;
                if (this.f16767a.getFlexWrap() != 2) {
                    int i11 = i6 + measuredHeight;
                    view.layout(i5, i11, i7, view.getMeasuredHeight() + i11);
                    return;
                } else {
                    int i12 = i6 - measuredHeight;
                    view.layout(i5, i12, i7, view.getMeasuredHeight() + i12);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f16767a.getFlexWrap() != 2) {
                    int iMax = Math.max(cVar.f16760l - view.getBaseline(), bVar.t());
                    view.layout(i5, i6 + iMax, i7, i8 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((cVar.f16760l - view.getMeasuredHeight()) + view.getBaseline(), bVar.J());
                    view.layout(i5, i6 - iMax2, i7, i8 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f16767a.getFlexWrap() != 2) {
            view.layout(i5, i6 + bVar.t(), i7, i8 + bVar.t());
        } else {
            view.layout(i5, i6 - bVar.J(), i7, i8 - bVar.J());
        }
    }

    void R(View view, com.google.android.flexbox.c cVar, boolean z4, int i5, int i6, int i7, int i8) {
        com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) view.getLayoutParams();
        int alignItems = this.f16767a.getAlignItems();
        if (bVar.i() != -1) {
            alignItems = bVar.i();
        }
        int i9 = cVar.f16755g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z4) {
                    view.layout((i5 - i9) + view.getMeasuredWidth() + bVar.K(), i6, (i7 - i9) + view.getMeasuredWidth() + bVar.K(), i8);
                    return;
                } else {
                    view.layout(((i5 + i9) - view.getMeasuredWidth()) - bVar.P(), i6, ((i7 + i9) - view.getMeasuredWidth()) - bVar.P(), i8);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i9 - view.getMeasuredWidth()) + C1312v.b(marginLayoutParams)) - C1312v.a(marginLayoutParams)) / 2;
                if (z4) {
                    view.layout(i5 - measuredWidth, i6, i7 - measuredWidth, i8);
                    return;
                } else {
                    view.layout(i5 + measuredWidth, i6, i7 + measuredWidth, i8);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z4) {
            view.layout(i5 - bVar.P(), i6, i7 - bVar.P(), i8);
        } else {
            view.layout(i5 + bVar.K(), i6, i7 + bVar.K(), i8);
        }
    }

    long S(int i5, int i6) {
        return (((long) i5) & 4294967295L) | (((long) i6) << 32);
    }

    void X() {
        Y(0);
    }

    void Y(int i5) {
        View viewI;
        if (i5 >= this.f16767a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f16767a.getFlexDirection();
        if (this.f16767a.getAlignItems() != 4) {
            for (com.google.android.flexbox.c cVar : this.f16767a.getFlexLinesInternal()) {
                for (Integer num : cVar.f16762n) {
                    View viewI2 = this.f16767a.i(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        W(viewI2, cVar.f16755g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        V(viewI2, cVar.f16755g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f16769c;
        List<com.google.android.flexbox.c> flexLinesInternal = this.f16767a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i6 = iArr != null ? iArr[i5] : 0; i6 < size; i6++) {
            com.google.android.flexbox.c cVar2 = flexLinesInternal.get(i6);
            int i7 = cVar2.f16756h;
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = cVar2.f16763o + i8;
                if (i8 < this.f16767a.getFlexItemCount() && (viewI = this.f16767a.i(i9)) != null && viewI.getVisibility() != 8) {
                    com.google.android.flexbox.b bVar = (com.google.android.flexbox.b) viewI.getLayoutParams();
                    if (bVar.i() == -1 || bVar.i() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            W(viewI, cVar2.f16755g, i9);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            V(viewI, cVar2.f16755g, i9);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(b bVar, int i5, int i6, int i7, int i8, int i9, List<com.google.android.flexbox.c> list) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iC;
        int i14;
        int i15;
        com.google.android.flexbox.c cVar;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = i5;
        boolean zL = this.f16767a.l();
        int mode = View.MeasureSpec.getMode(i21);
        int size = View.MeasureSpec.getSize(i21);
        List<com.google.android.flexbox.c> arrayList = list == null ? new ArrayList() : list;
        bVar.f16772a = arrayList;
        boolean z4 = i9 == -1;
        int iK = K(zL);
        int I4 = I(zL);
        int iJ = J(zL);
        int iH = H(zL);
        com.google.android.flexbox.c cVar2 = new com.google.android.flexbox.c();
        int i22 = i8;
        cVar2.f16763o = i22;
        int i23 = iK + I4;
        cVar2.f16753e = i23;
        int flexItemCount = this.f16767a.getFlexItemCount();
        boolean z5 = z4;
        com.google.android.flexbox.c cVar3 = cVar2;
        int i24 = Integer.MIN_VALUE;
        int i25 = 0;
        int iCombineMeasuredStates = 0;
        int i26 = 0;
        while (i22 < flexItemCount) {
            View viewI = this.f16767a.i(i22);
            if (viewI == null) {
                if (N(i22, flexItemCount, cVar3)) {
                    a(arrayList, cVar3, i22, i25);
                }
                i11 = i23;
            } else {
                i11 = i23;
                if (viewI.getVisibility() == 8) {
                    cVar3.f16757i++;
                    cVar3.f16756h++;
                    if (N(i22, flexItemCount, cVar3)) {
                        a(arrayList, cVar3, i22, i25);
                    }
                } else {
                    if (viewI instanceof CompoundButton) {
                        v((CompoundButton) viewI);
                    }
                    com.google.android.flexbox.b bVar2 = (com.google.android.flexbox.b) viewI.getLayoutParams();
                    int i27 = flexItemCount;
                    if (bVar2.i() == 4) {
                        cVar3.f16762n.add(Integer.valueOf(i22));
                    }
                    int iG = G(bVar2, zL);
                    if (bVar2.y() != -1.0f && mode == 1073741824) {
                        iG = Math.round(size * bVar2.y());
                    }
                    if (zL) {
                        iC = this.f16767a.c(i21, i11 + E(bVar2, true) + C(bVar2, true), iG);
                        i12 = i25;
                        int iF = this.f16767a.f(i6, iJ + iH + D(bVar2, true) + B(bVar2, true) + i25, F(bVar2, true));
                        viewI.measure(iC, iF);
                        Z(i22, iC, iF, viewI);
                        i13 = 0;
                    } else {
                        i12 = i25;
                        i13 = 0;
                        int iC2 = this.f16767a.c(i6, iJ + iH + D(bVar2, false) + B(bVar2, false) + i12, F(bVar2, false));
                        int iF2 = this.f16767a.f(i21, i11 + E(bVar2, false) + C(bVar2, false), iG);
                        viewI.measure(iC2, iF2);
                        Z(i22, iC2, iF2, viewI);
                        iC = iF2;
                    }
                    this.f16767a.j(i22, viewI);
                    i(viewI, i22);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewI.getMeasuredState());
                    int i28 = i13;
                    i14 = i22;
                    int i29 = iC;
                    com.google.android.flexbox.c cVar4 = cVar3;
                    int i30 = i26;
                    i15 = i12;
                    size = size;
                    if (P(viewI, mode, size, cVar3.f16753e, M(viewI, zL) + E(bVar2, zL) + C(bVar2, zL), bVar2, i14, i30, arrayList.size())) {
                        if (cVar4.c() > 0) {
                            a(arrayList, cVar4, i14 > 0 ? i14 - 1 : i28, i15);
                            i20 = i15 + cVar4.f16755g;
                        } else {
                            i20 = i15;
                        }
                        if (zL) {
                            if (bVar2.g() == -1) {
                                com.google.android.flexbox.a aVar = this.f16767a;
                                viewI.measure(i29, aVar.f(i6, aVar.getPaddingTop() + this.f16767a.getPaddingBottom() + bVar2.t() + bVar2.J() + i20, bVar2.g()));
                                i(viewI, i14);
                            }
                        } else if (bVar2.j() == -1) {
                            com.google.android.flexbox.a aVar2 = this.f16767a;
                            viewI.measure(aVar2.c(i6, aVar2.getPaddingLeft() + this.f16767a.getPaddingRight() + bVar2.K() + bVar2.P() + i20, bVar2.j()), i29);
                            i(viewI, i14);
                        }
                        com.google.android.flexbox.c cVar5 = new com.google.android.flexbox.c();
                        cVar5.f16756h = 1;
                        i16 = i11;
                        cVar5.f16753e = i16;
                        cVar5.f16763o = i14;
                        i15 = i20;
                        i18 = Integer.MIN_VALUE;
                        cVar = cVar5;
                        i17 = i28;
                    } else {
                        cVar = cVar4;
                        i16 = i11;
                        cVar.f16756h++;
                        i17 = i30 + 1;
                        i18 = i24;
                    }
                    cVar.f16765q = (cVar.f16765q ? 1 : 0) | (bVar2.v() != 0.0f ? 1 : i28);
                    cVar.f16766r = (cVar.f16766r ? 1 : 0) | (bVar2.k() != 0.0f ? 1 : i28);
                    int[] iArr = this.f16769c;
                    if (iArr != null) {
                        iArr[i14] = arrayList.size();
                    }
                    cVar.f16753e += M(viewI, zL) + E(bVar2, zL) + C(bVar2, zL);
                    cVar.f16758j += bVar2.v();
                    cVar.f16759k += bVar2.k();
                    this.f16767a.b(viewI, i14, i17, cVar);
                    int iMax = Math.max(i18, L(viewI, zL) + D(bVar2, zL) + B(bVar2, zL) + this.f16767a.g(viewI));
                    cVar.f16755g = Math.max(cVar.f16755g, iMax);
                    if (zL) {
                        if (this.f16767a.getFlexWrap() != 2) {
                            cVar.f16760l = Math.max(cVar.f16760l, viewI.getBaseline() + bVar2.t());
                        } else {
                            cVar.f16760l = Math.max(cVar.f16760l, (viewI.getMeasuredHeight() - viewI.getBaseline()) + bVar2.J());
                        }
                    }
                    i19 = i27;
                    if (N(i14, i19, cVar)) {
                        a(arrayList, cVar, i14, i15);
                        i15 += cVar.f16755g;
                    }
                    if (i9 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).f16764p >= i9 && i14 >= i9 && !z5) {
                            i15 = -cVar.a();
                            z5 = true;
                        }
                    }
                    if (i15 > i7 && z5) {
                        i10 = iCombineMeasuredStates;
                        bVar.f16773b = i10;
                    } else {
                        i26 = i17;
                        i24 = iMax;
                    }
                }
                flexItemCount = i19;
                i22 = i14 + 1;
                i23 = i16;
                cVar3 = cVar;
                i25 = i15;
                mode = mode;
                i21 = i5;
            }
            i14 = i22;
            mode = mode;
            i19 = flexItemCount;
            i15 = i25;
            i16 = i11;
            cVar = cVar3;
            flexItemCount = i19;
            i22 = i14 + 1;
            i23 = i16;
            cVar3 = cVar;
            i25 = i15;
            mode = mode;
            i21 = i5;
        }
        i10 = iCombineMeasuredStates;
        bVar.f16773b = i10;
    }

    void c(b bVar, int i5, int i6) {
        b(bVar, i5, i6, Integer.MAX_VALUE, 0, -1, null);
    }

    void d(b bVar, int i5, int i6, int i7, int i8, List<com.google.android.flexbox.c> list) {
        b(bVar, i5, i6, i7, i8, -1, list);
    }

    void e(b bVar, int i5, int i6, int i7, int i8, List<com.google.android.flexbox.c> list) {
        b(bVar, i5, i6, i7, 0, i8, list);
    }

    void f(b bVar, int i5, int i6) {
        b(bVar, i6, i5, Integer.MAX_VALUE, 0, -1, null);
    }

    void g(b bVar, int i5, int i6, int i7, int i8, List<com.google.android.flexbox.c> list) {
        b(bVar, i6, i5, i7, i8, -1, list);
    }

    void h(b bVar, int i5, int i6, int i7, int i8, List<com.google.android.flexbox.c> list) {
        b(bVar, i6, i5, i7, 0, i8, list);
    }

    void j(List<com.google.android.flexbox.c> list, int i5) {
        int i6 = this.f16769c[i5];
        if (i6 == -1) {
            i6 = 0;
        }
        if (list.size() > i6) {
            list.subList(i6, list.size()).clear();
        }
        int[] iArr = this.f16769c;
        int length = iArr.length - 1;
        if (i5 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i5, length, -1);
        }
        long[] jArr = this.f16770d;
        int length2 = jArr.length - 1;
        if (i5 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i5, length2, 0L);
        }
    }

    int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f16767a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] n(View view, int i5, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f16767a.getFlexItemCount();
        List<c> listL = l(flexItemCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof com.google.android.flexbox.b)) {
            cVar.f16775b = 1;
        } else {
            cVar.f16775b = ((com.google.android.flexbox.b) layoutParams).getOrder();
        }
        if (i5 == -1 || i5 == flexItemCount || i5 >= this.f16767a.getFlexItemCount()) {
            cVar.f16774a = flexItemCount;
        } else {
            cVar.f16774a = i5;
            while (i5 < flexItemCount) {
                listL.get(i5).f16774a++;
                i5++;
            }
        }
        listL.add(cVar);
        return U(flexItemCount + 1, listL, sparseIntArray);
    }

    void o(int i5, int i6, int i7) {
        int mode;
        int size;
        int flexDirection = this.f16767a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i6);
            int size2 = View.MeasureSpec.getSize(i6);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i5);
            size = View.MeasureSpec.getSize(i5);
        }
        List<com.google.android.flexbox.c> flexLinesInternal = this.f16767a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f16767a.getSumOfCrossSize() + i7;
            int i8 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f16755g = size - i7;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f16767a.getAlignContent();
                if (alignContent == 1) {
                    com.google.android.flexbox.c cVar = new com.google.android.flexbox.c();
                    cVar.f16755g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, cVar);
                    return;
                }
                if (alignContent == 2) {
                    this.f16767a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f5 = 0.0f;
                    while (i8 < size4) {
                        arrayList.add(flexLinesInternal.get(i8));
                        if (i8 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.c cVar2 = new com.google.android.flexbox.c();
                            if (i8 == flexLinesInternal.size() - 2) {
                                cVar2.f16755g = Math.round(f5 + size3);
                                f5 = 0.0f;
                            } else {
                                cVar2.f16755g = Math.round(size3);
                            }
                            int i9 = cVar2.f16755g;
                            f5 += size3 - i9;
                            if (f5 > 1.0f) {
                                cVar2.f16755g = i9 + 1;
                                f5 -= 1.0f;
                            } else if (f5 < -1.0f) {
                                cVar2.f16755g = i9 - 1;
                                f5 += 1.0f;
                            }
                            arrayList.add(cVar2);
                        }
                        i8++;
                    }
                    this.f16767a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f16767a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.c cVar3 = new com.google.android.flexbox.c();
                    cVar3.f16755g = size5;
                    for (com.google.android.flexbox.c cVar4 : flexLinesInternal) {
                        arrayList2.add(cVar3);
                        arrayList2.add(cVar4);
                        arrayList2.add(cVar3);
                    }
                    this.f16767a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f6 = 0.0f;
                    while (i8 < size7) {
                        com.google.android.flexbox.c cVar5 = flexLinesInternal.get(i8);
                        float f7 = cVar5.f16755g + size6;
                        if (i8 == flexLinesInternal.size() - 1) {
                            f7 += f6;
                            f6 = 0.0f;
                        }
                        int iRound = Math.round(f7);
                        f6 += f7 - iRound;
                        if (f6 > 1.0f) {
                            iRound++;
                            f6 -= 1.0f;
                        } else if (f6 < -1.0f) {
                            iRound--;
                            f6 += 1.0f;
                        }
                        cVar5.f16755g = iRound;
                        i8++;
                    }
                }
            }
        }
    }

    void p(int i5, int i6) {
        q(i5, i6, 0);
    }

    void q(int i5, int i6, int i7) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i8;
        int i9;
        d dVar;
        r(this.f16767a.getFlexItemCount());
        if (i7 >= this.f16767a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f16767a.getFlexDirection();
        int flexDirection2 = this.f16767a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i5);
            size = View.MeasureSpec.getSize(i5);
            int largestMainSize = this.f16767a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f16767a.getPaddingLeft();
            paddingRight = this.f16767a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i6);
            size = View.MeasureSpec.getSize(i6);
            if (mode2 != 1073741824) {
                size = this.f16767a.getLargestMainSize();
            }
            paddingLeft = this.f16767a.getPaddingTop();
            paddingRight = this.f16767a.getPaddingBottom();
        }
        int i10 = paddingLeft + paddingRight;
        int i11 = size;
        int[] iArr = this.f16769c;
        int i12 = iArr != null ? iArr[i7] : 0;
        List<com.google.android.flexbox.c> flexLinesInternal = this.f16767a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i12 < size2) {
            com.google.android.flexbox.c cVar = flexLinesInternal.get(i12);
            int i13 = cVar.f16753e;
            if (i13 >= i11 || !cVar.f16765q) {
                i8 = i5;
                i9 = i6;
                if (i13 <= i11 || !cVar.f16766r) {
                    dVar = this;
                } else {
                    dVar = this;
                    dVar.T(i8, i9, cVar, i11, i10, false);
                }
            } else {
                dVar = this;
                i8 = i5;
                i9 = i6;
                dVar.w(i8, i9, cVar, i11, i10, false);
            }
            i12++;
            this = dVar;
            i5 = i8;
            i6 = i9;
        }
    }

    void s(int i5) {
        int[] iArr = this.f16769c;
        if (iArr == null) {
            this.f16769c = new int[Math.max(i5, 10)];
        } else if (iArr.length < i5) {
            this.f16769c = Arrays.copyOf(this.f16769c, Math.max(iArr.length * 2, i5));
        }
    }

    void t(int i5) {
        long[] jArr = this.f16770d;
        if (jArr == null) {
            this.f16770d = new long[Math.max(i5, 10)];
        } else if (jArr.length < i5) {
            this.f16770d = Arrays.copyOf(this.f16770d, Math.max(jArr.length * 2, i5));
        }
    }

    void u(int i5) {
        long[] jArr = this.f16771e;
        if (jArr == null) {
            this.f16771e = new long[Math.max(i5, 10)];
        } else if (jArr.length < i5) {
            this.f16771e = Arrays.copyOf(this.f16771e, Math.max(jArr.length * 2, i5));
        }
    }

    int x(long j5) {
        return (int) (j5 >> 32);
    }

    int y(long j5) {
        return (int) j5;
    }
}
