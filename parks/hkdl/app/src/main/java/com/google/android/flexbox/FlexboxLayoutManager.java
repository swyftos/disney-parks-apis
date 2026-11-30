package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class FlexboxLayoutManager extends RecyclerView.q implements com.google.android.flexbox.a, RecyclerView.a0.b {
    private static final Rect A = new Rect();
    private int a;
    private int b;
    private int c;
    private int d;
    private boolean f;
    private boolean g;
    private RecyclerView.x j;
    private RecyclerView.b0 k;
    private c l;
    private u n;
    private u o;
    private SavedState p;
    private boolean u;
    private final Context w;
    private View x;
    private int e = -1;
    private List<com.google.android.flexbox.b> h = new ArrayList();
    private final com.google.android.flexbox.c i = new com.google.android.flexbox.c(this);
    private b m = new b();
    private int q = -1;
    private int r = Integer.MIN_VALUE;
    private int s = Integer.MIN_VALUE;
    private int t = Integer.MIN_VALUE;
    private SparseArray<View> v = new SparseArray<>();
    private int y = -1;
    private com.google.android.flexbox.c.b z = new com.google.android.flexbox.c.b();

    private class b {
        private int a;
        private int b;
        private int c;
        private int d;
        private boolean e;
        private boolean f;
        private boolean g;

        private b() {
            this.d = 0;
        }

        static /* synthetic */ int l(b bVar, int i) {
            int i2 = bVar.d + i;
            bVar.d = i2;
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.f) {
                this.c = this.e ? FlexboxLayoutManager.this.n.i() : FlexboxLayoutManager.this.n.n();
            } else {
                this.c = this.e ? FlexboxLayoutManager.this.n.i() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.n.n();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            u uVar = FlexboxLayoutManager.this.b == 0 ? FlexboxLayoutManager.this.o : FlexboxLayoutManager.this.n;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.f) {
                if (this.e) {
                    this.c = uVar.d(view) + uVar.p();
                } else {
                    this.c = uVar.g(view);
                }
            } else if (this.e) {
                this.c = uVar.g(view) + uVar.p();
            } else {
                this.c = uVar.d(view);
            }
            this.a = FlexboxLayoutManager.this.getPosition(view);
            this.g = false;
            int[] iArr = FlexboxLayoutManager.this.i.c;
            int i = this.a;
            if (i == -1) {
                i = 0;
            }
            int i2 = iArr[i];
            this.b = i2 != -1 ? i2 : 0;
            if (FlexboxLayoutManager.this.h.size() > this.b) {
                this.a = ((com.google.android.flexbox.b) FlexboxLayoutManager.this.h.get(this.b)).o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.a = -1;
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            this.f = false;
            this.g = false;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal()) {
                if (FlexboxLayoutManager.this.b == 0) {
                    this.e = FlexboxLayoutManager.this.a == 1;
                    return;
                } else {
                    this.e = FlexboxLayoutManager.this.b == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.b == 0) {
                this.e = FlexboxLayoutManager.this.a == 3;
            } else {
                this.e = FlexboxLayoutManager.this.b == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.a + ", mFlexLinePosition=" + this.b + ", mCoordinate=" + this.c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.e + ", mValid=" + this.f + ", mAssignedFromSavedState=" + this.g + '}';
        }
    }

    private static class c {
        private int a;
        private boolean b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private boolean j;

        private c() {
            this.h = 1;
            this.i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D(RecyclerView.b0 b0Var, List<com.google.android.flexbox.b> list) {
            int i;
            int i2 = this.d;
            return i2 >= 0 && i2 < b0Var.b() && (i = this.c) >= 0 && i < list.size();
        }

        static /* synthetic */ int c(c cVar, int i) {
            int i2 = cVar.e + i;
            cVar.e = i2;
            return i2;
        }

        static /* synthetic */ int d(c cVar, int i) {
            int i2 = cVar.e - i;
            cVar.e = i2;
            return i2;
        }

        static /* synthetic */ int i(c cVar, int i) {
            int i2 = cVar.a - i;
            cVar.a = i2;
            return i2;
        }

        static /* synthetic */ int l(c cVar) {
            int i = cVar.c;
            cVar.c = i + 1;
            return i;
        }

        static /* synthetic */ int m(c cVar) {
            int i = cVar.c;
            cVar.c = i - 1;
            return i;
        }

        static /* synthetic */ int n(c cVar, int i) {
            int i2 = cVar.c + i;
            cVar.c = i2;
            return i2;
        }

        static /* synthetic */ int q(c cVar, int i) {
            int i2 = cVar.f + i;
            cVar.f = i2;
            return i2;
        }

        static /* synthetic */ int u(c cVar, int i) {
            int i2 = cVar.d + i;
            cVar.d = i2;
            return i2;
        }

        static /* synthetic */ int v(c cVar, int i) {
            int i2 = cVar.d - i;
            cVar.d = i2;
            return i2;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.a + ", mFlexLinePosition=" + this.c + ", mPosition=" + this.d + ", mOffset=" + this.e + ", mScrollingOffset=" + this.f + ", mLastScrollDelta=" + this.g + ", mItemDirection=" + this.h + ", mLayoutDirection=" + this.i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.q.d properties = RecyclerView.q.getProperties(context, attributeSet, i, i2);
        int i3 = properties.a;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.c) {
                    M(3);
                } else {
                    M(2);
                }
            }
        } else if (properties.c) {
            M(1);
        } else {
            M(0);
        }
        N(1);
        L(4);
        this.w = context;
    }

    private int A(int i, RecyclerView.x xVar, RecyclerView.b0 b0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        o();
        int i2 = 1;
        this.l.j = true;
        boolean z = !isMainAxisDirectionHorizontal() && this.f;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        T(i2, iAbs);
        int iP = this.l.f + p(xVar, b0Var, this.l);
        if (iP < 0) {
            return 0;
        }
        if (z) {
            if (iAbs > iP) {
                i = (-i2) * iP;
            }
        } else if (iAbs > iP) {
            i = i2 * iP;
        }
        this.n.s(-i);
        this.l.g = i;
        return i;
    }

    private int B(int i) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        o();
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.x;
        int width = zIsMainAxisDirectionHorizontal ? view.getWidth() : view.getHeight();
        int width2 = zIsMainAxisDirectionHorizontal ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((width2 + this.m.d) - width, iAbs);
            }
            if (this.m.d + i > 0) {
                return -this.m.d;
            }
        } else {
            if (i > 0) {
                return Math.min((width2 - this.m.d) - width, i);
            }
            if (this.m.d + i < 0) {
                return -this.m.d;
            }
        }
        return i;
    }

    private boolean C(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iX = x(view);
        int iZ = z(view);
        int iY = y(view);
        int iW = w(view);
        boolean z2 = paddingLeft <= iX && width >= iY;
        boolean z3 = iX >= width || iY >= paddingLeft;
        boolean z4 = paddingTop <= iZ && height >= iW;
        boolean z5 = iZ >= height || iW >= paddingTop;
        if (z) {
            return z2 && z4;
        }
        return z3 && z5;
    }

    private int D(com.google.android.flexbox.b bVar, c cVar) {
        return isMainAxisDirectionHorizontal() ? E(bVar, cVar) : F(bVar, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    private int E(com.google.android.flexbox.b bVar, c cVar) {
        float f;
        float f2;
        float f3;
        float measuredWidth;
        float measuredWidth2;
        float fMax;
        int iB;
        int i;
        int i2;
        float f4;
        View flexItemAt;
        int iY;
        int iX;
        RecyclerView.r rVar;
        float leftDecorationWidth;
        float rightDecorationWidth;
        int topDecorationHeight;
        com.google.android.flexbox.b bVar2 = bVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i3 = cVar.e;
        if (cVar.i == -1) {
            i3 -= bVar2.g;
        }
        int i4 = i3;
        int i5 = cVar.d;
        int i6 = this.c;
        if (i6 == 0) {
            f = paddingLeft;
            f2 = width - paddingRight;
        } else {
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = bVar2.e;
                    f = paddingLeft + ((width - i7) / 2.0f);
                    f2 = (width - paddingRight) - ((width - i7) / 2.0f);
                } else if (i6 == 3) {
                    f = paddingLeft;
                    int i8 = bVar2.h;
                    f3 = (width - bVar2.e) / (i8 != 1 ? i8 - 1 : 1.0f);
                    f2 = width - paddingRight;
                } else if (i6 == 4) {
                    int i9 = bVar2.h;
                    f3 = i9 != 0 ? (width - bVar2.e) / i9 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingLeft + f5;
                    f2 = (width - paddingRight) - f5;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.c);
                    }
                    int i10 = bVar2.h;
                    f3 = i10 != 0 ? (width - bVar2.e) / (i10 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (width - paddingRight) - f3;
                }
                measuredWidth = f - this.m.d;
                measuredWidth2 = f2 - this.m.d;
                fMax = Math.max(f3, 0.0f);
                iB = bVar2.b();
                i = 0;
                i2 = i5;
                while (i2 < i5 + iB) {
                    f4 = measuredWidth2;
                    flexItemAt = getFlexItemAt(i2);
                    if (flexItemAt == null) {
                        measuredWidth2 = f4;
                    } else {
                        if (cVar.i == 1) {
                            calculateItemDecorationsForChild(flexItemAt, A);
                            addView(flexItemAt);
                        } else {
                            calculateItemDecorationsForChild(flexItemAt, A);
                            addView(flexItemAt, i);
                            i++;
                        }
                        int i11 = i;
                        com.google.android.flexbox.c cVar2 = this.i;
                        long j = cVar2.d[i2];
                        iY = cVar2.y(j);
                        iX = this.i.x(j);
                        rVar = (LayoutParams) flexItemAt.getLayoutParams();
                        if (shouldMeasureChild(flexItemAt, iY, iX, rVar)) {
                            flexItemAt.measure(iY, iX);
                        }
                        leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + getLeftDecorationWidth(flexItemAt);
                        rightDecorationWidth = f4 - (((ViewGroup.MarginLayoutParams) rVar).rightMargin + getRightDecorationWidth(flexItemAt));
                        topDecorationHeight = i4 + getTopDecorationHeight(flexItemAt);
                        if (this.f) {
                            this.i.Q(flexItemAt, bVar2, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), flexItemAt.getMeasuredHeight() + topDecorationHeight);
                        } else {
                            this.i.Q(flexItemAt, bVar, Math.round(leftDecorationWidth), topDecorationHeight, flexItemAt.getMeasuredWidth() + Math.round(leftDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                        }
                        i = i11;
                        measuredWidth = leftDecorationWidth + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) rVar).rightMargin + getRightDecorationWidth(flexItemAt) + fMax;
                        measuredWidth2 = rightDecorationWidth - (((flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) rVar).leftMargin) + getLeftDecorationWidth(flexItemAt)) + fMax);
                    }
                    i2++;
                    bVar2 = bVar;
                }
                c.n(cVar, this.l.i);
                return bVar.a();
            }
            int i12 = bVar2.e;
            float f6 = (width - i12) + paddingRight;
            f2 = i12 - paddingLeft;
            f = f6;
        }
        f3 = 0.0f;
        measuredWidth = f - this.m.d;
        measuredWidth2 = f2 - this.m.d;
        fMax = Math.max(f3, 0.0f);
        iB = bVar2.b();
        i = 0;
        i2 = i5;
        while (i2 < i5 + iB) {
            f4 = measuredWidth2;
            flexItemAt = getFlexItemAt(i2);
            if (flexItemAt == null) {
                measuredWidth2 = f4;
            } else {
                if (cVar.i == 1) {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt);
                } else {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt, i);
                    i++;
                }
                int i13 = i;
                com.google.android.flexbox.c cVar3 = this.i;
                long j2 = cVar3.d[i2];
                iY = cVar3.y(j2);
                iX = this.i.x(j2);
                rVar = (LayoutParams) flexItemAt.getLayoutParams();
                if (shouldMeasureChild(flexItemAt, iY, iX, rVar)) {
                    flexItemAt.measure(iY, iX);
                }
                leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + getLeftDecorationWidth(flexItemAt);
                rightDecorationWidth = f4 - (((ViewGroup.MarginLayoutParams) rVar).rightMargin + getRightDecorationWidth(flexItemAt));
                topDecorationHeight = i4 + getTopDecorationHeight(flexItemAt);
                if (this.f) {
                    this.i.Q(flexItemAt, bVar2, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), flexItemAt.getMeasuredHeight() + topDecorationHeight);
                } else {
                    this.i.Q(flexItemAt, bVar, Math.round(leftDecorationWidth), topDecorationHeight, flexItemAt.getMeasuredWidth() + Math.round(leftDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                }
                i = i13;
                measuredWidth = leftDecorationWidth + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) rVar).rightMargin + getRightDecorationWidth(flexItemAt) + fMax;
                measuredWidth2 = rightDecorationWidth - (((flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) rVar).leftMargin) + getLeftDecorationWidth(flexItemAt)) + fMax);
            }
            i2++;
            bVar2 = bVar;
        }
        c.n(cVar, this.l.i);
        return bVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:53:0x013e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:56:0x0160  */
    /* JADX WARN: Code duplicated, block: B:57:0x017d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0183  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a0  */
    private int F(com.google.android.flexbox.b bVar, c cVar) {
        float f;
        float f2;
        float f3;
        float measuredHeight;
        float measuredHeight2;
        float fMax;
        int iB;
        int i;
        int i2;
        float f4;
        View flexItemAt;
        int iY;
        int iX;
        RecyclerView.r rVar;
        float topDecorationHeight;
        float bottomDecorationHeight;
        int leftDecorationWidth;
        int rightDecorationWidth;
        boolean z;
        boolean z2;
        com.google.android.flexbox.b bVar2 = bVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i3 = cVar.e;
        int i4 = cVar.e;
        if (cVar.i == -1) {
            int i5 = bVar2.g;
            i3 -= i5;
            i4 += i5;
        }
        int i6 = i3;
        int i7 = i4;
        int i8 = cVar.d;
        int i9 = this.c;
        boolean z3 = true;
        if (i9 == 0) {
            f = paddingTop;
            f2 = height - paddingBottom;
        } else {
            if (i9 != 1) {
                if (i9 == 2) {
                    int i10 = bVar2.e;
                    f = paddingTop + ((height - i10) / 2.0f);
                    f2 = (height - paddingBottom) - ((height - i10) / 2.0f);
                } else if (i9 == 3) {
                    f = paddingTop;
                    int i11 = bVar2.h;
                    f3 = (height - bVar2.e) / (i11 != 1 ? i11 - 1 : 1.0f);
                    f2 = height - paddingBottom;
                } else if (i9 == 4) {
                    int i12 = bVar2.h;
                    f3 = i12 != 0 ? (height - bVar2.e) / i12 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingTop + f5;
                    f2 = (height - paddingBottom) - f5;
                } else {
                    if (i9 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.c);
                    }
                    int i13 = bVar2.h;
                    f3 = i13 != 0 ? (height - bVar2.e) / (i13 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (height - paddingBottom) - f3;
                }
                measuredHeight = f - this.m.d;
                measuredHeight2 = f2 - this.m.d;
                fMax = Math.max(f3, 0.0f);
                iB = bVar2.b();
                i = 0;
                i2 = i8;
                while (i2 < i8 + iB) {
                    f4 = measuredHeight2;
                    flexItemAt = getFlexItemAt(i2);
                    if (flexItemAt == null) {
                        measuredHeight2 = f4;
                        z2 = z3;
                    } else {
                        com.google.android.flexbox.c cVar2 = this.i;
                        long j = cVar2.d[i2];
                        iY = cVar2.y(j);
                        iX = this.i.x(j);
                        rVar = (LayoutParams) flexItemAt.getLayoutParams();
                        if (shouldMeasureChild(flexItemAt, iY, iX, rVar)) {
                            flexItemAt.measure(iY, iX);
                        }
                        topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) rVar).topMargin + getTopDecorationHeight(flexItemAt);
                        bottomDecorationHeight = f4 - (((ViewGroup.MarginLayoutParams) rVar).rightMargin + getBottomDecorationHeight(flexItemAt));
                        if (cVar.i == 1) {
                            calculateItemDecorationsForChild(flexItemAt, A);
                            addView(flexItemAt);
                        } else {
                            calculateItemDecorationsForChild(flexItemAt, A);
                            addView(flexItemAt, i);
                            i++;
                        }
                        int i14 = i;
                        leftDecorationWidth = getLeftDecorationWidth(flexItemAt) + i6;
                        rightDecorationWidth = i7 - getRightDecorationWidth(flexItemAt);
                        z = this.f;
                        if (z) {
                            z2 = true;
                            if (this.g) {
                                this.i.R(flexItemAt, bVar, z, leftDecorationWidth, Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), leftDecorationWidth + flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                            } else {
                                this.i.R(flexItemAt, bVar, z, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + flexItemAt.getMeasuredWidth(), flexItemAt.getMeasuredHeight() + Math.round(topDecorationHeight));
                            }
                        } else if (this.g) {
                            z2 = true;
                            this.i.R(flexItemAt, bVar2, z, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                        } else {
                            z2 = true;
                            this.i.R(flexItemAt, bVar, z, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, flexItemAt.getMeasuredHeight() + Math.round(topDecorationHeight));
                        }
                        i = i14;
                        measuredHeight = topDecorationHeight + flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) rVar).topMargin + getBottomDecorationHeight(flexItemAt) + fMax;
                        measuredHeight2 = bottomDecorationHeight - (((flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin) + getTopDecorationHeight(flexItemAt)) + fMax);
                    }
                    i2++;
                    bVar2 = bVar;
                    z3 = z2;
                }
                c.n(cVar, this.l.i);
                return bVar.a();
            }
            int i15 = bVar2.e;
            float f6 = (height - i15) + paddingBottom;
            f2 = i15 - paddingTop;
            f = f6;
        }
        f3 = 0.0f;
        measuredHeight = f - this.m.d;
        measuredHeight2 = f2 - this.m.d;
        fMax = Math.max(f3, 0.0f);
        iB = bVar2.b();
        i = 0;
        i2 = i8;
        while (i2 < i8 + iB) {
            f4 = measuredHeight2;
            flexItemAt = getFlexItemAt(i2);
            if (flexItemAt == null) {
                measuredHeight2 = f4;
                z2 = z3;
            } else {
                com.google.android.flexbox.c cVar3 = this.i;
                long j2 = cVar3.d[i2];
                iY = cVar3.y(j2);
                iX = this.i.x(j2);
                rVar = (LayoutParams) flexItemAt.getLayoutParams();
                if (shouldMeasureChild(flexItemAt, iY, iX, rVar)) {
                    flexItemAt.measure(iY, iX);
                }
                topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) rVar).topMargin + getTopDecorationHeight(flexItemAt);
                bottomDecorationHeight = f4 - (((ViewGroup.MarginLayoutParams) rVar).rightMargin + getBottomDecorationHeight(flexItemAt));
                if (cVar.i == 1) {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt);
                } else {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt, i);
                    i++;
                }
                int i16 = i;
                leftDecorationWidth = getLeftDecorationWidth(flexItemAt) + i6;
                rightDecorationWidth = i7 - getRightDecorationWidth(flexItemAt);
                z = this.f;
                if (z) {
                    z2 = true;
                    if (this.g) {
                        this.i.R(flexItemAt, bVar, z, leftDecorationWidth, Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), leftDecorationWidth + flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                    } else {
                        this.i.R(flexItemAt, bVar, z, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + flexItemAt.getMeasuredWidth(), flexItemAt.getMeasuredHeight() + Math.round(topDecorationHeight));
                    }
                } else if (this.g) {
                    z2 = true;
                    this.i.R(flexItemAt, bVar2, z, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                } else {
                    z2 = true;
                    this.i.R(flexItemAt, bVar, z, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, flexItemAt.getMeasuredHeight() + Math.round(topDecorationHeight));
                }
                i = i16;
                measuredHeight = topDecorationHeight + flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) rVar).topMargin + getBottomDecorationHeight(flexItemAt) + fMax;
                measuredHeight2 = bottomDecorationHeight - (((flexItemAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin) + getTopDecorationHeight(flexItemAt)) + fMax);
            }
            i2++;
            bVar2 = bVar;
            z3 = z2;
        }
        c.n(cVar, this.l.i);
        return bVar.a();
    }

    private void G(RecyclerView.x xVar, c cVar) {
        if (cVar.j) {
            if (cVar.i == -1) {
                H(xVar, cVar);
            } else {
                I(xVar, cVar);
            }
        }
    }

    private void H(RecyclerView.x xVar, c cVar) {
        int childCount;
        int i;
        View childAt;
        int i2;
        if (cVar.f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt((i = childCount - 1))) == null || (i2 = this.i.c[getPosition(childAt)]) == -1) {
            return;
        }
        com.google.android.flexbox.b bVar = this.h.get(i2);
        for (int i3 = i; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!l(childAt2, cVar.f)) {
                    break;
                }
                if (bVar.o != getPosition(childAt2)) {
                    continue;
                } else if (i2 <= 0) {
                    childCount = i3;
                    break;
                } else {
                    i2 += cVar.i;
                    bVar = this.h.get(i2);
                    childCount = i3;
                }
            }
        }
        recycleChildren(xVar, childCount, i);
    }

    private void I(RecyclerView.x xVar, c cVar) {
        int childCount;
        View childAt;
        if (cVar.f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i = this.i.c[getPosition(childAt)];
        int i2 = -1;
        if (i == -1) {
            return;
        }
        com.google.android.flexbox.b bVar = this.h.get(i);
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!m(childAt2, cVar.f)) {
                    break;
                }
                if (bVar.p != getPosition(childAt2)) {
                    continue;
                } else if (i >= this.h.size() - 1) {
                    i2 = i3;
                    break;
                } else {
                    i += cVar.i;
                    bVar = this.h.get(i);
                    i2 = i3;
                }
            }
        }
        recycleChildren(xVar, 0, i2);
    }

    private void J() {
        int heightMode = isMainAxisDirectionHorizontal() ? getHeightMode() : getWidthMode();
        this.l.b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    private void K() {
        int layoutDirection = getLayoutDirection();
        int i = this.a;
        if (i == 0) {
            this.f = layoutDirection == 1;
            this.g = this.b == 2;
            return;
        }
        if (i == 1) {
            this.f = layoutDirection != 1;
            this.g = this.b == 2;
            return;
        }
        if (i == 2) {
            boolean z = layoutDirection == 1;
            this.f = z;
            if (this.b == 2) {
                this.f = !z;
            }
            this.g = false;
            return;
        }
        if (i != 3) {
            this.f = false;
            this.g = false;
            return;
        }
        boolean z2 = layoutDirection == 1;
        this.f = z2;
        if (this.b == 2) {
            this.f = !z2;
        }
        this.g = true;
    }

    private boolean O(RecyclerView.b0 b0Var, b bVar) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewS = bVar.e ? s(b0Var.b()) : q(b0Var.b());
        if (viewS == null) {
            return false;
        }
        bVar.s(viewS);
        if (b0Var.e() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.n.g(viewS) < this.n.i() && this.n.d(viewS) >= this.n.n()) {
            return true;
        }
        bVar.c = bVar.e ? this.n.i() : this.n.n();
        return true;
    }

    private boolean P(RecyclerView.b0 b0Var, b bVar, SavedState savedState) {
        int i;
        View childAt;
        if (!b0Var.e() && (i = this.q) != -1) {
            if (i >= 0 && i < b0Var.b()) {
                bVar.a = this.q;
                bVar.b = this.i.c[bVar.a];
                SavedState savedState2 = this.p;
                if (savedState2 != null && savedState2.h(b0Var.b())) {
                    bVar.c = this.n.n() + savedState.b;
                    bVar.g = true;
                    bVar.b = -1;
                    return true;
                }
                if (this.r != Integer.MIN_VALUE) {
                    if (isMainAxisDirectionHorizontal() || !this.f) {
                        bVar.c = this.n.n() + this.r;
                    } else {
                        bVar.c = this.r - this.n.j();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.q);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        bVar.e = this.q < getPosition(childAt);
                    }
                    bVar.r();
                } else {
                    if (this.n.e(viewFindViewByPosition) > this.n.o()) {
                        bVar.r();
                        return true;
                    }
                    if (this.n.g(viewFindViewByPosition) - this.n.n() < 0) {
                        bVar.c = this.n.n();
                        bVar.e = false;
                        return true;
                    }
                    if (this.n.i() - this.n.d(viewFindViewByPosition) < 0) {
                        bVar.c = this.n.i();
                        bVar.e = true;
                        return true;
                    }
                    bVar.c = bVar.e ? this.n.d(viewFindViewByPosition) + this.n.p() : this.n.g(viewFindViewByPosition);
                }
                return true;
            }
            this.q = -1;
            this.r = Integer.MIN_VALUE;
        }
        return false;
    }

    private void Q(RecyclerView.b0 b0Var, b bVar) {
        if (P(b0Var, bVar, this.p) || O(b0Var, bVar)) {
            return;
        }
        bVar.r();
        bVar.a = 0;
        bVar.b = 0;
    }

    private void R(int i) {
        if (i >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.i.t(childCount);
        this.i.u(childCount);
        this.i.s(childCount);
        if (i >= this.i.c.length) {
            return;
        }
        this.y = i;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        this.q = getPosition(childClosestToStart);
        if (isMainAxisDirectionHorizontal() || !this.f) {
            this.r = this.n.g(childClosestToStart) - this.n.n();
        } else {
            this.r = this.n.d(childClosestToStart) + this.n.j();
        }
    }

    private void S(int i) {
        int i2;
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = false;
        if (isMainAxisDirectionHorizontal()) {
            int i4 = this.s;
            if (i4 != Integer.MIN_VALUE && i4 != width) {
                z = true;
            }
            i2 = this.l.b ? this.w.getResources().getDisplayMetrics().heightPixels : this.l.a;
        } else {
            int i5 = this.t;
            if (i5 != Integer.MIN_VALUE && i5 != height) {
                z = true;
            }
            i2 = this.l.b ? this.w.getResources().getDisplayMetrics().widthPixels : this.l.a;
        }
        int i6 = i2;
        this.s = width;
        this.t = height;
        int i7 = this.y;
        if (i7 == -1 && (this.q != -1 || z)) {
            if (this.m.e) {
                return;
            }
            this.h.clear();
            this.z.a();
            if (isMainAxisDirectionHorizontal()) {
                this.i.e(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i6, this.m.a, this.h);
            } else {
                this.i.h(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i6, this.m.a, this.h);
            }
            this.h = this.z.a;
            this.i.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.i.X();
            b bVar = this.m;
            bVar.b = this.i.c[bVar.a];
            this.l.c = this.m.b;
            return;
        }
        int iMin = i7 != -1 ? Math.min(i7, this.m.a) : this.m.a;
        this.z.a();
        if (!isMainAxisDirectionHorizontal()) {
            i3 = iMin;
            if (this.h.size() > 0) {
                this.i.j(this.h, i3);
                iMin = i3;
                this.i.b(this.z, iMakeMeasureSpec2, iMakeMeasureSpec, i6, iMin, this.m.a, this.h);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i3 = iMin;
            } else {
                this.i.s(i);
                this.i.g(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i6, 0, this.h);
            }
        } else if (this.h.size() > 0) {
            this.i.j(this.h, iMin);
            this.i.b(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i6, iMin, this.m.a, this.h);
            i3 = iMin;
        } else {
            i3 = iMin;
            this.i.s(i);
            this.i.d(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i6, 0, this.h);
        }
        this.h = this.z.a;
        this.i.q(iMakeMeasureSpec, iMakeMeasureSpec2, i3);
        this.i.Y(i3);
    }

    private void T(int i, int i2) {
        this.l.i = i;
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z = !zIsMainAxisDirectionHorizontal && this.f;
        if (i == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.l.e = this.n.d(childAt);
            int position = getPosition(childAt);
            View viewT = t(childAt, this.h.get(this.i.c[position]));
            this.l.h = 1;
            c cVar = this.l;
            cVar.d = position + cVar.h;
            if (this.i.c.length <= this.l.d) {
                this.l.c = -1;
            } else {
                c cVar2 = this.l;
                cVar2.c = this.i.c[cVar2.d];
            }
            if (z) {
                this.l.e = this.n.g(viewT);
                this.l.f = (-this.n.g(viewT)) + this.n.n();
                c cVar3 = this.l;
                cVar3.f = Math.max(cVar3.f, 0);
            } else {
                this.l.e = this.n.d(viewT);
                this.l.f = this.n.d(viewT) - this.n.i();
            }
            if ((this.l.c == -1 || this.l.c > this.h.size() - 1) && this.l.d <= getFlexItemCount()) {
                int i3 = i2 - this.l.f;
                this.z.a();
                if (i3 > 0) {
                    if (zIsMainAxisDirectionHorizontal) {
                        this.i.d(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.l.d, this.h);
                    } else {
                        this.i.g(this.z, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.l.d, this.h);
                    }
                    this.i.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.l.d);
                    this.i.Y(this.l.d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.l.e = this.n.g(childAt2);
            int position2 = getPosition(childAt2);
            View viewR = r(childAt2, this.h.get(this.i.c[position2]));
            this.l.h = 1;
            int i4 = this.i.c[position2];
            if (i4 == -1) {
                i4 = 0;
            }
            if (i4 > 0) {
                this.l.d = position2 - this.h.get(i4 - 1).b();
            } else {
                this.l.d = -1;
            }
            this.l.c = i4 > 0 ? i4 - 1 : 0;
            if (z) {
                this.l.e = this.n.d(viewR);
                this.l.f = this.n.d(viewR) - this.n.i();
                c cVar4 = this.l;
                cVar4.f = Math.max(cVar4.f, 0);
            } else {
                this.l.e = this.n.g(viewR);
                this.l.f = (-this.n.g(viewR)) + this.n.n();
            }
        }
        c cVar5 = this.l;
        cVar5.a = i2 - cVar5.f;
    }

    private void U(b bVar, boolean z, boolean z2) {
        if (z2) {
            J();
        } else {
            this.l.b = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.f) {
            this.l.a = this.n.i() - bVar.c;
        } else {
            this.l.a = bVar.c - getPaddingRight();
        }
        this.l.d = bVar.a;
        this.l.h = 1;
        this.l.i = 1;
        this.l.e = bVar.c;
        this.l.f = Integer.MIN_VALUE;
        this.l.c = bVar.b;
        if (!z || this.h.size() <= 1 || bVar.b < 0 || bVar.b >= this.h.size() - 1) {
            return;
        }
        com.google.android.flexbox.b bVar2 = this.h.get(bVar.b);
        c.l(this.l);
        c.u(this.l, bVar2.b());
    }

    private void V(b bVar, boolean z, boolean z2) {
        if (z2) {
            J();
        } else {
            this.l.b = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.f) {
            this.l.a = bVar.c - this.n.n();
        } else {
            this.l.a = (this.x.getWidth() - bVar.c) - this.n.n();
        }
        this.l.d = bVar.a;
        this.l.h = 1;
        this.l.i = -1;
        this.l.e = bVar.c;
        this.l.f = Integer.MIN_VALUE;
        this.l.c = bVar.b;
        if (!z || bVar.b <= 0 || this.h.size() <= bVar.b) {
            return;
        }
        com.google.android.flexbox.b bVar2 = this.h.get(bVar.b);
        c.m(this.l);
        c.v(this.l, bVar2.b());
    }

    private int computeScrollExtent(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = b0Var.b();
        o();
        View viewQ = q(iB);
        View viewS = s(iB);
        if (b0Var.b() == 0 || viewQ == null || viewS == null) {
            return 0;
        }
        return Math.min(this.n.o(), this.n.d(viewS) - this.n.g(viewQ));
    }

    private int computeScrollOffset(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = b0Var.b();
        View viewQ = q(iB);
        View viewS = s(iB);
        if (b0Var.b() != 0 && viewQ != null && viewS != null) {
            int position = getPosition(viewQ);
            int position2 = getPosition(viewS);
            int iAbs = Math.abs(this.n.d(viewS) - this.n.g(viewQ));
            int[] iArr = this.i.c;
            int i = iArr[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((iArr[position2] - i) + 1))) + (this.n.n() - this.n.g(viewQ)));
            }
        }
        return 0;
    }

    private int computeScrollRange(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = b0Var.b();
        View viewQ = q(iB);
        View viewS = s(iB);
        if (b0Var.b() == 0 || viewQ == null || viewS == null) {
            return 0;
        }
        return (int) ((Math.abs(this.n.d(viewS) - this.n.g(viewQ)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition()) + 1)) * b0Var.b());
    }

    private void ensureLayoutState() {
        if (this.l == null) {
            this.l = new c();
        }
    }

    private int fixLayoutEndGap(int i, RecyclerView.x xVar, RecyclerView.b0 b0Var, boolean z) {
        int iA;
        int i2;
        if (isMainAxisDirectionHorizontal() || !this.f) {
            int i3 = this.n.i() - i;
            if (i3 <= 0) {
                return 0;
            }
            iA = -A(-i3, xVar, b0Var);
        } else {
            int iN = i - this.n.n();
            if (iN <= 0) {
                return 0;
            }
            iA = A(iN, xVar, b0Var);
        }
        int i4 = i + iA;
        if (!z || (i2 = this.n.i() - i4) <= 0) {
            return iA;
        }
        this.n.s(i2);
        return i2 + iA;
    }

    private int fixLayoutStartGap(int i, RecyclerView.x xVar, RecyclerView.b0 b0Var, boolean z) {
        int iA;
        int iN;
        if (isMainAxisDirectionHorizontal() || !this.f) {
            int iN2 = i - this.n.n();
            if (iN2 <= 0) {
                return 0;
            }
            iA = -A(iN2, xVar, b0Var);
        } else {
            int i2 = this.n.i() - i;
            if (i2 <= 0) {
                return 0;
            }
            iA = A(-i2, xVar, b0Var);
        }
        int i3 = i + iA;
        if (!z || (iN = i3 - this.n.n()) <= 0) {
            return iA;
        }
        this.n.s(-iN);
        return iA - iN;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    private boolean l(View view, int i) {
        if (isMainAxisDirectionHorizontal() || !this.f) {
            return this.n.g(view) >= this.n.h() - i;
        }
        return this.n.d(view) <= i;
    }

    private boolean m(View view, int i) {
        if (isMainAxisDirectionHorizontal() || !this.f) {
            return this.n.d(view) <= i;
        }
        return this.n.h() - this.n.g(view) <= i;
    }

    private void n() {
        this.h.clear();
        this.m.t();
        this.m.d = 0;
    }

    private void o() {
        if (this.n != null) {
            return;
        }
        if (isMainAxisDirectionHorizontal()) {
            if (this.b == 0) {
                this.n = u.a(this);
                this.o = u.c(this);
                return;
            } else {
                this.n = u.c(this);
                this.o = u.a(this);
                return;
            }
        }
        if (this.b == 0) {
            this.n = u.c(this);
            this.o = u.a(this);
        } else {
            this.n = u.a(this);
            this.o = u.c(this);
        }
    }

    private int p(RecyclerView.x xVar, RecyclerView.b0 b0Var, c cVar) {
        if (cVar.f != Integer.MIN_VALUE) {
            if (cVar.a < 0) {
                c.q(cVar, cVar.a);
            }
            G(xVar, cVar);
        }
        int i = cVar.a;
        int iA = cVar.a;
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int iD = 0;
        while (true) {
            if ((iA <= 0 && !this.l.b) || !cVar.D(b0Var, this.h)) {
                break;
            }
            com.google.android.flexbox.b bVar = this.h.get(cVar.c);
            cVar.d = bVar.o;
            iD += D(bVar, cVar);
            if (zIsMainAxisDirectionHorizontal || !this.f) {
                c.c(cVar, bVar.a() * cVar.i);
            } else {
                c.d(cVar, bVar.a() * cVar.i);
            }
            iA -= bVar.a();
        }
        c.i(cVar, iD);
        if (cVar.f != Integer.MIN_VALUE) {
            c.q(cVar, iD);
            if (cVar.a < 0) {
                c.q(cVar, cVar.a);
            }
            G(xVar, cVar);
        }
        return i - cVar.a;
    }

    private View q(int i) {
        View viewV = v(0, getChildCount(), i);
        if (viewV == null) {
            return null;
        }
        int i2 = this.i.c[getPosition(viewV)];
        if (i2 == -1) {
            return null;
        }
        return r(viewV, this.h.get(i2));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    private View r(View view, com.google.android.flexbox.b bVar) {
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i = bVar.h;
        for (int i2 = 1; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f || zIsMainAxisDirectionHorizontal) {
                    if (this.n.g(view) > this.n.g(childAt)) {
                        view = childAt;
                    }
                } else if (this.n.d(view) < this.n.d(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private void recycleChildren(RecyclerView.x xVar, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, xVar);
            i2--;
        }
    }

    private View s(int i) {
        View viewV = v(getChildCount() - 1, -1, i);
        if (viewV == null) {
            return null;
        }
        return t(viewV, this.h.get(this.i.c[getPosition(viewV)]));
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.r rVar) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) rVar).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) rVar).height)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    private View t(View view, com.google.android.flexbox.b bVar) {
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int childCount = (getChildCount() - bVar.h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f || zIsMainAxisDirectionHorizontal) {
                    if (this.n.d(view) < this.n.d(childAt)) {
                        view = childAt;
                    }
                } else if (this.n.g(view) > this.n.g(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    private View u(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (C(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    private View v(int i, int i2, int i3) {
        int position;
        o();
        ensureLayoutState();
        int iN = this.n.n();
        int i4 = this.n.i();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i3) {
                if (childAt.getLayoutParams().d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.n.g(childAt) >= iN && this.n.d(childAt) <= i4) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i5;
        }
        return view != null ? view : view2;
    }

    private int w(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
    }

    private int x(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
    }

    private int y(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
    }

    private int z(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
    }

    public void L(int i) {
        int i2 = this.d;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                n();
            }
            this.d = i;
            requestLayout();
        }
    }

    public void M(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.n = null;
            this.o = null;
            n();
            requestLayout();
        }
    }

    public void N(int i) {
        if (i == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i2 = this.b;
        if (i2 != i) {
            if (i2 == 0 || i == 0) {
                removeAllViews();
                n();
            }
            this.b = i;
            this.n = null;
            this.o = null;
            requestLayout();
        }
    }

    public boolean canScrollHorizontally() {
        if (this.b == 0) {
            return isMainAxisDirectionHorizontal();
        }
        if (!isMainAxisDirectionHorizontal()) {
            return true;
        }
        int width = getWidth();
        View view = this.x;
        return width > (view != null ? view.getWidth() : 0);
    }

    public boolean canScrollVertically() {
        if (this.b == 0) {
            return !isMainAxisDirectionHorizontal();
        }
        if (!isMainAxisDirectionHorizontal()) {
            int height = getHeight();
            View view = this.x;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkLayoutParams(RecyclerView.r rVar) {
        return rVar instanceof LayoutParams;
    }

    public int computeHorizontalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    public int computeHorizontalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    public int computeHorizontalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    public PointF computeScrollVectorForPosition(int i) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i2 = i < getPosition(childAt) ? -1 : 1;
        return isMainAxisDirectionHorizontal() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    public int computeVerticalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    public int computeVerticalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    public int computeVerticalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    public int findFirstVisibleItemPosition() {
        View viewU = u(0, getChildCount(), false);
        if (viewU == null) {
            return -1;
        }
        return getPosition(viewU);
    }

    public int findLastVisibleItemPosition() {
        View viewU = u(getChildCount() - 1, -1, false);
        if (viewU == null) {
            return -1;
        }
        return getPosition(viewU);
    }

    public RecyclerView.r generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public RecyclerView.r generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.d;
    }

    @Override // com.google.android.flexbox.a
    public int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.q.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // com.google.android.flexbox.a
    public int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.q.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.a
    public int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.a
    public int getDecorationLengthMainAxis(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.a;
    }

    @Override // com.google.android.flexbox.a
    public View getFlexItemAt(int i) {
        View view = this.v.get(i);
        return view != null ? view : this.j.p(i);
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.k.b();
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.b> getFlexLinesInternal() {
        return this.h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.b;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.h.size() == 0) {
            return 0;
        }
        int size = this.h.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, this.h.get(i).e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.e;
    }

    @Override // com.google.android.flexbox.a
    public View getReorderedFlexItemAt(int i) {
        return getFlexItemAt(i);
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.h.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.h.get(i2).g;
        }
        return i;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.a
    public boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        return i == 0 || i == 1;
    }

    public void onAdapterChanged(RecyclerView.h hVar, RecyclerView.h hVar2) {
        removeAllViews();
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.x = (View) recyclerView.getParent();
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.onDetachedFromWindow(recyclerView, xVar);
        if (this.u) {
            removeAndRecycleAllViews(xVar);
            xVar.d();
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        R(i);
    }

    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        R(Math.min(i, i2));
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        R(i);
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        R(i);
    }

    public void onLayoutChildren(RecyclerView.x xVar, RecyclerView.b0 b0Var) {
        int i;
        int i2;
        this.j = xVar;
        this.k = b0Var;
        int iB = b0Var.b();
        if (iB == 0 && b0Var.e()) {
            return;
        }
        K();
        o();
        ensureLayoutState();
        this.i.t(iB);
        this.i.u(iB);
        this.i.s(iB);
        this.l.j = false;
        SavedState savedState = this.p;
        if (savedState != null && savedState.h(iB)) {
            this.q = this.p.a;
        }
        if (!this.m.f || this.q != -1 || this.p != null) {
            this.m.t();
            Q(b0Var, this.m);
            this.m.f = true;
        }
        detachAndScrapAttachedViews(xVar);
        if (this.m.e) {
            V(this.m, false, true);
        } else {
            U(this.m, false, true);
        }
        S(iB);
        p(xVar, b0Var, this.l);
        if (this.m.e) {
            i2 = this.l.e;
            U(this.m, true, false);
            p(xVar, b0Var, this.l);
            i = this.l.e;
        } else {
            i = this.l.e;
            V(this.m, true, false);
            p(xVar, b0Var, this.l);
            i2 = this.l.e;
        }
        if (getChildCount() > 0) {
            if (this.m.e) {
                fixLayoutStartGap(i2 + fixLayoutEndGap(i, xVar, b0Var, true), xVar, b0Var, false);
            } else {
                fixLayoutEndGap(i + fixLayoutStartGap(i2, xVar, b0Var, true), xVar, b0Var, false);
            }
        }
    }

    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        this.p = null;
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.y = -1;
        this.m.t();
        this.v.clear();
    }

    @Override // com.google.android.flexbox.a
    public void onNewFlexItemAdded(View view, int i, int i2, com.google.android.flexbox.b bVar) {
        calculateItemDecorationsForChild(view, A);
        if (isMainAxisDirectionHorizontal()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            bVar.e += leftDecorationWidth;
            bVar.f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            bVar.e += topDecorationHeight;
            bVar.f += topDecorationHeight;
        }
    }

    @Override // com.google.android.flexbox.a
    public void onNewFlexLineAdded(com.google.android.flexbox.b bVar) {
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.p = (SavedState) parcelable;
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        if (this.p != null) {
            return new SavedState(this.p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.i();
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.a = getPosition(childClosestToStart);
        savedState.b = this.n.g(childClosestToStart) - this.n.n();
        return savedState;
    }

    public int scrollHorizontallyBy(int i, RecyclerView.x xVar, RecyclerView.b0 b0Var) {
        if (!isMainAxisDirectionHorizontal() || this.b == 0) {
            int iA = A(i, xVar, b0Var);
            this.v.clear();
            return iA;
        }
        int iB = B(i);
        b.l(this.m, iB);
        this.o.s(-iB);
        return iB;
    }

    public void scrollToPosition(int i) {
        this.q = i;
        this.r = Integer.MIN_VALUE;
        SavedState savedState = this.p;
        if (savedState != null) {
            savedState.i();
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i, RecyclerView.x xVar, RecyclerView.b0 b0Var) {
        if (isMainAxisDirectionHorizontal() || (this.b == 0 && !isMainAxisDirectionHorizontal())) {
            int iA = A(i, xVar, b0Var);
            this.v.clear();
            return iA;
        }
        int iB = B(i);
        b.l(this.m, iB);
        this.o.s(-iB);
        return iB;
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<com.google.android.flexbox.b> list) {
        this.h = list;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i) {
        p pVar = new p(recyclerView.getContext());
        pVar.setTargetPosition(i);
        startSmoothScroll(pVar);
    }

    @Override // com.google.android.flexbox.a
    public void updateViewCache(int i, View view) {
        this.v.put(i, view);
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        private int a;
        private int b;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(int i) {
            int i2 = this.a;
            return i2 >= 0 && i2 < i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i() {
            this.a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.a + ", mAnchorOffset=" + this.b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
        }
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        R(i);
    }

    public static class LayoutParams extends RecyclerView.r implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();
        private float e;
        private float f;
        private int g;
        private float h;
        private int i;
        private int j;
        private int k;
        private int l;
        private boolean m;

        class a implements Parcelable.Creator<LayoutParams> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void I1(int i) {
            this.i = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int J0() {
            return this.g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float K0() {
            return this.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int R1() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int W() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int Y1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int d2() {
            return this.j;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int f() {
            return this.i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int f2() {
            return this.l;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void g1(int i) {
            this.j = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float k1() {
            return this.e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float m1() {
            return this.h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int q() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean r1() {
            return this.m;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int v1() {
            return this.k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.e);
            parcel.writeFloat(this.f);
            parcel.writeInt(this.g);
            parcel.writeFloat(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
            this.e = parcel.readFloat();
            this.f = parcel.readFloat();
            this.g = parcel.readInt();
            this.h = parcel.readFloat();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
