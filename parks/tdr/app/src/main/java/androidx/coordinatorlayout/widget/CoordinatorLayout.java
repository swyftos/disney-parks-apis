package androidx.coordinatorlayout.widget;

import Ta.C1309s;
import Ta.D;
import Ta.E;
import Ta.F;
import Ta.G;
import Ta.Q;
import Ta.f0;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.R$attr;
import androidx.coordinatorlayout.R$style;
import androidx.coordinatorlayout.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CoordinatorLayout extends ViewGroup implements D, E {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f8302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Class<?>[] f8303v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final ThreadLocal<Map<String, Constructor<c>>> f8304w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Comparator<View> f8305x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final p062m0.e<Rect> f8306y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<View> f8307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a<View> f8308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<View> f8309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<View> f8310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f8311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f8312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f8313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f8316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f8317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f8318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f8319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f0 f8321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f8322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f8323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f8324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private G f8325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final F f8326t;

    class a implements G {
        a() {
        }

        @Override // Ta.G
        public f0 a(View view, f0 f0Var) {
            return CoordinatorLayout.this.Y(f0Var);
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i5, int i6) {
            if (i6 == 0) {
                return z(coordinatorLayout, v4, view, view2, i5);
            }
            return false;
        }

        public void C(CoordinatorLayout coordinatorLayout, V v4, View view, int i5) {
            if (i5 == 0) {
                B(coordinatorLayout, v4, view);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v4) {
            return d(coordinatorLayout, v4) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v4, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, V v4) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, V v4) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, V v4, View view) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v4, View view) {
            return false;
        }

        public boolean k(CoordinatorLayout coordinatorLayout, V v4, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, V v4, int i5) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v4, int i5, int i6, int i7, int i8) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, V v4, View view, float f5, float f6, boolean z4) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, V v4, View view, float f5, float f6) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, V v4, View view, int i5, int i6, int[] iArr, int i7) {
            if (i7 == 0) {
                p(coordinatorLayout, v4, view, i5, i6, iArr);
            }
        }

        @Deprecated
        public void s(CoordinatorLayout coordinatorLayout, V v4, View view, int i5, int i6, int i7, int i8, int i9) {
            if (i9 == 0) {
                r(coordinatorLayout, v4, view, i5, i6, i7, i8);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, V v4, View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
            iArr[0] = iArr[0] + i7;
            iArr[1] = iArr[1] + i8;
            s(coordinatorLayout, v4, view, i5, i6, i7, i8, i9);
        }

        public void v(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i5, int i6) {
            if (i6 == 0) {
                u(coordinatorLayout, v4, view, view2, i5);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, V v4, Rect rect, boolean z4) {
            return false;
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, V v4) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean z(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i5) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public void j() {
        }

        public void g(f fVar) {
        }

        @Deprecated
        public void B(CoordinatorLayout coordinatorLayout, V v4, View view) {
        }

        public f0 f(CoordinatorLayout coordinatorLayout, V v4, f0 f0Var) {
            return f0Var;
        }

        public void i(CoordinatorLayout coordinatorLayout, V v4, View view) {
        }

        public void x(CoordinatorLayout coordinatorLayout, V v4, Parcelable parcelable) {
        }

        @Deprecated
        public void u(CoordinatorLayout coordinatorLayout, V v4, View view, View view2, int i5) {
        }

        @Deprecated
        public void p(CoordinatorLayout coordinatorLayout, V v4, View view, int i5, int i6, int[] iArr) {
        }

        @Deprecated
        public void r(CoordinatorLayout coordinatorLayout, V v4, View view, int i5, int i6, int i7, int i8) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f8324r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.J(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f8324r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.J(0);
            return true;
        }
    }

    static class i implements Comparator<View> {
        i() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fI = Q.I(view);
            float fI2 = Q.I(view2);
            if (fI > fI2) {
                return -1;
            }
            return fI < fI2 ? 1 : 0;
        }
    }

    static {
        Package r5 = CoordinatorLayout.class.getPackage();
        f8302u = r5 != null ? r5.getName() : null;
        f8305x = new i();
        f8303v = new Class[]{Context.class, AttributeSet.class};
        f8304w = new ThreadLocal<>();
        f8306y = new p062m0.g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.coordinatorLayoutStyle);
    }

    private void B(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i5) : i5));
        }
        Comparator<View> comparator = f8305x;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean C(View view) {
        return this.f8308b.j(view);
    }

    private void E(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f8321o != null && Q.v(this) && !Q.v(view)) {
            rectA.left += this.f8321o.i();
            rectA.top += this.f8321o.k();
            rectA.right -= this.f8321o.j();
            rectA.bottom -= this.f8321o.h();
        }
        Rect rectA2 = a();
        C1309s.a(U(fVar.f8331c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i5);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        Q(rectA);
        Q(rectA2);
    }

    private void F(View view, View view2, int i5) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            v(view2, rectA);
            w(view, i5, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            Q(rectA);
            Q(rectA2);
        }
    }

    private void G(View view, int i5, int i6) {
        int i7;
        f fVar = (f) view.getLayoutParams();
        int iB = C1309s.b(V(fVar.f8331c), i6);
        int i8 = iB & 7;
        int i9 = iB & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 == 1) {
            i5 = width - i5;
        }
        int iY = y(i5) - measuredWidth;
        if (i8 == 1) {
            iY += measuredWidth / 2;
        } else if (i8 == 5) {
            iY += measuredWidth;
        }
        if (i9 != 16) {
            i7 = i9 != 80 ? 0 : measuredHeight;
        } else {
            i7 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(iY, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i7, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void H(View view, Rect rect, int i5) {
        boolean z4;
        boolean z5;
        int width;
        int i6;
        int i7;
        int i8;
        int height;
        int i9;
        int i10;
        int i11;
        if (Q.P(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (cVarF == null || !cVarF.b(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            Q(rectA2);
            if (rectA.isEmpty()) {
                Q(rectA);
                return;
            }
            int iB = C1309s.b(fVar.f8336h, i5);
            boolean z6 = true;
            if ((iB & 48) != 48 || (i10 = (rectA.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f8338j) >= (i11 = rect.top)) {
                z4 = false;
            } else {
                X(view, i11 - i10);
                z4 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f8338j) < (i9 = rect.bottom)) {
                X(view, height - i9);
                z4 = true;
            }
            if (!z4) {
                X(view, 0);
            }
            if ((iB & 3) != 3 || (i7 = (rectA.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f8337i) >= (i8 = rect.left)) {
                z5 = false;
            } else {
                W(view, i8 - i7);
                z5 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f8337i) >= (i6 = rect.right)) {
                z6 = z5;
            } else {
                W(view, width - i6);
            }
            if (!z6) {
                W(view, 0);
            }
            Q(rectA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c M(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f8302u;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = f8304w;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f8303v);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e5) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e5);
        }
    }

    private boolean N(MotionEvent motionEvent, int i5) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f8309c;
        B(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zK = false;
        boolean z4 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = list.get(i6);
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            if (!(zK || z4) || actionMasked == 0) {
                if (!zK && cVarF != null) {
                    if (i5 == 0) {
                        zK = cVarF.k(this, view, motionEvent);
                    } else if (i5 == 1) {
                        zK = cVarF.D(this, view, motionEvent);
                    }
                    if (zK) {
                        this.f8317k = view;
                    }
                }
                boolean zC = fVar.c();
                boolean zI = fVar.i(this, view);
                z4 = zI && !zC;
                if (zI && !z4) {
                    break;
                }
            } else if (cVarF != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i5 == 0) {
                    cVarF.k(this, view, motionEventObtain);
                } else if (i5 == 1) {
                    cVarF.D(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zK;
    }

    private void O() {
        this.f8307a.clear();
        this.f8308b.c();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            f fVarA = A(childAt);
            fVarA.d(this, childAt);
            this.f8308b.b(childAt);
            for (int i6 = 0; i6 < childCount; i6++) {
                if (i6 != i5) {
                    View childAt2 = getChildAt(i6);
                    if (fVarA.b(this, childAt, childAt2)) {
                        if (!this.f8308b.d(childAt2)) {
                            this.f8308b.b(childAt2);
                        }
                        this.f8308b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f8307a.addAll(this.f8308b.i());
        Collections.reverse(this.f8307a);
    }

    private static void Q(Rect rect) {
        rect.setEmpty();
        f8306y.a(rect);
    }

    private void S(boolean z4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (cVarF != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z4) {
                    cVarF.k(this, childAt, motionEventObtain);
                } else {
                    cVarF.D(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            ((f) getChildAt(i6).getLayoutParams()).m();
        }
        this.f8317k = null;
        this.f8314h = false;
    }

    private static int T(int i5) {
        if (i5 == 0) {
            return 17;
        }
        return i5;
    }

    private static int U(int i5) {
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        return (i5 & 112) == 0 ? i5 | 48 : i5;
    }

    private static int V(int i5) {
        if (i5 == 0) {
            return 8388661;
        }
        return i5;
    }

    private void W(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        int i6 = fVar.f8337i;
        if (i6 != i5) {
            Q.U(view, i5 - i6);
            fVar.f8337i = i5;
        }
    }

    private void X(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        int i6 = fVar.f8338j;
        if (i6 != i5) {
            Q.V(view, i5 - i6);
            fVar.f8338j = i5;
        }
    }

    private void Z() {
        if (!Q.v(this)) {
            Q.y0(this, null);
            return;
        }
        if (this.f8325s == null) {
            this.f8325s = new a();
        }
        Q.y0(this, this.f8325s);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect rectB = f8306y.b();
        return rectB == null ? new Rect() : rectB;
    }

    private static int d(int i5, int i6, int i7) {
        if (i5 < i6) {
            return i6;
        }
        return i5 > i7 ? i7 : i5;
    }

    private void e(f fVar, Rect rect, int i5, int i6) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i5) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i6) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i5 + iMax, i6 + iMax2);
    }

    private f0 f(f0 f0Var) {
        c cVarF;
        if (f0Var.n()) {
            return f0Var;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (Q.v(childAt) && (cVarF = ((f) childAt.getLayoutParams()).f()) != null) {
                f0Var = cVarF.f(this, childAt, f0Var);
                if (f0Var.n()) {
                    return f0Var;
                }
            }
        }
        return f0Var;
    }

    private void x(View view, int i5, Rect rect, Rect rect2, f fVar, int i6, int i7) {
        int iWidth;
        int iHeight;
        int iB = C1309s.b(T(fVar.f8331c), i5);
        int iB2 = C1309s.b(U(fVar.f8332d), i5);
        int i8 = iB & 7;
        int i9 = iB & 112;
        int i10 = iB2 & 7;
        int i11 = iB2 & 112;
        if (i10 != 1) {
            iWidth = i10 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i11 != 16) {
            iHeight = i11 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i8 == 1) {
            iWidth -= i6 / 2;
        } else if (i8 != 5) {
            iWidth -= i6;
        }
        if (i9 == 16) {
            iHeight -= i7 / 2;
        } else if (i9 != 80) {
            iHeight -= i7;
        }
        rect2.set(iWidth, iHeight, i6 + iWidth, i7 + iHeight);
    }

    private int y(int i5) {
        int[] iArr = this.f8316j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i5);
            return 0;
        }
        if (i5 >= 0 && i5 < iArr.length) {
            return iArr[i5];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i5 + " out of range for " + this);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    f A(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f8330b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.o(behavior);
                fVar.f8330b = true;
                return fVar;
            }
            d dVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                dVar = (d) superclass.getAnnotation(d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    fVar.o(dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception e5) {
                    Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e5);
                }
            }
            fVar.f8330b = true;
        }
        return fVar;
    }

    public boolean D(View view, int i5, int i6) {
        Rect rectA = a();
        v(view, rectA);
        try {
            return rectA.contains(i5, i6);
        } finally {
            Q(rectA);
        }
    }

    void I(View view, int i5) {
        c cVarF;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f8339k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            v(fVar.f8339k, rectA);
            s(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            x(view, i5, rectA, rectA3, fVar, measuredWidth, measuredHeight);
            boolean z4 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            e(fVar, rectA3, measuredWidth, measuredHeight);
            int i6 = rectA3.left - rectA2.left;
            int i7 = rectA3.top - rectA2.top;
            if (i6 != 0) {
                Q.U(view, i6);
            }
            if (i7 != 0) {
                Q.V(view, i7);
            }
            if (z4 && (cVarF = fVar.f()) != null) {
                cVarF.h(this, view, fVar.f8339k);
            }
            Q(rectA);
            Q(rectA2);
            Q(rectA3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    final void J(int i5) {
        int i6;
        c cVarF;
        boolean zH;
        int iY = Q.y(this);
        int size = this.f8307a.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        for (int i7 = 0; i7 < size; i7++) {
            View view = this.f8307a.get(i7);
            f fVar = (f) view.getLayoutParams();
            if (i5 != 0 || view.getVisibility() != 8) {
                for (int i8 = 0; i8 < i7; i8++) {
                    if (fVar.f8340l == this.f8307a.get(i8)) {
                        I(view, iY);
                    }
                }
                s(view, true, rectA2);
                if (fVar.f8335g != 0 && !rectA2.isEmpty()) {
                    int iB = C1309s.b(fVar.f8335g, iY);
                    int i9 = iB & 112;
                    if (i9 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i9 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i10 = iB & 7;
                    if (i10 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i10 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar.f8336h != 0 && view.getVisibility() == 0) {
                    H(view, rectA, iY);
                }
                if (i5 != 2) {
                    z(view, rectA3);
                    if (!rectA3.equals(rectA2)) {
                        P(view, rectA2);
                        for (i6 = i7 + 1; i6 < size; i6++) {
                            View view2 = this.f8307a.get(i6);
                            f fVar2 = (f) view2.getLayoutParams();
                            cVarF = fVar2.f();
                            if (cVarF == null && cVarF.e(this, view2, view)) {
                                if (i5 == 0 && fVar2.g()) {
                                    fVar2.k();
                                } else {
                                    if (i5 != 2) {
                                        zH = cVarF.h(this, view2, view);
                                    } else {
                                        cVarF.i(this, view2, view);
                                        zH = true;
                                    }
                                    if (i5 == 1) {
                                        fVar2.p(zH);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i6 < size) {
                        View view3 = this.f8307a.get(i6);
                        f fVar3 = (f) view3.getLayoutParams();
                        cVarF = fVar3.f();
                        if (cVarF == null) {
                        }
                    }
                }
            }
        }
        Q(rectA);
        Q(rectA2);
        Q(rectA3);
    }

    public void K(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f8339k;
        if (view2 != null) {
            F(view, view2, i5);
            return;
        }
        int i6 = fVar.f8333e;
        if (i6 >= 0) {
            G(view, i6, i5);
        } else {
            E(view, i5);
        }
    }

    public void L(View view, int i5, int i6, int i7, int i8) {
        measureChildWithMargins(view, i5, i6, i7, i8);
    }

    void P(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void R() {
        if (this.f8315i && this.f8319m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f8319m);
        }
        this.f8320n = false;
    }

    final f0 Y(f0 f0Var) {
        if (p062m0.c.a(this.f8321o, f0Var)) {
            return f0Var;
        }
        this.f8321o = f0Var;
        boolean z4 = false;
        boolean z5 = f0Var != null && f0Var.k() > 0;
        this.f8322p = z5;
        if (!z5 && getBackground() == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        f0 f0VarF = f(f0Var);
        requestLayout();
        return f0VarF;
    }

    void b() {
        if (this.f8315i) {
            if (this.f8319m == null) {
                this.f8319m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f8319m);
        }
        this.f8320n = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j5) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f8329a;
        if (cVar != null) {
            float fD = cVar.d(this, view);
            if (fD > 0.0f) {
                if (this.f8311e == null) {
                    this.f8311e = new Paint();
                }
                this.f8311e.setColor(fVar.f8329a.c(this, view));
                this.f8311e.setAlpha(d(Math.round(fD * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f8311e);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8323q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void g(View view) {
        List listG = this.f8308b.g(view);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (int i5 = 0; i5 < listG.size(); i5++) {
            View view2 = (View) listG.get(i5);
            c cVarF = ((f) view2.getLayoutParams()).f();
            if (cVarF != null) {
                cVarF.h(this, view2, view);
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        O();
        return Collections.unmodifiableList(this.f8307a);
    }

    public final f0 getLastWindowInsets() {
        return this.f8321o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f8326t.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f8323q;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // Ta.D
    public void i(View view, View view2, int i5, int i6) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i7;
        int i8;
        this.f8326t.c(view, view2, i5, i6);
        this.f8318l = view2;
        int childCount = getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = this.getChildAt(i9);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i6) && (cVarF = fVar.f()) != null) {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i7 = i5;
                i8 = i6;
                cVarF.v(coordinatorLayout, childAt, view3, view4, i7, i8);
            } else {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i7 = i5;
                i8 = i6;
            }
            i9++;
            this = coordinatorLayout;
            view = view3;
            view2 = view4;
            i5 = i7;
            i6 = i8;
        }
    }

    @Override // Ta.D
    public void j(View view, int i5) {
        this.f8326t.e(view, i5);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i5)) {
                c cVarF = fVar.f();
                if (cVarF != null) {
                    cVarF.C(this, childAt, view, i5);
                }
                fVar.l(i5);
                fVar.k();
            }
        }
        this.f8318l = null;
    }

    @Override // Ta.D
    public void k(View view, int i5, int i6, int[] iArr, int i7) {
        c cVarF;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i7) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f8312f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.q(this, childAt, view, i5, i6, iArr2, i7);
                    int[] iArr3 = this.f8312f;
                    iMax = i5 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f8312f;
                    iMax2 = i6 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z4) {
            J(1);
        }
    }

    void l() {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            if (C(getChildAt(i5))) {
                z4 = true;
                break;
            }
        }
        if (z4 != this.f8320n) {
            if (z4) {
                b();
            } else {
                R();
            }
        }
    }

    @Override // Ta.E
    public void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        c cVarF;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i9) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f8312f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.t(this, childAt, view, i5, i6, i7, i8, i9, iArr2);
                    int[] iArr3 = this.f8312f;
                    iMax = i7 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f8312f;
                    iMax2 = i8 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z4) {
            J(1);
        }
    }

    @Override // Ta.D
    public void n(View view, int i5, int i6, int i7, int i8, int i9) {
        m(view, i5, i6, i7, i8, 0, this.f8313g);
    }

    @Override // Ta.D
    public boolean o(View view, View view2, int i5, int i6) {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVarF = fVar.f();
                if (cVarF != null) {
                    boolean zA = cVarF.A(this, childAt, view, view2, i5, i6);
                    z4 |= zA;
                    fVar.r(i6, zA);
                } else {
                    fVar.r(i6, false);
                }
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        S(false);
        if (this.f8320n) {
            if (this.f8319m == null) {
                this.f8319m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f8319m);
        }
        if (this.f8321o == null && Q.v(this)) {
            Q.h0(this);
        }
        this.f8315i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        S(false);
        if (this.f8320n && this.f8319m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f8319m);
        }
        View view = this.f8318l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f8315i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f8322p || this.f8323q == null) {
            return;
        }
        f0 f0Var = this.f8321o;
        int iK = f0Var != null ? f0Var.k() : 0;
        if (iK > 0) {
            this.f8323q.setBounds(0, 0, getWidth(), iK);
            this.f8323q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            S(true);
        }
        boolean zN = N(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zN;
        }
        S(true);
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        c cVarF;
        int iY = Q.y(this);
        int size = this.f8307a.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = this.f8307a.get(i9);
            if (view.getVisibility() != 8 && ((cVarF = ((f) view.getLayoutParams()).f()) == null || !cVarF.l(this, view, iY))) {
                K(view, iY);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVarF;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        View view;
        int i17;
        int i18;
        boolean zM;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.O();
        coordinatorLayout.l();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iY = Q.y(coordinatorLayout);
        boolean z4 = iY == 1;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        int i19 = paddingLeft + paddingRight;
        int i20 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z5 = coordinatorLayout.f8321o != null && Q.v(coordinatorLayout);
        int size3 = coordinatorLayout.f8307a.size();
        int i21 = 0;
        int iCombineMeasuredStates = 0;
        while (i21 < size3) {
            View view2 = coordinatorLayout.f8307a.get(i21);
            int i22 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i12 = size3;
                i8 = i21;
                i17 = paddingRight;
                i13 = iY;
                suggestedMinimumWidth = i22;
                i10 = paddingLeft;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i23 = fVar.f8333e;
                if (i23 < 0 || mode == 0) {
                    i7 = suggestedMinimumHeight;
                } else {
                    int iY2 = coordinatorLayout.y(i23);
                    int iB = C1309s.b(V(fVar.f8331c), iY) & 7;
                    i7 = suggestedMinimumHeight;
                    if ((iB != 3 || z4) && !(iB == 5 && z4)) {
                        if ((iB == 5 && !z4) || (iB == 3 && z4)) {
                            iMax = Math.max(0, iY2 - paddingLeft);
                        }
                        if (z5 || Q.v(view2)) {
                            iMakeMeasureSpec = i5;
                            iMakeMeasureSpec2 = i6;
                        } else {
                            int i24 = coordinatorLayout.f8321o.i() + coordinatorLayout.f8321o.j();
                            int iK = coordinatorLayout.f8321o.k() + coordinatorLayout.f8321o.h();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - i24, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iK, mode2);
                        }
                        cVarF = fVar.f();
                        if (cVarF != null) {
                            i12 = size3;
                            int i25 = iMakeMeasureSpec;
                            view = view2;
                            i10 = paddingLeft;
                            i11 = i22;
                            i13 = iY;
                            i14 = i7;
                            i17 = paddingRight;
                            i18 = iCombineMeasuredStates;
                            int i26 = iMakeMeasureSpec2;
                            zM = cVarF.m(this, view, i25, i9, i26, 0);
                            i16 = i25;
                            i15 = i26;
                            if (zM) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i11, i19 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                            int iMax2 = Math.max(i14, i20 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            i10 = paddingLeft;
                            i11 = i22;
                            i12 = size3;
                            i13 = iY;
                            i14 = i7;
                            i15 = iMakeMeasureSpec2;
                            i16 = iMakeMeasureSpec;
                            view = view2;
                            i17 = paddingRight;
                            i18 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.L(view3, i16, i9, i15, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i11, i19 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i14, i20 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iY2);
                    }
                    int i27 = i21;
                    i9 = iMax;
                    i8 = i27;
                    if (z5) {
                        iMakeMeasureSpec = i5;
                        iMakeMeasureSpec2 = i6;
                    } else {
                        iMakeMeasureSpec = i5;
                        iMakeMeasureSpec2 = i6;
                    }
                    cVarF = fVar.f();
                    if (cVarF != null) {
                        i12 = size3;
                        int i28 = iMakeMeasureSpec;
                        view = view2;
                        i10 = paddingLeft;
                        i11 = i22;
                        i13 = iY;
                        i14 = i7;
                        i17 = paddingRight;
                        i18 = iCombineMeasuredStates;
                        int i29 = iMakeMeasureSpec2;
                        zM = cVarF.m(this, view, i28, i9, i29, 0);
                        i16 = i28;
                        i15 = i29;
                        if (zM) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i11, i19 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax4 = Math.max(i14, i20 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        i10 = paddingLeft;
                        i11 = i22;
                        i12 = size3;
                        i13 = iY;
                        i14 = i7;
                        i15 = iMakeMeasureSpec2;
                        i16 = iMakeMeasureSpec;
                        view = view2;
                        i17 = paddingRight;
                        i18 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.L(view4, i16, i9, i15, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i11, i19 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax5 = Math.max(i14, i20 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i8 = i21;
                i9 = 0;
                if (z5) {
                    iMakeMeasureSpec = i5;
                    iMakeMeasureSpec2 = i6;
                } else {
                    iMakeMeasureSpec = i5;
                    iMakeMeasureSpec2 = i6;
                }
                cVarF = fVar.f();
                if (cVarF != null) {
                    i12 = size3;
                    int i210 = iMakeMeasureSpec;
                    view = view2;
                    i10 = paddingLeft;
                    i11 = i22;
                    i13 = iY;
                    i14 = i7;
                    i17 = paddingRight;
                    i18 = iCombineMeasuredStates;
                    int i211 = iMakeMeasureSpec2;
                    zM = cVarF.m(this, view, i210, i9, i211, 0);
                    i16 = i210;
                    i15 = i211;
                    if (zM) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i11, i19 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax6 = Math.max(i14, i20 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    i10 = paddingLeft;
                    i11 = i22;
                    i12 = size3;
                    i13 = iY;
                    i14 = i7;
                    i15 = iMakeMeasureSpec2;
                    i16 = iMakeMeasureSpec;
                    view = view2;
                    i17 = paddingRight;
                    i18 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.L(view5, i16, i9, i15, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i11, i19 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax7 = Math.max(i14, i20 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i21 = i8 + 1;
            paddingLeft = i10;
            paddingRight = i17;
            size3 = i12;
            iY = i13;
        }
        int i30 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i5, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i6, i30 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f7;
        float f8;
        boolean z5;
        int childCount = getChildCount();
        int i5 = 0;
        boolean zN = false;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f7 = f5;
                f8 = f6;
                z5 = z4;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f7 = f5;
                    f8 = f6;
                    z5 = z4;
                    zN |= cVarF.n(coordinatorLayout, childAt, view2, f7, f8, z5);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f7 = f5;
                    f8 = f6;
                    z5 = z4;
                }
            }
            i5++;
            this = coordinatorLayout;
            view = view2;
            f5 = f7;
            f6 = f8;
            z4 = z5;
        }
        CoordinatorLayout coordinatorLayout2 = this;
        if (zN) {
            coordinatorLayout2.J(1);
        }
        return zN;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f7;
        float f8;
        int childCount = getChildCount();
        int i5 = 0;
        boolean zO = false;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f7 = f5;
                f8 = f6;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f7 = f5;
                    f8 = f6;
                    zO |= cVarF.o(coordinatorLayout, childAt, view2, f7, f8);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f7 = f5;
                    f8 = f6;
                }
            }
            i5++;
            this = coordinatorLayout;
            view = view2;
            f5 = f7;
            f6 = f8;
        }
        return zO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        k(view, i5, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        n(view, i5, i6, i7, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        i(view, view2, i5, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        SparseArray<Parcelable> sparseArray = hVar.f8348c;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            c cVarF = A(childAt).f();
            if (id != -1 && cVarF != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVarF.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableY;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (id != -1 && cVarF != null && (parcelableY = cVarF.y(this, childAt)) != null) {
                sparseArray.append(id, parcelableY);
            }
        }
        hVar.f8348c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        return o(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        j(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zN;
        boolean zD;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8317k == null) {
            zN = N(motionEvent, 1);
            if (!zN) {
                zD = false;
            }
            motionEventObtain = null;
            if (this.f8317k == null) {
                zD |= super.onTouchEvent(motionEvent);
            } else if (zN) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zD;
            }
            S(false);
            return zD;
        }
        zN = false;
        c cVarF = ((f) this.f8317k.getLayoutParams()).f();
        if (cVarF != null) {
            zD = cVarF.D(this, this.f8317k, motionEvent);
        } else {
            zD = false;
        }
        motionEventObtain = null;
        if (this.f8317k == null) {
            zD |= super.onTouchEvent(motionEvent);
        } else if (zN) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        S(false);
        return zD;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        c cVarF = ((f) view.getLayoutParams()).f();
        if (cVarF == null || !cVarF.w(this, view, rect, z4)) {
            return super.requestChildRectangleOnScreen(view, rect, z4);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        super.requestDisallowInterceptTouchEvent(z4);
        if (!z4 || this.f8314h) {
            return;
        }
        S(false);
        this.f8314h = true;
    }

    void s(View view, boolean z4, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z4) {
            v(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z4) {
        super.setFitsSystemWindows(z4);
        Z();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f8324r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f8323q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f8323q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f8323q.setState(getDrawableState());
                }
                p017d0.a.g(this.f8323q, Q.y(this));
                this.f8323q.setVisible(getVisibility() == 0, false);
                this.f8323q.setCallback(this);
            }
            Q.b0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i5) {
        setStatusBarBackground(new ColorDrawable(i5));
    }

    public void setStatusBarBackgroundResource(int i5) {
        setStatusBarBackground(i5 != 0 ? androidx.core.content.a.e(getContext(), i5) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z4 = i5 == 0;
        Drawable drawable = this.f8323q;
        if (drawable == null || drawable.isVisible() == z4) {
            return;
        }
        this.f8323q.setVisible(z4, false);
    }

    public List<View> t(View view) {
        List<View> listH = this.f8308b.h(view);
        this.f8310d.clear();
        if (listH != null) {
            this.f8310d.addAll(listH);
        }
        return this.f8310d;
    }

    public List<View> u(View view) {
        List listG = this.f8308b.g(view);
        this.f8310d.clear();
        if (listG != null) {
            this.f8310d.addAll(listG);
        }
        return this.f8310d;
    }

    void v(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8323q;
    }

    void w(View view, int i5, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        x(view, i5, rect, rect2, fVar, measuredWidth, measuredHeight);
        e(fVar, rect2, measuredWidth, measuredHeight);
    }

    void z(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i5) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i5);
        this.f8307a = new ArrayList();
        this.f8308b = new androidx.coordinatorlayout.widget.a<>();
        this.f8309c = new ArrayList();
        this.f8310d = new ArrayList();
        this.f8312f = new int[2];
        this.f8313g = new int[2];
        this.f8326t = new F(this);
        TypedArray typedArrayObtainStyledAttributes = i5 == 0 ? context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, 0, R$style.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout, i5, 0);
        if (i5 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, R$styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, 0, R$style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, R$styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, i5, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f8316j = resources.getIntArray(resourceId);
            float f5 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f8316j.length;
            for (int i6 = 0; i6 < length; i6++) {
                int[] iArr = coordinatorLayout.f8316j;
                iArr[i6] = (int) (iArr[i6] * f5);
            }
        }
        coordinatorLayout.f8323q = typedArrayObtainStyledAttributes.getDrawable(R$styleable.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        coordinatorLayout.Z();
        super.setOnHierarchyChangeListener(coordinatorLayout.new e());
        if (Q.w(coordinatorLayout) == 0) {
            Q.v0(coordinatorLayout, 1);
        }
    }

    protected static class h extends p095t0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SparseArray<Parcelable> f8348c;

        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i5) {
                return new h[i5];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i5 = parcel.readInt();
            int[] iArr = new int[i5];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f8348c = new SparseArray<>(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                this.f8348c.append(iArr[i6], parcelableArray[i6]);
            }
        }

        @Override // p095t0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            SparseArray<Parcelable> sparseArray = this.f8348c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i6 = 0; i6 < size; i6++) {
                iArr[i6] = this.f8348c.keyAt(i6);
                parcelableArr[i6] = this.f8348c.valueAt(i6);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i5);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f8329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8335g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f8336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f8337i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8338j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f8339k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f8340l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f8341m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f8342n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f8343o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f8344p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f8345q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f8346r;

        public f(int i5, int i6) {
            super(i5, i6);
            this.f8330b = false;
            this.f8331c = 0;
            this.f8332d = 0;
            this.f8333e = -1;
            this.f8334f = -1;
            this.f8335g = 0;
            this.f8336h = 0;
            this.f8345q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f8334f);
            this.f8339k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f8340l = null;
                    this.f8339k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f8334f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f8340l = null;
                this.f8339k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f8340l = null;
                    this.f8339k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f8340l = viewFindViewById;
        }

        private boolean s(View view, int i5) {
            int iB = C1309s.b(((f) view.getLayoutParams()).f8335g, i5);
            return iB != 0 && (C1309s.b(this.f8336h, i5) & iB) == iB;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f8339k.getId() != this.f8334f) {
                return false;
            }
            View view2 = this.f8339k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f8340l = null;
                    this.f8339k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f8340l = view2;
            return true;
        }

        boolean a() {
            return this.f8339k == null && this.f8334f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f8340l || s(view2, Q.y(coordinatorLayout))) {
                return true;
            }
            c cVar = this.f8329a;
            return cVar != null && cVar.e(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f8329a == null) {
                this.f8341m = false;
            }
            return this.f8341m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f8334f == -1) {
                this.f8340l = null;
                this.f8339k = null;
                return null;
            }
            if (this.f8339k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f8339k;
        }

        public int e() {
            return this.f8334f;
        }

        public c f() {
            return this.f8329a;
        }

        boolean g() {
            return this.f8344p;
        }

        Rect h() {
            return this.f8345q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z4 = this.f8341m;
            if (z4) {
                return true;
            }
            c cVar = this.f8329a;
            boolean zA = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z4;
            this.f8341m = zA;
            return zA;
        }

        boolean j(int i5) {
            if (i5 == 0) {
                return this.f8342n;
            }
            if (i5 != 1) {
                return false;
            }
            return this.f8343o;
        }

        void k() {
            this.f8344p = false;
        }

        void l(int i5) {
            r(i5, false);
        }

        void m() {
            this.f8341m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f8329a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f8329a = cVar;
                this.f8346r = null;
                this.f8330b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void p(boolean z4) {
            this.f8344p = z4;
        }

        void q(Rect rect) {
            this.f8345q.set(rect);
        }

        void r(int i5, boolean z4) {
            if (i5 == 0) {
                this.f8342n = z4;
            } else {
                if (i5 != 1) {
                    return;
                }
                this.f8343o = z4;
            }
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8330b = false;
            this.f8331c = 0;
            this.f8332d = 0;
            this.f8333e = -1;
            this.f8334f = -1;
            this.f8335g = 0;
            this.f8336h = 0;
            this.f8345q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout_Layout);
            this.f8331c = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f8334f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f8332d = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f8333e = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f8335g = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f8336h = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.CoordinatorLayout_Layout_layout_behavior);
            this.f8330b = zHasValue;
            if (zHasValue) {
                this.f8329a = CoordinatorLayout.M(context, attributeSet, typedArrayObtainStyledAttributes.getString(R$styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f8329a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f8330b = false;
            this.f8331c = 0;
            this.f8332d = 0;
            this.f8333e = -1;
            this.f8334f = -1;
            this.f8335g = 0;
            this.f8336h = 0;
            this.f8345q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8330b = false;
            this.f8331c = 0;
            this.f8332d = 0;
            this.f8333e = -1;
            this.f8334f = -1;
            this.f8335g = 0;
            this.f8336h = 0;
            this.f8345q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8330b = false;
            this.f8331c = 0;
            this.f8332d = 0;
            this.f8333e = -1;
            this.f8334f = -1;
            this.f8335g = 0;
            this.f8336h = 0;
            this.f8345q = new Rect();
        }
    }
}
