package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import i90.c;
import i90.k;
import i90.l;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import v90.d;
import y90.i;
import y90.n;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public class a extends Drawable implements j.b {
    private static final int n = l.t;
    private static final int o = c.b;
    private final WeakReference<Context> a;
    private final i b;
    private final j c;
    private final Rect d;
    private final BadgeState e;
    private float f;
    private float g;
    private int h;
    private float i;
    private float j;
    private float k;
    private WeakReference<View> l;
    private WeakReference<FrameLayout> m;

    private a(Context context, int i, int i2, int i3, BadgeState.State state) {
        this.a = new WeakReference<>(context);
        com.google.android.material.internal.l.c(context);
        this.d = new Rect();
        j jVar = new j(this);
        this.c = jVar;
        jVar.g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i, i2, i3, state);
        this.e = badgeState;
        this.b = new i(n.b(context, y() ? badgeState.m() : badgeState.i(), y() ? badgeState.l() : badgeState.h()).m());
        K();
    }

    private void B() {
        this.c.g().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void C() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.e.e());
        if (this.b.D() != colorStateListValueOf) {
            this.b.i0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void D() {
        this.c.l(true);
        F();
        N();
        invalidateSelf();
    }

    private void E() {
        WeakReference<View> weakReference = this.l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.l.get();
        WeakReference<FrameLayout> weakReference2 = this.m;
        M(view, weakReference2 != null ? weakReference2.get() : null);
    }

    private void F() {
        Context context = this.a.get();
        if (context == null) {
            return;
        }
        this.b.setShapeAppearanceModel(n.b(context, y() ? this.e.m() : this.e.i(), y() ? this.e.l() : this.e.h()).m());
        invalidateSelf();
    }

    private void G() {
        d dVar;
        Context context = this.a.get();
        if (context == null || this.c.e() == (dVar = new d(context, this.e.z()))) {
            return;
        }
        this.c.k(dVar, context);
        H();
        N();
        invalidateSelf();
    }

    private void H() {
        this.c.g().setColor(this.e.j());
        invalidateSelf();
    }

    private void I() {
        O();
        this.c.l(true);
        N();
        invalidateSelf();
    }

    private void J() {
        setVisible(this.e.F(), false);
    }

    private void K() {
        F();
        G();
        I();
        D();
        B();
        C();
        H();
        E();
        N();
        J();
    }

    private static void L(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void N() {
        Context context = this.a.get();
        WeakReference<View> weakReference = this.l;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.m;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        d(rect2, view);
        b.d(this.d, this.f, this.g, this.j, this.k);
        float f = this.i;
        if (f != -1.0f) {
            this.b.e0(f);
        }
        if (rect.equals(this.d)) {
            return;
        }
        this.b.setBounds(this.d);
    }

    private void O() {
        if (m() != -2) {
            this.h = ((int) Math.pow(10.0d, ((double) m()) - 1.0d)) - 1;
        } else {
            this.h = n();
        }
    }

    private void b(View view) {
        ViewParent viewParentJ = j();
        if (viewParentJ == null) {
            viewParentJ = view.getParent();
        }
        if ((viewParentJ instanceof View) && (viewParentJ.getParent() instanceof View)) {
            c(view, (View) viewParentJ.getParent());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(View view, View view2) {
        float y;
        float x;
        ViewParent parent;
        boolean z;
        FrameLayout frameLayoutJ = j();
        if (frameLayoutJ == null) {
            float y2 = view.getY();
            x = view.getX();
            parent = view.getParent();
            y = y2;
        } else {
            y = 0.0f;
            x = 0.0f;
            parent = frameLayoutJ;
        }
        while (true) {
            z = parent instanceof View;
            if (!z || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y += view3.getY();
            x += view3.getX();
            parent = parent.getParent();
        }
        if (z) {
            float fV = v(y);
            float fL = l(x);
            View view4 = (View) parent;
            float fH = h(view4.getHeight(), y);
            float fR = r(view4.getWidth(), x);
            if (fV < BitmapDescriptorFactory.HUE_RED) {
                this.g += Math.abs(fV);
            }
            if (fL < BitmapDescriptorFactory.HUE_RED) {
                this.f += Math.abs(fL);
            }
            if (fH > BitmapDescriptorFactory.HUE_RED) {
                this.g -= Math.abs(fH);
            }
            if (fR > BitmapDescriptorFactory.HUE_RED) {
                this.f -= Math.abs(fR);
            }
        }
    }

    private void d(Rect rect, View view) {
        float f;
        float f2;
        float f3 = y() ? this.e.d : this.e.c;
        this.i = f3;
        if (f3 != -1.0f) {
            this.j = f3;
            this.k = f3;
        } else {
            this.j = Math.round((y() ? this.e.g : this.e.e) / 2.0f);
            this.k = Math.round((y() ? this.e.h : this.e.f) / 2.0f);
        }
        if (y()) {
            String strG = g();
            this.j = Math.max(this.j, (this.c.h(strG) / 2.0f) + this.e.g());
            float fMax = Math.max(this.k, (this.c.f(strG) / 2.0f) + this.e.k());
            this.k = fMax;
            this.j = Math.max(this.j, fMax);
        }
        int iX = x();
        int iF = this.e.f();
        if (iF == 8388691 || iF == 8388693) {
            this.g = rect.bottom - iX;
        } else {
            this.g = rect.top + iX;
        }
        int iW = w();
        int iF2 = this.e.f();
        if (iF2 == 8388659 || iF2 == 8388691) {
            if (this.e.l == 0) {
                f = view.getLayoutDirection() == 0 ? (rect.left + this.j) - ((this.k * 2.0f) - iW) : (rect.right - this.j) + ((this.k * 2.0f) - iW);
            } else {
                f = view.getLayoutDirection() == 0 ? (rect.left - this.j) + iW : (rect.right + this.j) - iW;
            }
            this.f = f;
        } else {
            if (this.e.l == 0) {
                f2 = view.getLayoutDirection() == 0 ? (rect.right + this.j) - iW : (rect.left - this.j) + iW;
            } else {
                f2 = view.getLayoutDirection() == 0 ? (rect.right - this.j) + ((this.k * 2.0f) - iW) : (rect.left + this.j) - ((this.k * 2.0f) - iW);
            }
            this.f = f2;
        }
        if (this.e.E()) {
            b(view);
        } else {
            c(view, null);
        }
    }

    public static a e(Context context) {
        return new a(context, 0, o, n, null);
    }

    private void f(Canvas canvas) {
        String strG = g();
        if (strG != null) {
            Rect rect = new Rect();
            this.c.g().getTextBounds(strG, 0, strG.length(), rect);
            float fExactCenterY = this.g - rect.exactCenterY();
            canvas.drawText(strG, this.f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.c.g());
        }
    }

    private String g() {
        if (A()) {
            return t();
        }
        if (z()) {
            return p();
        }
        return null;
    }

    private float h(float f, float f2) {
        return ((this.g + this.k) - f) + f2;
    }

    private CharSequence k() {
        return this.e.p();
    }

    private float l(float f) {
        return (this.f - this.j) + f;
    }

    private String p() {
        if (this.h == -2 || o() <= this.h) {
            return NumberFormat.getInstance(this.e.x()).format(o());
        }
        Context context = this.a.get();
        return context == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : String.format(this.e.x(), context.getString(k.s), Integer.valueOf(this.h), "+");
    }

    private String q() {
        Context context;
        if (this.e.q() == 0 || (context = this.a.get()) == null) {
            return null;
        }
        return (this.h == -2 || o() <= this.h) ? context.getResources().getQuantityString(this.e.q(), o(), Integer.valueOf(o())) : context.getString(this.e.n(), Integer.valueOf(this.h));
    }

    private float r(float f, float f2) {
        return ((this.f + this.j) - f) + f2;
    }

    private String t() {
        String strS = s();
        int iM = m();
        if (iM == -2 || strS == null || strS.length() <= iM) {
            return strS;
        }
        Context context = this.a.get();
        if (context == null) {
            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        return String.format(context.getString(k.i), strS.substring(0, iM - 1), "…");
    }

    private CharSequence u() {
        CharSequence charSequenceO = this.e.o();
        return charSequenceO != null ? charSequenceO : s();
    }

    private float v(float f) {
        return (this.g - this.k) + f;
    }

    private int w() {
        int iR = y() ? this.e.r() : this.e.s();
        if (this.e.k == 1) {
            iR += y() ? this.e.j : this.e.i;
        }
        return iR + this.e.b();
    }

    private int x() {
        int iB = this.e.B();
        if (y()) {
            iB = this.e.A();
            Context context = this.a.get();
            if (context != null) {
                iB = j90.a.c(iB, iB - this.e.t(), j90.a.b(BitmapDescriptorFactory.HUE_RED, 1.0f, 0.3f, 1.0f, v90.c.e(context) - 1.0f));
            }
        }
        if (this.e.k == 0) {
            iB -= Math.round(this.k);
        }
        return iB + this.e.c();
    }

    private boolean y() {
        return A() || z();
    }

    public boolean A() {
        return this.e.D();
    }

    public void M(View view, FrameLayout frameLayout) {
        this.l = new WeakReference<>(view);
        this.m = new WeakReference<>(frameLayout);
        L(view);
        N();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (y()) {
            f(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.e.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public CharSequence i() {
        if (!isVisible()) {
            return null;
        }
        if (A()) {
            return u();
        }
        return z() ? q() : k();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public FrameLayout j() {
        WeakReference<FrameLayout> weakReference = this.m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int m() {
        return this.e.u();
    }

    public int n() {
        return this.e.v();
    }

    public int o() {
        if (this.e.C()) {
            return this.e.w();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public String s() {
        return this.e.y();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.e.H(i);
        B();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public boolean z() {
        return !this.e.D() && this.e.C();
    }
}
