package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.l1;
import androidx.core.view.o;
import androidx.core.view.r0;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;
import y4.j;
import y4.m;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final int[] L = {R.attr.colorPrimaryDark};
    static final int[] M = {R.attr.layout_gravity};
    static final boolean N = true;
    private static final boolean O = true;
    private static boolean Q = true;
    private CharSequence A;
    private Object B;
    private boolean C;
    private Drawable D;
    private Drawable E;
    private Drawable F;
    private Drawable G;
    private final ArrayList<View> H;
    private Rect I;
    private Matrix J;
    private final m K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f7647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f7651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.customview.widget.c f7652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.customview.widget.c f7653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f7654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f7655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7659n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7660o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7661p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f7662q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7663r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f7664s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<e> f7665t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f7666u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f7667v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f7668w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f7669x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f7670y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f7671z;

    class a implements m {
        a() {
        }

        @Override // y4.m
        public boolean a(View view, m.a aVar) {
            if (!DrawerLayout.this.A(view) || DrawerLayout.this.p(view) == 2) {
                return false;
            }
            DrawerLayout.this.d(view);
            return true;
        }
    }

    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).M(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    class c extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f7679a = new Rect();

        c() {
        }

        private void a(j jVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (DrawerLayout.y(childAt)) {
                    jVar.c(childAt);
                }
            }
        }

        private void b(j jVar, j jVar2) {
            Rect rect = this.f7679a;
            jVar2.l(rect);
            jVar.n0(rect);
            jVar.h1(jVar2.b0());
            jVar.M0(jVar2.B());
            jVar.q0(jVar2.q());
            jVar.u0(jVar2.u());
            jVar.z0(jVar2.P());
            jVar.C0(jVar2.S());
            jVar.j0(jVar2.K());
            jVar.V0(jVar2.Y());
            jVar.a(jVar2.i());
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewN = DrawerLayout.this.n();
            if (viewN == null) {
                return true;
            }
            CharSequence charSequenceQ = DrawerLayout.this.q(DrawerLayout.this.r(viewN));
            if (charSequenceQ == null) {
                return true;
            }
            text.add(charSequenceQ);
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            if (DrawerLayout.N) {
                super.onInitializeAccessibilityNodeInfo(view, jVar);
            } else {
                j jVarE0 = j.e0(jVar);
                super.onInitializeAccessibilityNodeInfo(view, jVarE0);
                jVar.X0(view);
                Object objF = r0.F(view);
                if (objF instanceof View) {
                    jVar.O0((View) objF);
                }
                b(jVar, jVarE0);
                jVarE0.g0();
                a(jVar, (ViewGroup) view);
            }
            jVar.q0("androidx.drawerlayout.widget.DrawerLayout");
            jVar.B0(false);
            jVar.C0(false);
            jVar.h0(j.a.f22209e);
            jVar.h0(j.a.f22210f);
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.N || DrawerLayout.y(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    static final class d extends androidx.core.view.a {
        d() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            if (DrawerLayout.y(view)) {
                return;
            }
            jVar.O0(null);
        }
    }

    public interface e {
        void a(View view);

        void b(View view);

        void c(int i6);

        void d(View view, float f6);
    }

    private class g extends androidx.customview.widget.c.AbstractC0098c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.customview.widget.c f7686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f7687c = new a();

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.o();
            }
        }

        g(int i6) {
            this.f7685a = i6;
        }

        private void n() {
            View viewL = DrawerLayout.this.l(this.f7685a == 3 ? 5 : 3);
            if (viewL != null) {
                DrawerLayout.this.d(viewL);
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public int a(View view, int i6, int i7) {
            if (DrawerLayout.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i6, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i6, width));
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public int b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public int d(View view) {
            if (DrawerLayout.this.B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public void f(int i6, int i7) {
            View viewL = (i6 & 1) == 1 ? DrawerLayout.this.l(3) : DrawerLayout.this.l(5);
            if (viewL == null || DrawerLayout.this.p(viewL) != 0) {
                return;
            }
            this.f7686b.b(viewL, i7);
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public boolean g(int i6) {
            return false;
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public void h(int i6, int i7) {
            DrawerLayout.this.postDelayed(this.f7687c, 160L);
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public void i(View view, int i6) {
            ((f) view.getLayoutParams()).f7683c = false;
            n();
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public void j(int i6) {
            DrawerLayout.this.R(i6, this.f7686b.v());
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public void k(View view, int i6, int i7, int i8, int i9) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.c(view, 3) ? i6 + width : DrawerLayout.this.getWidth() - i6) / width;
            DrawerLayout.this.O(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public void l(View view, float f6, float f7) {
            int i6;
            float fS = DrawerLayout.this.s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                i6 = (f6 > 0.0f || (f6 == 0.0f && fS > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f6 < 0.0f || (f6 == 0.0f && fS > 0.5f)) {
                    width2 -= width;
                }
                i6 = width2;
            }
            this.f7686b.O(i6, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.c.AbstractC0098c
        public boolean m(View view, int i6) {
            return DrawerLayout.this.B(view) && DrawerLayout.this.c(view, this.f7685a) && DrawerLayout.this.p(view) == 0;
        }

        void o() {
            View viewL;
            int width;
            int iX = this.f7686b.x();
            boolean z5 = this.f7685a == 3;
            if (z5) {
                viewL = DrawerLayout.this.l(3);
                width = (viewL != null ? -viewL.getWidth() : 0) + iX;
            } else {
                viewL = DrawerLayout.this.l(5);
                width = DrawerLayout.this.getWidth() - iX;
            }
            if (viewL != null) {
                if (((!z5 || viewL.getLeft() >= width) && (z5 || viewL.getLeft() <= width)) || DrawerLayout.this.p(viewL) != 0) {
                    return;
                }
                f fVar = (f) viewL.getLayoutParams();
                this.f7686b.Q(viewL, width, viewL.getTop());
                fVar.f7683c = true;
                DrawerLayout.this.invalidate();
                n();
                DrawerLayout.this.b();
            }
        }

        public void p() {
            DrawerLayout.this.removeCallbacks(this.f7687c);
        }

        public void q(androidx.customview.widget.c cVar) {
            this.f7686b = cVar;
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m5.a.drawerLayoutStyle);
    }

    private boolean D(float f6, float f7, View view) {
        if (this.I == null) {
            this.I = new Rect();
        }
        view.getHitRect(this.I);
        return this.I.contains((int) f6, (int) f7);
    }

    private void E(Drawable drawable, int i6) {
        if (drawable == null || !n4.a.h(drawable)) {
            return;
        }
        n4.a.m(drawable, i6);
    }

    private Drawable J() {
        int iZ = r0.z(this);
        if (iZ == 0) {
            Drawable drawable = this.D;
            if (drawable != null) {
                E(drawable, iZ);
                return this.D;
            }
        } else {
            Drawable drawable2 = this.E;
            if (drawable2 != null) {
                E(drawable2, iZ);
                return this.E;
            }
        }
        return this.F;
    }

    private Drawable K() {
        int iZ = r0.z(this);
        if (iZ == 0) {
            Drawable drawable = this.E;
            if (drawable != null) {
                E(drawable, iZ);
                return this.E;
            }
        } else {
            Drawable drawable2 = this.D;
            if (drawable2 != null) {
                E(drawable2, iZ);
                return this.D;
            }
        }
        return this.G;
    }

    private void L() {
        if (O) {
            return;
        }
        this.f7669x = J();
        this.f7670y = K();
    }

    private void P(View view) {
        j.a aVar = j.a.f22229y;
        r0.h0(view, aVar.b());
        if (!A(view) || p(view) == 2) {
            return;
        }
        r0.j0(view, aVar, null, this.K);
    }

    private void Q(View view, boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((z5 || B(childAt)) && !(z5 && childAt == view)) {
                r0.v0(childAt, 4);
            } else {
                r0.v0(childAt, 1);
            }
        }
    }

    private boolean k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventT = t(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventT);
            motionEventT.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    private MotionEvent t(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.J == null) {
                this.J = new Matrix();
            }
            matrix.invert(this.J);
            motionEventObtain.transform(this.J);
        }
        return motionEventObtain;
    }

    static String u(int i6) {
        if ((i6 & 3) == 3) {
            return "LEFT";
        }
        return (i6 & 5) == 5 ? "RIGHT" : Integer.toHexString(i6);
    }

    private static boolean v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean w() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((f) getChildAt(i6).getLayoutParams()).f7683c) {
                return true;
            }
        }
        return false;
    }

    private boolean x() {
        return n() != null;
    }

    static boolean y(View view) {
        return (r0.x(view) == 4 || r0.x(view) == 2) ? false : true;
    }

    public boolean A(View view) {
        if (B(view)) {
            return (((f) view.getLayoutParams()).f7684d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean B(View view) {
        int iB = o.b(((f) view.getLayoutParams()).f7681a, r0.z(view));
        return ((iB & 3) == 0 && (iB & 5) == 0) ? false : true;
    }

    public boolean C(View view) {
        if (B(view)) {
            return ((f) view.getLayoutParams()).f7682b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void F(View view, float f6) {
        float fS = s(view);
        float width = view.getWidth();
        int i6 = ((int) (width * f6)) - ((int) (fS * width));
        if (!c(view, 3)) {
            i6 = -i6;
        }
        view.offsetLeftAndRight(i6);
        O(view, f6);
    }

    public void G(View view) {
        H(view, true);
    }

    public void H(View view, boolean z5) {
        if (!B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f7658m) {
            fVar.f7682b = 1.0f;
            fVar.f7684d = 1;
            Q(view, true);
            P(view);
        } else if (z5) {
            fVar.f7684d |= 2;
            if (c(view, 3)) {
                this.f7652g.Q(view, 0, view.getTop());
            } else {
                this.f7653h.Q(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            F(view, 1.0f);
            R(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void I(e eVar) {
        List<e> list;
        if (eVar == null || (list = this.f7665t) == null) {
            return;
        }
        list.remove(eVar);
    }

    public void M(Object obj, boolean z5) {
        this.B = obj;
        this.C = z5;
        setWillNotDraw(!z5 && getBackground() == null);
        requestLayout();
    }

    public void N(int i6, int i7) {
        View viewL;
        int iB = o.b(i7, r0.z(this));
        if (i7 == 3) {
            this.f7659n = i6;
        } else if (i7 == 5) {
            this.f7660o = i6;
        } else if (i7 == 8388611) {
            this.f7661p = i6;
        } else if (i7 == 8388613) {
            this.f7662q = i6;
        }
        if (i6 != 0) {
            (iB == 3 ? this.f7652g : this.f7653h).a();
        }
        if (i6 != 1) {
            if (i6 == 2 && (viewL = l(iB)) != null) {
                G(viewL);
                return;
            }
            return;
        }
        View viewL2 = l(iB);
        if (viewL2 != null) {
            d(viewL2);
        }
    }

    void O(View view, float f6) {
        f fVar = (f) view.getLayoutParams();
        if (f6 == fVar.f7682b) {
            return;
        }
        fVar.f7682b = f6;
        j(view, f6);
    }

    void R(int i6, View view) {
        int i7;
        int iA = this.f7652g.A();
        int iA2 = this.f7653h.A();
        if (iA == 1 || iA2 == 1) {
            i7 = 1;
        } else {
            i7 = 2;
            if (iA != 2 && iA2 != 2) {
                i7 = 0;
            }
        }
        if (view != null && i6 == 0) {
            float f6 = ((f) view.getLayoutParams()).f7682b;
            if (f6 == 0.0f) {
                h(view);
            } else if (f6 == 1.0f) {
                i(view);
            }
        }
        if (i7 != this.f7656k) {
            this.f7656k = i7;
            List<e> list = this.f7665t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f7665t.get(size).c(i7);
                }
            }
        }
    }

    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f7665t == null) {
            this.f7665t = new ArrayList();
        }
        this.f7665t.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i6, int i7) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!B(childAt)) {
                this.H.add(childAt);
            } else if (A(childAt)) {
                childAt.addFocusables(arrayList, i6, i7);
                z5 = true;
            }
        }
        if (!z5) {
            int size = this.H.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = this.H.get(i9);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i6, i7);
                }
            }
        }
        this.H.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (m() != null || B(view)) {
            r0.v0(view, 4);
        } else {
            r0.v0(view, 1);
        }
        if (N) {
            return;
        }
        r0.n0(view, this.f7646a);
    }

    void b() {
        if (this.f7663r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            getChildAt(i6).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f7663r = true;
    }

    boolean c(View view, int i6) {
        return (r(view) & i6) == i6;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            fMax = Math.max(fMax, ((f) getChildAt(i6).getLayoutParams()).f7682b);
        }
        this.f7650e = fMax;
        boolean zM = this.f7652g.m(true);
        boolean zM2 = this.f7653h.m(true);
        if (zM || zM2) {
            r0.e0(this);
        }
    }

    public void d(View view) {
        e(view, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f7650e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt = getChildAt(i6);
            if (D(x5, y5, childAt) && !z(childAt) && k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        int height = getHeight();
        boolean z5 = z(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i6 = 0;
        if (z5) {
            int childCount = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt != view && childAt.getVisibility() == 0 && v(childAt) && B(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i7) {
                            i7 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i7, 0, width, getHeight());
            i6 = i7;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j6);
        canvas.restoreToCount(iSave);
        float f6 = this.f7650e;
        if (f6 > 0.0f && z5) {
            int i9 = this.f7649d;
            this.f7651f.setColor((i9 & 16777215) | (((int) ((((-16777216) & i9) >>> 24) * f6)) << 24));
            canvas.drawRect(i6, 0.0f, width, getHeight(), this.f7651f);
            return zDrawChild;
        }
        if (this.f7669x != null && c(view, 3)) {
            int intrinsicWidth = this.f7669x.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f7652g.x(), 1.0f));
            this.f7669x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f7669x.setAlpha((int) (fMax * 255.0f));
            this.f7669x.draw(canvas);
            return zDrawChild;
        }
        if (this.f7670y != null && c(view, 5)) {
            int intrinsicWidth2 = this.f7670y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f7653h.x(), 1.0f));
            this.f7670y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f7670y.setAlpha((int) (fMax2 * 255.0f));
            this.f7670y.draw(canvas);
        }
        return zDrawChild;
    }

    public void e(View view, boolean z5) {
        if (!B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f7658m) {
            fVar.f7682b = 0.0f;
            fVar.f7684d = 0;
        } else if (z5) {
            fVar.f7684d |= 4;
            if (c(view, 3)) {
                this.f7652g.Q(view, -view.getWidth(), view.getTop());
            } else {
                this.f7653h.Q(view, getWidth(), view.getTop());
            }
        } else {
            F(view, 0.0f);
            R(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void f() {
        g(false);
    }

    void g(boolean z5) {
        int childCount = getChildCount();
        boolean zQ = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVar = (f) childAt.getLayoutParams();
            if (B(childAt) && (!z5 || fVar.f7683c)) {
                zQ |= c(childAt, 3) ? this.f7652g.Q(childAt, -childAt.getWidth(), childAt.getTop()) : this.f7653h.Q(childAt, getWidth(), childAt.getTop());
                fVar.f7683c = false;
            }
        }
        this.f7654i.p();
        this.f7655j.p();
        if (zQ) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (O) {
            return this.f7647b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f7668w;
    }

    void h(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f7684d & 1) == 1) {
            fVar.f7684d = 0;
            List<e> list = this.f7665t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f7665t.get(size).b(view);
                }
            }
            Q(view, false);
            P(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void i(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f7684d & 1) == 0) {
            fVar.f7684d = 1;
            List<e> list = this.f7665t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f7665t.get(size).a(view);
                }
            }
            Q(view, true);
            P(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void j(View view, float f6) {
        List<e> list = this.f7665t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f7665t.get(size).d(view, f6);
            }
        }
    }

    View l(int i6) {
        int iB = o.b(i6, r0.z(this)) & 7;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((r(childAt) & 7) == iB) {
                return childAt;
            }
        }
        return null;
    }

    View m() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((((f) childAt.getLayoutParams()).f7684d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    View n() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (B(childAt) && C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int o(int i6) {
        int iZ = r0.z(this);
        if (i6 == 3) {
            int i7 = this.f7659n;
            if (i7 != 3) {
                return i7;
            }
            int i8 = iZ == 0 ? this.f7661p : this.f7662q;
            if (i8 != 3) {
                return i8;
            }
            return 0;
        }
        if (i6 == 5) {
            int i9 = this.f7660o;
            if (i9 != 3) {
                return i9;
            }
            int i10 = iZ == 0 ? this.f7662q : this.f7661p;
            if (i10 != 3) {
                return i10;
            }
            return 0;
        }
        if (i6 == 8388611) {
            int i11 = this.f7661p;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iZ == 0 ? this.f7659n : this.f7660o;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i6 != 8388613) {
            return 0;
        }
        int i13 = this.f7662q;
        if (i13 != 3) {
            return i13;
        }
        int i14 = iZ == 0 ? this.f7660o : this.f7659n;
        if (i14 != 3) {
            return i14;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7658m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f7658m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.C || this.f7668w == null) {
            return;
        }
        Object obj = this.B;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f7668w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f7668w.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        boolean zP = this.f7652g.P(motionEvent) | this.f7653h.P(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                g(true);
                this.f7663r = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    g(true);
                    this.f7663r = false;
                }
            } else if (this.f7652g.d(3)) {
                this.f7654i.p();
                this.f7655j.p();
            }
            z5 = false;
        } else {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f7666u = x5;
            this.f7667v = y5;
            z5 = this.f7650e > 0.0f && (viewT = this.f7652g.t((int) x5, (int) y5)) != null && z(viewT);
            this.f7663r = false;
        }
        return zP || z5 || w() || this.f7663r;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 != 4 || !x()) {
            return super.onKeyDown(i6, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            return super.onKeyUp(i6, keyEvent);
        }
        View viewN = n();
        if (viewN != null && p(viewN) == 0) {
            f();
        }
        return viewN != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        WindowInsets rootWindowInsets;
        float f6;
        int i10;
        boolean z6 = true;
        this.f7657l = true;
        int i11 = i8 - i6;
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z(childAt)) {
                    int i13 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i13, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i13, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f7 = measuredWidth;
                        i10 = (-measuredWidth) + ((int) (fVar.f7682b * f7));
                        f6 = (measuredWidth + i10) / f7;
                    } else {
                        float f8 = measuredWidth;
                        int i14 = i11 - ((int) (fVar.f7682b * f8));
                        f6 = (i11 - i14) / f8;
                        i10 = i14;
                    }
                    boolean z7 = f6 != fVar.f7682b ? z6 : false;
                    int i15 = fVar.f7681a & 112;
                    if (i15 == 16) {
                        int i16 = i9 - i7;
                        int i17 = (i16 - measuredHeight) / 2;
                        int i18 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i17 < i18) {
                            i17 = i18;
                        } else {
                            int i19 = i17 + measuredHeight;
                            int i20 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i19 > i16 - i20) {
                                i17 = (i16 - i20) - measuredHeight;
                            }
                        }
                        childAt.layout(i10, i17, measuredWidth + i10, measuredHeight + i17);
                    } else if (i15 != 80) {
                        int i21 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i10, i21, measuredWidth + i10, measuredHeight + i21);
                    } else {
                        int i22 = i9 - i7;
                        childAt.layout(i10, (i22 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i10, i22 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z7) {
                        O(childAt, f6);
                    }
                    int i23 = fVar.f7682b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i23) {
                        childAt.setVisibility(i23);
                    }
                }
            }
            i12++;
            z6 = true;
        }
        if (Q && (rootWindowInsets = getRootWindowInsets()) != null) {
            m4.e eVarJ = l1.F(rootWindowInsets).j();
            androidx.customview.widget.c cVar = this.f7652g;
            cVar.L(Math.max(cVar.w(), eVarJ.f18721a));
            androidx.customview.widget.c cVar2 = this.f7653h;
            cVar2.L(Math.max(cVar2.w(), eVarJ.f18723c));
        }
        this.f7657l = false;
        this.f7658m = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z5 = this.B != null && r0.w(this);
        int iZ = r0.z(this);
        int childCount = getChildCount();
        boolean z6 = false;
        boolean z7 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z5) {
                    int iB = o.b(fVar.f7681a, iZ);
                    if (r0.w(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.B;
                        if (iB == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iB == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.B;
                        if (iB == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iB == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else {
                    if (!B(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i8 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (O) {
                        float fU = r0.u(childAt);
                        float f6 = this.f7647b;
                        if (fU != f6) {
                            r0.u0(childAt, f6);
                        }
                    }
                    int iR = r(childAt) & 7;
                    boolean z8 = iR == 3;
                    if ((z8 && z6) || (!z8 && z7)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + u(iR) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z8) {
                        z6 = true;
                    } else {
                        z7 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i6, this.f7648c + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i7, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewL;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        int i6 = savedState.f7672c;
        if (i6 != 0 && (viewL = l(i6)) != null) {
            G(viewL);
        }
        int i7 = savedState.f7673d;
        if (i7 != 3) {
            N(i7, 3);
        }
        int i8 = savedState.f7674e;
        if (i8 != 3) {
            N(i8, 5);
        }
        int i9 = savedState.f7675f;
        if (i9 != 3) {
            N(i9, 8388611);
        }
        int i10 = savedState.f7676g;
        if (i10 != 3) {
            N(i10, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        L();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            f fVar = (f) getChildAt(i6).getLayoutParams();
            int i7 = fVar.f7684d;
            boolean z5 = i7 == 1;
            boolean z6 = i7 == 2;
            if (z5 || z6) {
                savedState.f7672c = fVar.f7681a;
                break;
            }
        }
        savedState.f7673d = this.f7659n;
        savedState.f7674e = this.f7660o;
        savedState.f7675f = this.f7661p;
        savedState.f7676g = this.f7662q;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        View viewM;
        this.f7652g.F(motionEvent);
        this.f7653h.F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f7666u = x5;
            this.f7667v = y5;
            this.f7663r = false;
        } else if (action == 1) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            View viewT = this.f7652g.t((int) x6, (int) y6);
            if (viewT != null && z(viewT)) {
                float f6 = x6 - this.f7666u;
                float f7 = y6 - this.f7667v;
                int iZ = this.f7652g.z();
                z5 = (f6 * f6) + (f7 * f7) >= ((float) (iZ * iZ)) || (viewM = m()) == null || p(viewM) == 2;
            }
            g(z5);
        } else if (action == 3) {
            g(true);
            this.f7663r = false;
        }
        return true;
    }

    public int p(View view) {
        if (B(view)) {
            return o(((f) view.getLayoutParams()).f7681a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public CharSequence q(int i6) {
        int iB = o.b(i6, r0.z(this));
        if (iB == 3) {
            return this.f7671z;
        }
        if (iB == 5) {
            return this.A;
        }
        return null;
    }

    int r(View view) {
        return o.b(((f) view.getLayoutParams()).f7681a, r0.z(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (z5) {
            g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f7657l) {
            return;
        }
        super.requestLayout();
    }

    float s(View view) {
        return ((f) view.getLayoutParams()).f7682b;
    }

    public void setDrawerElevation(float f6) {
        this.f7647b = f6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (B(childAt)) {
                r0.u0(childAt, this.f7647b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f7664s;
        if (eVar2 != null) {
            I(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f7664s = eVar;
    }

    public void setDrawerLockMode(int i6) {
        N(i6, 3);
        N(i6, 5);
    }

    public void setScrimColor(int i6) {
        this.f7649d = i6;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f7668w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i6) {
        this.f7668w = new ColorDrawable(i6);
        invalidate();
    }

    boolean z(View view) {
        return ((f) view.getLayoutParams()).f7681a == 0;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7646a = new d();
        this.f7649d = -1728053248;
        this.f7651f = new Paint();
        this.f7658m = true;
        this.f7659n = 3;
        this.f7660o = 3;
        this.f7661p = 3;
        this.f7662q = 3;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.K = new a();
        setDescendantFocusability(262144);
        float f6 = getResources().getDisplayMetrics().density;
        this.f7648c = (int) ((64.0f * f6) + 0.5f);
        float f7 = f6 * 400.0f;
        g gVar = new g(3);
        this.f7654i = gVar;
        g gVar2 = new g(5);
        this.f7655j = gVar2;
        androidx.customview.widget.c cVarN = androidx.customview.widget.c.n(this, 1.0f, gVar);
        this.f7652g = cVarN;
        cVarN.M(1);
        cVarN.N(f7);
        gVar.q(cVarN);
        androidx.customview.widget.c cVarN2 = androidx.customview.widget.c.n(this, 1.0f, gVar2);
        this.f7653h = cVarN2;
        cVarN2.M(2);
        cVarN2.N(f7);
        gVar2.q(cVarN2);
        setFocusableInTouchMode(true);
        r0.v0(this, 1);
        r0.n0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (r0.w(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(L);
            try {
                this.f7668w = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, m5.c.DrawerLayout, i6, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(m5.c.DrawerLayout_elevation)) {
                this.f7647b = typedArrayObtainStyledAttributes2.getDimension(m5.c.DrawerLayout_elevation, 0.0f);
            } else {
                this.f7647b = getResources().getDimension(m5.b.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.H = new ArrayList<>();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i6) {
        this.f7668w = i6 != 0 ? androidx.core.content.a.getDrawable(getContext(), i6) : null;
        invalidate();
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7684d;

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7681a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.M);
            this.f7681a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public f(int i6, int i7) {
            super(i6, i7);
            this.f7681a = 0;
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f7681a = 0;
            this.f7681a = fVar.f7681a;
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7681a = 0;
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7681a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7674e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7675f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f7676g;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7672c = 0;
            this.f7672c = parcel.readInt();
            this.f7673d = parcel.readInt();
            this.f7674e = parcel.readInt();
            this.f7675f = parcel.readInt();
            this.f7676g = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f7672c);
            parcel.writeInt(this.f7673d);
            parcel.writeInt(this.f7674e);
            parcel.writeInt(this.f7675f);
            parcel.writeInt(this.f7676g);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f7672c = 0;
        }
    }
}
