package com.google.android.flexbox;

import Ta.Q;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class FlexboxLayout extends ViewGroup implements com.google.android.flexbox.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f16672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f16673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f16678m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private SparseIntArray f16679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f16680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<c> f16681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d.b f16682q;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A() {
        if (this.f16672g == null && this.f16673h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean a(int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f16681p.get(i6).c() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean d(int i5, int i6) {
        for (int i7 = 1; i7 <= i6; i7++) {
            View viewR = r(i5 - i7);
            if (viewR != null && viewR.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void m(Canvas canvas, boolean z4, boolean z5) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f16681p.size();
        for (int i5 = 0; i5 < size; i5++) {
            c cVar = this.f16681p.get(i5);
            for (int i6 = 0; i6 < cVar.f16756h; i6++) {
                int i7 = cVar.f16763o + i6;
                View viewR = r(i7);
                if (viewR != null && viewR.getVisibility() != 8) {
                    a aVar = (a) viewR.getLayoutParams();
                    if (s(i7, i6)) {
                        p(canvas, z4 ? viewR.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f16677l, cVar.f16750b, cVar.f16755g);
                    }
                    if (i6 == cVar.f16756h - 1 && (this.f16675j & 4) > 0) {
                        p(canvas, z4 ? (viewR.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f16677l : viewR.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin, cVar.f16750b, cVar.f16755g);
                    }
                }
            }
            if (t(i5)) {
                o(canvas, paddingLeft, z5 ? cVar.f16752d : cVar.f16750b - this.f16676k, iMax);
            }
            if (u(i5) && (this.f16674i & 4) > 0) {
                o(canvas, paddingLeft, z5 ? cVar.f16750b - this.f16676k : cVar.f16752d, iMax);
            }
        }
    }

    private void n(Canvas canvas, boolean z4, boolean z5) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f16681p.size();
        for (int i5 = 0; i5 < size; i5++) {
            c cVar = this.f16681p.get(i5);
            for (int i6 = 0; i6 < cVar.f16756h; i6++) {
                int i7 = cVar.f16763o + i6;
                View viewR = r(i7);
                if (viewR != null && viewR.getVisibility() != 8) {
                    a aVar = (a) viewR.getLayoutParams();
                    if (s(i7, i6)) {
                        o(canvas, cVar.f16749a, z5 ? viewR.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin : (viewR.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f16676k, cVar.f16755g);
                    }
                    if (i6 == cVar.f16756h - 1 && (this.f16674i & 4) > 0) {
                        o(canvas, cVar.f16749a, z5 ? (viewR.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f16676k : viewR.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, cVar.f16755g);
                    }
                }
            }
            if (t(i5)) {
                p(canvas, z4 ? cVar.f16751c : cVar.f16749a - this.f16677l, paddingTop, iMax);
            }
            if (u(i5) && (this.f16675j & 4) > 0) {
                p(canvas, z4 ? cVar.f16749a - this.f16677l : cVar.f16751c, paddingTop, iMax);
            }
        }
    }

    private void o(Canvas canvas, int i5, int i6, int i7) {
        Drawable drawable = this.f16672g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i5, i6, i7 + i5, this.f16676k + i6);
        this.f16672g.draw(canvas);
    }

    private void p(Canvas canvas, int i5, int i6, int i7) {
        Drawable drawable = this.f16673h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i5, i6, this.f16677l + i5, i7 + i6);
        this.f16673h.draw(canvas);
    }

    private boolean s(int i5, int i6) {
        if (d(i5, i6)) {
            if (l()) {
                return (this.f16675j & 1) != 0;
            }
            return (this.f16674i & 1) != 0;
        }
        if (l()) {
            return (this.f16675j & 2) != 0;
        }
        return (this.f16674i & 2) != 0;
    }

    private boolean t(int i5) {
        if (i5 >= 0 && i5 < this.f16681p.size()) {
            if (a(i5)) {
                if (l()) {
                    return (this.f16674i & 1) != 0;
                }
                return (this.f16675j & 1) != 0;
            }
            if (l()) {
                return (this.f16674i & 2) != 0;
            }
            if ((this.f16675j & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean u(int i5) {
        if (i5 >= 0 && i5 < this.f16681p.size()) {
            for (int i6 = i5 + 1; i6 < this.f16681p.size(); i6++) {
                if (this.f16681p.get(i6).c() > 0) {
                    return false;
                }
            }
            if (l()) {
                return (this.f16674i & 4) != 0;
            }
            if ((this.f16675j & 4) != 0) {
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
    private void v(boolean z4, int i5, int i6, int i7, int i8) {
        float measuredWidth;
        float f5;
        float f6;
        float fMax;
        int i9;
        int i10;
        View viewR;
        boolean z5;
        int i11;
        int i12;
        float f7;
        float f8;
        int i13;
        float f9;
        int i14;
        View view;
        c cVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i15 = i7 - i5;
        int paddingBottom = (i8 - i6) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f16681p.size();
        for (int i16 = 0; i16 < size; i16++) {
            c cVar2 = this.f16681p.get(i16);
            if (t(i16)) {
                int i17 = this.f16676k;
                paddingBottom -= i17;
                paddingTop += i17;
            }
            int i18 = paddingBottom;
            int i19 = this.f16668c;
            char c5 = 4;
            int i20 = 2;
            boolean z6 = true;
            if (i19 == 0) {
                measuredWidth = paddingLeft;
                f5 = i15 - paddingRight;
            } else if (i19 != 1) {
                if (i19 == 2) {
                    int i21 = cVar2.f16753e;
                    measuredWidth = paddingLeft + ((i15 - i21) / 2.0f);
                    f5 = (i15 - paddingRight) - ((i15 - i21) / 2.0f);
                } else if (i19 == 3) {
                    measuredWidth = paddingLeft;
                    int iC = cVar2.c();
                    f6 = (i15 - cVar2.f16753e) / (iC != 1 ? iC - 1 : 1.0f);
                    f5 = i15 - paddingRight;
                } else if (i19 == 4) {
                    int iC2 = cVar2.c();
                    float f10 = iC2 != 0 ? (i15 - cVar2.f16753e) / iC2 : 0.0f;
                    float f11 = f10 / 2.0f;
                    measuredWidth = paddingLeft + f11;
                    float f12 = (i15 - paddingRight) - f11;
                    f6 = f10;
                    f5 = f12;
                } else {
                    if (i19 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f16668c);
                    }
                    int iC3 = cVar2.c();
                    f6 = iC3 != 0 ? (i15 - cVar2.f16753e) / (iC3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f6;
                    f5 = (i15 - paddingRight) - f6;
                }
                fMax = Math.max(f6, 0.0f);
                i9 = 0;
                while (i9 < cVar2.f16756h) {
                    i10 = cVar2.f16763o + i9;
                    viewR = r(i10);
                    char c6 = c5;
                    if (viewR != null) {
                        z5 = z6;
                        if (viewR.getVisibility() == 8) {
                            z5 = z5;
                        } else {
                            a aVar = (a) viewR.getLayoutParams();
                            f7 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                            f8 = f5 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            if (s(i10, i9)) {
                                int i22 = this.f16677l;
                                float f13 = i22;
                                f7 += f13;
                                f8 -= f13;
                                i13 = i22;
                            } else {
                                i13 = 0;
                            }
                            f9 = f8;
                            if (i9 == cVar2.f16756h - 1 || (this.f16675j & 4) <= 0) {
                                i14 = 0;
                            } else {
                                i14 = this.f16677l;
                            }
                            if (this.f16667b == i20) {
                                if (z4) {
                                    i12 = i20;
                                    view = viewR;
                                    this.f16680o.Q(view, cVar2, Math.round(f9) - viewR.getMeasuredWidth(), i18 - viewR.getMeasuredHeight(), Math.round(f9), i18);
                                } else {
                                    i12 = i20;
                                    view = viewR;
                                    this.f16680o.Q(view, cVar2, Math.round(f7), i18 - view.getMeasuredHeight(), Math.round(f7) + view.getMeasuredWidth(), i18);
                                }
                                i11 = i18;
                            } else {
                                i12 = i20;
                                i9 = i9;
                                i11 = i18;
                                view = viewR;
                                z5 = z5;
                                if (z4) {
                                    this.f16680o.Q(view, cVar2, Math.round(f9) - view.getMeasuredWidth(), paddingTop, Math.round(f9), paddingTop + view.getMeasuredHeight());
                                } else {
                                    int i23 = paddingTop;
                                    this.f16680o.Q(view, cVar2, Math.round(f7), i23, view.getMeasuredWidth() + Math.round(f7), i23 + view.getMeasuredHeight());
                                    paddingTop = i23;
                                }
                            }
                            measuredWidth = f7 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            float measuredWidth2 = f9 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar).leftMargin);
                            if (z4) {
                                cVar = cVar2;
                                cVar.d(view, i14, 0, i13, 0);
                            } else {
                                cVar = cVar2;
                                cVar.d(view, i13, 0, i14, 0);
                            }
                            cVar2 = cVar;
                            f5 = measuredWidth2;
                        }
                        i9++;
                        c5 = c6;
                        z6 = z5;
                        i20 = i12;
                        i18 = i11;
                    } else {
                        z5 = z6;
                    }
                    i12 = i20;
                    i9 = i9;
                    i11 = i18;
                    i9++;
                    c5 = c6;
                    z6 = z5;
                    i20 = i12;
                    i18 = i11;
                }
                int i24 = cVar2.f16755g;
                paddingTop += i24;
                paddingBottom = i18 - i24;
            } else {
                int i25 = cVar2.f16753e;
                f5 = i25 - paddingLeft;
                measuredWidth = (i15 - i25) + paddingRight;
            }
            f6 = 0.0f;
            fMax = Math.max(f6, 0.0f);
            i9 = 0;
            while (i9 < cVar2.f16756h) {
                i10 = cVar2.f16763o + i9;
                viewR = r(i10);
                char c7 = c5;
                if (viewR != null) {
                    z5 = z6;
                    if (viewR.getVisibility() == 8) {
                        z5 = z5;
                    } else {
                        a aVar2 = (a) viewR.getLayoutParams();
                        f7 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                        f8 = f5 - ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        if (s(i10, i9)) {
                            int i26 = this.f16677l;
                            float f14 = i26;
                            f7 += f14;
                            f8 -= f14;
                            i13 = i26;
                        } else {
                            i13 = 0;
                        }
                        f9 = f8;
                        if (i9 == cVar2.f16756h - 1) {
                            i14 = 0;
                        } else {
                            i14 = 0;
                        }
                        if (this.f16667b == i20) {
                            if (z4) {
                                i12 = i20;
                                view = viewR;
                                this.f16680o.Q(view, cVar2, Math.round(f9) - viewR.getMeasuredWidth(), i18 - viewR.getMeasuredHeight(), Math.round(f9), i18);
                            } else {
                                i12 = i20;
                                view = viewR;
                                this.f16680o.Q(view, cVar2, Math.round(f7), i18 - view.getMeasuredHeight(), Math.round(f7) + view.getMeasuredWidth(), i18);
                            }
                            i11 = i18;
                        } else {
                            i12 = i20;
                            i9 = i9;
                            i11 = i18;
                            view = viewR;
                            z5 = z5;
                            if (z4) {
                                this.f16680o.Q(view, cVar2, Math.round(f9) - view.getMeasuredWidth(), paddingTop, Math.round(f9), paddingTop + view.getMeasuredHeight());
                            } else {
                                int i27 = paddingTop;
                                this.f16680o.Q(view, cVar2, Math.round(f7), i27, view.getMeasuredWidth() + Math.round(f7), i27 + view.getMeasuredHeight());
                                paddingTop = i27;
                            }
                        }
                        measuredWidth = f7 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        float measuredWidth3 = f9 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin);
                        if (z4) {
                            cVar = cVar2;
                            cVar.d(view, i14, 0, i13, 0);
                        } else {
                            cVar = cVar2;
                            cVar.d(view, i13, 0, i14, 0);
                        }
                        cVar2 = cVar;
                        f5 = measuredWidth3;
                    }
                    i9++;
                    c5 = c7;
                    z6 = z5;
                    i20 = i12;
                    i18 = i11;
                } else {
                    z5 = z6;
                }
                i12 = i20;
                i9 = i9;
                i11 = i18;
                i9++;
                c5 = c7;
                z6 = z5;
                i20 = i12;
                i18 = i11;
            }
            int i28 = cVar2.f16755g;
            paddingTop += i28;
            paddingBottom = i18 - i28;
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
    private void w(boolean z4, boolean z5, int i5, int i6, int i7, int i8) {
        float measuredHeight;
        float f5;
        float f6;
        float fMax;
        int i9;
        int i10;
        int i11;
        View viewR;
        char c5;
        int i12;
        int i13;
        float f7;
        float f8;
        int i14;
        float f9;
        int i15;
        c cVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i16 = i8 - i6;
        int i17 = (i7 - i5) - paddingRight;
        int size = this.f16681p.size();
        for (int i18 = 0; i18 < size; i18++) {
            c cVar2 = this.f16681p.get(i18);
            if (t(i18)) {
                int i19 = this.f16677l;
                paddingLeft += i19;
                i17 -= i19;
            }
            int i20 = i17;
            int i21 = this.f16668c;
            char c6 = 4;
            int i22 = 1;
            if (i21 == 0) {
                measuredHeight = paddingTop;
                f5 = i16 - paddingBottom;
            } else if (i21 != 1) {
                if (i21 == 2) {
                    int i23 = cVar2.f16753e;
                    measuredHeight = paddingTop + ((i16 - i23) / 2.0f);
                    f5 = (i16 - paddingBottom) - ((i16 - i23) / 2.0f);
                } else if (i21 == 3) {
                    measuredHeight = paddingTop;
                    int iC = cVar2.c();
                    f6 = (i16 - cVar2.f16753e) / (iC != 1 ? iC - 1 : 1.0f);
                    f5 = i16 - paddingBottom;
                } else if (i21 == 4) {
                    int iC2 = cVar2.c();
                    f6 = iC2 != 0 ? (i16 - cVar2.f16753e) / iC2 : 0.0f;
                    float f10 = f6 / 2.0f;
                    measuredHeight = paddingTop + f10;
                    f5 = (i16 - paddingBottom) - f10;
                } else {
                    if (i21 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f16668c);
                    }
                    int iC3 = cVar2.c();
                    f6 = iC3 != 0 ? (i16 - cVar2.f16753e) / (iC3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f6;
                    f5 = (i16 - paddingBottom) - f6;
                }
                fMax = Math.max(f6, 0.0f);
                i9 = 0;
                while (i9 < cVar2.f16756h) {
                    i10 = cVar2.f16763o + i9;
                    i11 = i22;
                    viewR = r(i10);
                    if (viewR != null) {
                        c5 = c6;
                        if (viewR.getVisibility() == 8) {
                            a aVar = (a) viewR.getLayoutParams();
                            f7 = measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                            f8 = f5 - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            if (s(i10, i9)) {
                                i14 = this.f16676k;
                                float f11 = i14;
                                f7 += f11;
                                f8 -= f11;
                            } else {
                                i14 = 0;
                            }
                            f9 = f8;
                            if (i9 == cVar2.f16756h - i11 || (this.f16674i & 4) <= 0) {
                                i15 = 0;
                            } else {
                                i15 = this.f16676k;
                            }
                            if (z4) {
                                if (z5) {
                                    i13 = i9;
                                    this.f16680o.R(viewR, cVar2, true, i20 - viewR.getMeasuredWidth(), Math.round(f9) - viewR.getMeasuredHeight(), i20, Math.round(f9));
                                } else {
                                    i13 = i9;
                                    this.f16680o.R(viewR, cVar2, true, i20 - viewR.getMeasuredWidth(), Math.round(f7), i20, Math.round(f7) + viewR.getMeasuredHeight());
                                }
                                i12 = i20;
                            } else {
                                i13 = i9;
                                i11 = i11;
                                i12 = i20;
                                if (z5) {
                                    this.f16680o.R(viewR, cVar2, false, paddingLeft, Math.round(f9) - viewR.getMeasuredHeight(), paddingLeft + viewR.getMeasuredWidth(), Math.round(f9));
                                } else {
                                    int i24 = paddingLeft;
                                    this.f16680o.R(viewR, cVar2, false, i24, Math.round(f7), i24 + viewR.getMeasuredWidth(), Math.round(f7) + viewR.getMeasuredHeight());
                                    paddingLeft = i24;
                                }
                            }
                            measuredHeight = f7 + viewR.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            float measuredHeight2 = f9 - ((viewR.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar).topMargin);
                            if (z5) {
                                cVar = cVar2;
                                cVar.d(viewR, 0, i15, 0, i14);
                            } else {
                                cVar = cVar2;
                                cVar.d(viewR, 0, i14, 0, i15);
                            }
                            cVar2 = cVar;
                            f5 = measuredHeight2;
                        }
                        i9 = i13 + 1;
                        c6 = c5;
                        i22 = i11;
                        i20 = i12;
                    } else {
                        c5 = c6;
                    }
                    i13 = i9;
                    i11 = i11;
                    i12 = i20;
                    i9 = i13 + 1;
                    c6 = c5;
                    i22 = i11;
                    i20 = i12;
                }
                int i25 = cVar2.f16755g;
                paddingLeft += i25;
                i17 = i20 - i25;
            } else {
                int i26 = cVar2.f16753e;
                f5 = i26 - paddingTop;
                measuredHeight = (i16 - i26) + paddingBottom;
            }
            f6 = 0.0f;
            fMax = Math.max(f6, 0.0f);
            i9 = 0;
            while (i9 < cVar2.f16756h) {
                i10 = cVar2.f16763o + i9;
                i11 = i22;
                viewR = r(i10);
                if (viewR != null) {
                    c5 = c6;
                    if (viewR.getVisibility() == 8) {
                        a aVar2 = (a) viewR.getLayoutParams();
                        f7 = measuredHeight + ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                        f8 = f5 - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        if (s(i10, i9)) {
                            i14 = this.f16676k;
                            float f12 = i14;
                            f7 += f12;
                            f8 -= f12;
                        } else {
                            i14 = 0;
                        }
                        f9 = f8;
                        if (i9 == cVar2.f16756h - i11) {
                            i15 = 0;
                        } else {
                            i15 = 0;
                        }
                        if (z4) {
                            if (z5) {
                                i13 = i9;
                                this.f16680o.R(viewR, cVar2, true, i20 - viewR.getMeasuredWidth(), Math.round(f9) - viewR.getMeasuredHeight(), i20, Math.round(f9));
                            } else {
                                i13 = i9;
                                this.f16680o.R(viewR, cVar2, true, i20 - viewR.getMeasuredWidth(), Math.round(f7), i20, Math.round(f7) + viewR.getMeasuredHeight());
                            }
                            i12 = i20;
                        } else {
                            i13 = i9;
                            i11 = i11;
                            i12 = i20;
                            if (z5) {
                                this.f16680o.R(viewR, cVar2, false, paddingLeft, Math.round(f9) - viewR.getMeasuredHeight(), paddingLeft + viewR.getMeasuredWidth(), Math.round(f9));
                            } else {
                                int i27 = paddingLeft;
                                this.f16680o.R(viewR, cVar2, false, i27, Math.round(f7), i27 + viewR.getMeasuredWidth(), Math.round(f7) + viewR.getMeasuredHeight());
                                paddingLeft = i27;
                            }
                        }
                        measuredHeight = f7 + viewR.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        float measuredHeight3 = f9 - ((viewR.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin);
                        if (z5) {
                            cVar = cVar2;
                            cVar.d(viewR, 0, i15, 0, i14);
                        } else {
                            cVar = cVar2;
                            cVar.d(viewR, 0, i14, 0, i15);
                        }
                        cVar2 = cVar;
                        f5 = measuredHeight3;
                    }
                    i9 = i13 + 1;
                    c6 = c5;
                    i22 = i11;
                    i20 = i12;
                } else {
                    c5 = c6;
                }
                i13 = i9;
                i11 = i11;
                i12 = i20;
                i9 = i13 + 1;
                c6 = c5;
                i22 = i11;
                i20 = i12;
            }
            int i28 = cVar2.f16755g;
            paddingLeft += i28;
            i17 = i20 - i28;
        }
    }

    private void x(int i5, int i6) {
        this.f16681p.clear();
        this.f16682q.a();
        this.f16680o.c(this.f16682q, i5, i6);
        this.f16681p = this.f16682q.f16772a;
        this.f16680o.p(i5, i6);
        if (this.f16669d == 3) {
            for (c cVar : this.f16681p) {
                int iMax = Integer.MIN_VALUE;
                for (int i7 = 0; i7 < cVar.f16756h; i7++) {
                    View viewR = r(cVar.f16763o + i7);
                    if (viewR != null && viewR.getVisibility() != 8) {
                        a aVar = (a) viewR.getLayoutParams();
                        iMax = this.f16667b != 2 ? Math.max(iMax, viewR.getMeasuredHeight() + Math.max(cVar.f16760l - viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar).topMargin) + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin) : Math.max(iMax, viewR.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) aVar).topMargin + Math.max((cVar.f16760l - viewR.getMeasuredHeight()) + viewR.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar).bottomMargin));
                    }
                }
                cVar.f16755g = iMax;
            }
        }
        this.f16680o.o(i5, i6, getPaddingTop() + getPaddingBottom());
        this.f16680o.X();
        z(this.f16666a, i5, i6, this.f16682q.f16773b);
    }

    private void y(int i5, int i6) {
        this.f16681p.clear();
        this.f16682q.a();
        this.f16680o.f(this.f16682q, i5, i6);
        this.f16681p = this.f16682q.f16772a;
        this.f16680o.p(i5, i6);
        this.f16680o.o(i5, i6, getPaddingLeft() + getPaddingRight());
        this.f16680o.X();
        z(this.f16666a, i5, i6, this.f16682q.f16773b);
    }

    private void z(int i5, int i6, int i7, int i8) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (i5 == 0 || i5 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i5 != 2 && i5 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i5);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i8 = View.combineMeasuredStates(i8, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i6, i8);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i6, i8);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i8 = View.combineMeasuredStates(i8, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i6, i8);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i8 = View.combineMeasuredStates(i8, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i7, i8);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i7, i8);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i8 = View.combineMeasuredStates(i8, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i7, i8);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (this.f16679n == null) {
            this.f16679n = new SparseIntArray(getChildCount());
        }
        this.f16678m = this.f16680o.n(view, i5, layoutParams, this.f16679n);
        super.addView(view, i5, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public void b(View view, int i5, int i6, c cVar) {
        if (s(i5, i6)) {
            if (l()) {
                int i7 = cVar.f16753e;
                int i8 = this.f16677l;
                cVar.f16753e = i7 + i8;
                cVar.f16754f += i8;
                return;
            }
            int i9 = cVar.f16753e;
            int i10 = this.f16676k;
            cVar.f16753e = i9 + i10;
            cVar.f16754f += i10;
        }
    }

    @Override // com.google.android.flexbox.a
    public int c(int i5, int i6, int i7) {
        return ViewGroup.getChildMeasureSpec(i5, i6, i7);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // com.google.android.flexbox.a
    public View e(int i5) {
        return getChildAt(i5);
    }

    @Override // com.google.android.flexbox.a
    public int f(int i5, int i6, int i7) {
        return ViewGroup.getChildMeasureSpec(i5, i6, i7);
    }

    @Override // com.google.android.flexbox.a
    public int g(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f16670e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f16669d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f16672g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f16673h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f16666a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f16681p.size());
        for (c cVar : this.f16681p) {
            if (cVar.c() != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<c> getFlexLinesInternal() {
        return this.f16681p;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f16667b;
    }

    public int getJustifyContent() {
        return this.f16668c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator<c> it = this.f16681p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f16753e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f16671f;
    }

    public int getShowDividerHorizontal() {
        return this.f16674i;
    }

    public int getShowDividerVertical() {
        return this.f16675j;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f16681p.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            c cVar = this.f16681p.get(i6);
            if (t(i6)) {
                i5 += l() ? this.f16676k : this.f16677l;
            }
            if (u(i6)) {
                i5 += l() ? this.f16676k : this.f16677l;
            }
            i5 += cVar.f16755g;
        }
        return i5;
    }

    @Override // com.google.android.flexbox.a
    public void h(c cVar) {
        if (l()) {
            if ((this.f16675j & 4) > 0) {
                int i5 = cVar.f16753e;
                int i6 = this.f16677l;
                cVar.f16753e = i5 + i6;
                cVar.f16754f += i6;
                return;
            }
            return;
        }
        if ((this.f16674i & 4) > 0) {
            int i7 = cVar.f16753e;
            int i8 = this.f16676k;
            cVar.f16753e = i7 + i8;
            cVar.f16754f += i8;
        }
    }

    @Override // com.google.android.flexbox.a
    public View i(int i5) {
        return r(i5);
    }

    @Override // com.google.android.flexbox.a
    public int k(View view, int i5, int i6) {
        int i7;
        int i8;
        if (l()) {
            i7 = s(i5, i6) ? this.f16677l : 0;
            if ((this.f16675j & 4) <= 0) {
                return i7;
            }
            i8 = this.f16677l;
        } else {
            i7 = s(i5, i6) ? this.f16676k : 0;
            if ((this.f16674i & 4) <= 0) {
                return i7;
            }
            i8 = this.f16676k;
        }
        return i7 + i8;
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i5 = this.f16666a;
        return i5 == 0 || i5 == 1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f16673h == null && this.f16672g == null) {
            return;
        }
        if (this.f16674i == 0 && this.f16675j == 0) {
            return;
        }
        int iY = Q.y(this);
        int i5 = this.f16666a;
        if (i5 == 0) {
            m(canvas, iY == 1, this.f16667b == 2);
            return;
        }
        if (i5 == 1) {
            m(canvas, iY != 1, this.f16667b == 2);
            return;
        }
        if (i5 == 2) {
            boolean z4 = iY == 1;
            if (this.f16667b == 2) {
                z4 = !z4;
            }
            n(canvas, z4, false);
            return;
        }
        if (i5 != 3) {
            return;
        }
        boolean z5 = iY == 1;
        if (this.f16667b == 2) {
            z5 = !z5;
        }
        n(canvas, z5, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        boolean z5;
        int iY = Q.y(this);
        int i9 = this.f16666a;
        if (i9 == 0) {
            v(iY == 1, i5, i6, i7, i8);
            return;
        }
        if (i9 == 1) {
            v(iY != 1, i5, i6, i7, i8);
            return;
        }
        if (i9 == 2) {
            z5 = iY == 1;
            if (this.f16667b == 2) {
                z5 = !z5;
            }
            w(z5, false, i5, i6, i7, i8);
            return;
        }
        if (i9 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f16666a);
        }
        z5 = iY == 1;
        if (this.f16667b == 2) {
            z5 = !z5;
        }
        w(z5, true, i5, i6, i7, i8);
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f16679n == null) {
            this.f16679n = new SparseIntArray(getChildCount());
        }
        if (this.f16680o.O(this.f16679n)) {
            this.f16678m = this.f16680o.m(this.f16679n);
        }
        int i7 = this.f16666a;
        if (i7 == 0 || i7 == 1) {
            x(i5, i6);
            return;
        }
        if (i7 == 2 || i7 == 3) {
            y(i5, i6);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f16666a);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public View r(int i5) {
        if (i5 < 0) {
            return null;
        }
        int[] iArr = this.f16678m;
        if (i5 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i5]);
    }

    public void setAlignContent(int i5) {
        if (this.f16670e != i5) {
            this.f16670e = i5;
            requestLayout();
        }
    }

    public void setAlignItems(int i5) {
        if (this.f16669d != i5) {
            this.f16669d = i5;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f16672g) {
            return;
        }
        this.f16672g = drawable;
        if (drawable != null) {
            this.f16676k = drawable.getIntrinsicHeight();
        } else {
            this.f16676k = 0;
        }
        A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f16673h) {
            return;
        }
        this.f16673h = drawable;
        if (drawable != null) {
            this.f16677l = drawable.getIntrinsicWidth();
        } else {
            this.f16677l = 0;
        }
        A();
        requestLayout();
    }

    public void setFlexDirection(int i5) {
        if (this.f16666a != i5) {
            this.f16666a = i5;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<c> list) {
        this.f16681p = list;
    }

    public void setFlexWrap(int i5) {
        if (this.f16667b != i5) {
            this.f16667b = i5;
            requestLayout();
        }
    }

    public void setJustifyContent(int i5) {
        if (this.f16668c != i5) {
            this.f16668c = i5;
            requestLayout();
        }
    }

    public void setMaxLine(int i5) {
        if (this.f16671f != i5) {
            this.f16671f = i5;
            requestLayout();
        }
    }

    public void setShowDivider(int i5) {
        setShowDividerVertical(i5);
        setShowDividerHorizontal(i5);
    }

    public void setShowDividerHorizontal(int i5) {
        if (i5 != this.f16674i) {
            this.f16674i = i5;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i5) {
        if (i5 != this.f16675j) {
            this.f16675j = i5;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f16671f = -1;
        this.f16680o = new d(this);
        this.f16681p = new ArrayList();
        this.f16682q = new d.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout, i5, 0);
        this.f16666a = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexDirection, 0);
        this.f16667b = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexWrap, 0);
        this.f16668c = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_justifyContent, 0);
        this.f16669d = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignItems, 0);
        this.f16670e = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignContent, 0);
        this.f16671f = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_maxLine, -1);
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
        int i6 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDivider, 0);
        if (i6 != 0) {
            this.f16675j = i6;
            this.f16674i = i6;
        }
        int i7 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerVertical, 0);
        if (i7 != 0) {
            this.f16675j = i7;
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i8 != 0) {
            this.f16674i = i8;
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
        public static final Parcelable.Creator<a> CREATOR = new C0163a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f16684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f16685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f16687e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16688f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16689g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f16690h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16691i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f16692j;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        class C0163a implements Parcelable.Creator<a> {
            C0163a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i5) {
                return new a[i5];
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16683a = 1;
            this.f16684b = 0.0f;
            this.f16685c = 1.0f;
            this.f16686d = -1;
            this.f16687e = -1.0f;
            this.f16688f = -1;
            this.f16689g = -1;
            this.f16690h = 16777215;
            this.f16691i = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout_Layout);
            this.f16683a = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f16684b = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f16685c = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f16686d = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f16687e = typedArrayObtainStyledAttributes.getFraction(R$styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f16688f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f16689g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f16690h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.f16691i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.f16692j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.b
        public int C() {
            return this.f16690h;
        }

        @Override // com.google.android.flexbox.b
        public void G(int i5) {
            this.f16688f = i5;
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
            return this.f16689g;
        }

        @Override // com.google.android.flexbox.b
        public int T() {
            return this.f16691i;
        }

        public void a(float f5) {
            this.f16687e = f5;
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
            return this.f16683a;
        }

        @Override // com.google.android.flexbox.b
        public int i() {
            return this.f16686d;
        }

        @Override // com.google.android.flexbox.b
        public int j() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.b
        public float k() {
            return this.f16685c;
        }

        @Override // com.google.android.flexbox.b
        public int r() {
            return this.f16688f;
        }

        @Override // com.google.android.flexbox.b
        public int t() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.b
        public void u(int i5) {
            this.f16689g = i5;
        }

        @Override // com.google.android.flexbox.b
        public float v() {
            return this.f16684b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f16683a);
            parcel.writeFloat(this.f16684b);
            parcel.writeFloat(this.f16685c);
            parcel.writeInt(this.f16686d);
            parcel.writeFloat(this.f16687e);
            parcel.writeInt(this.f16688f);
            parcel.writeInt(this.f16689g);
            parcel.writeInt(this.f16690h);
            parcel.writeInt(this.f16691i);
            parcel.writeByte(this.f16692j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.b
        public float y() {
            return this.f16687e;
        }

        @Override // com.google.android.flexbox.b
        public boolean z() {
            return this.f16692j;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f16683a = 1;
            this.f16684b = 0.0f;
            this.f16685c = 1.0f;
            this.f16686d = -1;
            this.f16687e = -1.0f;
            this.f16688f = -1;
            this.f16689g = -1;
            this.f16690h = 16777215;
            this.f16691i = 16777215;
            this.f16683a = aVar.f16683a;
            this.f16684b = aVar.f16684b;
            this.f16685c = aVar.f16685c;
            this.f16686d = aVar.f16686d;
            this.f16687e = aVar.f16687e;
            this.f16688f = aVar.f16688f;
            this.f16689g = aVar.f16689g;
            this.f16690h = aVar.f16690h;
            this.f16691i = aVar.f16691i;
            this.f16692j = aVar.f16692j;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16683a = 1;
            this.f16684b = 0.0f;
            this.f16685c = 1.0f;
            this.f16686d = -1;
            this.f16687e = -1.0f;
            this.f16688f = -1;
            this.f16689g = -1;
            this.f16690h = 16777215;
            this.f16691i = 16777215;
        }

        public a(int i5, int i6) {
            super(new ViewGroup.LayoutParams(i5, i6));
            this.f16683a = 1;
            this.f16684b = 0.0f;
            this.f16685c = 1.0f;
            this.f16686d = -1;
            this.f16687e = -1.0f;
            this.f16688f = -1;
            this.f16689g = -1;
            this.f16690h = 16777215;
            this.f16691i = 16777215;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f16683a = 1;
            this.f16684b = 0.0f;
            this.f16685c = 1.0f;
            this.f16686d = -1;
            this.f16687e = -1.0f;
            this.f16688f = -1;
            this.f16689g = -1;
            this.f16690h = 16777215;
            this.f16691i = 16777215;
        }

        protected a(Parcel parcel) {
            super(0, 0);
            this.f16683a = 1;
            this.f16684b = 0.0f;
            this.f16685c = 1.0f;
            this.f16686d = -1;
            this.f16687e = -1.0f;
            this.f16688f = -1;
            this.f16689g = -1;
            this.f16690h = 16777215;
            this.f16691i = 16777215;
            this.f16683a = parcel.readInt();
            this.f16684b = parcel.readFloat();
            this.f16685c = parcel.readFloat();
            this.f16686d = parcel.readInt();
            this.f16687e = parcel.readFloat();
            this.f16688f = parcel.readInt();
            this.f16689g = parcel.readInt();
            this.f16690h = parcel.readInt();
            this.f16691i = parcel.readInt();
            this.f16692j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.a
    public void j(int i5, View view) {
    }
}
