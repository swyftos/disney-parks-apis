package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class FlexboxLayout extends ViewGroup implements com.google.android.flexbox.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f26150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f26151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f26153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f26154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f26155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f26156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private SparseIntArray f26157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f26158o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<c> f26159p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d.b f26160q;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A() {
        if (this.f26150g == null && this.f26151h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean a(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f26159p.get(i11).c() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean d(int i10, int i11) {
        for (int i12 = 1; i12 <= i11; i12++) {
            View viewR = r(i10 - i12);
            if (viewR != null && viewR.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void m(Canvas canvas, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f26159p.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f26159p.get(i10);
            for (int i11 = 0; i11 < cVar.f26234h; i11++) {
                int i12 = cVar.f26241o + i11;
                View viewR = r(i12);
                if (viewR != null && viewR.getVisibility() != 8) {
                    a aVar = (a) viewR.getLayoutParams();
                    if (s(i12, i11)) {
                        p(canvas, z10 ? viewR.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f26155l, cVar.f26228b, cVar.f26233g);
                    }
                    if (i11 == cVar.f26234h - 1 && (this.f26153j & 4) > 0) {
                        p(canvas, z10 ? (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f26155l : viewR.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin, cVar.f26228b, cVar.f26233g);
                    }
                }
            }
            if (t(i10)) {
                o(canvas, paddingLeft, z11 ? cVar.f26230d : cVar.f26228b - this.f26154k, iMax);
            }
            if (u(i10) && (this.f26152i & 4) > 0) {
                o(canvas, paddingLeft, z11 ? cVar.f26228b - this.f26154k : cVar.f26230d, iMax);
            }
        }
    }

    private void n(Canvas canvas, boolean z10, boolean z11) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f26159p.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f26159p.get(i10);
            for (int i11 = 0; i11 < cVar.f26234h; i11++) {
                int i12 = cVar.f26241o + i11;
                View viewR = r(i12);
                if (viewR != null && viewR.getVisibility() != 8) {
                    a aVar = (a) viewR.getLayoutParams();
                    if (s(i12, i11)) {
                        o(canvas, cVar.f26227a, z11 ? viewR.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin : (viewR.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f26154k, cVar.f26233g);
                    }
                    if (i11 == cVar.f26234h - 1 && (this.f26152i & 4) > 0) {
                        o(canvas, cVar.f26227a, z11 ? (viewR.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f26154k : viewR.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, cVar.f26233g);
                    }
                }
            }
            if (t(i10)) {
                p(canvas, z10 ? cVar.f26229c : cVar.f26227a - this.f26155l, paddingTop, iMax);
            }
            if (u(i10) && (this.f26153j & 4) > 0) {
                p(canvas, z10 ? cVar.f26227a - this.f26155l : cVar.f26229c, paddingTop, iMax);
            }
        }
    }

    private void o(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f26150g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.f26154k + i11);
        this.f26150g.draw(canvas);
    }

    private void p(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f26151h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.f26155l + i10, i12 + i11);
        this.f26151h.draw(canvas);
    }

    private boolean s(int i10, int i11) {
        if (d(i10, i11)) {
            if (l()) {
                return (this.f26153j & 1) != 0;
            }
            return (this.f26152i & 1) != 0;
        }
        if (l()) {
            return (this.f26153j & 2) != 0;
        }
        return (this.f26152i & 2) != 0;
    }

    private boolean t(int i10) {
        if (i10 >= 0 && i10 < this.f26159p.size()) {
            if (a(i10)) {
                if (l()) {
                    return (this.f26152i & 1) != 0;
                }
                return (this.f26153j & 1) != 0;
            }
            if (l()) {
                return (this.f26152i & 2) != 0;
            }
            if ((this.f26153j & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean u(int i10) {
        if (i10 >= 0 && i10 < this.f26159p.size()) {
            for (int i11 = i10 + 1; i11 < this.f26159p.size(); i11++) {
                if (this.f26159p.get(i11).c() > 0) {
                    return false;
                }
            }
            if (l()) {
                return (this.f26152i & 4) != 0;
            }
            if ((this.f26153j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ef  */
    private void v(boolean z10, int i10, int i11, int i12, int i13) {
        float measuredWidth;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        View viewR;
        boolean z11;
        int i16;
        int i17;
        float f12;
        float f13;
        int i18;
        float f14;
        int i19;
        View view;
        c cVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i20 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f26159p.size();
        for (int i21 = 0; i21 < size; i21++) {
            c cVar2 = this.f26159p.get(i21);
            if (t(i21)) {
                int i22 = this.f26154k;
                paddingBottom -= i22;
                paddingTop += i22;
            }
            int i23 = paddingBottom;
            int i24 = this.f26146c;
            char c10 = 4;
            int i25 = 2;
            boolean z12 = true;
            if (i24 == 0) {
                measuredWidth = paddingLeft;
                f10 = i20 - paddingRight;
            } else if (i24 != 1) {
                if (i24 == 2) {
                    int i26 = cVar2.f26231e;
                    measuredWidth = paddingLeft + ((i20 - i26) / 2.0f);
                    f10 = (i20 - paddingRight) - ((i20 - i26) / 2.0f);
                } else if (i24 == 3) {
                    measuredWidth = paddingLeft;
                    int iC = cVar2.c();
                    f11 = (i20 - cVar2.f26231e) / (iC != 1 ? iC - 1 : 1.0f);
                    f10 = i20 - paddingRight;
                } else if (i24 == 4) {
                    int iC2 = cVar2.c();
                    float f15 = iC2 != 0 ? (i20 - cVar2.f26231e) / iC2 : 0.0f;
                    float f16 = f15 / 2.0f;
                    measuredWidth = paddingLeft + f16;
                    float f17 = (i20 - paddingRight) - f16;
                    f11 = f15;
                    f10 = f17;
                } else {
                    if (i24 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f26146c);
                    }
                    int iC3 = cVar2.c();
                    f11 = iC3 != 0 ? (i20 - cVar2.f26231e) / (iC3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f11;
                    f10 = (i20 - paddingRight) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < cVar2.f26234h) {
                    i15 = cVar2.f26241o + i14;
                    viewR = r(i15);
                    char c11 = c10;
                    if (viewR != null) {
                        z11 = z12;
                        if (viewR.getVisibility() == 8) {
                            z11 = z11;
                        } else {
                            a aVar = (a) viewR.getLayoutParams();
                            f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            if (s(i15, i14)) {
                                int i27 = this.f26155l;
                                float f18 = i27;
                                f12 += f18;
                                f13 -= f18;
                                i18 = i27;
                            } else {
                                i18 = 0;
                            }
                            f14 = f13;
                            if (i14 == cVar2.f26234h - 1 || (this.f26153j & 4) <= 0) {
                                i19 = 0;
                            } else {
                                i19 = this.f26155l;
                            }
                            if (this.f26145b == i25) {
                                if (z10) {
                                    i17 = i25;
                                    view = viewR;
                                    this.f26158o.Q(view, cVar2, Math.round(f14) - viewR.getMeasuredWidth(), i23 - viewR.getMeasuredHeight(), Math.round(f14), i23);
                                } else {
                                    i17 = i25;
                                    view = viewR;
                                    this.f26158o.Q(view, cVar2, Math.round(f12), i23 - view.getMeasuredHeight(), Math.round(f12) + view.getMeasuredWidth(), i23);
                                }
                                i16 = i23;
                            } else {
                                i17 = i25;
                                i14 = i14;
                                i16 = i23;
                                view = viewR;
                                z11 = z11;
                                if (z10) {
                                    this.f26158o.Q(view, cVar2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), paddingTop + view.getMeasuredHeight());
                                } else {
                                    int i28 = paddingTop;
                                    this.f26158o.Q(view, cVar2, Math.round(f12), i28, view.getMeasuredWidth() + Math.round(f12), i28 + view.getMeasuredHeight());
                                    paddingTop = i28;
                                }
                            }
                            measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            float measuredWidth2 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar).leftMargin);
                            if (z10) {
                                cVar = cVar2;
                                cVar.d(view, i19, 0, i18, 0);
                            } else {
                                cVar = cVar2;
                                cVar.d(view, i18, 0, i19, 0);
                            }
                            cVar2 = cVar;
                            f10 = measuredWidth2;
                        }
                        i14++;
                        c10 = c11;
                        z12 = z11;
                        i25 = i17;
                        i23 = i16;
                    } else {
                        z11 = z12;
                    }
                    i17 = i25;
                    i14 = i14;
                    i16 = i23;
                    i14++;
                    c10 = c11;
                    z12 = z11;
                    i25 = i17;
                    i23 = i16;
                }
                int i29 = cVar2.f26233g;
                paddingTop += i29;
                paddingBottom = i23 - i29;
            } else {
                int i30 = cVar2.f26231e;
                f10 = i30 - paddingLeft;
                measuredWidth = (i20 - i30) + paddingRight;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < cVar2.f26234h) {
                i15 = cVar2.f26241o + i14;
                viewR = r(i15);
                char c12 = c10;
                if (viewR != null) {
                    z11 = z12;
                    if (viewR.getVisibility() == 8) {
                        z11 = z11;
                    } else {
                        a aVar2 = (a) viewR.getLayoutParams();
                        f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        if (s(i15, i14)) {
                            int i210 = this.f26155l;
                            float f19 = i210;
                            f12 += f19;
                            f13 -= f19;
                            i18 = i210;
                        } else {
                            i18 = 0;
                        }
                        f14 = f13;
                        if (i14 == cVar2.f26234h - 1) {
                            i19 = 0;
                        } else {
                            i19 = 0;
                        }
                        if (this.f26145b == i25) {
                            if (z10) {
                                i17 = i25;
                                view = viewR;
                                this.f26158o.Q(view, cVar2, Math.round(f14) - viewR.getMeasuredWidth(), i23 - viewR.getMeasuredHeight(), Math.round(f14), i23);
                            } else {
                                i17 = i25;
                                view = viewR;
                                this.f26158o.Q(view, cVar2, Math.round(f12), i23 - view.getMeasuredHeight(), Math.round(f12) + view.getMeasuredWidth(), i23);
                            }
                            i16 = i23;
                        } else {
                            i17 = i25;
                            i14 = i14;
                            i16 = i23;
                            view = viewR;
                            z11 = z11;
                            if (z10) {
                                this.f26158o.Q(view, cVar2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), paddingTop + view.getMeasuredHeight());
                            } else {
                                int i211 = paddingTop;
                                this.f26158o.Q(view, cVar2, Math.round(f12), i211, view.getMeasuredWidth() + Math.round(f12), i211 + view.getMeasuredHeight());
                                paddingTop = i211;
                            }
                        }
                        measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        float measuredWidth3 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin);
                        if (z10) {
                            cVar = cVar2;
                            cVar.d(view, i19, 0, i18, 0);
                        } else {
                            cVar = cVar2;
                            cVar.d(view, i18, 0, i19, 0);
                        }
                        cVar2 = cVar;
                        f10 = measuredWidth3;
                    }
                    i14++;
                    c10 = c12;
                    z12 = z11;
                    i25 = i17;
                    i23 = i16;
                } else {
                    z11 = z12;
                }
                i17 = i25;
                i14 = i14;
                i16 = i23;
                i14++;
                c10 = c12;
                z12 = z11;
                i25 = i17;
                i23 = i16;
            }
            int i212 = cVar2.f26233g;
            paddingTop += i212;
            paddingBottom = i23 - i212;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    private void w(boolean z10, boolean z11, int i10, int i11, int i12, int i13) {
        float measuredHeight;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        int i16;
        View viewR;
        char c10;
        int i17;
        int i18;
        float f12;
        float f13;
        int i19;
        float f14;
        int i20;
        c cVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i21 = i13 - i11;
        int i22 = (i12 - i10) - paddingRight;
        int size = this.f26159p.size();
        for (int i23 = 0; i23 < size; i23++) {
            c cVar2 = this.f26159p.get(i23);
            if (t(i23)) {
                int i24 = this.f26155l;
                paddingLeft += i24;
                i22 -= i24;
            }
            int i25 = i22;
            int i26 = this.f26146c;
            char c11 = 4;
            int i27 = 1;
            if (i26 == 0) {
                measuredHeight = paddingTop;
                f10 = i21 - paddingBottom;
            } else if (i26 != 1) {
                if (i26 == 2) {
                    int i28 = cVar2.f26231e;
                    measuredHeight = paddingTop + ((i21 - i28) / 2.0f);
                    f10 = (i21 - paddingBottom) - ((i21 - i28) / 2.0f);
                } else if (i26 == 3) {
                    measuredHeight = paddingTop;
                    int iC = cVar2.c();
                    f11 = (i21 - cVar2.f26231e) / (iC != 1 ? iC - 1 : 1.0f);
                    f10 = i21 - paddingBottom;
                } else if (i26 == 4) {
                    int iC2 = cVar2.c();
                    f11 = iC2 != 0 ? (i21 - cVar2.f26231e) / iC2 : 0.0f;
                    float f15 = f11 / 2.0f;
                    measuredHeight = paddingTop + f15;
                    f10 = (i21 - paddingBottom) - f15;
                } else {
                    if (i26 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f26146c);
                    }
                    int iC3 = cVar2.c();
                    f11 = iC3 != 0 ? (i21 - cVar2.f26231e) / (iC3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f11;
                    f10 = (i21 - paddingBottom) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < cVar2.f26234h) {
                    i15 = cVar2.f26241o + i14;
                    i16 = i27;
                    viewR = r(i15);
                    if (viewR != null) {
                        c10 = c11;
                        if (viewR.getVisibility() == 8) {
                            a aVar = (a) viewR.getLayoutParams();
                            f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            if (s(i15, i14)) {
                                i19 = this.f26154k;
                                float f16 = i19;
                                f12 += f16;
                                f13 -= f16;
                            } else {
                                i19 = 0;
                            }
                            f14 = f13;
                            if (i14 == cVar2.f26234h - i16 || (this.f26152i & 4) <= 0) {
                                i20 = 0;
                            } else {
                                i20 = this.f26154k;
                            }
                            if (z10) {
                                if (z11) {
                                    i18 = i14;
                                    this.f26158o.R(viewR, cVar2, true, i25 - viewR.getMeasuredWidth(), Math.round(f14) - viewR.getMeasuredHeight(), i25, Math.round(f14));
                                } else {
                                    i18 = i14;
                                    this.f26158o.R(viewR, cVar2, true, i25 - viewR.getMeasuredWidth(), Math.round(f12), i25, Math.round(f12) + viewR.getMeasuredHeight());
                                }
                                i17 = i25;
                            } else {
                                i18 = i14;
                                i16 = i16;
                                i17 = i25;
                                if (z11) {
                                    this.f26158o.R(viewR, cVar2, false, paddingLeft, Math.round(f14) - viewR.getMeasuredHeight(), paddingLeft + viewR.getMeasuredWidth(), Math.round(f14));
                                } else {
                                    int i29 = paddingLeft;
                                    this.f26158o.R(viewR, cVar2, false, i29, Math.round(f12), i29 + viewR.getMeasuredWidth(), Math.round(f12) + viewR.getMeasuredHeight());
                                    paddingLeft = i29;
                                }
                            }
                            measuredHeight = f12 + viewR.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            float measuredHeight2 = f14 - ((viewR.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar).topMargin);
                            if (z11) {
                                cVar = cVar2;
                                cVar.d(viewR, 0, i20, 0, i19);
                            } else {
                                cVar = cVar2;
                                cVar.d(viewR, 0, i19, 0, i20);
                            }
                            cVar2 = cVar;
                            f10 = measuredHeight2;
                        }
                        i14 = i18 + 1;
                        c11 = c10;
                        i27 = i16;
                        i25 = i17;
                    } else {
                        c10 = c11;
                    }
                    i18 = i14;
                    i16 = i16;
                    i17 = i25;
                    i14 = i18 + 1;
                    c11 = c10;
                    i27 = i16;
                    i25 = i17;
                }
                int i30 = cVar2.f26233g;
                paddingLeft += i30;
                i22 = i25 - i30;
            } else {
                int i31 = cVar2.f26231e;
                f10 = i31 - paddingTop;
                measuredHeight = (i21 - i31) + paddingBottom;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < cVar2.f26234h) {
                i15 = cVar2.f26241o + i14;
                i16 = i27;
                viewR = r(i15);
                if (viewR != null) {
                    c10 = c11;
                    if (viewR.getVisibility() == 8) {
                        a aVar2 = (a) viewR.getLayoutParams();
                        f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        if (s(i15, i14)) {
                            i19 = this.f26154k;
                            float f17 = i19;
                            f12 += f17;
                            f13 -= f17;
                        } else {
                            i19 = 0;
                        }
                        f14 = f13;
                        if (i14 == cVar2.f26234h - i16) {
                            i20 = 0;
                        } else {
                            i20 = 0;
                        }
                        if (z10) {
                            if (z11) {
                                i18 = i14;
                                this.f26158o.R(viewR, cVar2, true, i25 - viewR.getMeasuredWidth(), Math.round(f14) - viewR.getMeasuredHeight(), i25, Math.round(f14));
                            } else {
                                i18 = i14;
                                this.f26158o.R(viewR, cVar2, true, i25 - viewR.getMeasuredWidth(), Math.round(f12), i25, Math.round(f12) + viewR.getMeasuredHeight());
                            }
                            i17 = i25;
                        } else {
                            i18 = i14;
                            i16 = i16;
                            i17 = i25;
                            if (z11) {
                                this.f26158o.R(viewR, cVar2, false, paddingLeft, Math.round(f14) - viewR.getMeasuredHeight(), paddingLeft + viewR.getMeasuredWidth(), Math.round(f14));
                            } else {
                                int i210 = paddingLeft;
                                this.f26158o.R(viewR, cVar2, false, i210, Math.round(f12), i210 + viewR.getMeasuredWidth(), Math.round(f12) + viewR.getMeasuredHeight());
                                paddingLeft = i210;
                            }
                        }
                        measuredHeight = f12 + viewR.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        float measuredHeight3 = f14 - ((viewR.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin);
                        if (z11) {
                            cVar = cVar2;
                            cVar.d(viewR, 0, i20, 0, i19);
                        } else {
                            cVar = cVar2;
                            cVar.d(viewR, 0, i19, 0, i20);
                        }
                        cVar2 = cVar;
                        f10 = measuredHeight3;
                    }
                    i14 = i18 + 1;
                    c11 = c10;
                    i27 = i16;
                    i25 = i17;
                } else {
                    c10 = c11;
                }
                i18 = i14;
                i16 = i16;
                i17 = i25;
                i14 = i18 + 1;
                c11 = c10;
                i27 = i16;
                i25 = i17;
            }
            int i32 = cVar2.f26233g;
            paddingLeft += i32;
            i22 = i25 - i32;
        }
    }

    private void x(int i10, int i11) {
        this.f26159p.clear();
        this.f26160q.a();
        this.f26158o.c(this.f26160q, i10, i11);
        this.f26159p = this.f26160q.f26250a;
        this.f26158o.p(i10, i11);
        if (this.f26147d == 3) {
            for (c cVar : this.f26159p) {
                int iMax = Integer.MIN_VALUE;
                for (int i12 = 0; i12 < cVar.f26234h; i12++) {
                    View viewR = r(cVar.f26241o + i12);
                    if (viewR != null && viewR.getVisibility() != 8) {
                        a aVar = (a) viewR.getLayoutParams();
                        iMax = this.f26145b != 2 ? Math.max(iMax, viewR.getMeasuredHeight() + Math.max(cVar.f26238l - viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar).topMargin) + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin) : Math.max(iMax, viewR.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) aVar).topMargin + Math.max((cVar.f26238l - viewR.getMeasuredHeight()) + viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar).bottomMargin));
                    }
                }
                cVar.f26233g = iMax;
            }
        }
        this.f26158o.o(i10, i11, getPaddingTop() + getPaddingBottom());
        this.f26158o.X();
        z(this.f26144a, i10, i11, this.f26160q.f26251b);
    }

    private void y(int i10, int i11) {
        this.f26159p.clear();
        this.f26160q.a();
        this.f26158o.f(this.f26160q, i10, i11);
        this.f26159p = this.f26160q.f26250a;
        this.f26158o.p(i10, i11);
        this.f26158o.o(i10, i11, getPaddingLeft() + getPaddingRight());
        this.f26158o.X();
        z(this.f26144a, i10, i11, this.f26160q.f26251b);
    }

    private void z(int i10, int i11, int i12, int i13) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (i10 == 0 || i10 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i10);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i11, i13);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i13 = View.combineMeasuredStates(i13, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i12, i13);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i13 = View.combineMeasuredStates(i13, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f26157n == null) {
            this.f26157n = new SparseIntArray(getChildCount());
        }
        this.f26156m = this.f26158o.n(view, i10, layoutParams, this.f26157n);
        super.addView(view, i10, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public void b(View view, int i10, int i11, c cVar) {
        if (s(i10, i11)) {
            if (l()) {
                int i12 = cVar.f26231e;
                int i13 = this.f26155l;
                cVar.f26231e = i12 + i13;
                cVar.f26232f += i13;
                return;
            }
            int i14 = cVar.f26231e;
            int i15 = this.f26154k;
            cVar.f26231e = i14 + i15;
            cVar.f26232f += i15;
        }
    }

    @Override // com.google.android.flexbox.a
    public int c(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // com.google.android.flexbox.a
    public View e(int i10) {
        return getChildAt(i10);
    }

    @Override // com.google.android.flexbox.a
    public int f(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // com.google.android.flexbox.a
    public int g(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f26148e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f26147d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f26150g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f26151h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f26144a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f26159p.size());
        for (c cVar : this.f26159p) {
            if (cVar.c() != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<c> getFlexLinesInternal() {
        return this.f26159p;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f26145b;
    }

    public int getJustifyContent() {
        return this.f26146c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator<c> it = this.f26159p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f26231e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f26149f;
    }

    public int getShowDividerHorizontal() {
        return this.f26152i;
    }

    public int getShowDividerVertical() {
        return this.f26153j;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f26159p.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = this.f26159p.get(i11);
            if (t(i11)) {
                i10 += l() ? this.f26154k : this.f26155l;
            }
            if (u(i11)) {
                i10 += l() ? this.f26154k : this.f26155l;
            }
            i10 += cVar.f26233g;
        }
        return i10;
    }

    @Override // com.google.android.flexbox.a
    public void h(c cVar) {
        if (l()) {
            if ((this.f26153j & 4) > 0) {
                int i10 = cVar.f26231e;
                int i11 = this.f26155l;
                cVar.f26231e = i10 + i11;
                cVar.f26232f += i11;
                return;
            }
            return;
        }
        if ((this.f26152i & 4) > 0) {
            int i12 = cVar.f26231e;
            int i13 = this.f26154k;
            cVar.f26231e = i12 + i13;
            cVar.f26232f += i13;
        }
    }

    @Override // com.google.android.flexbox.a
    public View i(int i10) {
        return r(i10);
    }

    @Override // com.google.android.flexbox.a
    public int k(View view, int i10, int i11) {
        int i12;
        int i13;
        if (l()) {
            i12 = s(i10, i11) ? this.f26155l : 0;
            if ((this.f26153j & 4) <= 0) {
                return i12;
            }
            i13 = this.f26155l;
        } else {
            i12 = s(i10, i11) ? this.f26154k : 0;
            if ((this.f26152i & 4) <= 0) {
                return i12;
            }
            i13 = this.f26154k;
        }
        return i12 + i13;
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i10 = this.f26144a;
        return i10 == 0 || i10 == 1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f26151h == null && this.f26150g == null) {
            return;
        }
        if (this.f26152i == 0 && this.f26153j == 0) {
            return;
        }
        int iY = Q.y(this);
        int i10 = this.f26144a;
        if (i10 == 0) {
            m(canvas, iY == 1, this.f26145b == 2);
            return;
        }
        if (i10 == 1) {
            m(canvas, iY != 1, this.f26145b == 2);
            return;
        }
        if (i10 == 2) {
            boolean z10 = iY == 1;
            if (this.f26145b == 2) {
                z10 = !z10;
            }
            n(canvas, z10, false);
            return;
        }
        if (i10 != 3) {
            return;
        }
        boolean z11 = iY == 1;
        if (this.f26145b == 2) {
            z11 = !z11;
        }
        n(canvas, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        int iY = Q.y(this);
        int i14 = this.f26144a;
        if (i14 == 0) {
            v(iY == 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 1) {
            v(iY != 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 2) {
            z11 = iY == 1;
            if (this.f26145b == 2) {
                z11 = !z11;
            }
            w(z11, false, i10, i11, i12, i13);
            return;
        }
        if (i14 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f26144a);
        }
        z11 = iY == 1;
        if (this.f26145b == 2) {
            z11 = !z11;
        }
        w(z11, true, i10, i11, i12, i13);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f26157n == null) {
            this.f26157n = new SparseIntArray(getChildCount());
        }
        if (this.f26158o.O(this.f26157n)) {
            this.f26156m = this.f26158o.m(this.f26157n);
        }
        int i12 = this.f26144a;
        if (i12 == 0 || i12 == 1) {
            x(i10, i11);
            return;
        }
        if (i12 == 2 || i12 == 3) {
            y(i10, i11);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f26144a);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public View r(int i10) {
        if (i10 < 0) {
            return null;
        }
        int[] iArr = this.f26156m;
        if (i10 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i10]);
    }

    public void setAlignContent(int i10) {
        if (this.f26148e != i10) {
            this.f26148e = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.f26147d != i10) {
            this.f26147d = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f26150g) {
            return;
        }
        this.f26150g = drawable;
        if (drawable != null) {
            this.f26154k = drawable.getIntrinsicHeight();
        } else {
            this.f26154k = 0;
        }
        A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f26151h) {
            return;
        }
        this.f26151h = drawable;
        if (drawable != null) {
            this.f26155l = drawable.getIntrinsicWidth();
        } else {
            this.f26155l = 0;
        }
        A();
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.f26144a != i10) {
            this.f26144a = i10;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<c> list) {
        this.f26159p = list;
    }

    public void setFlexWrap(int i10) {
        if (this.f26145b != i10) {
            this.f26145b = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.f26146c != i10) {
            this.f26146c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f26149f != i10) {
            this.f26149f = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.f26152i) {
            this.f26152i = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.f26153j) {
            this.f26153j = i10;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26149f = -1;
        this.f26158o = new d(this);
        this.f26159p = new ArrayList();
        this.f26160q = new d.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout, i10, 0);
        this.f26144a = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexDirection, 0);
        this.f26145b = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexWrap, 0);
        this.f26146c = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_justifyContent, 0);
        this.f26147d = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignItems, 0);
        this.f26148e = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignContent, 0);
        this.f26149f = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDivider, 0);
        if (i11 != 0) {
            this.f26153j = i11;
            this.f26152i = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerVertical, 0);
        if (i12 != 0) {
            this.f26153j = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i13 != 0) {
            this.f26152i = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    public static class a extends ViewGroup.MarginLayoutParams implements b {
        public static final Parcelable.Creator<a> CREATOR = new C0284a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f26162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f26163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f26165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f26166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f26168h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f26169i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f26170j;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        class C0284a implements Parcelable.Creator<a> {
            C0284a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f26161a = 1;
            this.f26162b = 0.0f;
            this.f26163c = 1.0f;
            this.f26164d = -1;
            this.f26165e = -1.0f;
            this.f26166f = -1;
            this.f26167g = -1;
            this.f26168h = 16777215;
            this.f26169i = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout_Layout);
            this.f26161a = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f26162b = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f26163c = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f26164d = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f26165e = typedArrayObtainStyledAttributes.getFraction(R$styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f26166f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f26167g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f26168h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.f26169i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.f26170j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.b
        public int B() {
            return this.f26168h;
        }

        @Override // com.google.android.flexbox.b
        public void I(int i10) {
            this.f26166f = i10;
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
            return this.f26167g;
        }

        @Override // com.google.android.flexbox.b
        public int T() {
            return this.f26169i;
        }

        public void a(float f10) {
            this.f26165e = f10;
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
            return this.f26161a;
        }

        @Override // com.google.android.flexbox.b
        public int i() {
            return this.f26164d;
        }

        @Override // com.google.android.flexbox.b
        public int j() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.b
        public float k() {
            return this.f26163c;
        }

        @Override // com.google.android.flexbox.b
        public int r() {
            return this.f26166f;
        }

        @Override // com.google.android.flexbox.b
        public int s() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.b
        public void t(int i10) {
            this.f26167g = i10;
        }

        @Override // com.google.android.flexbox.b
        public float u() {
            return this.f26162b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f26161a);
            parcel.writeFloat(this.f26162b);
            parcel.writeFloat(this.f26163c);
            parcel.writeInt(this.f26164d);
            parcel.writeFloat(this.f26165e);
            parcel.writeInt(this.f26166f);
            parcel.writeInt(this.f26167g);
            parcel.writeInt(this.f26168h);
            parcel.writeInt(this.f26169i);
            parcel.writeByte(this.f26170j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public float x() {
            return this.f26165e;
        }

        @Override // com.google.android.flexbox.b
        public boolean y() {
            return this.f26170j;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f26161a = 1;
            this.f26162b = 0.0f;
            this.f26163c = 1.0f;
            this.f26164d = -1;
            this.f26165e = -1.0f;
            this.f26166f = -1;
            this.f26167g = -1;
            this.f26168h = 16777215;
            this.f26169i = 16777215;
            this.f26161a = aVar.f26161a;
            this.f26162b = aVar.f26162b;
            this.f26163c = aVar.f26163c;
            this.f26164d = aVar.f26164d;
            this.f26165e = aVar.f26165e;
            this.f26166f = aVar.f26166f;
            this.f26167g = aVar.f26167g;
            this.f26168h = aVar.f26168h;
            this.f26169i = aVar.f26169i;
            this.f26170j = aVar.f26170j;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f26161a = 1;
            this.f26162b = 0.0f;
            this.f26163c = 1.0f;
            this.f26164d = -1;
            this.f26165e = -1.0f;
            this.f26166f = -1;
            this.f26167g = -1;
            this.f26168h = 16777215;
            this.f26169i = 16777215;
        }

        public a(int i10, int i11) {
            super(new ViewGroup.LayoutParams(i10, i11));
            this.f26161a = 1;
            this.f26162b = 0.0f;
            this.f26163c = 1.0f;
            this.f26164d = -1;
            this.f26165e = -1.0f;
            this.f26166f = -1;
            this.f26167g = -1;
            this.f26168h = 16777215;
            this.f26169i = 16777215;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f26161a = 1;
            this.f26162b = 0.0f;
            this.f26163c = 1.0f;
            this.f26164d = -1;
            this.f26165e = -1.0f;
            this.f26166f = -1;
            this.f26167g = -1;
            this.f26168h = 16777215;
            this.f26169i = 16777215;
        }

        protected a(Parcel parcel) {
            super(0, 0);
            this.f26161a = 1;
            this.f26162b = 0.0f;
            this.f26163c = 1.0f;
            this.f26164d = -1;
            this.f26165e = -1.0f;
            this.f26166f = -1;
            this.f26167g = -1;
            this.f26168h = 16777215;
            this.f26169i = 16777215;
            this.f26161a = parcel.readInt();
            this.f26162b = parcel.readFloat();
            this.f26163c = parcel.readFloat();
            this.f26164d = parcel.readInt();
            this.f26165e = parcel.readFloat();
            this.f26166f = parcel.readInt();
            this.f26167g = parcel.readInt();
            this.f26168h = parcel.readInt();
            this.f26169i = parcel.readInt();
            this.f26170j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.a
    public void j(int i10, View view) {
    }
}
