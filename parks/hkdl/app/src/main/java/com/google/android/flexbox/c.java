package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.view.p;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class c {
    private final com.google.android.flexbox.a a;
    private boolean[] b;
    int[] c;
    long[] d;
    private long[] e;

    static class b {
        List<com.google.android.flexbox.b> a;
        int b;

        b() {
        }

        void a() {
            this.a = null;
            this.b = 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.c$c, reason: collision with other inner class name */
    private static class C0018c implements Comparable<C0018c> {
        int a;
        int b;

        private C0018c() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0018c c0018c) {
            int i = this.b;
            int i2 = c0018c.b;
            return i != i2 ? i - i2 : this.a - c0018c.a;
        }

        public String toString() {
            return "Order{order=" + this.b + ", index=" + this.a + '}';
        }
    }

    c(com.google.android.flexbox.a aVar) {
        this.a = aVar;
    }

    private int A(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.a aVar = this.a;
        int childWidthMeasureSpec = aVar.getChildWidthMeasureSpec(i, aVar.getPaddingLeft() + this.a.getPaddingRight() + flexItem.R1() + flexItem.Y1() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.v1()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.v1(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        return size < flexItem.f() ? View.MeasureSpec.makeMeasureSpec(flexItem.f(), View.MeasureSpec.getMode(childWidthMeasureSpec)) : childWidthMeasureSpec;
    }

    private int B(FlexItem flexItem, boolean z) {
        return z ? flexItem.W() : flexItem.Y1();
    }

    private int C(FlexItem flexItem, boolean z) {
        return z ? flexItem.Y1() : flexItem.W();
    }

    private int D(FlexItem flexItem, boolean z) {
        return z ? flexItem.q() : flexItem.R1();
    }

    private int E(FlexItem flexItem, boolean z) {
        return z ? flexItem.R1() : flexItem.q();
    }

    private int F(FlexItem flexItem, boolean z) {
        return z ? flexItem.getHeight() : flexItem.getWidth();
    }

    private int G(FlexItem flexItem, boolean z) {
        return z ? flexItem.getWidth() : flexItem.getHeight();
    }

    private int H(boolean z) {
        return z ? this.a.getPaddingBottom() : this.a.getPaddingEnd();
    }

    private int I(boolean z) {
        return z ? this.a.getPaddingEnd() : this.a.getPaddingBottom();
    }

    private int J(boolean z) {
        return z ? this.a.getPaddingTop() : this.a.getPaddingStart();
    }

    private int K(boolean z) {
        return z ? this.a.getPaddingStart() : this.a.getPaddingTop();
    }

    private int L(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int M(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean N(int i, int i2, com.google.android.flexbox.b bVar) {
        return i == i2 - 1 && bVar.c() != 0;
    }

    private boolean P(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.r1()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.a.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int decorationLengthMainAxis = this.a.getDecorationLengthMainAxis(view, i5, i6);
        if (decorationLengthMainAxis > 0) {
            i4 += decorationLengthMainAxis;
        }
        return i2 < i3 + i4;
    }

    private void T(int i, int i2, com.google.android.flexbox.b bVar, int i3, int i4, boolean z) {
        float f;
        float f2;
        int iMax;
        int i5 = bVar.e;
        float f3 = bVar.k;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 > i5) {
            return;
        }
        float f5 = (i5 - i3) / f3;
        bVar.e = i4 + bVar.f;
        if (!z) {
            bVar.g = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < bVar.h) {
            int i8 = bVar.o + i6;
            View reorderedFlexItemAt = this.a.getReorderedFlexItemAt(i8);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = this.a.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i8]);
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    f2 = f5;
                    boolean z3 = z2;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i8]);
                    }
                    if (this.b[i8] || flexItem.K0() <= f) {
                        z2 = z3;
                    } else {
                        float fK0 = measuredWidth - (f2 * flexItem.K0());
                        if (i6 == bVar.h - 1) {
                            fK0 += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fK0);
                        if (iRound < flexItem.f()) {
                            iRound = flexItem.f();
                            this.b[i8] = true;
                            bVar.k -= flexItem.K0();
                            z2 = true;
                        } else {
                            f6 += fK0 - iRound;
                            double d = f6;
                            if (d > 1.0d) {
                                iRound++;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f6 += 1.0f;
                            }
                            z2 = z3;
                        }
                        int iZ = z(i2, flexItem, bVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        reorderedFlexItemAt.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        Z(i8, iMakeMeasureSpec, iZ, reorderedFlexItemAt);
                        this.a.updateViewCache(i8, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + flexItem.q() + flexItem.W() + this.a.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    bVar.e += measuredWidth + flexItem.R1() + flexItem.Y1();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i8]);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i8]);
                    }
                    if (!this.b[i8] && flexItem.K0() > f) {
                        float fK1 = measuredHeight3 - (flexItem.K0() * f5);
                        if (i6 == bVar.h - 1) {
                            fK1 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fK1);
                        if (iRound2 < flexItem.d2()) {
                            iRound2 = flexItem.d2();
                            this.b[i8] = true;
                            bVar.k -= flexItem.K0();
                            z2 = true;
                        } else {
                            f6 += fK1 - iRound2;
                            double d2 = f6;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f6 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f6 += 1.0f;
                            }
                        }
                        int iA = A(i, flexItem, bVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        reorderedFlexItemAt.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        Z(i8, iA, iMakeMeasureSpec2, reorderedFlexItemAt);
                        this.a.updateViewCache(i8, reorderedFlexItemAt);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + flexItem.R1() + flexItem.Y1() + this.a.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    bVar.e += measuredHeight3 + flexItem.q() + flexItem.W();
                    f2 = f5;
                }
                bVar.g = Math.max(bVar.g, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == bVar.e) {
            return;
        }
        T(i, i2, bVar, i3, i4, true);
    }

    private int[] U(int i, List<C0018c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (C0018c c0018c : list) {
            int i3 = c0018c.a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c0018c.b);
            i2++;
        }
        return iArr;
    }

    private void V(View view, int i, int i2) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.R1()) - flexItem.Y1()) - this.a.getDecorationLengthCrossAxis(view), flexItem.f()), flexItem.v1());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? x(jArr[i2]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        Z(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.a.updateViewCache(i2, view);
    }

    private void W(View view, int i, int i2) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.q()) - flexItem.W()) - this.a.getDecorationLengthCrossAxis(view), flexItem.d2()), flexItem.f2());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? y(jArr[i2]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Z(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.a.updateViewCache(i2, view);
    }

    private void Z(int i, int i2, int i3, View view) {
        long[] jArr = this.d;
        if (jArr != null) {
            jArr[i] = S(i2, i3);
        }
        long[] jArr2 = this.e;
        if (jArr2 != null) {
            jArr2[i] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void a(List<com.google.android.flexbox.b> list, com.google.android.flexbox.b bVar, int i, int i2) {
        bVar.m = i2;
        this.a.onNewFlexLineAdded(bVar);
        bVar.p = i;
        list.add(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    private void i(View view, int i) {
        boolean z;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth >= flexItem.f()) {
            if (measuredWidth > flexItem.v1()) {
                measuredWidth = flexItem.v1();
            } else {
                z = false;
            }
            if (measuredHeight < flexItem.d2()) {
                measuredHeight = flexItem.d2();
            } else if (measuredHeight > flexItem.f2()) {
                measuredHeight = flexItem.f2();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                Z(i, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.a.updateViewCache(i, view);
            }
        }
        measuredWidth = flexItem.f();
        z = true;
        if (measuredHeight < flexItem.d2()) {
            measuredHeight = flexItem.d2();
        } else if (measuredHeight > flexItem.f2()) {
            measuredHeight = flexItem.f2();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            Z(i, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.a.updateViewCache(i, view);
        }
    }

    private List<com.google.android.flexbox.b> k(List<com.google.android.flexbox.b> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
        bVar.g = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private List<C0018c> l(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.a.getFlexItemAt(i2).getLayoutParams();
            C0018c c0018c = new C0018c();
            c0018c.b = flexItem.getOrder();
            c0018c.a = i2;
            arrayList.add(c0018c);
        }
        return arrayList;
    }

    private void r(int i) {
        boolean[] zArr = this.b;
        if (zArr == null) {
            this.b = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.b = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void v(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iF = flexItem.f();
        int iD2 = flexItem.d2();
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        int minimumWidth = drawableA == null ? 0 : drawableA.getMinimumWidth();
        int minimumHeight = drawableA != null ? drawableA.getMinimumHeight() : 0;
        if (iF == -1) {
            iF = minimumWidth;
        }
        flexItem.I1(iF);
        if (iD2 == -1) {
            iD2 = minimumHeight;
        }
        flexItem.g1(iD2);
    }

    private void w(int i, int i2, com.google.android.flexbox.b bVar, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        boolean z2;
        int i6;
        int iMax;
        double d;
        double d2;
        float f3 = bVar.j;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = bVar.e)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        bVar.e = i4 + bVar.f;
        if (!z) {
            bVar.g = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z3 = false;
        int i8 = 0;
        float f6 = 0.0f;
        while (i7 < bVar.h) {
            int i9 = bVar.o + i7;
            View reorderedFlexItemAt = this.a.getReorderedFlexItemAt(i9);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z3;
                i6 = i7;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = this.a.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.e;
                    f2 = f5;
                    z2 = z3;
                    if (jArr != null) {
                        measuredWidth = y(jArr[i9]);
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = x(jArr2[i9]);
                    }
                    if (this.b[i9] || flexItem.k1() <= f) {
                        i6 = i7;
                    } else {
                        float fK1 = measuredWidth + (flexItem.k1() * f2);
                        if (i7 == bVar.h - 1) {
                            fK1 += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fK1);
                        if (iRound > flexItem.v1()) {
                            iRound = flexItem.v1();
                            this.b[i9] = true;
                            bVar.j -= flexItem.k1();
                            z2 = true;
                            i6 = i7;
                        } else {
                            f6 += fK1 - iRound;
                            i6 = i7;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d = d3 + 1.0d;
                            }
                            f6 = (float) d;
                        }
                        int iZ = z(i2, flexItem, bVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        reorderedFlexItemAt.measure(iMakeMeasureSpec, iZ);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        Z(i9, iMakeMeasureSpec, iZ, reorderedFlexItemAt);
                        this.a.updateViewCache(i9, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, measuredHeight + flexItem.q() + flexItem.W() + this.a.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    bVar.e += measuredWidth + flexItem.R1() + flexItem.Y1();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = x(jArr3[i9]);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = y(jArr4[i9]);
                    }
                    if (!this.b[i9] && flexItem.k1() > f) {
                        float fK2 = measuredHeight3 + (flexItem.k1() * f5);
                        if (i7 == bVar.h - 1) {
                            fK2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fK2);
                        if (iRound2 > flexItem.f2()) {
                            iRound2 = flexItem.f2();
                            this.b[i9] = true;
                            bVar.j -= flexItem.k1();
                            z3 = true;
                        } else {
                            f6 += fK2 - iRound2;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                d2 = d4 + 1.0d;
                            }
                            f6 = (float) d2;
                        }
                        int iA = A(i, flexItem, bVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        reorderedFlexItemAt.measure(iA, iMakeMeasureSpec2);
                        int measuredWidth4 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        Z(i9, iA, iMakeMeasureSpec2, reorderedFlexItemAt);
                        this.a.updateViewCache(i9, reorderedFlexItemAt);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, measuredWidth3 + flexItem.R1() + flexItem.Y1() + this.a.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    bVar.e += measuredHeight3 + flexItem.q() + flexItem.W();
                    f2 = f5;
                    z2 = z3;
                    i6 = i7;
                }
                bVar.g = Math.max(bVar.g, iMax);
                i8 = iMax;
            }
            i7 = i6 + 1;
            f5 = f2;
            z3 = z2;
            f4 = f;
        }
        if (!z3 || i5 == bVar.e) {
            return;
        }
        w(i, i2, bVar, i3, i4, true);
    }

    private int z(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.a aVar = this.a;
        int childHeightMeasureSpec = aVar.getChildHeightMeasureSpec(i, aVar.getPaddingTop() + this.a.getPaddingBottom() + flexItem.q() + flexItem.W() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.f2()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.f2(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        return size < flexItem.d2() ? View.MeasureSpec.makeMeasureSpec(flexItem.d2(), View.MeasureSpec.getMode(childHeightMeasureSpec)) : childHeightMeasureSpec;
    }

    boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View flexItemAt = this.a.getFlexItemAt(i);
            if (flexItemAt != null && ((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    void Q(View view, com.google.android.flexbox.b bVar, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.J0() != -1) {
            alignItems = flexItem.J0();
        }
        int i5 = bVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.a.getFlexWrap() == 2) {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.q(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.q());
                    return;
                } else {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - flexItem.W(), i3, i6 - flexItem.W());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.q()) - flexItem.W()) / 2;
                if (this.a.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.a.getFlexWrap() != 2) {
                    int iMax = Math.max(bVar.l - view.getBaseline(), flexItem.q());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((bVar.l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.W());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.a.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.q(), i3, i4 + flexItem.q());
        } else {
            view.layout(i, i2 - flexItem.W(), i3, i4 - flexItem.W());
        }
    }

    void R(View view, com.google.android.flexbox.b bVar, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.J0() != -1) {
            alignItems = flexItem.J0();
        }
        int i5 = bVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z) {
                    view.layout((i - i5) + view.getMeasuredWidth() + flexItem.R1(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.R1(), i4);
                    return;
                } else {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.Y1(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.Y1(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + p.b(marginLayoutParams)) - p.a(marginLayoutParams)) / 2;
                if (z) {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                } else {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i - flexItem.Y1(), i2, i3 - flexItem.Y1(), i4);
        } else {
            view.layout(i + flexItem.R1(), i2, i3 + flexItem.R1(), i4);
        }
    }

    long S(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    void X() {
        Y(0);
    }

    void Y(int i) {
        View reorderedFlexItemAt;
        if (i >= this.a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.a.getFlexDirection();
        if (this.a.getAlignItems() != 4) {
            for (com.google.android.flexbox.b bVar : this.a.getFlexLinesInternal()) {
                for (Integer num : bVar.n) {
                    View reorderedFlexItemAt2 = this.a.getReorderedFlexItemAt(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        W(reorderedFlexItemAt2, bVar.g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        V(reorderedFlexItemAt2, bVar.g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.c;
        List<com.google.android.flexbox.b> flexLinesInternal = this.a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            com.google.android.flexbox.b bVar2 = flexLinesInternal.get(i2);
            int i3 = bVar2.h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = bVar2.o + i4;
                if (i4 < this.a.getFlexItemCount() && (reorderedFlexItemAt = this.a.getReorderedFlexItemAt(i5)) != null && reorderedFlexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    if (flexItem.J0() == -1 || flexItem.J0() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            W(reorderedFlexItemAt, bVar2.g, i5);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            V(reorderedFlexItemAt, bVar2.g, i5);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(b bVar, int i, int i2, int i3, int i4, int i5, List<com.google.android.flexbox.b> list) {
        int i6;
        int i7;
        int i8;
        int i9;
        int childWidthMeasureSpec;
        int i10;
        int i11;
        int i12;
        com.google.android.flexbox.b bVar2;
        int i13;
        int i14;
        boolean z;
        int i15;
        boolean z2;
        int i16;
        int i17 = i;
        boolean zIsMainAxisDirectionHorizontal = this.a.isMainAxisDirectionHorizontal();
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        List<com.google.android.flexbox.b> arrayList = list == null ? new ArrayList() : list;
        bVar.a = arrayList;
        boolean z3 = i5 == -1;
        int iK = K(zIsMainAxisDirectionHorizontal);
        int I = I(zIsMainAxisDirectionHorizontal);
        int iJ = J(zIsMainAxisDirectionHorizontal);
        int iH = H(zIsMainAxisDirectionHorizontal);
        com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
        int i18 = i4;
        bVar3.o = i18;
        int i19 = iK + I;
        bVar3.e = i19;
        int flexItemCount = this.a.getFlexItemCount();
        boolean z4 = z3;
        com.google.android.flexbox.b bVar4 = bVar3;
        int i20 = Integer.MIN_VALUE;
        int i21 = 0;
        int iCombineMeasuredStates = 0;
        int i22 = 0;
        while (i18 < flexItemCount) {
            View reorderedFlexItemAt = this.a.getReorderedFlexItemAt(i18);
            if (reorderedFlexItemAt == null) {
                if (N(i18, flexItemCount, bVar4)) {
                    a(arrayList, bVar4, i18, i21);
                }
                i7 = i19;
            } else {
                i7 = i19;
                if (reorderedFlexItemAt.getVisibility() == 8) {
                    bVar4.i++;
                    bVar4.h++;
                    if (N(i18, flexItemCount, bVar4)) {
                        a(arrayList, bVar4, i18, i21);
                    }
                } else {
                    if (reorderedFlexItemAt instanceof CompoundButton) {
                        v((CompoundButton) reorderedFlexItemAt);
                    }
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    int i23 = flexItemCount;
                    if (flexItem.J0() == 4) {
                        bVar4.n.add(Integer.valueOf(i18));
                    }
                    int iG = G(flexItem, zIsMainAxisDirectionHorizontal);
                    if (flexItem.m1() != -1.0f && mode == 1073741824) {
                        iG = Math.round(size * flexItem.m1());
                    }
                    if (zIsMainAxisDirectionHorizontal) {
                        childWidthMeasureSpec = this.a.getChildWidthMeasureSpec(i17, i7 + E(flexItem, true) + C(flexItem, true), iG);
                        i8 = i21;
                        int childHeightMeasureSpec = this.a.getChildHeightMeasureSpec(i2, iJ + iH + D(flexItem, true) + B(flexItem, true) + i21, F(flexItem, true));
                        reorderedFlexItemAt.measure(childWidthMeasureSpec, childHeightMeasureSpec);
                        Z(i18, childWidthMeasureSpec, childHeightMeasureSpec, reorderedFlexItemAt);
                        i9 = 0;
                    } else {
                        i8 = i21;
                        i9 = 0;
                        int childWidthMeasureSpec2 = this.a.getChildWidthMeasureSpec(i2, iJ + iH + D(flexItem, false) + B(flexItem, false) + i8, F(flexItem, false));
                        int childHeightMeasureSpec2 = this.a.getChildHeightMeasureSpec(i17, i7 + E(flexItem, false) + C(flexItem, false), iG);
                        reorderedFlexItemAt.measure(childWidthMeasureSpec2, childHeightMeasureSpec2);
                        Z(i18, childWidthMeasureSpec2, childHeightMeasureSpec2, reorderedFlexItemAt);
                        childWidthMeasureSpec = childHeightMeasureSpec2;
                    }
                    this.a.updateViewCache(i18, reorderedFlexItemAt);
                    i(reorderedFlexItemAt, i18);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, reorderedFlexItemAt.getMeasuredState());
                    int i24 = i9;
                    i10 = i18;
                    int i25 = childWidthMeasureSpec;
                    com.google.android.flexbox.b bVar5 = bVar4;
                    int i26 = i22;
                    i11 = i7;
                    i12 = i8;
                    boolean z5 = zIsMainAxisDirectionHorizontal;
                    size = size;
                    if (P(reorderedFlexItemAt, mode, size, bVar4.e, M(reorderedFlexItemAt, zIsMainAxisDirectionHorizontal) + E(flexItem, zIsMainAxisDirectionHorizontal) + C(flexItem, zIsMainAxisDirectionHorizontal), flexItem, i10, i26, arrayList.size())) {
                        if (bVar5.c() > 0) {
                            a(arrayList, bVar5, i10 > 0 ? i10 - 1 : i24, i12);
                            i16 = i12 + bVar5.g;
                        } else {
                            i16 = i12;
                        }
                        if (z5) {
                            if (flexItem.getHeight() == -1) {
                                com.google.android.flexbox.a aVar = this.a;
                                reorderedFlexItemAt.measure(i25, aVar.getChildHeightMeasureSpec(i2, aVar.getPaddingTop() + this.a.getPaddingBottom() + flexItem.q() + flexItem.W() + i16, flexItem.getHeight()));
                                i(reorderedFlexItemAt, i10);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            com.google.android.flexbox.a aVar2 = this.a;
                            reorderedFlexItemAt.measure(aVar2.getChildWidthMeasureSpec(i2, aVar2.getPaddingLeft() + this.a.getPaddingRight() + flexItem.R1() + flexItem.Y1() + i16, flexItem.getWidth()), i25);
                            i(reorderedFlexItemAt, i10);
                        }
                        com.google.android.flexbox.b bVar6 = new com.google.android.flexbox.b();
                        bVar6.h = 1;
                        bVar6.e = i11;
                        bVar6.o = i10;
                        i12 = i16;
                        i13 = i24;
                        bVar2 = bVar6;
                        i14 = Integer.MIN_VALUE;
                    } else {
                        bVar2 = bVar5;
                        bVar2.h++;
                        i13 = i26 + 1;
                        i14 = i20;
                    }
                    bVar2.q = (bVar2.q ? 1 : 0) | (flexItem.k1() != 0.0f ? 1 : i24);
                    bVar2.r = (bVar2.r ? 1 : 0) | (flexItem.K0() != 0.0f ? 1 : i24);
                    int[] iArr = this.c;
                    if (iArr != null) {
                        iArr[i10] = arrayList.size();
                    }
                    z = z5;
                    bVar2.e += M(reorderedFlexItemAt, z) + E(flexItem, z) + C(flexItem, z);
                    bVar2.j += flexItem.k1();
                    bVar2.k += flexItem.K0();
                    this.a.onNewFlexItemAdded(reorderedFlexItemAt, i10, i13, bVar2);
                    int iMax = Math.max(i14, L(reorderedFlexItemAt, z) + D(flexItem, z) + B(flexItem, z) + this.a.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    bVar2.g = Math.max(bVar2.g, iMax);
                    if (z) {
                        if (this.a.getFlexWrap() != 2) {
                            bVar2.l = Math.max(bVar2.l, reorderedFlexItemAt.getBaseline() + flexItem.q());
                        } else {
                            bVar2.l = Math.max(bVar2.l, (reorderedFlexItemAt.getMeasuredHeight() - reorderedFlexItemAt.getBaseline()) + flexItem.W());
                        }
                    }
                    i15 = i23;
                    if (N(i10, i15, bVar2)) {
                        a(arrayList, bVar2, i10, i12);
                        i12 += bVar2.g;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).p >= i5 && i10 >= i5 && !z4) {
                            i12 = -bVar2.a();
                            z2 = true;
                        }
                        if (i12 <= i3 && z2) {
                            i6 = iCombineMeasuredStates;
                            bVar.b = i6;
                        } else {
                            i20 = iMax;
                            z4 = z2;
                            i22 = i13;
                        }
                    }
                    z2 = z4;
                    if (i12 <= i3) {
                    }
                    i20 = iMax;
                    z4 = z2;
                    i22 = i13;
                }
                int i27 = i10 + 1;
                zIsMainAxisDirectionHorizontal = z;
                bVar4 = bVar2;
                i19 = i11;
                i21 = i12;
                i17 = i;
                flexItemCount = i15;
                i18 = i27;
                mode = mode;
            }
            i10 = i18;
            mode = mode;
            i15 = flexItemCount;
            i12 = i21;
            z = zIsMainAxisDirectionHorizontal;
            i11 = i7;
            bVar2 = bVar4;
            int i28 = i10 + 1;
            zIsMainAxisDirectionHorizontal = z;
            bVar4 = bVar2;
            i19 = i11;
            i21 = i12;
            i17 = i;
            flexItemCount = i15;
            i18 = i28;
            mode = mode;
        }
        i6 = iCombineMeasuredStates;
        bVar.b = i6;
    }

    void c(b bVar, int i, int i2) {
        b(bVar, i, i2, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, -1, null);
    }

    void d(b bVar, int i, int i2, int i3, int i4, List<com.google.android.flexbox.b> list) {
        b(bVar, i, i2, i3, i4, -1, list);
    }

    void e(b bVar, int i, int i2, int i3, int i4, List<com.google.android.flexbox.b> list) {
        b(bVar, i, i2, i3, 0, i4, list);
    }

    void f(b bVar, int i, int i2) {
        b(bVar, i2, i, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, -1, null);
    }

    void g(b bVar, int i, int i2, int i3, int i4, List<com.google.android.flexbox.b> list) {
        b(bVar, i2, i, i3, i4, -1, list);
    }

    void h(b bVar, int i, int i2, int i3, int i4, List<com.google.android.flexbox.b> list) {
        b(bVar, i2, i, i3, 0, i4, list);
    }

    void j(List<com.google.android.flexbox.b> list, int i) {
        int i2 = this.c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] n(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.a.getFlexItemCount();
        List<C0018c> listL = l(flexItemCount);
        C0018c c0018c = new C0018c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            c0018c.b = 1;
        } else {
            c0018c.b = ((FlexItem) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= this.a.getFlexItemCount()) {
            c0018c.a = flexItemCount;
        } else {
            c0018c.a = i;
            while (i < flexItemCount) {
                listL.get(i).a++;
                i++;
            }
        }
        listL.add(c0018c);
        return U(flexItemCount + 1, listL, sparseIntArray);
    }

    void o(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<com.google.android.flexbox.b> flexLinesInternal = this.a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.a.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).g = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.a.getAlignContent();
                if (alignContent == 1) {
                    com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
                    bVar.g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    this.a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i4 < size4) {
                        arrayList.add(flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.b bVar2 = new com.google.android.flexbox.b();
                            if (i4 == flexLinesInternal.size() - 2) {
                                bVar2.g = Math.round(f + size3);
                                f = 0.0f;
                            } else {
                                bVar2.g = Math.round(size3);
                            }
                            int i5 = bVar2.g;
                            f += size3 - i5;
                            if (f > 1.0f) {
                                bVar2.g = i5 + 1;
                                f -= 1.0f;
                            } else if (f < -1.0f) {
                                bVar2.g = i5 - 1;
                                f += 1.0f;
                            }
                            arrayList.add(bVar2);
                        }
                        i4++;
                    }
                    this.a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.a.setFlexLines(k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
                    bVar3.g = size5;
                    for (com.google.android.flexbox.b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    this.a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        com.google.android.flexbox.b bVar5 = flexLinesInternal.get(i4);
                        float f3 = bVar5.g + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        bVar5.g = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    void p(int i, int i2) {
        q(i, i2, 0);
    }

    void q(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        c cVar;
        r(this.a.getFlexItemCount());
        if (i3 >= this.a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.a.getFlexDirection();
        int flexDirection2 = this.a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.a.getPaddingLeft();
            paddingRight = this.a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.a.getLargestMainSize();
            }
            paddingLeft = this.a.getPaddingTop();
            paddingRight = this.a.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = size;
        int[] iArr = this.c;
        int i8 = iArr != null ? iArr[i3] : 0;
        List<com.google.android.flexbox.b> flexLinesInternal = this.a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            com.google.android.flexbox.b bVar = flexLinesInternal.get(i8);
            int i9 = bVar.e;
            if (i9 >= i7 || !bVar.q) {
                i4 = i;
                i5 = i2;
                if (i9 <= i7 || !bVar.r) {
                    cVar = this;
                } else {
                    cVar = this;
                    cVar.T(i4, i5, bVar, i7, i6, false);
                }
            } else {
                cVar = this;
                i4 = i;
                i5 = i2;
                cVar.w(i4, i5, bVar, i7, i6, false);
            }
            i8++;
            this = cVar;
            i = i4;
            i2 = i5;
        }
    }

    void s(int i) {
        int[] iArr = this.c;
        if (iArr == null) {
            this.c = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.c = Arrays.copyOf(this.c, Math.max(iArr.length * 2, i));
        }
    }

    void t(int i) {
        long[] jArr = this.d;
        if (jArr == null) {
            this.d = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.d = Arrays.copyOf(this.d, Math.max(jArr.length * 2, i));
        }
    }

    void u(int i) {
        long[] jArr = this.e;
        if (jArr == null) {
            this.e = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.e = Arrays.copyOf(this.e, Math.max(jArr.length * 2, i));
        }
    }

    int x(long j) {
        return (int) (j >> 32);
    }

    int y(long j) {
        return (int) j;
    }
}
