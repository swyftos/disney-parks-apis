package androidx.coordinatorlayout.widget;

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
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.k1;
import androidx.core.view.m;
import androidx.core.view.q0;
import androidx.core.view.z;
import androidx.customview.view.AbsSavedState;
import com.baidu.location.LocationConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t4.i;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class CoordinatorLayout extends ViewGroup implements z, a0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f7150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Class<?>[] f7151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final ThreadLocal<Map<String, Constructor<c>>> f7152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Comparator<View> f7153x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final t4.g<Rect> f7154y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<View> f7155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a<View> f7156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<View> f7157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<View> f7158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f7159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f7160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f7161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f7164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f7165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f7166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f7167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k1 f7169o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7170p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f7171q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f7172r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c0 f7173s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final b0 f7174t;

    class a implements c0 {
        a() {
        }

        @Override // androidx.core.view.c0
        public k1 b(View view, k1 k1Var) {
            return CoordinatorLayout.this.W(k1Var);
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, V v6, Rect rect, boolean z6) {
            return false;
        }

        public void B(CoordinatorLayout coordinatorLayout, V v6, Parcelable parcelable) {
        }

        public Parcelable C(CoordinatorLayout coordinatorLayout, V v6) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean D(CoordinatorLayout coordinatorLayout, V v6, View view, View view2, int i6) {
            return false;
        }

        public boolean E(CoordinatorLayout coordinatorLayout, V v6, View view, View view2, int i6, int i7) {
            if (i7 == 0) {
                return D(coordinatorLayout, v6, view, view2, i6);
            }
            return false;
        }

        @Deprecated
        public void F(CoordinatorLayout coordinatorLayout, V v6, View view) {
        }

        public void G(CoordinatorLayout coordinatorLayout, V v6, View view, int i6) {
            if (i6 == 0) {
                F(coordinatorLayout, v6, view);
            }
        }

        public boolean H(CoordinatorLayout coordinatorLayout, V v6, MotionEvent motionEvent) {
            return false;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, V v6) {
            return h(coordinatorLayout, v6) > 0.0f;
        }

        public boolean f(CoordinatorLayout coordinatorLayout, V v6, Rect rect) {
            return false;
        }

        public int g(CoordinatorLayout coordinatorLayout, V v6) {
            return -16777216;
        }

        public float h(CoordinatorLayout coordinatorLayout, V v6) {
            return 0.0f;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, V v6, View view) {
            return false;
        }

        public k1 j(CoordinatorLayout coordinatorLayout, V v6, k1 k1Var) {
            return k1Var;
        }

        public void k(f fVar) {
        }

        public boolean l(CoordinatorLayout coordinatorLayout, V v6, View view) {
            return false;
        }

        public void m(CoordinatorLayout coordinatorLayout, V v6, View view) {
        }

        public void n() {
        }

        public boolean o(CoordinatorLayout coordinatorLayout, V v6, MotionEvent motionEvent) {
            return false;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v6, int i6) {
            return false;
        }

        public boolean q(CoordinatorLayout coordinatorLayout, V v6, int i6, int i7, int i8, int i9) {
            return false;
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v6, View view, float f6, float f7, boolean z6) {
            return false;
        }

        public boolean s(CoordinatorLayout coordinatorLayout, V v6, View view, float f6, float f7) {
            return false;
        }

        @Deprecated
        public void t(CoordinatorLayout coordinatorLayout, V v6, View view, int i6, int i7, int[] iArr) {
        }

        public void u(CoordinatorLayout coordinatorLayout, V v6, View view, int i6, int i7, int[] iArr, int i8) {
            if (i8 == 0) {
                t(coordinatorLayout, v6, view, i6, i7, iArr);
            }
        }

        @Deprecated
        public void v(CoordinatorLayout coordinatorLayout, V v6, View view, int i6, int i7, int i8, int i9) {
        }

        @Deprecated
        public void w(CoordinatorLayout coordinatorLayout, V v6, View view, int i6, int i7, int i8, int i9, int i10) {
            if (i10 == 0) {
                v(coordinatorLayout, v6, view, i6, i7, i8, i9);
            }
        }

        public void x(CoordinatorLayout coordinatorLayout, V v6, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
            w(coordinatorLayout, v6, view, i6, i7, i8, i9, i10);
        }

        @Deprecated
        public void y(CoordinatorLayout coordinatorLayout, V v6, View view, View view2, int i6) {
        }

        public void z(CoordinatorLayout coordinatorLayout, V v6, View view, View view2, int i6, int i7) {
            if (i7 == 0) {
                y(coordinatorLayout, v6, view, view2, i6);
            }
        }

        public c(Context context, AttributeSet attributeSet) {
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
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f7172r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f7172r;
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
            CoordinatorLayout.this.H(0);
            return true;
        }
    }

    static class h implements Comparator<View> {
        h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM = q0.M(view);
            float fM2 = q0.M(view2);
            if (fM > fM2) {
                return -1;
            }
            return fM < fM2 ? 1 : 0;
        }
    }

    static {
        Package r6 = CoordinatorLayout.class.getPackage();
        f7150u = r6 != null ? r6.getName() : null;
        f7153x = new h();
        f7151v = new Class[]{Context.class, AttributeSet.class};
        f7152w = new ThreadLocal<>();
        f7154y = new i(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d4.a.f11871a);
    }

    private boolean A(View view) {
        return this.f7156b.j(view);
    }

    private void C(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f7169o != null && q0.v(this) && !q0.v(view)) {
            rectA.left += this.f7169o.k();
            rectA.top += this.f7169o.m();
            rectA.right -= this.f7169o.l();
            rectA.bottom -= this.f7169o.j();
        }
        Rect rectA2 = a();
        m.a(S(fVar.f7180c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i6);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        O(rectA);
        O(rectA2);
    }

    private void D(View view, View view2, int i6) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            t(view2, rectA);
            u(view, i6, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            O(rectA);
            O(rectA2);
        }
    }

    private void E(View view, int i6, int i7) {
        int i8;
        f fVar = (f) view.getLayoutParams();
        int iB = m.b(T(fVar.f7180c), i7);
        int i9 = iB & 7;
        int i10 = iB & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i7 == 1) {
            i6 = width - i6;
        }
        int iW = w(i6) - measuredWidth;
        if (i9 == 1) {
            iW += measuredWidth / 2;
        } else if (i9 == 5) {
            iW += measuredWidth;
        }
        if (i10 != 16) {
            i8 = i10 != 80 ? 0 : measuredHeight;
        } else {
            i8 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(iW, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void F(View view, Rect rect, int i6) {
        boolean z6;
        boolean z7;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        if (q0.R(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (cVarF == null || !cVarF.f(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            O(rectA2);
            if (rectA.isEmpty()) {
                O(rectA);
                return;
            }
            int iB = m.b(fVar.f7185h, i6);
            boolean z8 = true;
            if ((iB & 48) != 48 || (i11 = (rectA.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f7187j) >= (i12 = rect.top)) {
                z6 = false;
            } else {
                V(view, i12 - i11);
                z6 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f7187j) < (i10 = rect.bottom)) {
                V(view, height - i10);
                z6 = true;
            }
            if (!z6) {
                V(view, 0);
            }
            if ((iB & 3) != 3 || (i8 = (rectA.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f7186i) >= (i9 = rect.left)) {
                z7 = false;
            } else {
                U(view, i9 - i8);
                z7 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f7186i) >= (i7 = rect.right)) {
                z8 = z7;
            } else {
                U(view, width - i7);
            }
            if (!z8) {
                U(view, 0);
            }
            O(rectA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c K(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f7150u;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = f7152w;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f7151v);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e7) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e7);
        }
    }

    private boolean L(MotionEvent motionEvent, int i6) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f7157c;
        z(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zO = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view = list.get(i7);
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            if (!(zO || z6) || actionMasked == 0) {
                if (!zO && cVarF != null) {
                    if (i6 == 0) {
                        zO = cVarF.o(this, view, motionEvent);
                    } else if (i6 == 1) {
                        zO = cVarF.H(this, view, motionEvent);
                    }
                    if (zO) {
                        this.f7165k = view;
                    }
                }
                boolean zC = fVar.c();
                boolean zI = fVar.i(this, view);
                z6 = zI && !zC;
                if (zI && !z6) {
                    break;
                }
            } else if (cVarF != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i6 == 0) {
                    cVarF.o(this, view, motionEventObtain);
                } else if (i6 == 1) {
                    cVarF.H(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zO;
    }

    private void M() {
        this.f7155a.clear();
        this.f7156b.c();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVarY = y(childAt);
            fVarY.d(this, childAt);
            this.f7156b.b(childAt);
            for (int i7 = 0; i7 < childCount; i7++) {
                if (i7 != i6) {
                    View childAt2 = getChildAt(i7);
                    if (fVarY.b(this, childAt, childAt2)) {
                        if (!this.f7156b.d(childAt2)) {
                            this.f7156b.b(childAt2);
                        }
                        this.f7156b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f7155a.addAll(this.f7156b.i());
        Collections.reverse(this.f7155a);
    }

    private static void O(Rect rect) {
        rect.setEmpty();
        f7154y.b(rect);
    }

    private void Q(boolean z6) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (cVarF != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z6) {
                    cVarF.o(this, childAt, motionEventObtain);
                } else {
                    cVarF.H(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            ((f) getChildAt(i7).getLayoutParams()).m();
        }
        this.f7165k = null;
        this.f7162h = false;
    }

    private static int R(int i6) {
        if (i6 == 0) {
            return 17;
        }
        return i6;
    }

    private static int S(int i6) {
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        return (i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 0 ? i6 | 48 : i6;
    }

    private static int T(int i6) {
        if (i6 == 0) {
            return 8388661;
        }
        return i6;
    }

    private void U(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        int i7 = fVar.f7186i;
        if (i7 != i6) {
            q0.V(view, i6 - i7);
            fVar.f7186i = i6;
        }
    }

    private void V(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        int i7 = fVar.f7187j;
        if (i7 != i6) {
            q0.W(view, i6 - i7);
            fVar.f7187j = i6;
        }
    }

    private void X() {
        if (!q0.v(this)) {
            q0.y0(this, null);
            return;
        }
        if (this.f7173s == null) {
            this.f7173s = new a();
        }
        q0.y0(this, this.f7173s);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect rectA = f7154y.a();
        return rectA == null ? new Rect() : rectA;
    }

    private static int c(int i6, int i7, int i8) {
        if (i6 < i7) {
            return i7;
        }
        return i6 > i8 ? i8 : i6;
    }

    private void d(f fVar, Rect rect, int i6, int i7) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i6) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i7) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i6 + iMax, i7 + iMax2);
    }

    private k1 e(k1 k1Var) {
        c cVarF;
        if (k1Var.s()) {
            return k1Var;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (q0.v(childAt) && (cVarF = ((f) childAt.getLayoutParams()).f()) != null) {
                k1Var = cVarF.j(this, childAt, k1Var);
                if (k1Var.s()) {
                    return k1Var;
                }
            }
        }
        return k1Var;
    }

    private void v(View view, int i6, Rect rect, Rect rect2, f fVar, int i7, int i8) {
        int iWidth;
        int iHeight;
        int iB = m.b(R(fVar.f7180c), i6);
        int iB2 = m.b(S(fVar.f7181d), i6);
        int i9 = iB & 7;
        int i10 = iB & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        int i11 = iB2 & 7;
        int i12 = iB2 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        if (i11 != 1) {
            iWidth = i11 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i12 != 16) {
            iHeight = i12 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i9 == 1) {
            iWidth -= i7 / 2;
        } else if (i9 != 5) {
            iWidth -= i7;
        }
        if (i10 == 16) {
            iHeight -= i8 / 2;
        } else if (i10 != 80) {
            iHeight -= i8;
        }
        rect2.set(iWidth, iHeight, i7 + iWidth, i8 + iHeight);
    }

    private int w(int i6) {
        int[] iArr = this.f7164j;
        if (iArr == null) {
            toString();
            return 0;
        }
        if (i6 >= 0 && i6 < iArr.length) {
            return iArr[i6];
        }
        toString();
        return 0;
    }

    private void z(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i6) : i6));
        }
        Comparator<View> comparator = f7153x;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public boolean B(View view, int i6, int i7) {
        Rect rectA = a();
        t(view, rectA);
        try {
            return rectA.contains(i6, i7);
        } finally {
            O(rectA);
        }
    }

    void G(View view, int i6) {
        c cVarF;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f7188k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            t(fVar.f7188k, rectA);
            q(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            v(view, i6, rectA, rectA3, fVar, measuredWidth, measuredHeight);
            boolean z6 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            d(fVar, rectA3, measuredWidth, measuredHeight);
            int i7 = rectA3.left - rectA2.left;
            int i8 = rectA3.top - rectA2.top;
            if (i7 != 0) {
                q0.V(view, i7);
            }
            if (i8 != 0) {
                q0.W(view, i8);
            }
            if (z6 && (cVarF = fVar.f()) != null) {
                cVarF.l(this, view, fVar.f7188k);
            }
            O(rectA);
            O(rectA2);
            O(rectA3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    final void H(int i6) {
        int i7;
        c cVarF;
        boolean zL;
        int iY = q0.y(this);
        int size = this.f7155a.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        for (int i8 = 0; i8 < size; i8++) {
            View view = this.f7155a.get(i8);
            f fVar = (f) view.getLayoutParams();
            if (i6 != 0 || view.getVisibility() != 8) {
                for (int i9 = 0; i9 < i8; i9++) {
                    if (fVar.f7189l == this.f7155a.get(i9)) {
                        G(view, iY);
                    }
                }
                q(view, true, rectA2);
                if (fVar.f7184g != 0 && !rectA2.isEmpty()) {
                    int iB = m.b(fVar.f7184g, iY);
                    int i10 = iB & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i10 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i10 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i11 = iB & 7;
                    if (i11 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i11 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar.f7185h != 0 && view.getVisibility() == 0) {
                    F(view, rectA, iY);
                }
                if (i6 != 2) {
                    x(view, rectA3);
                    if (!rectA3.equals(rectA2)) {
                        N(view, rectA2);
                        for (i7 = i8 + 1; i7 < size; i7++) {
                            View view2 = this.f7155a.get(i7);
                            f fVar2 = (f) view2.getLayoutParams();
                            cVarF = fVar2.f();
                            if (cVarF == null && cVarF.i(this, view2, view)) {
                                if (i6 == 0 && fVar2.g()) {
                                    fVar2.k();
                                } else {
                                    if (i6 != 2) {
                                        zL = cVarF.l(this, view2, view);
                                    } else {
                                        cVarF.m(this, view2, view);
                                        zL = true;
                                    }
                                    if (i6 == 1) {
                                        fVar2.p(zL);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i7 < size) {
                        View view3 = this.f7155a.get(i7);
                        f fVar3 = (f) view3.getLayoutParams();
                        cVarF = fVar3.f();
                        if (cVarF == null) {
                        }
                    }
                }
            }
        }
        O(rectA);
        O(rectA2);
        O(rectA3);
    }

    public void I(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f7188k;
        if (view2 != null) {
            D(view, view2, i6);
            return;
        }
        int i7 = fVar.f7182e;
        if (i7 >= 0) {
            E(view, i7, i6);
        } else {
            C(view, i6);
        }
    }

    public void J(View view, int i6, int i7, int i8, int i9) {
        measureChildWithMargins(view, i6, i7, i8, i9);
    }

    void N(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void P() {
        if (this.f7163i && this.f7167m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f7167m);
        }
        this.f7168n = false;
    }

    final k1 W(k1 k1Var) {
        if (t4.d.a(this.f7169o, k1Var)) {
            return k1Var;
        }
        this.f7169o = k1Var;
        boolean z6 = false;
        boolean z7 = k1Var != null && k1Var.m() > 0;
        this.f7170p = z7;
        if (!z7 && getBackground() == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        k1 k1VarE = e(k1Var);
        requestLayout();
        return k1VarE;
    }

    void b() {
        if (this.f7163i) {
            if (this.f7167m == null) {
                this.f7167m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f7167m);
        }
        this.f7168n = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f7178a;
        if (cVar != null) {
            float fH = cVar.h(this, view);
            if (fH > 0.0f) {
                if (this.f7159e == null) {
                    this.f7159e = new Paint();
                }
                this.f7159e.setColor(fVar.f7178a.g(this, view));
                this.f7159e.setAlpha(c(Math.round(fH * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f7159e);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7171q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void f(View view) {
        List listG = this.f7156b.g(view);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (int i6 = 0; i6 < listG.size(); i6++) {
            View view2 = (View) listG.get(i6);
            c cVarF = ((f) view2.getLayoutParams()).f();
            if (cVarF != null) {
                cVarF.l(this, view2, view);
            }
        }
    }

    void g() {
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            if (A(getChildAt(i6))) {
                z6 = true;
                break;
            }
        }
        if (z6 != this.f7168n) {
            if (z6) {
                b();
            } else {
                P();
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        M();
        return Collections.unmodifiableList(this.f7155a);
    }

    public final k1 getLastWindowInsets() {
        return this.f7169o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f7174t.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f7171q;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // androidx.core.view.z
    public void h(View view, View view2, int i6, int i7) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i8;
        int i9;
        this.f7174t.c(view, view2, i6, i7);
        this.f7166l = view2;
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = this.getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i7) && (cVarF = fVar.f()) != null) {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i8 = i6;
                i9 = i7;
                cVarF.z(coordinatorLayout, childAt, view3, view4, i8, i9);
            } else {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i8 = i6;
                i9 = i7;
            }
            i10++;
            this = coordinatorLayout;
            view = view3;
            view2 = view4;
            i6 = i8;
            i7 = i9;
        }
    }

    @Override // androidx.core.view.z
    public void i(View view, int i6) {
        this.f7174t.e(view, i6);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i6)) {
                c cVarF = fVar.f();
                if (cVarF != null) {
                    cVarF.G(this, childAt, view, i6);
                }
                fVar.l(i6);
                fVar.k();
            }
        }
        this.f7166l = null;
    }

    @Override // androidx.core.view.z
    public void j(View view, int i6, int i7, int i8, int i9, int i10) {
        o(view, i6, i7, i8, i9, 0, this.f7161g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // androidx.core.view.z
    public void l(View view, int i6, int i7, int[] iArr, int i8) {
        c cVarF;
        int childCount = getChildCount();
        boolean z6 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i8) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f7160f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.u(this, childAt, view, i6, i7, iArr2, i8);
                    int[] iArr3 = this.f7160f;
                    iMax = i6 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f7160f;
                    iMax2 = i7 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z6 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z6) {
            H(1);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    @Override // androidx.core.view.a0
    public void o(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        c cVarF;
        int childCount = getChildCount();
        boolean z6 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i10) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.f7160f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.x(this, childAt, view, i6, i7, i8, i9, i10, iArr2);
                    int[] iArr3 = this.f7160f;
                    iMax = i8 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f7160f;
                    iMax2 = i9 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z6 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z6) {
            H(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q(false);
        if (this.f7168n) {
            if (this.f7167m == null) {
                this.f7167m = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f7167m);
        }
        if (this.f7169o == null && q0.v(this)) {
            q0.i0(this);
        }
        this.f7163i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q(false);
        if (this.f7168n && this.f7167m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f7167m);
        }
        View view = this.f7166l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f7163i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f7170p || this.f7171q == null) {
            return;
        }
        k1 k1Var = this.f7169o;
        int iM = k1Var != null ? k1Var.m() : 0;
        if (iM > 0) {
            this.f7171q.setBounds(0, 0, getWidth(), iM);
            this.f7171q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Q(true);
        }
        boolean zL = L(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zL;
        }
        Q(true);
        return zL;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        c cVarF;
        int iY = q0.y(this);
        int size = this.f7155a.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = this.f7155a.get(i10);
            if (view.getVisibility() != 8 && ((cVarF = ((f) view.getLayoutParams()).f()) == null || !cVarF.p(this, view, iY))) {
                I(view, iY);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVarF;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        View view;
        int i18;
        int i19;
        boolean zQ;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.M();
        coordinatorLayout.g();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iY = q0.y(coordinatorLayout);
        boolean z6 = iY == 1;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z7 = coordinatorLayout.f7169o != null && q0.v(coordinatorLayout);
        int size3 = coordinatorLayout.f7155a.size();
        int i22 = 0;
        int iCombineMeasuredStates = 0;
        while (i22 < size3) {
            View view2 = coordinatorLayout.f7155a.get(i22);
            int i23 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i13 = size3;
                i9 = i22;
                i14 = paddingLeft;
                i11 = iY;
                suggestedMinimumWidth = i23;
                i18 = paddingRight;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i24 = fVar.f7182e;
                if (i24 < 0 || mode == 0) {
                    i8 = suggestedMinimumHeight;
                } else {
                    int iW = coordinatorLayout.w(i24);
                    int iB = m.b(T(fVar.f7180c), iY) & 7;
                    i8 = suggestedMinimumHeight;
                    if ((iB != 3 || z6) && !(iB == 5 && z6)) {
                        if ((iB == 5 && !z6) || (iB == 3 && z6)) {
                            iMax = Math.max(0, iW - paddingLeft);
                        }
                        if (z7 || q0.v(view2)) {
                            iMakeMeasureSpec = i6;
                            iMakeMeasureSpec2 = i7;
                        } else {
                            int iK = coordinatorLayout.f7169o.k() + coordinatorLayout.f7169o.l();
                            int iM = coordinatorLayout.f7169o.m() + coordinatorLayout.f7169o.j();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iK, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM, mode2);
                        }
                        cVarF = fVar.f();
                        if (cVarF != null) {
                            i13 = size3;
                            int i25 = iMakeMeasureSpec;
                            view = view2;
                            int i26 = i8;
                            i11 = iY;
                            i12 = i26;
                            i14 = paddingLeft;
                            i15 = i23;
                            i18 = paddingRight;
                            i19 = iCombineMeasuredStates;
                            int i27 = iMakeMeasureSpec2;
                            zQ = cVarF.q(this, view, i25, i10, i27, 0);
                            i17 = i25;
                            i16 = i27;
                            if (zQ) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                            int iMax2 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i28 = i8;
                            i11 = iY;
                            i12 = i28;
                            i13 = size3;
                            i14 = paddingLeft;
                            i15 = i23;
                            i16 = iMakeMeasureSpec2;
                            i17 = iMakeMeasureSpec;
                            view = view2;
                            i18 = paddingRight;
                            i19 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.J(view3, i17, i10, i16, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iW);
                    }
                    int i29 = i22;
                    i10 = iMax;
                    i9 = i29;
                    if (z7) {
                        iMakeMeasureSpec = i6;
                        iMakeMeasureSpec2 = i7;
                    } else {
                        iMakeMeasureSpec = i6;
                        iMakeMeasureSpec2 = i7;
                    }
                    cVarF = fVar.f();
                    if (cVarF != null) {
                        i13 = size3;
                        int i210 = iMakeMeasureSpec;
                        view = view2;
                        int i211 = i8;
                        i11 = iY;
                        i12 = i211;
                        i14 = paddingLeft;
                        i15 = i23;
                        i18 = paddingRight;
                        i19 = iCombineMeasuredStates;
                        int i212 = iMakeMeasureSpec2;
                        zQ = cVarF.q(this, view, i210, i10, i212, 0);
                        i17 = i210;
                        i16 = i212;
                        if (zQ) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax4 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i213 = i8;
                        i11 = iY;
                        i12 = i213;
                        i13 = size3;
                        i14 = paddingLeft;
                        i15 = i23;
                        i16 = iMakeMeasureSpec2;
                        i17 = iMakeMeasureSpec;
                        view = view2;
                        i18 = paddingRight;
                        i19 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.J(view4, i17, i10, i16, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax5 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i9 = i22;
                i10 = 0;
                if (z7) {
                    iMakeMeasureSpec = i6;
                    iMakeMeasureSpec2 = i7;
                } else {
                    iMakeMeasureSpec = i6;
                    iMakeMeasureSpec2 = i7;
                }
                cVarF = fVar.f();
                if (cVarF != null) {
                    i13 = size3;
                    int i214 = iMakeMeasureSpec;
                    view = view2;
                    int i215 = i8;
                    i11 = iY;
                    i12 = i215;
                    i14 = paddingLeft;
                    i15 = i23;
                    i18 = paddingRight;
                    i19 = iCombineMeasuredStates;
                    int i216 = iMakeMeasureSpec2;
                    zQ = cVarF.q(this, view, i214, i10, i216, 0);
                    i17 = i214;
                    i16 = i216;
                    if (zQ) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax6 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i217 = i8;
                    i11 = iY;
                    i12 = i217;
                    i13 = size3;
                    i14 = paddingLeft;
                    i15 = i23;
                    i16 = iMakeMeasureSpec2;
                    i17 = iMakeMeasureSpec;
                    view = view2;
                    i18 = paddingRight;
                    i19 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.J(view5, i17, i10, i16, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax7 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i22 = i9 + 1;
            paddingLeft = i14;
            paddingRight = i18;
            iY = i11;
            size3 = i13;
        }
        int i30 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i6, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i7, i30 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f8;
        float f9;
        boolean z7;
        int childCount = getChildCount();
        int i6 = 0;
        boolean zR = false;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f8 = f6;
                f9 = f7;
                z7 = z6;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f8 = f6;
                    f9 = f7;
                    z7 = z6;
                    zR |= cVarF.r(coordinatorLayout, childAt, view2, f8, f9, z7);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f8 = f6;
                    f9 = f7;
                    z7 = z6;
                }
            }
            i6++;
            this = coordinatorLayout;
            view = view2;
            f6 = f8;
            f7 = f9;
            z6 = z7;
        }
        CoordinatorLayout coordinatorLayout2 = this;
        if (zR) {
            coordinatorLayout2.H(1);
        }
        return zR;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f8;
        float f9;
        int childCount = getChildCount();
        int i6 = 0;
        boolean zS = false;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f8 = f6;
                f9 = f7;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f8 = f6;
                    f9 = f7;
                    zS |= cVarF.s(coordinatorLayout, childAt, view2, f8, f9);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f8 = f6;
                    f9 = f7;
                }
            }
            i6++;
            this = coordinatorLayout;
            view = view2;
            f6 = f8;
            f7 = f9;
        }
        return zS;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        l(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        j(view, i6, i7, i8, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        h(view, view2, i6, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        SparseArray<Parcelable> sparseArray = savedState.f7175c;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            c cVarF = y(childAt).f();
            if (id != -1 && cVarF != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVarF.B(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableC;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (id != -1 && cVarF != null && (parcelableC = cVarF.C(this, childAt)) != null) {
                sparseArray.append(id, parcelableC);
            }
        }
        savedState.f7175c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return p(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        i(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zL;
        boolean zH;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f7165k == null) {
            zL = L(motionEvent, 1);
            if (!zL) {
                zH = false;
            }
            motionEventObtain = null;
            if (this.f7165k == null) {
                zH |= super.onTouchEvent(motionEvent);
            } else if (zL) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zH;
            }
            Q(false);
            return zH;
        }
        zL = false;
        c cVarF = ((f) this.f7165k.getLayoutParams()).f();
        if (cVarF != null) {
            zH = cVarF.H(this, this.f7165k, motionEvent);
        } else {
            zH = false;
        }
        motionEventObtain = null;
        if (this.f7165k == null) {
            zH |= super.onTouchEvent(motionEvent);
        } else if (zL) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        Q(false);
        return zH;
    }

    @Override // androidx.core.view.z
    public boolean p(View view, View view2, int i6, int i7) {
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVarF = fVar.f();
                if (cVarF != null) {
                    boolean zE = cVarF.E(this, childAt, view, view2, i6, i7);
                    z6 |= zE;
                    fVar.r(i7, zE);
                } else {
                    fVar.r(i7, false);
                }
            }
        }
        return z6;
    }

    void q(View view, boolean z6, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z6) {
            t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List<View> r(View view) {
        List<View> listH = this.f7156b.h(view);
        this.f7158d.clear();
        if (listH != null) {
            this.f7158d.addAll(listH);
        }
        return this.f7158d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        c cVarF = ((f) view.getLayoutParams()).f();
        if (cVarF == null || !cVarF.A(this, view, rect, z6)) {
            return super.requestChildRectangleOnScreen(view, rect, z6);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        super.requestDisallowInterceptTouchEvent(z6);
        if (!z6 || this.f7162h) {
            return;
        }
        Q(false);
        this.f7162h = true;
    }

    public List<View> s(View view) {
        List listG = this.f7156b.g(view);
        this.f7158d.clear();
        if (listG != null) {
            this.f7158d.addAll(listG);
        }
        return this.f7158d;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z6) {
        super.setFitsSystemWindows(z6);
        X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f7172r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f7171q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f7171q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f7171q.setState(getDrawableState());
                }
                j4.a.m(this.f7171q, q0.y(this));
                this.f7171q.setVisible(getVisibility() == 0, false);
                this.f7171q.setCallback(this);
            }
            q0.c0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i6) {
        setStatusBarBackground(new ColorDrawable(i6));
    }

    public void setStatusBarBackgroundResource(int i6) {
        setStatusBarBackground(i6 != 0 ? androidx.core.content.a.getDrawable(getContext(), i6) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z6 = i6 == 0;
        Drawable drawable = this.f7171q;
        if (drawable == null || drawable.isVisible() == z6) {
            return;
        }
        this.f7171q.setVisible(z6, false);
    }

    void t(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    void u(View view, int i6, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        v(view, i6, rect, rect2, fVar, measuredWidth, measuredHeight);
        d(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7171q;
    }

    void x(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    f y(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f7179b) {
            if (view instanceof b) {
                fVar.o(((b) view).getBehavior());
                fVar.f7179b = true;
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
                    fVar.o(dVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception unused) {
                    dVar.value().getName();
                }
            }
            fVar.f7179b = true;
        }
        return fVar;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i6) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i6);
        this.f7155a = new ArrayList();
        this.f7156b = new androidx.coordinatorlayout.widget.a<>();
        this.f7157c = new ArrayList();
        this.f7158d = new ArrayList();
        this.f7160f = new int[2];
        this.f7161g = new int[2];
        this.f7174t = new b0(this);
        TypedArray typedArrayObtainStyledAttributes = i6 == 0 ? context.obtainStyledAttributes(attributeSet, d4.c.f11874b, 0, d4.b.f11872a) : context.obtainStyledAttributes(attributeSet, d4.c.f11874b, i6, 0);
        if (i6 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, d4.c.f11874b, attributeSet, typedArrayObtainStyledAttributes, 0, d4.b.f11872a);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, d4.c.f11874b, attributeSet, typedArrayObtainStyledAttributes, i6, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(d4.c.f11875c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f7164j = resources.getIntArray(resourceId);
            float f6 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f7164j.length;
            for (int i7 = 0; i7 < length; i7++) {
                int[] iArr = coordinatorLayout.f7164j;
                iArr[i7] = (int) (iArr[i7] * f6);
            }
        }
        coordinatorLayout.f7171q = typedArrayObtainStyledAttributes.getDrawable(d4.c.f11876d);
        typedArrayObtainStyledAttributes.recycle();
        coordinatorLayout.X();
        super.setOnHierarchyChangeListener(coordinatorLayout.new e());
        if (q0.w(coordinatorLayout) == 0) {
            q0.t0(coordinatorLayout, 1);
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SparseArray<Parcelable> f7175c;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            int i6 = parcel.readInt();
            int[] iArr = new int[i6];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f7175c = new SparseArray<>(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                this.f7175c.append(iArr[i7], parcelableArray[i7]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            SparseArray<Parcelable> sparseArray = this.f7175c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr[i7] = this.f7175c.keyAt(i7);
                parcelableArr[i7] = this.f7175c.valueAt(i7);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i6);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f7178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f7179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f7181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f7182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7183f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7184g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7185h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f7186i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f7187j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f7188k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f7189l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f7190m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f7191n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f7192o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f7193p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f7194q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f7195r;

        public f(int i6, int i7) {
            super(i6, i7);
            this.f7179b = false;
            this.f7180c = 0;
            this.f7181d = 0;
            this.f7182e = -1;
            this.f7183f = -1;
            this.f7184g = 0;
            this.f7185h = 0;
            this.f7194q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f7183f);
            this.f7188k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f7189l = null;
                    this.f7188k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f7183f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f7189l = null;
                this.f7188k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f7189l = null;
                    this.f7188k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f7189l = viewFindViewById;
        }

        private boolean s(View view, int i6) {
            int iB = m.b(((f) view.getLayoutParams()).f7184g, i6);
            return iB != 0 && (m.b(this.f7185h, i6) & iB) == iB;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f7188k.getId() != this.f7183f) {
                return false;
            }
            View view2 = this.f7188k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f7189l = null;
                    this.f7188k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f7189l = view2;
            return true;
        }

        boolean a() {
            return this.f7188k == null && this.f7183f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f7189l || s(view2, q0.y(coordinatorLayout))) {
                return true;
            }
            c cVar = this.f7178a;
            return cVar != null && cVar.i(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f7178a == null) {
                this.f7190m = false;
            }
            return this.f7190m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f7183f == -1) {
                this.f7189l = null;
                this.f7188k = null;
                return null;
            }
            if (this.f7188k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f7188k;
        }

        public int e() {
            return this.f7183f;
        }

        public c f() {
            return this.f7178a;
        }

        boolean g() {
            return this.f7193p;
        }

        Rect h() {
            return this.f7194q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z6 = this.f7190m;
            if (z6) {
                return true;
            }
            c cVar = this.f7178a;
            boolean zE = (cVar != null ? cVar.e(coordinatorLayout, view) : false) | z6;
            this.f7190m = zE;
            return zE;
        }

        boolean j(int i6) {
            if (i6 == 0) {
                return this.f7191n;
            }
            if (i6 != 1) {
                return false;
            }
            return this.f7192o;
        }

        void k() {
            this.f7193p = false;
        }

        void l(int i6) {
            r(i6, false);
        }

        void m() {
            this.f7190m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f7178a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.n();
                }
                this.f7178a = cVar;
                this.f7195r = null;
                this.f7179b = true;
                if (cVar != null) {
                    cVar.k(this);
                }
            }
        }

        void p(boolean z6) {
            this.f7193p = z6;
        }

        void q(Rect rect) {
            this.f7194q.set(rect);
        }

        void r(int i6, boolean z6) {
            if (i6 == 0) {
                this.f7191n = z6;
            } else {
                if (i6 != 1) {
                    return;
                }
                this.f7192o = z6;
            }
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7179b = false;
            this.f7180c = 0;
            this.f7181d = 0;
            this.f7182e = -1;
            this.f7183f = -1;
            this.f7184g = 0;
            this.f7185h = 0;
            this.f7194q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d4.c.f11877e);
            this.f7180c = typedArrayObtainStyledAttributes.getInteger(d4.c.f11878f, 0);
            this.f7183f = typedArrayObtainStyledAttributes.getResourceId(d4.c.f11879g, -1);
            this.f7181d = typedArrayObtainStyledAttributes.getInteger(d4.c.f11880h, 0);
            this.f7182e = typedArrayObtainStyledAttributes.getInteger(d4.c.f11884l, -1);
            this.f7184g = typedArrayObtainStyledAttributes.getInt(d4.c.f11883k, 0);
            this.f7185h = typedArrayObtainStyledAttributes.getInt(d4.c.f11882j, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(d4.c.f11881i);
            this.f7179b = zHasValue;
            if (zHasValue) {
                this.f7178a = CoordinatorLayout.K(context, attributeSet, typedArrayObtainStyledAttributes.getString(d4.c.f11881i));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f7178a;
            if (cVar != null) {
                cVar.k(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f7179b = false;
            this.f7180c = 0;
            this.f7181d = 0;
            this.f7182e = -1;
            this.f7183f = -1;
            this.f7184g = 0;
            this.f7185h = 0;
            this.f7194q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7179b = false;
            this.f7180c = 0;
            this.f7181d = 0;
            this.f7182e = -1;
            this.f7183f = -1;
            this.f7184g = 0;
            this.f7185h = 0;
            this.f7194q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7179b = false;
            this.f7180c = 0;
            this.f7181d = 0;
            this.f7182e = -1;
            this.f7183f = -1;
            this.f7184g = 0;
            this.f7185h = 0;
            this.f7194q = new Rect();
        }
    }
}
