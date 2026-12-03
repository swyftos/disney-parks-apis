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
import androidx.recyclerview.widget.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class FlexboxLayoutManager extends RecyclerView.p implements com.google.android.flexbox.a, RecyclerView.A.b {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Rect f16693l0 = new Rect();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private RecyclerView.w f16695B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private RecyclerView.B f16696C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private d f16697D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private t f16699F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private t f16700G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private e f16701H;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f16706X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final Context f16708Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f16709i0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f16713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f16715v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f16717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f16718y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f16716w = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<com.google.android.flexbox.c> f16719z = new ArrayList();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final com.google.android.flexbox.d f16694A = new com.google.android.flexbox.d(this);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private b f16698E = new b();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f16702I = -1;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f16703J = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f16704V = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f16705W = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private SparseArray<View> f16707Y = new SparseArray<>();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f16710j0 = -1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private com.google.android.flexbox.d.b f16711k0 = new com.google.android.flexbox.d.b();

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16723d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16724e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16725f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f16726g;

        private b() {
            this.f16723d = 0;
        }

        static /* synthetic */ int l(b bVar, int i5) {
            int i6 = bVar.f16723d + i5;
            bVar.f16723d = i6;
            return i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            if (FlexboxLayoutManager.this.l() || !FlexboxLayoutManager.this.f16717x) {
                this.f16722c = this.f16724e ? FlexboxLayoutManager.this.f16699F.i() : FlexboxLayoutManager.this.f16699F.m();
            } else {
                this.f16722c = this.f16724e ? FlexboxLayoutManager.this.f16699F.i() : FlexboxLayoutManager.this.v0() - FlexboxLayoutManager.this.f16699F.m();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            t tVar = FlexboxLayoutManager.this.f16713t == 0 ? FlexboxLayoutManager.this.f16700G : FlexboxLayoutManager.this.f16699F;
            if (FlexboxLayoutManager.this.l() || !FlexboxLayoutManager.this.f16717x) {
                if (this.f16724e) {
                    this.f16722c = tVar.d(view) + tVar.o();
                } else {
                    this.f16722c = tVar.g(view);
                }
            } else if (this.f16724e) {
                this.f16722c = tVar.g(view) + tVar.o();
            } else {
                this.f16722c = tVar.d(view);
            }
            this.f16720a = FlexboxLayoutManager.this.o0(view);
            this.f16726g = false;
            int[] iArr = FlexboxLayoutManager.this.f16694A.f16769c;
            int i5 = this.f16720a;
            if (i5 == -1) {
                i5 = 0;
            }
            int i6 = iArr[i5];
            this.f16721b = i6 != -1 ? i6 : 0;
            if (FlexboxLayoutManager.this.f16719z.size() > this.f16721b) {
                this.f16720a = ((com.google.android.flexbox.c) FlexboxLayoutManager.this.f16719z.get(this.f16721b)).f16763o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.f16720a = -1;
            this.f16721b = -1;
            this.f16722c = Integer.MIN_VALUE;
            this.f16725f = false;
            this.f16726g = false;
            if (FlexboxLayoutManager.this.l()) {
                if (FlexboxLayoutManager.this.f16713t == 0) {
                    this.f16724e = FlexboxLayoutManager.this.f16712s == 1;
                    return;
                } else {
                    this.f16724e = FlexboxLayoutManager.this.f16713t == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f16713t == 0) {
                this.f16724e = FlexboxLayoutManager.this.f16712s == 3;
            } else {
                this.f16724e = FlexboxLayoutManager.this.f16713t == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f16720a + ", mFlexLinePosition=" + this.f16721b + ", mCoordinate=" + this.f16722c + ", mPerpendicularCoordinate=" + this.f16723d + ", mLayoutFromEnd=" + this.f16724e + ", mValid=" + this.f16725f + ", mAssignedFromSavedState=" + this.f16726g + '}';
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16741e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16743g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f16744h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16745i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f16746j;

        private d() {
            this.f16744h = 1;
            this.f16745i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D(RecyclerView.B b5, List<com.google.android.flexbox.c> list) {
            int i5;
            int i6 = this.f16740d;
            return i6 >= 0 && i6 < b5.b() && (i5 = this.f16739c) >= 0 && i5 < list.size();
        }

        static /* synthetic */ int c(d dVar, int i5) {
            int i6 = dVar.f16741e + i5;
            dVar.f16741e = i6;
            return i6;
        }

        static /* synthetic */ int d(d dVar, int i5) {
            int i6 = dVar.f16741e - i5;
            dVar.f16741e = i6;
            return i6;
        }

        static /* synthetic */ int i(d dVar, int i5) {
            int i6 = dVar.f16737a - i5;
            dVar.f16737a = i6;
            return i6;
        }

        static /* synthetic */ int l(d dVar) {
            int i5 = dVar.f16739c;
            dVar.f16739c = i5 + 1;
            return i5;
        }

        static /* synthetic */ int m(d dVar) {
            int i5 = dVar.f16739c;
            dVar.f16739c = i5 - 1;
            return i5;
        }

        static /* synthetic */ int n(d dVar, int i5) {
            int i6 = dVar.f16739c + i5;
            dVar.f16739c = i6;
            return i6;
        }

        static /* synthetic */ int q(d dVar, int i5) {
            int i6 = dVar.f16742f + i5;
            dVar.f16742f = i6;
            return i6;
        }

        static /* synthetic */ int u(d dVar, int i5) {
            int i6 = dVar.f16740d + i5;
            dVar.f16740d = i6;
            return i6;
        }

        static /* synthetic */ int v(d dVar, int i5) {
            int i6 = dVar.f16740d - i5;
            dVar.f16740d = i6;
            return i6;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f16737a + ", mFlexLinePosition=" + this.f16739c + ", mPosition=" + this.f16740d + ", mOffset=" + this.f16741e + ", mScrollingOffset=" + this.f16742f + ", mLastScrollDelta=" + this.f16743g + ", mItemDirection=" + this.f16744h + ", mLayoutDirection=" + this.f16745i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        RecyclerView.p.d dVarP0 = RecyclerView.p.p0(context, attributeSet, i5, i6);
        int i7 = dVarP0.f12173a;
        if (i7 != 0) {
            if (i7 == 1) {
                if (dVarP0.f12175c) {
                    N2(3);
                } else {
                    N2(2);
                }
            }
        } else if (dVarP0.f12175c) {
            N2(1);
        } else {
            N2(0);
        }
        O2(1);
        M2(4);
        this.f16708Z = context;
    }

    private int A2(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (U() == 0 || i5 == 0) {
            return 0;
        }
        j2();
        int i6 = 1;
        this.f16697D.f16746j = true;
        boolean z4 = !l() && this.f16717x;
        if (!z4 ? i5 <= 0 : i5 >= 0) {
            i6 = -1;
        }
        int iAbs = Math.abs(i5);
        U2(i6, iAbs);
        int iK2 = this.f16697D.f16742f + k2(wVar, b5, this.f16697D);
        if (iK2 < 0) {
            return 0;
        }
        if (z4) {
            if (iAbs > iK2) {
                i5 = (-i6) * iK2;
            }
        } else if (iAbs > iK2) {
            i5 = i6 * iK2;
        }
        this.f16699F.r(-i5);
        this.f16697D.f16743g = i5;
        return i5;
    }

    private int B2(int i5) {
        if (U() == 0 || i5 == 0) {
            return 0;
        }
        j2();
        boolean zL = l();
        View view = this.f16709i0;
        int width = zL ? view.getWidth() : view.getHeight();
        int iV0 = zL ? v0() : h0();
        if (k0() == 1) {
            int iAbs = Math.abs(i5);
            if (i5 < 0) {
                return -Math.min((iV0 + this.f16698E.f16723d) - width, iAbs);
            }
            if (this.f16698E.f16723d + i5 > 0) {
                return -this.f16698E.f16723d;
            }
        } else {
            if (i5 > 0) {
                return Math.min((iV0 - this.f16698E.f16723d) - width, i5);
            }
            if (this.f16698E.f16723d + i5 < 0) {
                return -this.f16698E.f16723d;
            }
        }
        return i5;
    }

    private boolean C2(View view, boolean z4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iV0 = v0() - getPaddingRight();
        int iH0 = h0() - getPaddingBottom();
        int iX2 = x2(view);
        int iZ2 = z2(view);
        int iY2 = y2(view);
        int iV2 = v2(view);
        boolean z5 = paddingLeft <= iX2 && iV0 >= iY2;
        boolean z6 = iX2 >= iV0 || iY2 >= paddingLeft;
        boolean z7 = paddingTop <= iZ2 && iH0 >= iV2;
        boolean z8 = iZ2 >= iH0 || iV2 >= paddingTop;
        if (z4) {
            return z5 && z7;
        }
        return z6 && z8;
    }

    private int D2(com.google.android.flexbox.c cVar, d dVar) {
        return l() ? E2(cVar, dVar) : F2(cVar, dVar);
    }

    private static boolean E0(int i5, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (i7 > 0 && i5 != i7) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i5;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i5;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    private int E2(com.google.android.flexbox.c cVar, d dVar) {
        float f5;
        float f6;
        float f7;
        float measuredWidth;
        float measuredWidth2;
        float fMax;
        int iB;
        int i5;
        int i6;
        float f8;
        View viewE;
        int iY;
        int iX;
        c cVar2;
        float fL0;
        float fQ0;
        int iT0;
        com.google.android.flexbox.c cVar3 = cVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int iV0 = v0();
        int i7 = dVar.f16741e;
        if (dVar.f16745i == -1) {
            i7 -= cVar3.f16755g;
        }
        int i8 = i7;
        int i9 = dVar.f16740d;
        int i10 = this.f16714u;
        if (i10 == 0) {
            f5 = paddingLeft;
            f6 = iV0 - paddingRight;
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = cVar3.f16753e;
                    f5 = paddingLeft + ((iV0 - i11) / 2.0f);
                    f6 = (iV0 - paddingRight) - ((iV0 - i11) / 2.0f);
                } else if (i10 == 3) {
                    f5 = paddingLeft;
                    int i12 = cVar3.f16756h;
                    f7 = (iV0 - cVar3.f16753e) / (i12 != 1 ? i12 - 1 : 1.0f);
                    f6 = iV0 - paddingRight;
                } else if (i10 == 4) {
                    int i13 = cVar3.f16756h;
                    f7 = i13 != 0 ? (iV0 - cVar3.f16753e) / i13 : 0.0f;
                    float f9 = f7 / 2.0f;
                    f5 = paddingLeft + f9;
                    f6 = (iV0 - paddingRight) - f9;
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f16714u);
                    }
                    int i14 = cVar3.f16756h;
                    f7 = i14 != 0 ? (iV0 - cVar3.f16753e) / (i14 + 1) : 0.0f;
                    f5 = paddingLeft + f7;
                    f6 = (iV0 - paddingRight) - f7;
                }
                measuredWidth = f5 - this.f16698E.f16723d;
                measuredWidth2 = f6 - this.f16698E.f16723d;
                fMax = Math.max(f7, 0.0f);
                iB = cVar3.b();
                i5 = 0;
                i6 = i9;
                while (i6 < i9 + iB) {
                    f8 = measuredWidth2;
                    viewE = e(i6);
                    if (viewE == null) {
                        measuredWidth2 = f8;
                    } else {
                        if (dVar.f16745i == 1) {
                            u(viewE, f16693l0);
                            o(viewE);
                        } else {
                            u(viewE, f16693l0);
                            p(viewE, i5);
                            i5++;
                        }
                        int i15 = i5;
                        com.google.android.flexbox.d dVar2 = this.f16694A;
                        long j5 = dVar2.f16770d[i6];
                        iY = dVar2.y(j5);
                        iX = this.f16694A.x(j5);
                        cVar2 = (c) viewE.getLayoutParams();
                        if (O1(viewE, iY, iX, cVar2)) {
                            viewE.measure(iY, iX);
                        }
                        fL0 = measuredWidth + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + l0(viewE);
                        fQ0 = f8 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE));
                        iT0 = i8 + t0(viewE);
                        if (this.f16717x) {
                            this.f16694A.Q(viewE, cVar3, Math.round(fQ0) - viewE.getMeasuredWidth(), iT0, Math.round(fQ0), viewE.getMeasuredHeight() + iT0);
                        } else {
                            this.f16694A.Q(viewE, cVar, Math.round(fL0), iT0, viewE.getMeasuredWidth() + Math.round(fL0), iT0 + viewE.getMeasuredHeight());
                        }
                        i5 = i15;
                        measuredWidth = fL0 + viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE) + fMax;
                        measuredWidth2 = fQ0 - (((viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + l0(viewE)) + fMax);
                    }
                    i6++;
                    cVar3 = cVar;
                }
                d.n(dVar, this.f16697D.f16745i);
                return cVar.a();
            }
            int i16 = cVar3.f16753e;
            float f10 = (iV0 - i16) + paddingRight;
            f6 = i16 - paddingLeft;
            f5 = f10;
        }
        f7 = 0.0f;
        measuredWidth = f5 - this.f16698E.f16723d;
        measuredWidth2 = f6 - this.f16698E.f16723d;
        fMax = Math.max(f7, 0.0f);
        iB = cVar3.b();
        i5 = 0;
        i6 = i9;
        while (i6 < i9 + iB) {
            f8 = measuredWidth2;
            viewE = e(i6);
            if (viewE == null) {
                measuredWidth2 = f8;
            } else {
                if (dVar.f16745i == 1) {
                    u(viewE, f16693l0);
                    o(viewE);
                } else {
                    u(viewE, f16693l0);
                    p(viewE, i5);
                    i5++;
                }
                int i17 = i5;
                com.google.android.flexbox.d dVar3 = this.f16694A;
                long j6 = dVar3.f16770d[i6];
                iY = dVar3.y(j6);
                iX = this.f16694A.x(j6);
                cVar2 = (c) viewE.getLayoutParams();
                if (O1(viewE, iY, iX, cVar2)) {
                    viewE.measure(iY, iX);
                }
                fL0 = measuredWidth + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + l0(viewE);
                fQ0 = f8 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE));
                iT0 = i8 + t0(viewE);
                if (this.f16717x) {
                    this.f16694A.Q(viewE, cVar3, Math.round(fQ0) - viewE.getMeasuredWidth(), iT0, Math.round(fQ0), viewE.getMeasuredHeight() + iT0);
                } else {
                    this.f16694A.Q(viewE, cVar, Math.round(fL0), iT0, viewE.getMeasuredWidth() + Math.round(fL0), iT0 + viewE.getMeasuredHeight());
                }
                i5 = i17;
                measuredWidth = fL0 + viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE) + fMax;
                measuredWidth2 = fQ0 - (((viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + l0(viewE)) + fMax);
            }
            i6++;
            cVar3 = cVar;
        }
        d.n(dVar, this.f16697D.f16745i);
        return cVar.a();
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
    private int F2(com.google.android.flexbox.c cVar, d dVar) {
        float f5;
        float f6;
        float f7;
        float measuredHeight;
        float measuredHeight2;
        float fMax;
        int iB;
        int i5;
        int i6;
        float f8;
        View viewE;
        int iY;
        int iX;
        c cVar2;
        float fT0;
        float fS;
        int iL0;
        int iQ0;
        boolean z4;
        boolean z5;
        com.google.android.flexbox.c cVar3 = cVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int iH0 = h0();
        int i7 = dVar.f16741e;
        int i8 = dVar.f16741e;
        if (dVar.f16745i == -1) {
            int i9 = cVar3.f16755g;
            i7 -= i9;
            i8 += i9;
        }
        int i10 = i7;
        int i11 = i8;
        int i12 = dVar.f16740d;
        int i13 = this.f16714u;
        boolean z6 = true;
        if (i13 == 0) {
            f5 = paddingTop;
            f6 = iH0 - paddingBottom;
        } else {
            if (i13 != 1) {
                if (i13 == 2) {
                    int i14 = cVar3.f16753e;
                    f5 = paddingTop + ((iH0 - i14) / 2.0f);
                    f6 = (iH0 - paddingBottom) - ((iH0 - i14) / 2.0f);
                } else if (i13 == 3) {
                    f5 = paddingTop;
                    int i15 = cVar3.f16756h;
                    f7 = (iH0 - cVar3.f16753e) / (i15 != 1 ? i15 - 1 : 1.0f);
                    f6 = iH0 - paddingBottom;
                } else if (i13 == 4) {
                    int i16 = cVar3.f16756h;
                    f7 = i16 != 0 ? (iH0 - cVar3.f16753e) / i16 : 0.0f;
                    float f9 = f7 / 2.0f;
                    f5 = paddingTop + f9;
                    f6 = (iH0 - paddingBottom) - f9;
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f16714u);
                    }
                    int i17 = cVar3.f16756h;
                    f7 = i17 != 0 ? (iH0 - cVar3.f16753e) / (i17 + 1) : 0.0f;
                    f5 = paddingTop + f7;
                    f6 = (iH0 - paddingBottom) - f7;
                }
                measuredHeight = f5 - this.f16698E.f16723d;
                measuredHeight2 = f6 - this.f16698E.f16723d;
                fMax = Math.max(f7, 0.0f);
                iB = cVar3.b();
                i5 = 0;
                i6 = i12;
                while (i6 < i12 + iB) {
                    f8 = measuredHeight2;
                    viewE = e(i6);
                    if (viewE == null) {
                        measuredHeight2 = f8;
                        z5 = z6;
                    } else {
                        com.google.android.flexbox.d dVar2 = this.f16694A;
                        long j5 = dVar2.f16770d[i6];
                        iY = dVar2.y(j5);
                        iX = this.f16694A.x(j5);
                        cVar2 = (c) viewE.getLayoutParams();
                        if (O1(viewE, iY, iX, cVar2)) {
                            viewE.measure(iY, iX);
                        }
                        fT0 = measuredHeight + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + t0(viewE);
                        fS = f8 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + S(viewE));
                        if (dVar.f16745i == 1) {
                            u(viewE, f16693l0);
                            o(viewE);
                        } else {
                            u(viewE, f16693l0);
                            p(viewE, i5);
                            i5++;
                        }
                        int i18 = i5;
                        iL0 = l0(viewE) + i10;
                        iQ0 = i11 - q0(viewE);
                        z4 = this.f16717x;
                        if (z4) {
                            z5 = true;
                            if (this.f16718y) {
                                this.f16694A.R(viewE, cVar, z4, iL0, Math.round(fS) - viewE.getMeasuredHeight(), iL0 + viewE.getMeasuredWidth(), Math.round(fS));
                            } else {
                                this.f16694A.R(viewE, cVar, z4, iL0, Math.round(fT0), iL0 + viewE.getMeasuredWidth(), viewE.getMeasuredHeight() + Math.round(fT0));
                            }
                        } else if (this.f16718y) {
                            z5 = true;
                            this.f16694A.R(viewE, cVar3, z4, iQ0 - viewE.getMeasuredWidth(), Math.round(fS) - viewE.getMeasuredHeight(), iQ0, Math.round(fS));
                        } else {
                            z5 = true;
                            this.f16694A.R(viewE, cVar, z4, iQ0 - viewE.getMeasuredWidth(), Math.round(fT0), iQ0, viewE.getMeasuredHeight() + Math.round(fT0));
                        }
                        i5 = i18;
                        measuredHeight = fT0 + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + S(viewE) + fMax;
                        measuredHeight2 = fS - (((viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin) + t0(viewE)) + fMax);
                    }
                    i6++;
                    cVar3 = cVar;
                    z6 = z5;
                }
                d.n(dVar, this.f16697D.f16745i);
                return cVar.a();
            }
            int i19 = cVar3.f16753e;
            float f10 = (iH0 - i19) + paddingBottom;
            f6 = i19 - paddingTop;
            f5 = f10;
        }
        f7 = 0.0f;
        measuredHeight = f5 - this.f16698E.f16723d;
        measuredHeight2 = f6 - this.f16698E.f16723d;
        fMax = Math.max(f7, 0.0f);
        iB = cVar3.b();
        i5 = 0;
        i6 = i12;
        while (i6 < i12 + iB) {
            f8 = measuredHeight2;
            viewE = e(i6);
            if (viewE == null) {
                measuredHeight2 = f8;
                z5 = z6;
            } else {
                com.google.android.flexbox.d dVar3 = this.f16694A;
                long j6 = dVar3.f16770d[i6];
                iY = dVar3.y(j6);
                iX = this.f16694A.x(j6);
                cVar2 = (c) viewE.getLayoutParams();
                if (O1(viewE, iY, iX, cVar2)) {
                    viewE.measure(iY, iX);
                }
                fT0 = measuredHeight + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + t0(viewE);
                fS = f8 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + S(viewE));
                if (dVar.f16745i == 1) {
                    u(viewE, f16693l0);
                    o(viewE);
                } else {
                    u(viewE, f16693l0);
                    p(viewE, i5);
                    i5++;
                }
                int i110 = i5;
                iL0 = l0(viewE) + i10;
                iQ0 = i11 - q0(viewE);
                z4 = this.f16717x;
                if (z4) {
                    z5 = true;
                    if (this.f16718y) {
                        this.f16694A.R(viewE, cVar, z4, iL0, Math.round(fS) - viewE.getMeasuredHeight(), iL0 + viewE.getMeasuredWidth(), Math.round(fS));
                    } else {
                        this.f16694A.R(viewE, cVar, z4, iL0, Math.round(fT0), iL0 + viewE.getMeasuredWidth(), viewE.getMeasuredHeight() + Math.round(fT0));
                    }
                } else if (this.f16718y) {
                    z5 = true;
                    this.f16694A.R(viewE, cVar3, z4, iQ0 - viewE.getMeasuredWidth(), Math.round(fS) - viewE.getMeasuredHeight(), iQ0, Math.round(fS));
                } else {
                    z5 = true;
                    this.f16694A.R(viewE, cVar, z4, iQ0 - viewE.getMeasuredWidth(), Math.round(fT0), iQ0, viewE.getMeasuredHeight() + Math.round(fT0));
                }
                i5 = i110;
                measuredHeight = fT0 + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + S(viewE) + fMax;
                measuredHeight2 = fS - (((viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin) + t0(viewE)) + fMax);
            }
            i6++;
            cVar3 = cVar;
            z6 = z5;
        }
        d.n(dVar, this.f16697D.f16745i);
        return cVar.a();
    }

    private void G2(RecyclerView.w wVar, d dVar) {
        if (dVar.f16746j) {
            if (dVar.f16745i == -1) {
                I2(wVar, dVar);
            } else {
                J2(wVar, dVar);
            }
        }
    }

    private void H2(RecyclerView.w wVar, int i5, int i6) {
        while (i6 >= i5) {
            w1(i6, wVar);
            i6--;
        }
    }

    private void I2(RecyclerView.w wVar, d dVar) {
        int iU;
        int i5;
        View viewT;
        int i6;
        if (dVar.f16742f < 0 || (iU = U()) == 0 || (viewT = T((i5 = iU - 1))) == null || (i6 = this.f16694A.f16769c[o0(viewT)]) == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f16719z.get(i6);
        for (int i7 = i5; i7 >= 0; i7--) {
            View viewT2 = T(i7);
            if (viewT2 != null) {
                if (!c2(viewT2, dVar.f16742f)) {
                    break;
                }
                if (cVar.f16763o != o0(viewT2)) {
                    continue;
                } else if (i6 <= 0) {
                    iU = i7;
                    break;
                } else {
                    i6 += dVar.f16745i;
                    cVar = this.f16719z.get(i6);
                    iU = i7;
                }
            }
        }
        H2(wVar, iU, i5);
    }

    private void J2(RecyclerView.w wVar, d dVar) {
        int iU;
        View viewT;
        if (dVar.f16742f < 0 || (iU = U()) == 0 || (viewT = T(0)) == null) {
            return;
        }
        int i5 = this.f16694A.f16769c[o0(viewT)];
        int i6 = -1;
        if (i5 == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f16719z.get(i5);
        for (int i7 = 0; i7 < iU; i7++) {
            View viewT2 = T(i7);
            if (viewT2 != null) {
                if (!d2(viewT2, dVar.f16742f)) {
                    break;
                }
                if (cVar.f16764p != o0(viewT2)) {
                    continue;
                } else if (i5 >= this.f16719z.size() - 1) {
                    i6 = i7;
                    break;
                } else {
                    i5 += dVar.f16745i;
                    cVar = this.f16719z.get(i5);
                    i6 = i7;
                }
            }
        }
        H2(wVar, 0, i6);
    }

    private void K2() {
        int iI0 = l() ? i0() : w0();
        this.f16697D.f16738b = iI0 == 0 || iI0 == Integer.MIN_VALUE;
    }

    private void L2() {
        int iK0 = k0();
        int i5 = this.f16712s;
        if (i5 == 0) {
            this.f16717x = iK0 == 1;
            this.f16718y = this.f16713t == 2;
            return;
        }
        if (i5 == 1) {
            this.f16717x = iK0 != 1;
            this.f16718y = this.f16713t == 2;
            return;
        }
        if (i5 == 2) {
            boolean z4 = iK0 == 1;
            this.f16717x = z4;
            if (this.f16713t == 2) {
                this.f16717x = !z4;
            }
            this.f16718y = false;
            return;
        }
        if (i5 != 3) {
            this.f16717x = false;
            this.f16718y = false;
            return;
        }
        boolean z5 = iK0 == 1;
        this.f16717x = z5;
        if (this.f16713t == 2) {
            this.f16717x = !z5;
        }
        this.f16718y = true;
    }

    private boolean O1(View view, int i5, int i6, RecyclerView.q qVar) {
        return (!view.isLayoutRequested() && D0() && E0(view.getWidth(), i5, ((ViewGroup.MarginLayoutParams) qVar).width) && E0(view.getHeight(), i6, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
    }

    private boolean P2(RecyclerView.B b5, b bVar) {
        if (U() == 0) {
            return false;
        }
        View viewO2 = bVar.f16724e ? o2(b5.b()) : l2(b5.b());
        if (viewO2 == null) {
            return false;
        }
        bVar.s(viewO2);
        if (b5.e() || !U1()) {
            return true;
        }
        if (this.f16699F.g(viewO2) < this.f16699F.i() && this.f16699F.d(viewO2) >= this.f16699F.m()) {
            return true;
        }
        bVar.f16722c = bVar.f16724e ? this.f16699F.i() : this.f16699F.m();
        return true;
    }

    private boolean Q2(RecyclerView.B b5, b bVar, e eVar) {
        int i5;
        View viewT;
        if (!b5.e() && (i5 = this.f16702I) != -1) {
            if (i5 >= 0 && i5 < b5.b()) {
                bVar.f16720a = this.f16702I;
                bVar.f16721b = this.f16694A.f16769c[bVar.f16720a];
                e eVar2 = this.f16701H;
                if (eVar2 != null && eVar2.h(b5.b())) {
                    bVar.f16722c = this.f16699F.m() + eVar.f16748b;
                    bVar.f16726g = true;
                    bVar.f16721b = -1;
                    return true;
                }
                if (this.f16703J != Integer.MIN_VALUE) {
                    if (l() || !this.f16717x) {
                        bVar.f16722c = this.f16699F.m() + this.f16703J;
                    } else {
                        bVar.f16722c = this.f16703J - this.f16699F.j();
                    }
                    return true;
                }
                View viewN = N(this.f16702I);
                if (viewN == null) {
                    if (U() > 0 && (viewT = T(0)) != null) {
                        bVar.f16724e = this.f16702I < o0(viewT);
                    }
                    bVar.r();
                } else {
                    if (this.f16699F.e(viewN) > this.f16699F.n()) {
                        bVar.r();
                        return true;
                    }
                    if (this.f16699F.g(viewN) - this.f16699F.m() < 0) {
                        bVar.f16722c = this.f16699F.m();
                        bVar.f16724e = false;
                        return true;
                    }
                    if (this.f16699F.i() - this.f16699F.d(viewN) < 0) {
                        bVar.f16722c = this.f16699F.i();
                        bVar.f16724e = true;
                        return true;
                    }
                    bVar.f16722c = bVar.f16724e ? this.f16699F.d(viewN) + this.f16699F.o() : this.f16699F.g(viewN);
                }
                return true;
            }
            this.f16702I = -1;
            this.f16703J = Integer.MIN_VALUE;
        }
        return false;
    }

    private void R2(RecyclerView.B b5, b bVar) {
        if (Q2(b5, bVar, this.f16701H) || P2(b5, bVar)) {
            return;
        }
        bVar.r();
        bVar.f16720a = 0;
        bVar.f16721b = 0;
    }

    private void S2(int i5) {
        if (i5 >= q2()) {
            return;
        }
        int iU = U();
        this.f16694A.t(iU);
        this.f16694A.u(iU);
        this.f16694A.s(iU);
        if (i5 >= this.f16694A.f16769c.length) {
            return;
        }
        this.f16710j0 = i5;
        View viewW2 = w2();
        if (viewW2 == null) {
            return;
        }
        this.f16702I = o0(viewW2);
        if (l() || !this.f16717x) {
            this.f16703J = this.f16699F.g(viewW2) - this.f16699F.m();
        } else {
            this.f16703J = this.f16699F.d(viewW2) + this.f16699F.j();
        }
    }

    private void T2(int i5) {
        int i6;
        int i7;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v0(), w0());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(h0(), i0());
        int iV0 = v0();
        int iH0 = h0();
        boolean z4 = false;
        if (l()) {
            int i8 = this.f16704V;
            if (i8 != Integer.MIN_VALUE && i8 != iV0) {
                z4 = true;
            }
            i6 = this.f16697D.f16738b ? this.f16708Z.getResources().getDisplayMetrics().heightPixels : this.f16697D.f16737a;
        } else {
            int i9 = this.f16705W;
            if (i9 != Integer.MIN_VALUE && i9 != iH0) {
                z4 = true;
            }
            i6 = this.f16697D.f16738b ? this.f16708Z.getResources().getDisplayMetrics().widthPixels : this.f16697D.f16737a;
        }
        int i10 = i6;
        this.f16704V = iV0;
        this.f16705W = iH0;
        int i11 = this.f16710j0;
        if (i11 == -1 && (this.f16702I != -1 || z4)) {
            if (this.f16698E.f16724e) {
                return;
            }
            this.f16719z.clear();
            this.f16711k0.a();
            if (l()) {
                this.f16694A.e(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i10, this.f16698E.f16720a, this.f16719z);
            } else {
                this.f16694A.h(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i10, this.f16698E.f16720a, this.f16719z);
            }
            this.f16719z = this.f16711k0.f16772a;
            this.f16694A.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f16694A.X();
            b bVar = this.f16698E;
            bVar.f16721b = this.f16694A.f16769c[bVar.f16720a];
            this.f16697D.f16739c = this.f16698E.f16721b;
            return;
        }
        int iMin = i11 != -1 ? Math.min(i11, this.f16698E.f16720a) : this.f16698E.f16720a;
        this.f16711k0.a();
        if (!l()) {
            i7 = iMin;
            if (this.f16719z.size() > 0) {
                this.f16694A.j(this.f16719z, i7);
                iMin = i7;
                this.f16694A.b(this.f16711k0, iMakeMeasureSpec2, iMakeMeasureSpec, i10, iMin, this.f16698E.f16720a, this.f16719z);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i7 = iMin;
            } else {
                this.f16694A.s(i5);
                this.f16694A.g(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i10, 0, this.f16719z);
            }
        } else if (this.f16719z.size() > 0) {
            this.f16694A.j(this.f16719z, iMin);
            this.f16694A.b(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i10, iMin, this.f16698E.f16720a, this.f16719z);
            i7 = iMin;
        } else {
            i7 = iMin;
            this.f16694A.s(i5);
            this.f16694A.d(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i10, 0, this.f16719z);
        }
        this.f16719z = this.f16711k0.f16772a;
        this.f16694A.q(iMakeMeasureSpec, iMakeMeasureSpec2, i7);
        this.f16694A.Y(i7);
    }

    private void U2(int i5, int i6) {
        this.f16697D.f16745i = i5;
        boolean zL = l();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v0(), w0());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(h0(), i0());
        boolean z4 = !zL && this.f16717x;
        if (i5 == 1) {
            View viewT = T(U() - 1);
            if (viewT == null) {
                return;
            }
            this.f16697D.f16741e = this.f16699F.d(viewT);
            int iO0 = o0(viewT);
            View viewP2 = p2(viewT, this.f16719z.get(this.f16694A.f16769c[iO0]));
            this.f16697D.f16744h = 1;
            d dVar = this.f16697D;
            dVar.f16740d = iO0 + dVar.f16744h;
            if (this.f16694A.f16769c.length <= this.f16697D.f16740d) {
                this.f16697D.f16739c = -1;
            } else {
                d dVar2 = this.f16697D;
                dVar2.f16739c = this.f16694A.f16769c[dVar2.f16740d];
            }
            if (z4) {
                this.f16697D.f16741e = this.f16699F.g(viewP2);
                this.f16697D.f16742f = (-this.f16699F.g(viewP2)) + this.f16699F.m();
                d dVar3 = this.f16697D;
                dVar3.f16742f = Math.max(dVar3.f16742f, 0);
            } else {
                this.f16697D.f16741e = this.f16699F.d(viewP2);
                this.f16697D.f16742f = this.f16699F.d(viewP2) - this.f16699F.i();
            }
            if ((this.f16697D.f16739c == -1 || this.f16697D.f16739c > this.f16719z.size() - 1) && this.f16697D.f16740d <= getFlexItemCount()) {
                int i7 = i6 - this.f16697D.f16742f;
                this.f16711k0.a();
                if (i7 > 0) {
                    if (zL) {
                        this.f16694A.d(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i7, this.f16697D.f16740d, this.f16719z);
                    } else {
                        this.f16694A.g(this.f16711k0, iMakeMeasureSpec, iMakeMeasureSpec2, i7, this.f16697D.f16740d, this.f16719z);
                    }
                    this.f16694A.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f16697D.f16740d);
                    this.f16694A.Y(this.f16697D.f16740d);
                }
            }
        } else {
            View viewT2 = T(0);
            if (viewT2 == null) {
                return;
            }
            this.f16697D.f16741e = this.f16699F.g(viewT2);
            int iO1 = o0(viewT2);
            View viewM2 = m2(viewT2, this.f16719z.get(this.f16694A.f16769c[iO1]));
            this.f16697D.f16744h = 1;
            int i8 = this.f16694A.f16769c[iO1];
            if (i8 == -1) {
                i8 = 0;
            }
            if (i8 > 0) {
                this.f16697D.f16740d = iO1 - this.f16719z.get(i8 - 1).b();
            } else {
                this.f16697D.f16740d = -1;
            }
            this.f16697D.f16739c = i8 > 0 ? i8 - 1 : 0;
            if (z4) {
                this.f16697D.f16741e = this.f16699F.d(viewM2);
                this.f16697D.f16742f = this.f16699F.d(viewM2) - this.f16699F.i();
                d dVar4 = this.f16697D;
                dVar4.f16742f = Math.max(dVar4.f16742f, 0);
            } else {
                this.f16697D.f16741e = this.f16699F.g(viewM2);
                this.f16697D.f16742f = (-this.f16699F.g(viewM2)) + this.f16699F.m();
            }
        }
        d dVar5 = this.f16697D;
        dVar5.f16737a = i6 - dVar5.f16742f;
    }

    private void V2(b bVar, boolean z4, boolean z5) {
        if (z5) {
            K2();
        } else {
            this.f16697D.f16738b = false;
        }
        if (l() || !this.f16717x) {
            this.f16697D.f16737a = this.f16699F.i() - bVar.f16722c;
        } else {
            this.f16697D.f16737a = bVar.f16722c - getPaddingRight();
        }
        this.f16697D.f16740d = bVar.f16720a;
        this.f16697D.f16744h = 1;
        this.f16697D.f16745i = 1;
        this.f16697D.f16741e = bVar.f16722c;
        this.f16697D.f16742f = Integer.MIN_VALUE;
        this.f16697D.f16739c = bVar.f16721b;
        if (!z4 || this.f16719z.size() <= 1 || bVar.f16721b < 0 || bVar.f16721b >= this.f16719z.size() - 1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f16719z.get(bVar.f16721b);
        d.l(this.f16697D);
        d.u(this.f16697D, cVar.b());
    }

    private void W2(b bVar, boolean z4, boolean z5) {
        if (z5) {
            K2();
        } else {
            this.f16697D.f16738b = false;
        }
        if (l() || !this.f16717x) {
            this.f16697D.f16737a = bVar.f16722c - this.f16699F.m();
        } else {
            this.f16697D.f16737a = (this.f16709i0.getWidth() - bVar.f16722c) - this.f16699F.m();
        }
        this.f16697D.f16740d = bVar.f16720a;
        this.f16697D.f16744h = 1;
        this.f16697D.f16745i = -1;
        this.f16697D.f16741e = bVar.f16722c;
        this.f16697D.f16742f = Integer.MIN_VALUE;
        this.f16697D.f16739c = bVar.f16721b;
        if (!z4 || bVar.f16721b <= 0 || this.f16719z.size() <= bVar.f16721b) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f16719z.get(bVar.f16721b);
        d.m(this.f16697D);
        d.v(this.f16697D, cVar.b());
    }

    private boolean c2(View view, int i5) {
        if (l() || !this.f16717x) {
            return this.f16699F.g(view) >= this.f16699F.h() - i5;
        }
        return this.f16699F.d(view) <= i5;
    }

    private boolean d2(View view, int i5) {
        if (l() || !this.f16717x) {
            return this.f16699F.d(view) <= i5;
        }
        return this.f16699F.h() - this.f16699F.g(view) <= i5;
    }

    private void e2() {
        this.f16719z.clear();
        this.f16698E.t();
        this.f16698E.f16723d = 0;
    }

    private int f2(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        int iB = b5.b();
        j2();
        View viewL2 = l2(iB);
        View viewO2 = o2(iB);
        if (b5.b() == 0 || viewL2 == null || viewO2 == null) {
            return 0;
        }
        return Math.min(this.f16699F.n(), this.f16699F.d(viewO2) - this.f16699F.g(viewL2));
    }

    private int g2(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        int iB = b5.b();
        View viewL2 = l2(iB);
        View viewO2 = o2(iB);
        if (b5.b() != 0 && viewL2 != null && viewO2 != null) {
            int iO0 = o0(viewL2);
            int iO1 = o0(viewO2);
            int iAbs = Math.abs(this.f16699F.d(viewO2) - this.f16699F.g(viewL2));
            int[] iArr = this.f16694A.f16769c;
            int i5 = iArr[iO0];
            if (i5 != 0 && i5 != -1) {
                return Math.round((i5 * (iAbs / ((iArr[iO1] - i5) + 1))) + (this.f16699F.m() - this.f16699F.g(viewL2)));
            }
        }
        return 0;
    }

    private int h2(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        int iB = b5.b();
        View viewL2 = l2(iB);
        View viewO2 = o2(iB);
        if (b5.b() == 0 || viewL2 == null || viewO2 == null) {
            return 0;
        }
        return (int) ((Math.abs(this.f16699F.d(viewO2) - this.f16699F.g(viewL2)) / ((q2() - n2()) + 1)) * b5.b());
    }

    private void i2() {
        if (this.f16697D == null) {
            this.f16697D = new d();
        }
    }

    private void j2() {
        if (this.f16699F != null) {
            return;
        }
        if (l()) {
            if (this.f16713t == 0) {
                this.f16699F = t.a(this);
                this.f16700G = t.c(this);
                return;
            } else {
                this.f16699F = t.c(this);
                this.f16700G = t.a(this);
                return;
            }
        }
        if (this.f16713t == 0) {
            this.f16699F = t.c(this);
            this.f16700G = t.a(this);
        } else {
            this.f16699F = t.a(this);
            this.f16700G = t.c(this);
        }
    }

    private int k2(RecyclerView.w wVar, RecyclerView.B b5, d dVar) {
        if (dVar.f16742f != Integer.MIN_VALUE) {
            if (dVar.f16737a < 0) {
                d.q(dVar, dVar.f16737a);
            }
            G2(wVar, dVar);
        }
        int i5 = dVar.f16737a;
        int iA = dVar.f16737a;
        boolean zL = l();
        int iD2 = 0;
        while (true) {
            if ((iA <= 0 && !this.f16697D.f16738b) || !dVar.D(b5, this.f16719z)) {
                break;
            }
            com.google.android.flexbox.c cVar = this.f16719z.get(dVar.f16739c);
            dVar.f16740d = cVar.f16763o;
            iD2 += D2(cVar, dVar);
            if (zL || !this.f16717x) {
                d.c(dVar, cVar.a() * dVar.f16745i);
            } else {
                d.d(dVar, cVar.a() * dVar.f16745i);
            }
            iA -= cVar.a();
        }
        d.i(dVar, iD2);
        if (dVar.f16742f != Integer.MIN_VALUE) {
            d.q(dVar, iD2);
            if (dVar.f16737a < 0) {
                d.q(dVar, dVar.f16737a);
            }
            G2(wVar, dVar);
        }
        return i5 - dVar.f16737a;
    }

    private View l2(int i5) {
        View viewS2 = s2(0, U(), i5);
        if (viewS2 == null) {
            return null;
        }
        int i6 = this.f16694A.f16769c[o0(viewS2)];
        if (i6 == -1) {
            return null;
        }
        return m2(viewS2, this.f16719z.get(i6));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    private View m2(View view, com.google.android.flexbox.c cVar) {
        boolean zL = l();
        int i5 = cVar.f16756h;
        for (int i6 = 1; i6 < i5; i6++) {
            View viewT = T(i6);
            if (viewT != null && viewT.getVisibility() != 8) {
                if (!this.f16717x || zL) {
                    if (this.f16699F.g(view) > this.f16699F.g(viewT)) {
                        view = viewT;
                    }
                } else if (this.f16699F.d(view) < this.f16699F.d(viewT)) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    private View o2(int i5) {
        View viewS2 = s2(U() - 1, -1, i5);
        if (viewS2 == null) {
            return null;
        }
        return p2(viewS2, this.f16719z.get(this.f16694A.f16769c[o0(viewS2)]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    private View p2(View view, com.google.android.flexbox.c cVar) {
        boolean zL = l();
        int iU = (U() - cVar.f16756h) - 1;
        for (int iU2 = U() - 2; iU2 > iU; iU2--) {
            View viewT = T(iU2);
            if (viewT != null && viewT.getVisibility() != 8) {
                if (!this.f16717x || zL) {
                    if (this.f16699F.d(view) < this.f16699F.d(viewT)) {
                        view = viewT;
                    }
                } else if (this.f16699F.g(view) > this.f16699F.g(viewT)) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    private View r2(int i5, int i6, boolean z4) {
        int i7 = i6 > i5 ? 1 : -1;
        while (i5 != i6) {
            View viewT = T(i5);
            if (C2(viewT, z4)) {
                return viewT;
            }
            i5 += i7;
        }
        return null;
    }

    private View s2(int i5, int i6, int i7) {
        int iO0;
        j2();
        i2();
        int iM = this.f16699F.m();
        int i8 = this.f16699F.i();
        int i9 = i6 > i5 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i5 != i6) {
            View viewT = T(i5);
            if (viewT != null && (iO0 = o0(viewT)) >= 0 && iO0 < i7) {
                if (((RecyclerView.q) viewT.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewT;
                    }
                } else {
                    if (this.f16699F.g(viewT) >= iM && this.f16699F.d(viewT) <= i8) {
                        return viewT;
                    }
                    if (view == null) {
                        view = viewT;
                    }
                }
            }
            i5 += i9;
        }
        return view != null ? view : view2;
    }

    private int t2(int i5, RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        int iA2;
        int i6;
        if (l() || !this.f16717x) {
            int i7 = this.f16699F.i() - i5;
            if (i7 <= 0) {
                return 0;
            }
            iA2 = -A2(-i7, wVar, b5);
        } else {
            int iM = i5 - this.f16699F.m();
            if (iM <= 0) {
                return 0;
            }
            iA2 = A2(iM, wVar, b5);
        }
        int i8 = i5 + iA2;
        if (!z4 || (i6 = this.f16699F.i() - i8) <= 0) {
            return iA2;
        }
        this.f16699F.r(i6);
        return i6 + iA2;
    }

    private int u2(int i5, RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        int iA2;
        int iM;
        if (l() || !this.f16717x) {
            int iM2 = i5 - this.f16699F.m();
            if (iM2 <= 0) {
                return 0;
            }
            iA2 = -A2(iM2, wVar, b5);
        } else {
            int i6 = this.f16699F.i() - i5;
            if (i6 <= 0) {
                return 0;
            }
            iA2 = A2(-i6, wVar, b5);
        }
        int i7 = i5 + iA2;
        if (!z4 || (iM = i7 - this.f16699F.m()) <= 0) {
            return iA2;
        }
        this.f16699F.r(-iM);
        return iA2 - iM;
    }

    private int v2(View view) {
        return Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).bottomMargin;
    }

    private View w2() {
        return T(0);
    }

    private int x2(View view) {
        return b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).leftMargin;
    }

    private int y2(View view) {
        return e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).rightMargin;
    }

    private int z2(View view) {
        return f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).topMargin;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int B(RecyclerView.B b5) {
        return f2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C(RecyclerView.B b5) {
        return g2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int D(RecyclerView.B b5) {
        return h2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int E(RecyclerView.B b5) {
        return f2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F(RecyclerView.B b5) {
        return g2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (!l() || this.f16713t == 0) {
            int iA2 = A2(i5, wVar, b5);
            this.f16707Y.clear();
            return iA2;
        }
        int iB2 = B2(i5);
        b.l(this.f16698E, iB2);
        this.f16700G.r(-iB2);
        return iB2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int G(RecyclerView.B b5) {
        return h2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(int i5) {
        this.f16702I = i5;
        this.f16703J = Integer.MIN_VALUE;
        e eVar = this.f16701H;
        if (eVar != null) {
            eVar.l();
        }
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int H1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (l() || (this.f16713t == 0 && !l())) {
            int iA2 = A2(i5, wVar, b5);
            this.f16707Y.clear();
            return iA2;
        }
        int iB2 = B2(i5);
        b.l(this.f16698E, iB2);
        this.f16700G.r(-iB2);
        return iB2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        s1();
    }

    public void M2(int i5) {
        int i6 = this.f16715v;
        if (i6 != i5) {
            if (i6 == 4 || i5 == 4) {
                s1();
                e2();
            }
            this.f16715v = i5;
            C1();
        }
    }

    public void N2(int i5) {
        if (this.f16712s != i5) {
            s1();
            this.f16712s = i5;
            this.f16699F = null;
            this.f16700G = null;
            e2();
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q O() {
        return new c(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(RecyclerView recyclerView) {
        super.O0(recyclerView);
        this.f16709i0 = (View) recyclerView.getParent();
    }

    public void O2(int i5) {
        if (i5 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i6 = this.f16713t;
        if (i6 != i5) {
            if (i6 == 0 || i5 == 0) {
                s1();
                e2();
            }
            this.f16713t = i5;
            this.f16699F = null;
            this.f16700G = null;
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q P(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Q0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.Q0(recyclerView, wVar);
        if (this.f16706X) {
            t1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void R1(RecyclerView recyclerView, RecyclerView.B b5, int i5) {
        p pVar = new p(recyclerView.getContext());
        pVar.p(i5);
        S1(pVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Z0(RecyclerView recyclerView, int i5, int i6) {
        super.Z0(recyclerView, i5, i6);
        S2(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF a(int i5) {
        View viewT;
        if (U() == 0 || (viewT = T(0)) == null) {
            return null;
        }
        int i6 = i5 < o0(viewT) ? -1 : 1;
        return l() ? new PointF(0.0f, i6) : new PointF(i6, 0.0f);
    }

    @Override // com.google.android.flexbox.a
    public void b(View view, int i5, int i6, com.google.android.flexbox.c cVar) {
        u(view, f16693l0);
        if (l()) {
            int iL0 = l0(view) + q0(view);
            cVar.f16753e += iL0;
            cVar.f16754f += iL0;
        } else {
            int iT0 = t0(view) + S(view);
            cVar.f16753e += iT0;
            cVar.f16754f += iT0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView recyclerView, int i5, int i6, int i7) {
        super.b1(recyclerView, i5, i6, i7);
        S2(Math.min(i5, i6));
    }

    @Override // com.google.android.flexbox.a
    public int c(int i5, int i6, int i7) {
        return RecyclerView.p.V(v0(), w0(), i6, i7, v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView recyclerView, int i5, int i6) {
        super.c1(recyclerView, i5, i6);
        S2(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void d1(RecyclerView recyclerView, int i5, int i6) {
        super.d1(recyclerView, i5, i6);
        S2(i5);
    }

    @Override // com.google.android.flexbox.a
    public View e(int i5) {
        View view = this.f16707Y.get(i5);
        return view != null ? view : this.f16695B.o(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView recyclerView, int i5, int i6, Object obj) {
        super.e1(recyclerView, i5, i6, obj);
        S2(i5);
    }

    @Override // com.google.android.flexbox.a
    public int f(int i5, int i6, int i7) {
        return RecyclerView.p.V(h0(), i0(), i6, i7, w());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void f1(RecyclerView.w wVar, RecyclerView.B b5) {
        int i5;
        int i6;
        this.f16695B = wVar;
        this.f16696C = b5;
        int iB = b5.b();
        if (iB == 0 && b5.e()) {
            return;
        }
        L2();
        j2();
        i2();
        this.f16694A.t(iB);
        this.f16694A.u(iB);
        this.f16694A.s(iB);
        this.f16697D.f16746j = false;
        e eVar = this.f16701H;
        if (eVar != null && eVar.h(iB)) {
            this.f16702I = this.f16701H.f16747a;
        }
        if (!this.f16698E.f16725f || this.f16702I != -1 || this.f16701H != null) {
            this.f16698E.t();
            R2(b5, this.f16698E);
            this.f16698E.f16725f = true;
        }
        H(wVar);
        if (this.f16698E.f16724e) {
            W2(this.f16698E, false, true);
        } else {
            V2(this.f16698E, false, true);
        }
        T2(iB);
        k2(wVar, b5, this.f16697D);
        if (this.f16698E.f16724e) {
            i6 = this.f16697D.f16741e;
            V2(this.f16698E, true, false);
            k2(wVar, b5, this.f16697D);
            i5 = this.f16697D.f16741e;
        } else {
            i5 = this.f16697D.f16741e;
            W2(this.f16698E, true, false);
            k2(wVar, b5, this.f16697D);
            i6 = this.f16697D.f16741e;
        }
        if (U() > 0) {
            if (this.f16698E.f16724e) {
                u2(i6 + t2(i5, wVar, b5, true), wVar, b5, false);
            } else {
                t2(i5 + u2(i6, wVar, b5, true), wVar, b5, false);
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public int g(View view) {
        int iL0;
        int iQ0;
        if (l()) {
            iL0 = t0(view);
            iQ0 = S(view);
        } else {
            iL0 = l0(view);
            iQ0 = q0(view);
        }
        return iL0 + iQ0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(RecyclerView.B b5) {
        super.g1(b5);
        this.f16701H = null;
        this.f16702I = -1;
        this.f16703J = Integer.MIN_VALUE;
        this.f16710j0 = -1;
        this.f16698E.t();
        this.f16707Y.clear();
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f16715v;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f16712s;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.f16696C.b();
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.c> getFlexLinesInternal() {
        return this.f16719z;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f16713t;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.f16719z.size() == 0) {
            return 0;
        }
        int size = this.f16719z.size();
        int iMax = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < size; i5++) {
            iMax = Math.max(iMax, this.f16719z.get(i5).f16753e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f16716w;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f16719z.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += this.f16719z.get(i6).f16755g;
        }
        return i5;
    }

    @Override // com.google.android.flexbox.a
    public View i(int i5) {
        return e(i5);
    }

    @Override // com.google.android.flexbox.a
    public void j(int i5, View view) {
        this.f16707Y.put(i5, view);
    }

    @Override // com.google.android.flexbox.a
    public int k(View view, int i5, int i6) {
        int iT0;
        int iS;
        if (l()) {
            iT0 = l0(view);
            iS = q0(view);
        } else {
            iT0 = t0(view);
            iS = S(view);
        }
        return iT0 + iS;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.f16701H = (e) parcelable;
            C1();
        }
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i5 = this.f16712s;
        return i5 == 0 || i5 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable l1() {
        if (this.f16701H != null) {
            return new e(this.f16701H);
        }
        e eVar = new e();
        if (U() <= 0) {
            eVar.l();
            return eVar;
        }
        View viewW2 = w2();
        eVar.f16747a = o0(viewW2);
        eVar.f16748b = this.f16699F.g(viewW2) - this.f16699F.m();
        return eVar;
    }

    public int n2() {
        View viewR2 = r2(0, U(), false);
        if (viewR2 == null) {
            return -1;
        }
        return o0(viewR2);
    }

    public int q2() {
        View viewR2 = r2(U() - 1, -1, false);
        if (viewR2 == null) {
            return -1;
        }
        return o0(viewR2);
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<com.google.android.flexbox.c> list) {
        this.f16719z = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean v() {
        if (this.f16713t == 0) {
            return l();
        }
        if (!l()) {
            return true;
        }
        int iV0 = v0();
        View view = this.f16709i0;
        return iV0 > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w() {
        if (this.f16713t == 0) {
            return !l();
        }
        if (!l()) {
            int iH0 = h0();
            View view = this.f16709i0;
            if (iH0 <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean z0() {
        return true;
    }

    private static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16748b;

        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i5) {
                return new e[i5];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(int i5) {
            int i6 = this.f16747a;
            return i6 >= 0 && i6 < i5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            this.f16747a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f16747a + ", mAnchorOffset=" + this.f16748b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f16747a);
            parcel.writeInt(this.f16748b);
        }

        e() {
        }

        private e(Parcel parcel) {
            this.f16747a = parcel.readInt();
            this.f16748b = parcel.readInt();
        }

        private e(e eVar) {
            this.f16747a = eVar.f16747a;
            this.f16748b = eVar.f16748b;
        }
    }

    public static class c extends RecyclerView.q implements com.google.android.flexbox.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f16728e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f16729f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16730g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f16731h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16732i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f16733j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f16734k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f16735l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f16736m;

        class a implements Parcelable.Creator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i5) {
                return new c[i5];
            }
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16728e = 0.0f;
            this.f16729f = 1.0f;
            this.f16730g = -1;
            this.f16731h = -1.0f;
            this.f16734k = 16777215;
            this.f16735l = 16777215;
        }

        @Override // com.google.android.flexbox.b
        public int C() {
            return this.f16734k;
        }

        @Override // com.google.android.flexbox.b
        public void G(int i5) {
            this.f16732i = i5;
        }

        @Override // com.google.android.flexbox.b
        public int J() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.b
        public int K() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.b
        public int P() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.b
        public int R() {
            return this.f16733j;
        }

        @Override // com.google.android.flexbox.b
        public int T() {
            return this.f16735l;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.b
        public int g() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.b
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.b
        public int i() {
            return this.f16730g;
        }

        @Override // com.google.android.flexbox.b
        public int j() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.b
        public float k() {
            return this.f16729f;
        }

        @Override // com.google.android.flexbox.b
        public int r() {
            return this.f16732i;
        }

        @Override // com.google.android.flexbox.b
        public int t() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.b
        public void u(int i5) {
            this.f16733j = i5;
        }

        @Override // com.google.android.flexbox.b
        public float v() {
            return this.f16728e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeFloat(this.f16728e);
            parcel.writeFloat(this.f16729f);
            parcel.writeInt(this.f16730g);
            parcel.writeFloat(this.f16731h);
            parcel.writeInt(this.f16732i);
            parcel.writeInt(this.f16733j);
            parcel.writeInt(this.f16734k);
            parcel.writeInt(this.f16735l);
            parcel.writeByte(this.f16736m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public float y() {
            return this.f16731h;
        }

        @Override // com.google.android.flexbox.b
        public boolean z() {
            return this.f16736m;
        }

        public c(int i5, int i6) {
            super(i5, i6);
            this.f16728e = 0.0f;
            this.f16729f = 1.0f;
            this.f16730g = -1;
            this.f16731h = -1.0f;
            this.f16734k = 16777215;
            this.f16735l = 16777215;
        }

        protected c(Parcel parcel) {
            super(-2, -2);
            this.f16728e = 0.0f;
            this.f16729f = 1.0f;
            this.f16730g = -1;
            this.f16731h = -1.0f;
            this.f16734k = 16777215;
            this.f16735l = 16777215;
            this.f16728e = parcel.readFloat();
            this.f16729f = parcel.readFloat();
            this.f16730g = parcel.readInt();
            this.f16731h = parcel.readFloat();
            this.f16732i = parcel.readInt();
            this.f16733j = parcel.readInt();
            this.f16734k = parcel.readInt();
            this.f16735l = parcel.readInt();
            this.f16736m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.a
    public void h(com.google.android.flexbox.c cVar) {
    }
}
