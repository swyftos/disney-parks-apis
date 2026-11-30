package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import qa0.m;
import x4.j;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class CarouselLayoutManager extends RecyclerView.q implements ua0.a, RecyclerView.b0.b {
    int a;
    int b;
    int c;
    private boolean d;
    private final c e;
    private com.google.android.material.carousel.c f;
    private f g;
    private e h;
    private int i;
    private Map<Integer, e> j;
    private com.google.android.material.carousel.b k;
    private final View.OnLayoutChangeListener l;
    private int m;
    private int n;
    private int o;

    class a extends p {
        a(Context context) {
            super(context);
        }

        public int calculateDxToMakeVisible(View view, int i) {
            if (CarouselLayoutManager.this.g == null || !CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.u(carouselLayoutManager.getPosition(view));
        }

        public int calculateDyToMakeVisible(View view, int i) {
            if (CarouselLayoutManager.this.g == null || CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.u(carouselLayoutManager.getPosition(view));
        }

        public PointF computeScrollVectorForPosition(int i) {
            return CarouselLayoutManager.this.computeScrollVectorForPosition(i);
        }
    }

    private static final class b {
        final View a;
        final float b;
        final float c;
        final d d;

        b(View view, float f, float f2, d dVar) {
            this.a = view;
            this.b = f;
            this.c = f2;
            this.d = dVar;
        }
    }

    private static class c extends RecyclerView.p {
        private final Paint a;
        private List<e.c> b;

        c() {
            Paint paint = new Paint();
            this.a = paint;
            this.b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        void a(List<e.c> list) {
            this.b = Collections.unmodifiableList(list);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
            super.onDrawOver(canvas, recyclerView, c0Var);
            this.a.setStrokeWidth(recyclerView.getResources().getDimension(qa0.e.m3_carousel_debug_keyline_width));
            for (e.c cVar : this.b) {
                this.a.setColor(m4.d.c(-65281, -16776961, cVar.c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).f()) {
                    canvas.drawLine(cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).K(), cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).G(), this.a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).H(), cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).I(), cVar.b, this.a);
                }
            }
        }
    }

    private static class d {
        final e.c a;
        final e.c b;

        d(e.c cVar, e.c cVar2) {
            j.a(cVar.a <= cVar2.a);
            this.a = cVar;
            this.b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new h());
    }

    private int A() {
        int i;
        int i2;
        if (getChildCount() <= 0) {
            return 0;
        }
        RecyclerView.r layoutParams = getChildAt(0).getLayoutParams();
        if (this.k.a == 0) {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i + i2;
    }

    private e B(f fVar) {
        return P() ? fVar.h() : fVar.l();
    }

    private e C(int i) {
        e eVar;
        Map<Integer, e> map = this.j;
        return (map == null || (eVar = map.get(Integer.valueOf(r4.a.c(i, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.g.g() : eVar;
    }

    private int D() {
        if (getClipToPadding()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingTop() : getPaddingLeft();
    }

    private float E(float f, d dVar) {
        e.c cVar = dVar.a;
        float f2 = cVar.d;
        e.c cVar2 = dVar.b;
        return ra0.a.b(f2, cVar2.d, cVar.b, cVar2.b, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G() {
        return this.k.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int H() {
        return this.k.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int I() {
        return this.k.h();
    }

    private int J() {
        return this.k.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int K() {
        return this.k.j();
    }

    private int L() {
        if (getClipToPadding()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingBottom() : getPaddingRight();
    }

    private int M(int i, e eVar) {
        return (int) (P() ? ((y() - eVar.i().a) - (i * eVar.g())) - (eVar.g() / 2.0f) : ((i * eVar.g()) - eVar.b().a) + (eVar.g() / 2.0f));
    }

    private int N(int i, e eVar) {
        int i2 = Integer.MAX_VALUE;
        for (e.c cVar : eVar.f()) {
            float fG = (i * eVar.g()) + (eVar.g() / 2.0f);
            int iY = (P() ? (int) ((y() - cVar.a) - fG) : (int) (fG - cVar.a)) - this.a;
            if (Math.abs(i2) > Math.abs(iY)) {
                i2 = iY;
            }
        }
        return i2;
    }

    private static d O(List<e.c> list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            e.c cVar = list.get(i5);
            float f6 = z ? cVar.b : cVar.a;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f4) {
                i3 = i5;
                f4 = fAbs;
            }
            if (f6 <= f5) {
                i2 = i5;
                f5 = f6;
            }
            if (f6 > f3) {
                i4 = i5;
                f3 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new d(list.get(i), list.get(i3));
    }

    private boolean Q(float f, d dVar) {
        float fN = n(f, E(f, dVar) / 2.0f);
        if (P()) {
            return fN < BitmapDescriptorFactory.HUE_RED;
        }
        return fN > ((float) y());
    }

    private boolean R(float f, d dVar) {
        float fM = m(f, E(f, dVar) / 2.0f);
        if (P()) {
            return fM > ((float) y());
        }
        return fM < BitmapDescriptorFactory.HUE_RED;
    }

    private void S() {
        if (this.d && Log.isLoggable("CarouselLayoutManager", 3)) {
            LogInstrumentation.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                LogInstrumentation.d("CarouselLayoutManager", "item position " + getPosition(childAt) + ", center:" + z(childAt) + ", child index:" + i);
            }
            LogInstrumentation.d("CarouselLayoutManager", "==============");
        }
    }

    private b T(RecyclerView.x xVar, float f, int i) {
        View viewP = xVar.p(i);
        measureChildWithMargins(viewP, 0, 0);
        float fM = m(f, this.h.g() / 2.0f);
        d dVarO = O(this.h.h(), fM, false);
        return new b(viewP, fM, r(fM, dVarO), dVarO);
    }

    private float U(View view, float f, float f2, Rect rect) {
        float fM = m(f, f2);
        d dVarO = O(this.h.h(), fM, false);
        float fR = r(fM, dVarO);
        super.getDecoratedBoundsWithMargins(view, rect);
        c0(view, fM, dVarO);
        this.k.m(view, rect, f2, fR);
        return fR;
    }

    private void V(RecyclerView.x xVar) {
        View viewP = xVar.p(0);
        measureChildWithMargins(viewP, 0, 0);
        e eVarG = this.f.g(this, viewP);
        if (P()) {
            eVarG = e.p(eVarG, y());
        }
        this.g = f.f(this, eVarG, A(), D(), L(), this.f.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        this.g = null;
        requestLayout();
    }

    private void X(RecyclerView.x xVar) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float fZ = z(childAt);
            if (!R(fZ, O(this.h.h(), fZ, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, xVar);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float fZ2 = z(childAt2);
            if (!Q(fZ2, O(this.h.h(), fZ2, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, xVar);
            }
        }
    }

    private void Y(RecyclerView recyclerView, int i) {
        if (f()) {
            recyclerView.scrollBy(i, 0);
        } else {
            recyclerView.scrollBy(0, i);
        }
    }

    private void a0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.Carousel);
            Z(typedArrayObtainStyledAttributes.getInt(m.Carousel_carousel_alignment, 0));
            setOrientation(typedArrayObtainStyledAttributes.getInt(f9.d.RecyclerView_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c0(View view, float f, d dVar) {
        if (view instanceof g) {
            e.c cVar = dVar.a;
            float f2 = cVar.c;
            e.c cVar2 = dVar.b;
            float fB = ra0.a.b(f2, cVar2.c, cVar.a, cVar2.a, f);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFE = this.k.e(height, width, ra0.a.b(BitmapDescriptorFactory.HUE_RED, height / 2.0f, BitmapDescriptorFactory.HUE_RED, 1.0f, fB), ra0.a.b(BitmapDescriptorFactory.HUE_RED, width / 2.0f, BitmapDescriptorFactory.HUE_RED, 1.0f, fB));
            float fR = r(f, dVar);
            RectF rectF = new RectF(fR - (rectFE.width() / 2.0f), fR - (rectFE.height() / 2.0f), fR + (rectFE.width() / 2.0f), (rectFE.height() / 2.0f) + fR);
            RectF rectF2 = new RectF(H(), K(), I(), G());
            if (this.f.e() == com.google.android.material.carousel.c.a.CONTAINED) {
                this.k.a(rectFE, rectF, rectF2);
            }
            this.k.l(rectFE, rectF, rectF2);
            ((g) view).a(rectFE);
        }
    }

    private int convertFocusDirectionToLayoutDirection(int i) {
        int orientation = getOrientation();
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 17) {
            if (orientation == 0) {
                return P() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i == 33) {
            return orientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            if (orientation == 0) {
                return P() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i == 130) {
            return orientation == 1 ? 1 : Integer.MIN_VALUE;
        }
        LogInstrumentation.d("CarouselLayoutManager", "Unknown focus request:" + i);
        return Integer.MIN_VALUE;
    }

    private void d0(f fVar) {
        int i = this.c;
        int i2 = this.b;
        if (i <= i2) {
            this.h = B(fVar);
        } else {
            this.h = fVar.j(this.a, i2, i);
        }
        this.e.a(this.h.h());
    }

    public static /* synthetic */ void e(final CarouselLayoutManager carouselLayoutManager, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        carouselLayoutManager.getClass();
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        view.post(new Runnable() { // from class: ua0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.W();
            }
        });
    }

    private void e0() {
        int itemCount = getItemCount();
        int i = this.m;
        if (itemCount == i || this.g == null) {
            return;
        }
        if (this.f.h(this, i)) {
            W();
        }
        this.m = itemCount;
    }

    private void f0() {
        if (!this.d || getChildCount() < 1) {
            return;
        }
        int i = 0;
        while (i < getChildCount() - 1) {
            int position = getPosition(getChildAt(i));
            int i2 = i + 1;
            int position2 = getPosition(getChildAt(i2));
            if (position > position2) {
                S();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i + "] had adapter position [" + position + "] and child at index [" + i2 + "] had adapter position [" + position2 + "].");
            }
            i = i2;
        }
    }

    private View getChildClosestToEnd() {
        return getChildAt(P() ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStart() {
        return getChildAt(P() ? getChildCount() - 1 : 0);
    }

    private void l(View view, int i, b bVar) {
        float fG = this.h.g() / 2.0f;
        addView(view, i);
        measureChildWithMargins(view, 0, 0);
        float f = bVar.c;
        this.k.k(view, (int) (f - fG), (int) (f + fG));
        c0(view, bVar.b, bVar.d);
    }

    private float m(float f, float f2) {
        return P() ? f - f2 : f + f2;
    }

    private float n(float f, float f2) {
        return P() ? f + f2 : f - f2;
    }

    private void o(RecyclerView.x xVar, int i, int i2) {
        if (i < 0 || i >= getItemCount()) {
            return;
        }
        b bVarT = T(xVar, s(i), i);
        l(bVarT.a, i2, bVarT);
    }

    private void p(RecyclerView.x xVar, RecyclerView.c0 c0Var, int i) {
        float fS = s(i);
        while (i < c0Var.b()) {
            float fM = m(fS, this.h.g() / 2.0f);
            d dVarO = O(this.h.h(), fM, false);
            float fR = r(fM, dVarO);
            if (Q(fR, dVarO)) {
                return;
            }
            fS = m(fS, this.h.g());
            if (!R(fR, dVarO)) {
                View viewP = xVar.p(i);
                l(viewP, -1, new b(viewP, fM, fR, dVarO));
            }
            i++;
        }
    }

    private void q(RecyclerView.x xVar, int i) {
        float fS = s(i);
        while (i >= 0) {
            float fM = m(fS, this.h.g() / 2.0f);
            d dVarO = O(this.h.h(), fM, false);
            float fR = r(fM, dVarO);
            if (R(fR, dVarO)) {
                return;
            }
            fS = n(fS, this.h.g());
            if (!Q(fR, dVarO)) {
                View viewP = xVar.p(i);
                l(viewP, 0, new b(viewP, fM, fR, dVarO));
            }
            i--;
        }
    }

    private float r(float f, d dVar) {
        e.c cVar = dVar.a;
        float f2 = cVar.b;
        e.c cVar2 = dVar.b;
        float fB = ra0.a.b(f2, cVar2.b, cVar.a, cVar2.a, f);
        if (dVar.b != this.h.d() && dVar.a != this.h.k()) {
            return fB;
        }
        e.c cVar3 = dVar.b;
        return fB + ((f - cVar3.a) * (1.0f - cVar3.c));
    }

    private float s(int i) {
        return m(J() - this.a, this.h.g() * i);
    }

    private int scrollBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        if (this.g == null) {
            V(xVar);
        }
        if (getItemCount() <= B(this.g).n()) {
            return 0;
        }
        int iV = v(i, this.a, this.b, this.c);
        this.a += iV;
        d0(this.g);
        float fG = this.h.g() / 2.0f;
        float fS = s(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        float f = P() ? this.h.i().b : this.h.b().b;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            float fAbs = Math.abs(f - U(childAt, fS, fG, rect));
            if (childAt != null && fAbs < f2) {
                this.n = getPosition(childAt);
                f2 = fAbs;
            }
            fS = m(fS, this.h.g());
        }
        x(xVar, c0Var);
        return iV;
    }

    private int t(RecyclerView.c0 c0Var, f fVar) {
        boolean zP = P();
        e eVarL = zP ? fVar.l() : fVar.h();
        e.c cVarB = zP ? eVarL.b() : eVarL.i();
        int iB = (int) (((((c0Var.b() - 1) * eVarL.g()) * (zP ? -1.0f : 1.0f)) - (cVarB.a - J())) + (((zP ? -1 : 1) * cVarB.d) / 2.0f));
        return zP ? Math.min(0, iB) : Math.max(0, iB);
    }

    private static int v(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        if (i5 < i3) {
            return i3 - i2;
        }
        return i5 > i4 ? i4 - i2 : i;
    }

    private int w(f fVar) {
        boolean zP = P();
        e eVarH = zP ? fVar.h() : fVar.l();
        return (int) (J() - n((zP ? eVarH.i() : eVarH.b()).a, eVarH.g() / 2.0f));
    }

    private void x(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        X(xVar);
        if (getChildCount() == 0) {
            q(xVar, this.i - 1);
            p(xVar, c0Var, this.i);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            q(xVar, position - 1);
            p(xVar, c0Var, position2 + 1);
        }
        f0();
    }

    private int y() {
        return f() ? b() : a();
    }

    private float z(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return f() ? rect.centerX() : rect.centerY();
    }

    int F(int i, e eVar) {
        return M(i, eVar) - this.a;
    }

    boolean P() {
        return f() && getLayoutDirection() == 1;
    }

    public void Z(int i) {
        this.o = i;
        W();
    }

    @Override // ua0.a
    public int a() {
        return getHeight();
    }

    @Override // ua0.a
    public int b() {
        return getWidth();
    }

    public void b0(com.google.android.material.carousel.c cVar) {
        this.f = cVar;
        W();
    }

    @Override // ua0.a
    public int c() {
        return this.o;
    }

    public boolean canScrollHorizontally() {
        return f();
    }

    public boolean canScrollVertically() {
        return !f();
    }

    public int computeHorizontalScrollExtent(RecyclerView.c0 c0Var) {
        if (getChildCount() == 0 || this.g == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.g.g().g() / computeHorizontalScrollRange(c0Var)));
    }

    public int computeHorizontalScrollOffset(RecyclerView.c0 c0Var) {
        return this.a;
    }

    public int computeHorizontalScrollRange(RecyclerView.c0 c0Var) {
        return this.c - this.b;
    }

    public PointF computeScrollVectorForPosition(int i) {
        if (this.g == null) {
            return null;
        }
        int iF = F(i, C(i));
        return f() ? new PointF(iF, BitmapDescriptorFactory.HUE_RED) : new PointF(BitmapDescriptorFactory.HUE_RED, iF);
    }

    public int computeVerticalScrollExtent(RecyclerView.c0 c0Var) {
        if (getChildCount() == 0 || this.g == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.g.g().g() / computeVerticalScrollRange(c0Var)));
    }

    public int computeVerticalScrollOffset(RecyclerView.c0 c0Var) {
        return this.a;
    }

    public int computeVerticalScrollRange(RecyclerView.c0 c0Var) {
        return this.c - this.b;
    }

    @Override // ua0.a
    public boolean f() {
        return this.k.a == 0;
    }

    public RecyclerView.r generateDefaultLayoutParams() {
        return new RecyclerView.r(-2, -2);
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (f()) {
            fCenterY = rect.centerX();
        }
        float fE = E(fCenterY, O(this.h.h(), fCenterY, true));
        boolean zF = f();
        float fHeight = BitmapDescriptorFactory.HUE_RED;
        float fWidth = zF ? (rect.width() - fE) / 2.0f : 0.0f;
        if (!f()) {
            fHeight = (rect.height() - fE) / 2.0f;
        }
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public int getOrientation() {
        return this.k.a;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public void measureChildWithMargins(View view, int i, int i2) {
        if (!(view instanceof g)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.r layoutParams = view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i3 = i + rect.left + rect.right;
        int i4 = i2 + rect.top + rect.bottom;
        f fVar = this.g;
        float fG = (fVar == null || this.k.a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : fVar.g().g();
        f fVar2 = this.g;
        view.measure(RecyclerView.q.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, (int) fG, canScrollHorizontally()), RecyclerView.q.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, (int) ((fVar2 == null || this.k.a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : fVar2.g().g()), canScrollVertically()));
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f.f(recyclerView.getContext());
        W();
        recyclerView.addOnLayoutChangeListener(this.l);
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.x xVar) {
        super.onDetachedFromWindow(recyclerView, xVar);
        recyclerView.removeOnLayoutChangeListener(this.l);
    }

    public View onFocusSearchFailed(View view, int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        int iConvertFocusDirectionToLayoutDirection;
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            o(xVar, getPosition(getChildAt(0)) - 1, 0);
            return getChildClosestToStart();
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        o(xVar, getPosition(getChildAt(getChildCount() - 1)) + 1, -1);
        return getChildClosestToEnd();
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        e0();
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        super.onItemsChanged(recyclerView);
        e0();
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        e0();
    }

    public void onLayoutChildren(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (c0Var.b() <= 0 || y() <= BitmapDescriptorFactory.HUE_RED) {
            removeAndRecycleAllViews(xVar);
            this.i = 0;
            return;
        }
        boolean zP = P();
        f fVar = this.g;
        boolean z = fVar == null;
        if (z || fVar.g().a() != y()) {
            V(xVar);
        }
        int iW = w(this.g);
        int iT = t(c0Var, this.g);
        this.b = zP ? iT : iW;
        if (zP) {
            iT = iW;
        }
        this.c = iT;
        if (z) {
            this.a = iW;
            this.j = this.g.i(getItemCount(), this.b, this.c, P());
            int i = this.n;
            if (i != -1) {
                this.a = M(i, C(i));
            }
        }
        int i2 = this.a;
        this.a = i2 + v(0, i2, this.b, this.c);
        this.i = r4.a.c(this.i, 0, c0Var.b());
        d0(this.g);
        detachAndScrapAttachedViews(xVar);
        x(xVar, c0Var);
        this.m = getItemCount();
    }

    public void onLayoutCompleted(RecyclerView.c0 c0Var) {
        super.onLayoutCompleted(c0Var);
        if (getChildCount() == 0) {
            this.i = 0;
        } else {
            this.i = getPosition(getChildAt(0));
        }
        f0();
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iN;
        if (this.g == null || (iN = N(getPosition(view), C(getPosition(view)))) == 0) {
            return false;
        }
        Y(recyclerView, N(getPosition(view), this.g.j(this.a + v(iN, this.a, this.b, this.c), this.b, this.c)));
        return true;
    }

    public int scrollHorizontallyBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (canScrollHorizontally()) {
            return scrollBy(i, xVar, c0Var);
        }
        return 0;
    }

    public void scrollToPosition(int i) {
        this.n = i;
        if (this.g == null) {
            return;
        }
        this.a = M(i, C(i));
        this.i = r4.a.c(i, 0, Math.max(0, getItemCount() - 1));
        d0(this.g);
        requestLayout();
    }

    public int scrollVerticallyBy(int i, RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        if (canScrollVertically()) {
            return scrollBy(i, xVar, c0Var);
        }
        return 0;
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        assertNotInLayoutOrScroll((String) null);
        com.google.android.material.carousel.b bVar = this.k;
        if (bVar == null || i != bVar.a) {
            this.k = com.google.android.material.carousel.b.c(this, i);
            W();
        }
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.c0 c0Var, int i) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i);
        startSmoothScroll(aVar);
    }

    int u(int i) {
        return (int) (this.a - M(i, C(i)));
    }

    public CarouselLayoutManager(com.google.android.material.carousel.c cVar) {
        this(cVar, 0);
    }

    public CarouselLayoutManager(com.google.android.material.carousel.c cVar, int i) {
        this.d = false;
        this.e = new c();
        this.i = 0;
        this.l = new View.OnLayoutChangeListener() { // from class: ua0.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CarouselLayoutManager.e(this.a, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        this.n = -1;
        this.o = 0;
        b0(cVar);
        setOrientation(i);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.d = false;
        this.e = new c();
        this.i = 0;
        this.l = new View.OnLayoutChangeListener() { // from class: ua0.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                CarouselLayoutManager.e(this.a, view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        };
        this.n = -1;
        this.o = 0;
        b0(new h());
        a0(context, attributeSet);
    }
}
