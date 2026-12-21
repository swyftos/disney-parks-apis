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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class FlexboxLayoutManager extends RecyclerView.p implements com.google.android.flexbox.a, RecyclerView.A.b {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Rect f26171l0 = new Rect();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private RecyclerView.w f26173B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private RecyclerView.B f26174C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private d f26175D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private t f26177F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private t f26178G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private e f26179H;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f26184X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final Context f26186Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f26187i0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f26190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f26191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f26192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f26193v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f26195x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f26196y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f26194w = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<com.google.android.flexbox.c> f26197z = new ArrayList();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final com.google.android.flexbox.d f26172A = new com.google.android.flexbox.d(this);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private b f26176E = new b();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f26180I = -1;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f26181J = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f26182V = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f26183W = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private SparseArray<View> f26185Y = new SparseArray<>();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f26188j0 = -1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private com.google.android.flexbox.d.b f26189k0 = new com.google.android.flexbox.d.b();

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f26202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f26203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f26204g;

        private b() {
            this.f26201d = 0;
        }

        static /* synthetic */ int l(b bVar, int i10) {
            int i11 = bVar.f26201d + i10;
            bVar.f26201d = i11;
            return i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            if (FlexboxLayoutManager.this.l() || !FlexboxLayoutManager.this.f26195x) {
                this.f26200c = this.f26202e ? FlexboxLayoutManager.this.f26177F.i() : FlexboxLayoutManager.this.f26177F.m();
            } else {
                this.f26200c = this.f26202e ? FlexboxLayoutManager.this.f26177F.i() : FlexboxLayoutManager.this.v0() - FlexboxLayoutManager.this.f26177F.m();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            t tVar = FlexboxLayoutManager.this.f26191t == 0 ? FlexboxLayoutManager.this.f26178G : FlexboxLayoutManager.this.f26177F;
            if (FlexboxLayoutManager.this.l() || !FlexboxLayoutManager.this.f26195x) {
                if (this.f26202e) {
                    this.f26200c = tVar.d(view) + tVar.o();
                } else {
                    this.f26200c = tVar.g(view);
                }
            } else if (this.f26202e) {
                this.f26200c = tVar.g(view) + tVar.o();
            } else {
                this.f26200c = tVar.d(view);
            }
            this.f26198a = FlexboxLayoutManager.this.o0(view);
            this.f26204g = false;
            int[] iArr = FlexboxLayoutManager.this.f26172A.f26247c;
            int i10 = this.f26198a;
            if (i10 == -1) {
                i10 = 0;
            }
            int i11 = iArr[i10];
            this.f26199b = i11 != -1 ? i11 : 0;
            if (FlexboxLayoutManager.this.f26197z.size() > this.f26199b) {
                this.f26198a = ((com.google.android.flexbox.c) FlexboxLayoutManager.this.f26197z.get(this.f26199b)).f26241o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.f26198a = -1;
            this.f26199b = -1;
            this.f26200c = Integer.MIN_VALUE;
            this.f26203f = false;
            this.f26204g = false;
            if (FlexboxLayoutManager.this.l()) {
                if (FlexboxLayoutManager.this.f26191t == 0) {
                    this.f26202e = FlexboxLayoutManager.this.f26190s == 1;
                    return;
                } else {
                    this.f26202e = FlexboxLayoutManager.this.f26191t == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f26191t == 0) {
                this.f26202e = FlexboxLayoutManager.this.f26190s == 3;
            } else {
                this.f26202e = FlexboxLayoutManager.this.f26191t == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f26198a + ", mFlexLinePosition=" + this.f26199b + ", mCoordinate=" + this.f26200c + ", mPerpendicularCoordinate=" + this.f26201d + ", mLayoutFromEnd=" + this.f26202e + ", mValid=" + this.f26203f + ", mAssignedFromSavedState=" + this.f26204g + '}';
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f26219e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f26220f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26221g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f26222h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f26223i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f26224j;

        private d() {
            this.f26222h = 1;
            this.f26223i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D(RecyclerView.B b10, List<com.google.android.flexbox.c> list) {
            int i10;
            int i11 = this.f26218d;
            return i11 >= 0 && i11 < b10.b() && (i10 = this.f26217c) >= 0 && i10 < list.size();
        }

        static /* synthetic */ int c(d dVar, int i10) {
            int i11 = dVar.f26219e + i10;
            dVar.f26219e = i11;
            return i11;
        }

        static /* synthetic */ int d(d dVar, int i10) {
            int i11 = dVar.f26219e - i10;
            dVar.f26219e = i11;
            return i11;
        }

        static /* synthetic */ int i(d dVar, int i10) {
            int i11 = dVar.f26215a - i10;
            dVar.f26215a = i11;
            return i11;
        }

        static /* synthetic */ int l(d dVar) {
            int i10 = dVar.f26217c;
            dVar.f26217c = i10 + 1;
            return i10;
        }

        static /* synthetic */ int m(d dVar) {
            int i10 = dVar.f26217c;
            dVar.f26217c = i10 - 1;
            return i10;
        }

        static /* synthetic */ int n(d dVar, int i10) {
            int i11 = dVar.f26217c + i10;
            dVar.f26217c = i11;
            return i11;
        }

        static /* synthetic */ int q(d dVar, int i10) {
            int i11 = dVar.f26220f + i10;
            dVar.f26220f = i11;
            return i11;
        }

        static /* synthetic */ int u(d dVar, int i10) {
            int i11 = dVar.f26218d + i10;
            dVar.f26218d = i11;
            return i11;
        }

        static /* synthetic */ int v(d dVar, int i10) {
            int i11 = dVar.f26218d - i10;
            dVar.f26218d = i11;
            return i11;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f26215a + ", mFlexLinePosition=" + this.f26217c + ", mPosition=" + this.f26218d + ", mOffset=" + this.f26219e + ", mScrollingOffset=" + this.f26220f + ", mLastScrollDelta=" + this.f26221g + ", mItemDirection=" + this.f26222h + ", mLayoutDirection=" + this.f26223i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.p.d dVarP0 = RecyclerView.p.p0(context, attributeSet, i10, i11);
        int i12 = dVarP0.f21525a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (dVarP0.f21527c) {
                    N2(3);
                } else {
                    N2(2);
                }
            }
        } else if (dVarP0.f21527c) {
            N2(1);
        } else {
            N2(0);
        }
        O2(1);
        M2(4);
        this.f26186Z = context;
    }

    private int A2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        j2();
        int i11 = 1;
        this.f26175D.f26224j = true;
        boolean z10 = !l() && this.f26195x;
        if (!z10 ? i10 <= 0 : i10 >= 0) {
            i11 = -1;
        }
        int iAbs = Math.abs(i10);
        U2(i11, iAbs);
        int iK2 = this.f26175D.f26220f + k2(wVar, b10, this.f26175D);
        if (iK2 < 0) {
            return 0;
        }
        if (z10) {
            if (iAbs > iK2) {
                i10 = (-i11) * iK2;
            }
        } else if (iAbs > iK2) {
            i10 = i11 * iK2;
        }
        this.f26177F.r(-i10);
        this.f26175D.f26221g = i10;
        return i10;
    }

    private int B2(int i10) {
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        j2();
        boolean zL = l();
        View view = this.f26187i0;
        int width = zL ? view.getWidth() : view.getHeight();
        int iV0 = zL ? v0() : h0();
        if (k0() == 1) {
            int iAbs = Math.abs(i10);
            if (i10 < 0) {
                return -Math.min((iV0 + this.f26176E.f26201d) - width, iAbs);
            }
            if (this.f26176E.f26201d + i10 > 0) {
                return -this.f26176E.f26201d;
            }
        } else {
            if (i10 > 0) {
                return Math.min((iV0 - this.f26176E.f26201d) - width, i10);
            }
            if (this.f26176E.f26201d + i10 < 0) {
                return -this.f26176E.f26201d;
            }
        }
        return i10;
    }

    private boolean C2(View view, boolean z10) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iV0 = v0() - getPaddingRight();
        int iH0 = h0() - getPaddingBottom();
        int iX2 = x2(view);
        int iZ2 = z2(view);
        int iY2 = y2(view);
        int iV2 = v2(view);
        boolean z11 = paddingLeft <= iX2 && iV0 >= iY2;
        boolean z12 = iX2 >= iV0 || iY2 >= paddingLeft;
        boolean z13 = paddingTop <= iZ2 && iH0 >= iV2;
        boolean z14 = iZ2 >= iH0 || iV2 >= paddingTop;
        if (z10) {
            return z11 && z13;
        }
        return z12 && z14;
    }

    private int D2(com.google.android.flexbox.c cVar, d dVar) {
        return l() ? E2(cVar, dVar) : F2(cVar, dVar);
    }

    private static boolean E0(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i10;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i10;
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
        float f10;
        float f11;
        float f12;
        float measuredWidth;
        float measuredWidth2;
        float fMax;
        int iB;
        int i10;
        int i11;
        float f13;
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
        int i12 = dVar.f26219e;
        if (dVar.f26223i == -1) {
            i12 -= cVar3.f26233g;
        }
        int i13 = i12;
        int i14 = dVar.f26218d;
        int i15 = this.f26192u;
        if (i15 == 0) {
            f10 = paddingLeft;
            f11 = iV0 - paddingRight;
        } else {
            if (i15 != 1) {
                if (i15 == 2) {
                    int i16 = cVar3.f26231e;
                    f10 = paddingLeft + ((iV0 - i16) / 2.0f);
                    f11 = (iV0 - paddingRight) - ((iV0 - i16) / 2.0f);
                } else if (i15 == 3) {
                    f10 = paddingLeft;
                    int i17 = cVar3.f26234h;
                    f12 = (iV0 - cVar3.f26231e) / (i17 != 1 ? i17 - 1 : 1.0f);
                    f11 = iV0 - paddingRight;
                } else if (i15 == 4) {
                    int i18 = cVar3.f26234h;
                    f12 = i18 != 0 ? (iV0 - cVar3.f26231e) / i18 : 0.0f;
                    float f14 = f12 / 2.0f;
                    f10 = paddingLeft + f14;
                    f11 = (iV0 - paddingRight) - f14;
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f26192u);
                    }
                    int i19 = cVar3.f26234h;
                    f12 = i19 != 0 ? (iV0 - cVar3.f26231e) / (i19 + 1) : 0.0f;
                    f10 = paddingLeft + f12;
                    f11 = (iV0 - paddingRight) - f12;
                }
                measuredWidth = f10 - this.f26176E.f26201d;
                measuredWidth2 = f11 - this.f26176E.f26201d;
                fMax = Math.max(f12, 0.0f);
                iB = cVar3.b();
                i10 = 0;
                i11 = i14;
                while (i11 < i14 + iB) {
                    f13 = measuredWidth2;
                    viewE = e(i11);
                    if (viewE == null) {
                        measuredWidth2 = f13;
                    } else {
                        if (dVar.f26223i == 1) {
                            u(viewE, f26171l0);
                            o(viewE);
                        } else {
                            u(viewE, f26171l0);
                            p(viewE, i10);
                            i10++;
                        }
                        int i20 = i10;
                        com.google.android.flexbox.d dVar2 = this.f26172A;
                        long j10 = dVar2.f26248d[i11];
                        iY = dVar2.y(j10);
                        iX = this.f26172A.x(j10);
                        cVar2 = (c) viewE.getLayoutParams();
                        if (O1(viewE, iY, iX, cVar2)) {
                            viewE.measure(iY, iX);
                        }
                        fL0 = measuredWidth + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + l0(viewE);
                        fQ0 = f13 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE));
                        iT0 = i13 + t0(viewE);
                        if (this.f26195x) {
                            this.f26172A.Q(viewE, cVar3, Math.round(fQ0) - viewE.getMeasuredWidth(), iT0, Math.round(fQ0), viewE.getMeasuredHeight() + iT0);
                        } else {
                            this.f26172A.Q(viewE, cVar, Math.round(fL0), iT0, viewE.getMeasuredWidth() + Math.round(fL0), iT0 + viewE.getMeasuredHeight());
                        }
                        i10 = i20;
                        measuredWidth = fL0 + viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE) + fMax;
                        measuredWidth2 = fQ0 - (((viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + l0(viewE)) + fMax);
                    }
                    i11++;
                    cVar3 = cVar;
                }
                d.n(dVar, this.f26175D.f26223i);
                return cVar.a();
            }
            int i21 = cVar3.f26231e;
            float f15 = (iV0 - i21) + paddingRight;
            f11 = i21 - paddingLeft;
            f10 = f15;
        }
        f12 = 0.0f;
        measuredWidth = f10 - this.f26176E.f26201d;
        measuredWidth2 = f11 - this.f26176E.f26201d;
        fMax = Math.max(f12, 0.0f);
        iB = cVar3.b();
        i10 = 0;
        i11 = i14;
        while (i11 < i14 + iB) {
            f13 = measuredWidth2;
            viewE = e(i11);
            if (viewE == null) {
                measuredWidth2 = f13;
            } else {
                if (dVar.f26223i == 1) {
                    u(viewE, f26171l0);
                    o(viewE);
                } else {
                    u(viewE, f26171l0);
                    p(viewE, i10);
                    i10++;
                }
                int i22 = i10;
                com.google.android.flexbox.d dVar3 = this.f26172A;
                long j11 = dVar3.f26248d[i11];
                iY = dVar3.y(j11);
                iX = this.f26172A.x(j11);
                cVar2 = (c) viewE.getLayoutParams();
                if (O1(viewE, iY, iX, cVar2)) {
                    viewE.measure(iY, iX);
                }
                fL0 = measuredWidth + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + l0(viewE);
                fQ0 = f13 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE));
                iT0 = i13 + t0(viewE);
                if (this.f26195x) {
                    this.f26172A.Q(viewE, cVar3, Math.round(fQ0) - viewE.getMeasuredWidth(), iT0, Math.round(fQ0), viewE.getMeasuredHeight() + iT0);
                } else {
                    this.f26172A.Q(viewE, cVar, Math.round(fL0), iT0, viewE.getMeasuredWidth() + Math.round(fL0), iT0 + viewE.getMeasuredHeight());
                }
                i10 = i22;
                measuredWidth = fL0 + viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + q0(viewE) + fMax;
                measuredWidth2 = fQ0 - (((viewE.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + l0(viewE)) + fMax);
            }
            i11++;
            cVar3 = cVar;
        }
        d.n(dVar, this.f26175D.f26223i);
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
        float f10;
        float f11;
        float f12;
        float measuredHeight;
        float measuredHeight2;
        float fMax;
        int iB;
        int i10;
        int i11;
        float f13;
        View viewE;
        int iY;
        int iX;
        c cVar2;
        float fT0;
        float fS;
        int iL0;
        int iQ0;
        boolean z10;
        boolean z11;
        com.google.android.flexbox.c cVar3 = cVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int iH0 = h0();
        int i12 = dVar.f26219e;
        int i13 = dVar.f26219e;
        if (dVar.f26223i == -1) {
            int i14 = cVar3.f26233g;
            i12 -= i14;
            i13 += i14;
        }
        int i15 = i12;
        int i16 = i13;
        int i17 = dVar.f26218d;
        int i18 = this.f26192u;
        boolean z12 = true;
        if (i18 == 0) {
            f10 = paddingTop;
            f11 = iH0 - paddingBottom;
        } else {
            if (i18 != 1) {
                if (i18 == 2) {
                    int i19 = cVar3.f26231e;
                    f10 = paddingTop + ((iH0 - i19) / 2.0f);
                    f11 = (iH0 - paddingBottom) - ((iH0 - i19) / 2.0f);
                } else if (i18 == 3) {
                    f10 = paddingTop;
                    int i20 = cVar3.f26234h;
                    f12 = (iH0 - cVar3.f26231e) / (i20 != 1 ? i20 - 1 : 1.0f);
                    f11 = iH0 - paddingBottom;
                } else if (i18 == 4) {
                    int i21 = cVar3.f26234h;
                    f12 = i21 != 0 ? (iH0 - cVar3.f26231e) / i21 : 0.0f;
                    float f14 = f12 / 2.0f;
                    f10 = paddingTop + f14;
                    f11 = (iH0 - paddingBottom) - f14;
                } else {
                    if (i18 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f26192u);
                    }
                    int i22 = cVar3.f26234h;
                    f12 = i22 != 0 ? (iH0 - cVar3.f26231e) / (i22 + 1) : 0.0f;
                    f10 = paddingTop + f12;
                    f11 = (iH0 - paddingBottom) - f12;
                }
                measuredHeight = f10 - this.f26176E.f26201d;
                measuredHeight2 = f11 - this.f26176E.f26201d;
                fMax = Math.max(f12, 0.0f);
                iB = cVar3.b();
                i10 = 0;
                i11 = i17;
                while (i11 < i17 + iB) {
                    f13 = measuredHeight2;
                    viewE = e(i11);
                    if (viewE == null) {
                        measuredHeight2 = f13;
                        z11 = z12;
                    } else {
                        com.google.android.flexbox.d dVar2 = this.f26172A;
                        long j10 = dVar2.f26248d[i11];
                        iY = dVar2.y(j10);
                        iX = this.f26172A.x(j10);
                        cVar2 = (c) viewE.getLayoutParams();
                        if (O1(viewE, iY, iX, cVar2)) {
                            viewE.measure(iY, iX);
                        }
                        fT0 = measuredHeight + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + t0(viewE);
                        fS = f13 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + S(viewE));
                        if (dVar.f26223i == 1) {
                            u(viewE, f26171l0);
                            o(viewE);
                        } else {
                            u(viewE, f26171l0);
                            p(viewE, i10);
                            i10++;
                        }
                        int i23 = i10;
                        iL0 = l0(viewE) + i15;
                        iQ0 = i16 - q0(viewE);
                        z10 = this.f26195x;
                        if (z10) {
                            z11 = true;
                            if (this.f26196y) {
                                this.f26172A.R(viewE, cVar, z10, iL0, Math.round(fS) - viewE.getMeasuredHeight(), iL0 + viewE.getMeasuredWidth(), Math.round(fS));
                            } else {
                                this.f26172A.R(viewE, cVar, z10, iL0, Math.round(fT0), iL0 + viewE.getMeasuredWidth(), viewE.getMeasuredHeight() + Math.round(fT0));
                            }
                        } else if (this.f26196y) {
                            z11 = true;
                            this.f26172A.R(viewE, cVar3, z10, iQ0 - viewE.getMeasuredWidth(), Math.round(fS) - viewE.getMeasuredHeight(), iQ0, Math.round(fS));
                        } else {
                            z11 = true;
                            this.f26172A.R(viewE, cVar, z10, iQ0 - viewE.getMeasuredWidth(), Math.round(fT0), iQ0, viewE.getMeasuredHeight() + Math.round(fT0));
                        }
                        i10 = i23;
                        measuredHeight = fT0 + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + S(viewE) + fMax;
                        measuredHeight2 = fS - (((viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin) + t0(viewE)) + fMax);
                    }
                    i11++;
                    cVar3 = cVar;
                    z12 = z11;
                }
                d.n(dVar, this.f26175D.f26223i);
                return cVar.a();
            }
            int i24 = cVar3.f26231e;
            float f15 = (iH0 - i24) + paddingBottom;
            f11 = i24 - paddingTop;
            f10 = f15;
        }
        f12 = 0.0f;
        measuredHeight = f10 - this.f26176E.f26201d;
        measuredHeight2 = f11 - this.f26176E.f26201d;
        fMax = Math.max(f12, 0.0f);
        iB = cVar3.b();
        i10 = 0;
        i11 = i17;
        while (i11 < i17 + iB) {
            f13 = measuredHeight2;
            viewE = e(i11);
            if (viewE == null) {
                measuredHeight2 = f13;
                z11 = z12;
            } else {
                com.google.android.flexbox.d dVar3 = this.f26172A;
                long j11 = dVar3.f26248d[i11];
                iY = dVar3.y(j11);
                iX = this.f26172A.x(j11);
                cVar2 = (c) viewE.getLayoutParams();
                if (O1(viewE, iY, iX, cVar2)) {
                    viewE.measure(iY, iX);
                }
                fT0 = measuredHeight + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + t0(viewE);
                fS = f13 - (((ViewGroup.MarginLayoutParams) cVar2).rightMargin + S(viewE));
                if (dVar.f26223i == 1) {
                    u(viewE, f26171l0);
                    o(viewE);
                } else {
                    u(viewE, f26171l0);
                    p(viewE, i10);
                    i10++;
                }
                int i25 = i10;
                iL0 = l0(viewE) + i15;
                iQ0 = i16 - q0(viewE);
                z10 = this.f26195x;
                if (z10) {
                    z11 = true;
                    if (this.f26196y) {
                        this.f26172A.R(viewE, cVar, z10, iL0, Math.round(fS) - viewE.getMeasuredHeight(), iL0 + viewE.getMeasuredWidth(), Math.round(fS));
                    } else {
                        this.f26172A.R(viewE, cVar, z10, iL0, Math.round(fT0), iL0 + viewE.getMeasuredWidth(), viewE.getMeasuredHeight() + Math.round(fT0));
                    }
                } else if (this.f26196y) {
                    z11 = true;
                    this.f26172A.R(viewE, cVar3, z10, iQ0 - viewE.getMeasuredWidth(), Math.round(fS) - viewE.getMeasuredHeight(), iQ0, Math.round(fS));
                } else {
                    z11 = true;
                    this.f26172A.R(viewE, cVar, z10, iQ0 - viewE.getMeasuredWidth(), Math.round(fT0), iQ0, viewE.getMeasuredHeight() + Math.round(fT0));
                }
                i10 = i25;
                measuredHeight = fT0 + viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).topMargin + S(viewE) + fMax;
                measuredHeight2 = fS - (((viewE.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin) + t0(viewE)) + fMax);
            }
            i11++;
            cVar3 = cVar;
            z12 = z11;
        }
        d.n(dVar, this.f26175D.f26223i);
        return cVar.a();
    }

    private void G2(RecyclerView.w wVar, d dVar) {
        if (dVar.f26224j) {
            if (dVar.f26223i == -1) {
                I2(wVar, dVar);
            } else {
                J2(wVar, dVar);
            }
        }
    }

    private void H2(RecyclerView.w wVar, int i10, int i11) {
        while (i11 >= i10) {
            w1(i11, wVar);
            i11--;
        }
    }

    private void I2(RecyclerView.w wVar, d dVar) {
        int iU;
        int i10;
        View viewT;
        int i11;
        if (dVar.f26220f < 0 || (iU = U()) == 0 || (viewT = T((i10 = iU - 1))) == null || (i11 = this.f26172A.f26247c[o0(viewT)]) == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f26197z.get(i11);
        for (int i12 = i10; i12 >= 0; i12--) {
            View viewT2 = T(i12);
            if (viewT2 != null) {
                if (!c2(viewT2, dVar.f26220f)) {
                    break;
                }
                if (cVar.f26241o != o0(viewT2)) {
                    continue;
                } else if (i11 <= 0) {
                    iU = i12;
                    break;
                } else {
                    i11 += dVar.f26223i;
                    cVar = this.f26197z.get(i11);
                    iU = i12;
                }
            }
        }
        H2(wVar, iU, i10);
    }

    private void J2(RecyclerView.w wVar, d dVar) {
        int iU;
        View viewT;
        if (dVar.f26220f < 0 || (iU = U()) == 0 || (viewT = T(0)) == null) {
            return;
        }
        int i10 = this.f26172A.f26247c[o0(viewT)];
        int i11 = -1;
        if (i10 == -1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f26197z.get(i10);
        for (int i12 = 0; i12 < iU; i12++) {
            View viewT2 = T(i12);
            if (viewT2 != null) {
                if (!d2(viewT2, dVar.f26220f)) {
                    break;
                }
                if (cVar.f26242p != o0(viewT2)) {
                    continue;
                } else if (i10 >= this.f26197z.size() - 1) {
                    i11 = i12;
                    break;
                } else {
                    i10 += dVar.f26223i;
                    cVar = this.f26197z.get(i10);
                    i11 = i12;
                }
            }
        }
        H2(wVar, 0, i11);
    }

    private void K2() {
        int iI0 = l() ? i0() : w0();
        this.f26175D.f26216b = iI0 == 0 || iI0 == Integer.MIN_VALUE;
    }

    private void L2() {
        int iK0 = k0();
        int i10 = this.f26190s;
        if (i10 == 0) {
            this.f26195x = iK0 == 1;
            this.f26196y = this.f26191t == 2;
            return;
        }
        if (i10 == 1) {
            this.f26195x = iK0 != 1;
            this.f26196y = this.f26191t == 2;
            return;
        }
        if (i10 == 2) {
            boolean z10 = iK0 == 1;
            this.f26195x = z10;
            if (this.f26191t == 2) {
                this.f26195x = !z10;
            }
            this.f26196y = false;
            return;
        }
        if (i10 != 3) {
            this.f26195x = false;
            this.f26196y = false;
            return;
        }
        boolean z11 = iK0 == 1;
        this.f26195x = z11;
        if (this.f26191t == 2) {
            this.f26195x = !z11;
        }
        this.f26196y = true;
    }

    private boolean O1(View view, int i10, int i11, RecyclerView.q qVar) {
        return (!view.isLayoutRequested() && D0() && E0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && E0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
    }

    private boolean P2(RecyclerView.B b10, b bVar) {
        if (U() == 0) {
            return false;
        }
        View viewO2 = bVar.f26202e ? o2(b10.b()) : l2(b10.b());
        if (viewO2 == null) {
            return false;
        }
        bVar.s(viewO2);
        if (b10.e() || !U1()) {
            return true;
        }
        if (this.f26177F.g(viewO2) < this.f26177F.i() && this.f26177F.d(viewO2) >= this.f26177F.m()) {
            return true;
        }
        bVar.f26200c = bVar.f26202e ? this.f26177F.i() : this.f26177F.m();
        return true;
    }

    private boolean Q2(RecyclerView.B b10, b bVar, e eVar) {
        int i10;
        View viewT;
        if (!b10.e() && (i10 = this.f26180I) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                bVar.f26198a = this.f26180I;
                bVar.f26199b = this.f26172A.f26247c[bVar.f26198a];
                e eVar2 = this.f26179H;
                if (eVar2 != null && eVar2.h(b10.b())) {
                    bVar.f26200c = this.f26177F.m() + eVar.f26226b;
                    bVar.f26204g = true;
                    bVar.f26199b = -1;
                    return true;
                }
                if (this.f26181J != Integer.MIN_VALUE) {
                    if (l() || !this.f26195x) {
                        bVar.f26200c = this.f26177F.m() + this.f26181J;
                    } else {
                        bVar.f26200c = this.f26181J - this.f26177F.j();
                    }
                    return true;
                }
                View viewN = N(this.f26180I);
                if (viewN == null) {
                    if (U() > 0 && (viewT = T(0)) != null) {
                        bVar.f26202e = this.f26180I < o0(viewT);
                    }
                    bVar.r();
                } else {
                    if (this.f26177F.e(viewN) > this.f26177F.n()) {
                        bVar.r();
                        return true;
                    }
                    if (this.f26177F.g(viewN) - this.f26177F.m() < 0) {
                        bVar.f26200c = this.f26177F.m();
                        bVar.f26202e = false;
                        return true;
                    }
                    if (this.f26177F.i() - this.f26177F.d(viewN) < 0) {
                        bVar.f26200c = this.f26177F.i();
                        bVar.f26202e = true;
                        return true;
                    }
                    bVar.f26200c = bVar.f26202e ? this.f26177F.d(viewN) + this.f26177F.o() : this.f26177F.g(viewN);
                }
                return true;
            }
            this.f26180I = -1;
            this.f26181J = Integer.MIN_VALUE;
        }
        return false;
    }

    private void R2(RecyclerView.B b10, b bVar) {
        if (Q2(b10, bVar, this.f26179H) || P2(b10, bVar)) {
            return;
        }
        bVar.r();
        bVar.f26198a = 0;
        bVar.f26199b = 0;
    }

    private void S2(int i10) {
        if (i10 >= q2()) {
            return;
        }
        int iU = U();
        this.f26172A.t(iU);
        this.f26172A.u(iU);
        this.f26172A.s(iU);
        if (i10 >= this.f26172A.f26247c.length) {
            return;
        }
        this.f26188j0 = i10;
        View viewW2 = w2();
        if (viewW2 == null) {
            return;
        }
        this.f26180I = o0(viewW2);
        if (l() || !this.f26195x) {
            this.f26181J = this.f26177F.g(viewW2) - this.f26177F.m();
        } else {
            this.f26181J = this.f26177F.d(viewW2) + this.f26177F.j();
        }
    }

    private void T2(int i10) {
        int i11;
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v0(), w0());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(h0(), i0());
        int iV0 = v0();
        int iH0 = h0();
        boolean z10 = false;
        if (l()) {
            int i13 = this.f26182V;
            if (i13 != Integer.MIN_VALUE && i13 != iV0) {
                z10 = true;
            }
            i11 = this.f26175D.f26216b ? this.f26186Z.getResources().getDisplayMetrics().heightPixels : this.f26175D.f26215a;
        } else {
            int i14 = this.f26183W;
            if (i14 != Integer.MIN_VALUE && i14 != iH0) {
                z10 = true;
            }
            i11 = this.f26175D.f26216b ? this.f26186Z.getResources().getDisplayMetrics().widthPixels : this.f26175D.f26215a;
        }
        int i15 = i11;
        this.f26182V = iV0;
        this.f26183W = iH0;
        int i16 = this.f26188j0;
        if (i16 == -1 && (this.f26180I != -1 || z10)) {
            if (this.f26176E.f26202e) {
                return;
            }
            this.f26197z.clear();
            this.f26189k0.a();
            if (l()) {
                this.f26172A.e(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.f26176E.f26198a, this.f26197z);
            } else {
                this.f26172A.h(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.f26176E.f26198a, this.f26197z);
            }
            this.f26197z = this.f26189k0.f26250a;
            this.f26172A.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f26172A.X();
            b bVar = this.f26176E;
            bVar.f26199b = this.f26172A.f26247c[bVar.f26198a];
            this.f26175D.f26217c = this.f26176E.f26199b;
            return;
        }
        int iMin = i16 != -1 ? Math.min(i16, this.f26176E.f26198a) : this.f26176E.f26198a;
        this.f26189k0.a();
        if (!l()) {
            i12 = iMin;
            if (this.f26197z.size() > 0) {
                this.f26172A.j(this.f26197z, i12);
                iMin = i12;
                this.f26172A.b(this.f26189k0, iMakeMeasureSpec2, iMakeMeasureSpec, i15, iMin, this.f26176E.f26198a, this.f26197z);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i12 = iMin;
            } else {
                this.f26172A.s(i10);
                this.f26172A.g(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.f26197z);
            }
        } else if (this.f26197z.size() > 0) {
            this.f26172A.j(this.f26197z, iMin);
            this.f26172A.b(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i15, iMin, this.f26176E.f26198a, this.f26197z);
            i12 = iMin;
        } else {
            i12 = iMin;
            this.f26172A.s(i10);
            this.f26172A.d(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.f26197z);
        }
        this.f26197z = this.f26189k0.f26250a;
        this.f26172A.q(iMakeMeasureSpec, iMakeMeasureSpec2, i12);
        this.f26172A.Y(i12);
    }

    private void U2(int i10, int i11) {
        this.f26175D.f26223i = i10;
        boolean zL = l();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v0(), w0());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(h0(), i0());
        boolean z10 = !zL && this.f26195x;
        if (i10 == 1) {
            View viewT = T(U() - 1);
            if (viewT == null) {
                return;
            }
            this.f26175D.f26219e = this.f26177F.d(viewT);
            int iO0 = o0(viewT);
            View viewP2 = p2(viewT, this.f26197z.get(this.f26172A.f26247c[iO0]));
            this.f26175D.f26222h = 1;
            d dVar = this.f26175D;
            dVar.f26218d = iO0 + dVar.f26222h;
            if (this.f26172A.f26247c.length <= this.f26175D.f26218d) {
                this.f26175D.f26217c = -1;
            } else {
                d dVar2 = this.f26175D;
                dVar2.f26217c = this.f26172A.f26247c[dVar2.f26218d];
            }
            if (z10) {
                this.f26175D.f26219e = this.f26177F.g(viewP2);
                this.f26175D.f26220f = (-this.f26177F.g(viewP2)) + this.f26177F.m();
                d dVar3 = this.f26175D;
                dVar3.f26220f = Math.max(dVar3.f26220f, 0);
            } else {
                this.f26175D.f26219e = this.f26177F.d(viewP2);
                this.f26175D.f26220f = this.f26177F.d(viewP2) - this.f26177F.i();
            }
            if ((this.f26175D.f26217c == -1 || this.f26175D.f26217c > this.f26197z.size() - 1) && this.f26175D.f26218d <= getFlexItemCount()) {
                int i12 = i11 - this.f26175D.f26220f;
                this.f26189k0.a();
                if (i12 > 0) {
                    if (zL) {
                        this.f26172A.d(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i12, this.f26175D.f26218d, this.f26197z);
                    } else {
                        this.f26172A.g(this.f26189k0, iMakeMeasureSpec, iMakeMeasureSpec2, i12, this.f26175D.f26218d, this.f26197z);
                    }
                    this.f26172A.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f26175D.f26218d);
                    this.f26172A.Y(this.f26175D.f26218d);
                }
            }
        } else {
            View viewT2 = T(0);
            if (viewT2 == null) {
                return;
            }
            this.f26175D.f26219e = this.f26177F.g(viewT2);
            int iO1 = o0(viewT2);
            View viewM2 = m2(viewT2, this.f26197z.get(this.f26172A.f26247c[iO1]));
            this.f26175D.f26222h = 1;
            int i13 = this.f26172A.f26247c[iO1];
            if (i13 == -1) {
                i13 = 0;
            }
            if (i13 > 0) {
                this.f26175D.f26218d = iO1 - this.f26197z.get(i13 - 1).b();
            } else {
                this.f26175D.f26218d = -1;
            }
            this.f26175D.f26217c = i13 > 0 ? i13 - 1 : 0;
            if (z10) {
                this.f26175D.f26219e = this.f26177F.d(viewM2);
                this.f26175D.f26220f = this.f26177F.d(viewM2) - this.f26177F.i();
                d dVar4 = this.f26175D;
                dVar4.f26220f = Math.max(dVar4.f26220f, 0);
            } else {
                this.f26175D.f26219e = this.f26177F.g(viewM2);
                this.f26175D.f26220f = (-this.f26177F.g(viewM2)) + this.f26177F.m();
            }
        }
        d dVar5 = this.f26175D;
        dVar5.f26215a = i11 - dVar5.f26220f;
    }

    private void V2(b bVar, boolean z10, boolean z11) {
        if (z11) {
            K2();
        } else {
            this.f26175D.f26216b = false;
        }
        if (l() || !this.f26195x) {
            this.f26175D.f26215a = this.f26177F.i() - bVar.f26200c;
        } else {
            this.f26175D.f26215a = bVar.f26200c - getPaddingRight();
        }
        this.f26175D.f26218d = bVar.f26198a;
        this.f26175D.f26222h = 1;
        this.f26175D.f26223i = 1;
        this.f26175D.f26219e = bVar.f26200c;
        this.f26175D.f26220f = Integer.MIN_VALUE;
        this.f26175D.f26217c = bVar.f26199b;
        if (!z10 || this.f26197z.size() <= 1 || bVar.f26199b < 0 || bVar.f26199b >= this.f26197z.size() - 1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f26197z.get(bVar.f26199b);
        d.l(this.f26175D);
        d.u(this.f26175D, cVar.b());
    }

    private void W2(b bVar, boolean z10, boolean z11) {
        if (z11) {
            K2();
        } else {
            this.f26175D.f26216b = false;
        }
        if (l() || !this.f26195x) {
            this.f26175D.f26215a = bVar.f26200c - this.f26177F.m();
        } else {
            this.f26175D.f26215a = (this.f26187i0.getWidth() - bVar.f26200c) - this.f26177F.m();
        }
        this.f26175D.f26218d = bVar.f26198a;
        this.f26175D.f26222h = 1;
        this.f26175D.f26223i = -1;
        this.f26175D.f26219e = bVar.f26200c;
        this.f26175D.f26220f = Integer.MIN_VALUE;
        this.f26175D.f26217c = bVar.f26199b;
        if (!z10 || bVar.f26199b <= 0 || this.f26197z.size() <= bVar.f26199b) {
            return;
        }
        com.google.android.flexbox.c cVar = this.f26197z.get(bVar.f26199b);
        d.m(this.f26175D);
        d.v(this.f26175D, cVar.b());
    }

    private boolean c2(View view, int i10) {
        if (l() || !this.f26195x) {
            return this.f26177F.g(view) >= this.f26177F.h() - i10;
        }
        return this.f26177F.d(view) <= i10;
    }

    private boolean d2(View view, int i10) {
        if (l() || !this.f26195x) {
            return this.f26177F.d(view) <= i10;
        }
        return this.f26177F.h() - this.f26177F.g(view) <= i10;
    }

    private void e2() {
        this.f26197z.clear();
        this.f26176E.t();
        this.f26176E.f26201d = 0;
    }

    private int f2(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        int iB = b10.b();
        j2();
        View viewL2 = l2(iB);
        View viewO2 = o2(iB);
        if (b10.b() == 0 || viewL2 == null || viewO2 == null) {
            return 0;
        }
        return Math.min(this.f26177F.n(), this.f26177F.d(viewO2) - this.f26177F.g(viewL2));
    }

    private int g2(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        int iB = b10.b();
        View viewL2 = l2(iB);
        View viewO2 = o2(iB);
        if (b10.b() != 0 && viewL2 != null && viewO2 != null) {
            int iO0 = o0(viewL2);
            int iO1 = o0(viewO2);
            int iAbs = Math.abs(this.f26177F.d(viewO2) - this.f26177F.g(viewL2));
            int[] iArr = this.f26172A.f26247c;
            int i10 = iArr[iO0];
            if (i10 != 0 && i10 != -1) {
                return Math.round((i10 * (iAbs / ((iArr[iO1] - i10) + 1))) + (this.f26177F.m() - this.f26177F.g(viewL2)));
            }
        }
        return 0;
    }

    private int h2(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        int iB = b10.b();
        View viewL2 = l2(iB);
        View viewO2 = o2(iB);
        if (b10.b() == 0 || viewL2 == null || viewO2 == null) {
            return 0;
        }
        return (int) ((Math.abs(this.f26177F.d(viewO2) - this.f26177F.g(viewL2)) / ((q2() - n2()) + 1)) * b10.b());
    }

    private void i2() {
        if (this.f26175D == null) {
            this.f26175D = new d();
        }
    }

    private void j2() {
        if (this.f26177F != null) {
            return;
        }
        if (l()) {
            if (this.f26191t == 0) {
                this.f26177F = t.a(this);
                this.f26178G = t.c(this);
                return;
            } else {
                this.f26177F = t.c(this);
                this.f26178G = t.a(this);
                return;
            }
        }
        if (this.f26191t == 0) {
            this.f26177F = t.c(this);
            this.f26178G = t.a(this);
        } else {
            this.f26177F = t.a(this);
            this.f26178G = t.c(this);
        }
    }

    private int k2(RecyclerView.w wVar, RecyclerView.B b10, d dVar) {
        if (dVar.f26220f != Integer.MIN_VALUE) {
            if (dVar.f26215a < 0) {
                d.q(dVar, dVar.f26215a);
            }
            G2(wVar, dVar);
        }
        int i10 = dVar.f26215a;
        int iA = dVar.f26215a;
        boolean zL = l();
        int iD2 = 0;
        while (true) {
            if ((iA <= 0 && !this.f26175D.f26216b) || !dVar.D(b10, this.f26197z)) {
                break;
            }
            com.google.android.flexbox.c cVar = this.f26197z.get(dVar.f26217c);
            dVar.f26218d = cVar.f26241o;
            iD2 += D2(cVar, dVar);
            if (zL || !this.f26195x) {
                d.c(dVar, cVar.a() * dVar.f26223i);
            } else {
                d.d(dVar, cVar.a() * dVar.f26223i);
            }
            iA -= cVar.a();
        }
        d.i(dVar, iD2);
        if (dVar.f26220f != Integer.MIN_VALUE) {
            d.q(dVar, iD2);
            if (dVar.f26215a < 0) {
                d.q(dVar, dVar.f26215a);
            }
            G2(wVar, dVar);
        }
        return i10 - dVar.f26215a;
    }

    private View l2(int i10) {
        View viewS2 = s2(0, U(), i10);
        if (viewS2 == null) {
            return null;
        }
        int i11 = this.f26172A.f26247c[o0(viewS2)];
        if (i11 == -1) {
            return null;
        }
        return m2(viewS2, this.f26197z.get(i11));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    private View m2(View view, com.google.android.flexbox.c cVar) {
        boolean zL = l();
        int i10 = cVar.f26234h;
        for (int i11 = 1; i11 < i10; i11++) {
            View viewT = T(i11);
            if (viewT != null && viewT.getVisibility() != 8) {
                if (!this.f26195x || zL) {
                    if (this.f26177F.g(view) > this.f26177F.g(viewT)) {
                        view = viewT;
                    }
                } else if (this.f26177F.d(view) < this.f26177F.d(viewT)) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    private View o2(int i10) {
        View viewS2 = s2(U() - 1, -1, i10);
        if (viewS2 == null) {
            return null;
        }
        return p2(viewS2, this.f26197z.get(this.f26172A.f26247c[o0(viewS2)]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    private View p2(View view, com.google.android.flexbox.c cVar) {
        boolean zL = l();
        int iU = (U() - cVar.f26234h) - 1;
        for (int iU2 = U() - 2; iU2 > iU; iU2--) {
            View viewT = T(iU2);
            if (viewT != null && viewT.getVisibility() != 8) {
                if (!this.f26195x || zL) {
                    if (this.f26177F.d(view) < this.f26177F.d(viewT)) {
                        view = viewT;
                    }
                } else if (this.f26177F.g(view) > this.f26177F.g(viewT)) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    private View r2(int i10, int i11, boolean z10) {
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View viewT = T(i10);
            if (C2(viewT, z10)) {
                return viewT;
            }
            i10 += i12;
        }
        return null;
    }

    private View s2(int i10, int i11, int i12) {
        int iO0;
        j2();
        i2();
        int iM = this.f26177F.m();
        int i13 = this.f26177F.i();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View viewT = T(i10);
            if (viewT != null && (iO0 = o0(viewT)) >= 0 && iO0 < i12) {
                if (((RecyclerView.q) viewT.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewT;
                    }
                } else {
                    if (this.f26177F.g(viewT) >= iM && this.f26177F.d(viewT) <= i13) {
                        return viewT;
                    }
                    if (view == null) {
                        view = viewT;
                    }
                }
            }
            i10 += i14;
        }
        return view != null ? view : view2;
    }

    private int t2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iA2;
        int i11;
        if (l() || !this.f26195x) {
            int i12 = this.f26177F.i() - i10;
            if (i12 <= 0) {
                return 0;
            }
            iA2 = -A2(-i12, wVar, b10);
        } else {
            int iM = i10 - this.f26177F.m();
            if (iM <= 0) {
                return 0;
            }
            iA2 = A2(iM, wVar, b10);
        }
        int i13 = i10 + iA2;
        if (!z10 || (i11 = this.f26177F.i() - i13) <= 0) {
            return iA2;
        }
        this.f26177F.r(i11);
        return i11 + iA2;
    }

    private int u2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iA2;
        int iM;
        if (l() || !this.f26195x) {
            int iM2 = i10 - this.f26177F.m();
            if (iM2 <= 0) {
                return 0;
            }
            iA2 = -A2(iM2, wVar, b10);
        } else {
            int i11 = this.f26177F.i() - i10;
            if (i11 <= 0) {
                return 0;
            }
            iA2 = A2(-i11, wVar, b10);
        }
        int i12 = i10 + iA2;
        if (!z10 || (iM = i12 - this.f26177F.m()) <= 0) {
            return iA2;
        }
        this.f26177F.r(-iM);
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
    public int B(RecyclerView.B b10) {
        return f2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C(RecyclerView.B b10) {
        return g2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int D(RecyclerView.B b10) {
        return h2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int E(RecyclerView.B b10) {
        return f2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F(RecyclerView.B b10) {
        return g2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (!l() || this.f26191t == 0) {
            int iA2 = A2(i10, wVar, b10);
            this.f26185Y.clear();
            return iA2;
        }
        int iB2 = B2(i10);
        b.l(this.f26176E, iB2);
        this.f26178G.r(-iB2);
        return iB2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int G(RecyclerView.B b10) {
        return h2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(int i10) {
        this.f26180I = i10;
        this.f26181J = Integer.MIN_VALUE;
        e eVar = this.f26179H;
        if (eVar != null) {
            eVar.l();
        }
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int H1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (l() || (this.f26191t == 0 && !l())) {
            int iA2 = A2(i10, wVar, b10);
            this.f26185Y.clear();
            return iA2;
        }
        int iB2 = B2(i10);
        b.l(this.f26176E, iB2);
        this.f26178G.r(-iB2);
        return iB2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        s1();
    }

    public void M2(int i10) {
        int i11 = this.f26193v;
        if (i11 != i10) {
            if (i11 == 4 || i10 == 4) {
                s1();
                e2();
            }
            this.f26193v = i10;
            C1();
        }
    }

    public void N2(int i10) {
        if (this.f26190s != i10) {
            s1();
            this.f26190s = i10;
            this.f26177F = null;
            this.f26178G = null;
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
        this.f26187i0 = (View) recyclerView.getParent();
    }

    public void O2(int i10) {
        if (i10 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i11 = this.f26191t;
        if (i11 != i10) {
            if (i11 == 0 || i10 == 0) {
                s1();
                e2();
            }
            this.f26191t = i10;
            this.f26177F = null;
            this.f26178G = null;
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
        if (this.f26184X) {
            t1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void R1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        p pVar = new p(recyclerView.getContext());
        pVar.p(i10);
        S1(pVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Z0(RecyclerView recyclerView, int i10, int i11) {
        super.Z0(recyclerView, i10, i11);
        S2(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF a(int i10) {
        View viewT;
        if (U() == 0 || (viewT = T(0)) == null) {
            return null;
        }
        int i11 = i10 < o0(viewT) ? -1 : 1;
        return l() ? new PointF(0.0f, i11) : new PointF(i11, 0.0f);
    }

    @Override // com.google.android.flexbox.a
    public void b(View view, int i10, int i11, com.google.android.flexbox.c cVar) {
        u(view, f26171l0);
        if (l()) {
            int iL0 = l0(view) + q0(view);
            cVar.f26231e += iL0;
            cVar.f26232f += iL0;
        } else {
            int iT0 = t0(view) + S(view);
            cVar.f26231e += iT0;
            cVar.f26232f += iT0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        super.b1(recyclerView, i10, i11, i12);
        S2(Math.min(i10, i11));
    }

    @Override // com.google.android.flexbox.a
    public int c(int i10, int i11, int i12) {
        return RecyclerView.p.V(v0(), w0(), i11, i12, v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView recyclerView, int i10, int i11) {
        super.c1(recyclerView, i10, i11);
        S2(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void d1(RecyclerView recyclerView, int i10, int i11) {
        super.d1(recyclerView, i10, i11);
        S2(i10);
    }

    @Override // com.google.android.flexbox.a
    public View e(int i10) {
        View view = this.f26185Y.get(i10);
        return view != null ? view : this.f26173B.o(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        super.e1(recyclerView, i10, i11, obj);
        S2(i10);
    }

    @Override // com.google.android.flexbox.a
    public int f(int i10, int i11, int i12) {
        return RecyclerView.p.V(h0(), i0(), i11, i12, w());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void f1(RecyclerView.w wVar, RecyclerView.B b10) {
        int i10;
        int i11;
        this.f26173B = wVar;
        this.f26174C = b10;
        int iB = b10.b();
        if (iB == 0 && b10.e()) {
            return;
        }
        L2();
        j2();
        i2();
        this.f26172A.t(iB);
        this.f26172A.u(iB);
        this.f26172A.s(iB);
        this.f26175D.f26224j = false;
        e eVar = this.f26179H;
        if (eVar != null && eVar.h(iB)) {
            this.f26180I = this.f26179H.f26225a;
        }
        if (!this.f26176E.f26203f || this.f26180I != -1 || this.f26179H != null) {
            this.f26176E.t();
            R2(b10, this.f26176E);
            this.f26176E.f26203f = true;
        }
        H(wVar);
        if (this.f26176E.f26202e) {
            W2(this.f26176E, false, true);
        } else {
            V2(this.f26176E, false, true);
        }
        T2(iB);
        k2(wVar, b10, this.f26175D);
        if (this.f26176E.f26202e) {
            i11 = this.f26175D.f26219e;
            V2(this.f26176E, true, false);
            k2(wVar, b10, this.f26175D);
            i10 = this.f26175D.f26219e;
        } else {
            i10 = this.f26175D.f26219e;
            W2(this.f26176E, true, false);
            k2(wVar, b10, this.f26175D);
            i11 = this.f26175D.f26219e;
        }
        if (U() > 0) {
            if (this.f26176E.f26202e) {
                u2(i11 + t2(i10, wVar, b10, true), wVar, b10, false);
            } else {
                t2(i10 + u2(i11, wVar, b10, true), wVar, b10, false);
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
    public void g1(RecyclerView.B b10) {
        super.g1(b10);
        this.f26179H = null;
        this.f26180I = -1;
        this.f26181J = Integer.MIN_VALUE;
        this.f26188j0 = -1;
        this.f26176E.t();
        this.f26185Y.clear();
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f26193v;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f26190s;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.f26174C.b();
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.c> getFlexLinesInternal() {
        return this.f26197z;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f26191t;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.f26197z.size() == 0) {
            return 0;
        }
        int size = this.f26197z.size();
        int iMax = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            iMax = Math.max(iMax, this.f26197z.get(i10).f26231e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f26194w;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f26197z.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.f26197z.get(i11).f26233g;
        }
        return i10;
    }

    @Override // com.google.android.flexbox.a
    public View i(int i10) {
        return e(i10);
    }

    @Override // com.google.android.flexbox.a
    public void j(int i10, View view) {
        this.f26185Y.put(i10, view);
    }

    @Override // com.google.android.flexbox.a
    public int k(View view, int i10, int i11) {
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
            this.f26179H = (e) parcelable;
            C1();
        }
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i10 = this.f26190s;
        return i10 == 0 || i10 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable l1() {
        if (this.f26179H != null) {
            return new e(this.f26179H);
        }
        e eVar = new e();
        if (U() <= 0) {
            eVar.l();
            return eVar;
        }
        View viewW2 = w2();
        eVar.f26225a = o0(viewW2);
        eVar.f26226b = this.f26177F.g(viewW2) - this.f26177F.m();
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
        this.f26197z = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean v() {
        if (this.f26191t == 0) {
            return l();
        }
        if (!l()) {
            return true;
        }
        int iV0 = v0();
        View view = this.f26187i0;
        return iV0 > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w() {
        if (this.f26191t == 0) {
            return !l();
        }
        if (!l()) {
            int iH0 = h0();
            View view = this.f26187i0;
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
        private int f26225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26226b;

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
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(int i10) {
            int i11 = this.f26225a;
            return i11 >= 0 && i11 < i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            this.f26225a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f26225a + ", mAnchorOffset=" + this.f26226b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f26225a);
            parcel.writeInt(this.f26226b);
        }

        e() {
        }

        private e(Parcel parcel) {
            this.f26225a = parcel.readInt();
            this.f26226b = parcel.readInt();
        }

        private e(e eVar) {
            this.f26225a = eVar.f26225a;
            this.f26226b = eVar.f26226b;
        }
    }

    public static class c extends RecyclerView.q implements com.google.android.flexbox.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f26206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f26207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f26209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f26210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f26211j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f26212k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f26213l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f26214m;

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
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f26206e = 0.0f;
            this.f26207f = 1.0f;
            this.f26208g = -1;
            this.f26209h = -1.0f;
            this.f26212k = 16777215;
            this.f26213l = 16777215;
        }

        @Override // com.google.android.flexbox.b
        public int B() {
            return this.f26212k;
        }

        @Override // com.google.android.flexbox.b
        public void I(int i10) {
            this.f26210i = i10;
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
        public int Q() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.b
        public int S() {
            return this.f26211j;
        }

        @Override // com.google.android.flexbox.b
        public int T() {
            return this.f26213l;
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
            return this.f26208g;
        }

        @Override // com.google.android.flexbox.b
        public int j() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.b
        public float k() {
            return this.f26207f;
        }

        @Override // com.google.android.flexbox.b
        public int r() {
            return this.f26210i;
        }

        @Override // com.google.android.flexbox.b
        public int s() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.b
        public void t(int i10) {
            this.f26211j = i10;
        }

        @Override // com.google.android.flexbox.b
        public float u() {
            return this.f26206e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f26206e);
            parcel.writeFloat(this.f26207f);
            parcel.writeInt(this.f26208g);
            parcel.writeFloat(this.f26209h);
            parcel.writeInt(this.f26210i);
            parcel.writeInt(this.f26211j);
            parcel.writeInt(this.f26212k);
            parcel.writeInt(this.f26213l);
            parcel.writeByte(this.f26214m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public float x() {
            return this.f26209h;
        }

        @Override // com.google.android.flexbox.b
        public boolean y() {
            return this.f26214m;
        }

        public c(int i10, int i11) {
            super(i10, i11);
            this.f26206e = 0.0f;
            this.f26207f = 1.0f;
            this.f26208g = -1;
            this.f26209h = -1.0f;
            this.f26212k = 16777215;
            this.f26213l = 16777215;
        }

        protected c(Parcel parcel) {
            super(-2, -2);
            this.f26206e = 0.0f;
            this.f26207f = 1.0f;
            this.f26208g = -1;
            this.f26209h = -1.0f;
            this.f26212k = 16777215;
            this.f26213l = 16777215;
            this.f26206e = parcel.readFloat();
            this.f26207f = parcel.readFloat();
            this.f26208g = parcel.readInt();
            this.f26209h = parcel.readFloat();
            this.f26210i = parcel.readInt();
            this.f26211j = parcel.readInt();
            this.f26212k = parcel.readInt();
            this.f26213l = parcel.readInt();
            this.f26214m = parcel.readByte() != 0;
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
