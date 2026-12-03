package androidx.core.widget;

import Ta.A;
import Ta.B;
import Ta.C;
import Ta.C1292a;
import Ta.C1306o;
import Ta.E;
import Ta.F;
import Ta.InterfaceC1307p;
import Ta.Q;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.R$attr;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class NestedScrollView extends FrameLayout implements E, B {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final float f8560D = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final a f8561E = new a();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f8562F = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private e f8563A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final d f8564B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    C1306o f8565C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f8568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OverScroller f8569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f8570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f8571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f8575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f8577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8579n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8581p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8582q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8583r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f8584s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f8585t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8586u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8587v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private f f8588w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final F f8589x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C f8590y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f8591z;

    static class a extends C1292a {
        a() {
        }

        @Override // Ta.C1292a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            p071o0.j.a(accessibilityEvent, nestedScrollView.getScrollX());
            p071o0.j.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // Ta.C1292a
        public void g(View view, p071o0.h hVar) {
            int scrollRange;
            super.g(view, hVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            hVar.d0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            hVar.x0(true);
            if (nestedScrollView.getScrollY() > 0) {
                hVar.b(o0.h.a.f19118r);
                hVar.b(o0.h.a.f19085C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                hVar.b(o0.h.a.f19117q);
                hVar.b(o0.h.a.f19087E);
            }
        }

        @Override // Ta.C1292a
        public boolean j(View view, int i5, Bundle bundle) {
            if (super.j(view, i5, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i5 != 4096) {
                if (i5 == 8192 || i5 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.X(0, iMax, true);
                    return true;
                }
                if (i5 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.X(0, iMin, true);
            return true;
        }
    }

    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    private static final class c {
        public static void a(View view, float f5) {
            try {
                view.setFrameContentVelocity(f5);
            } catch (LinkageError unused) {
            }
        }
    }

    class d implements InterfaceC1307p {
        d() {
        }

        @Override // Ta.InterfaceC1307p
        public boolean a(float f5) {
            if (f5 == 0.0f) {
                return false;
            }
            c();
            NestedScrollView.this.v((int) f5);
            return true;
        }

        @Override // Ta.InterfaceC1307p
        public float b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // Ta.InterfaceC1307p
        public void c() {
            NestedScrollView.this.f8569d.abortAnimation();
        }
    }

    public interface e {
        void a(NestedScrollView nestedScrollView, int i5, int i6, int i7, int i8);
    }

    static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8593a;

        class a implements Parcelable.Creator<f> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i5) {
                return new f[i5];
            }
        }

        f(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f8593a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f8593a);
        }

        f(Parcel parcel) {
            super(parcel);
            this.f8593a = parcel.readInt();
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.nestedScrollViewStyle);
    }

    private void A() {
        VelocityTracker velocityTracker = this.f8577l;
        if (velocityTracker == null) {
            this.f8577l = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void B() {
        this.f8569d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f8580o = viewConfiguration.getScaledTouchSlop();
        this.f8581p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8582q = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void C() {
        if (this.f8577l == null) {
            this.f8577l = VelocityTracker.obtain();
        }
    }

    private void D(int i5, int i6) {
        this.f8572g = i5;
        this.f8583r = i6;
        Y(2, 0);
    }

    private boolean E(View view) {
        return !G(view, 0, getHeight());
    }

    private static boolean F(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && F((View) parent, view2);
    }

    private boolean G(View view, int i5, int i6) {
        view.getDrawingRect(this.f8568c);
        offsetDescendantRectToMyCoords(view, this.f8568c);
        return this.f8568c.bottom + i5 >= getScrollY() && this.f8568c.top - i5 <= getScrollY() + i6;
    }

    private void H(int i5, int i6, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i5);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f8590y.e(0, scrollY2, 0, i5 - scrollY2, null, i6, iArr);
    }

    private void I(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8583r) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f8572g = (int) motionEvent.getY(i5);
            this.f8583r = motionEvent.getPointerId(i5);
            VelocityTracker velocityTracker = this.f8577l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void L() {
        VelocityTracker velocityTracker = this.f8577l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8577l = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    private int M(int i5, float f5) {
        float fD;
        int iRound;
        float width = f5 / getWidth();
        float height = i5 / getHeight();
        float f6 = 0.0f;
        if (androidx.core.widget.d.b(this.f8570e) == 0.0f) {
            if (androidx.core.widget.d.b(this.f8571f) != 0.0f) {
                fD = androidx.core.widget.d.d(this.f8571f, height, 1.0f - width);
                if (androidx.core.widget.d.b(this.f8571f) == 0.0f) {
                    this.f8571f.onRelease();
                }
            }
            iRound = Math.round(f6 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fD = -androidx.core.widget.d.d(this.f8570e, -height, width);
        if (androidx.core.widget.d.b(this.f8570e) == 0.0f) {
            this.f8570e.onRelease();
        }
        f6 = fD;
        iRound = Math.round(f6 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    private void N(boolean z4) {
        if (z4) {
            Y(2, 1);
        } else {
            a0(1);
        }
        this.f8587v = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean O(int i5, int i6, int i7) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i8 = height + scrollY;
        boolean z4 = false;
        boolean z5 = i5 == 33;
        View viewU = u(z5, i6, i7);
        if (viewU == null) {
            viewU = this;
        }
        if (i6 < scrollY || i7 > i8) {
            P(z5 ? i6 - scrollY : i7 - i8, 0, 1, true);
            z4 = true;
        }
        if (viewU != findFocus()) {
            viewU.requestFocus(i5);
        }
        return z4;
    }

    private int P(int i5, int i6, int i7, boolean z4) {
        int i8;
        int i9;
        VelocityTracker velocityTracker;
        if (i7 == 1) {
            Y(2, i7);
        }
        boolean z5 = false;
        if (l(0, i5, this.f8585t, this.f8584s, i7)) {
            int i10 = i5 - this.f8585t[1];
            i9 = this.f8584s[1];
            i8 = i10;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z6 = d() && !z4;
        int i11 = i8;
        boolean z7 = J(0, i8, 0, scrollY, 0, scrollRange, 0, 0, true) && !y(i7);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.f8585t;
        iArr[1] = 0;
        p(0, scrollY2, 0, i11 - scrollY2, this.f8584s, i7, iArr);
        int i12 = i9 + this.f8584s[1];
        int i13 = i11 - this.f8585t[1];
        int i14 = scrollY + i13;
        if (i14 < 0) {
            if (z6) {
                androidx.core.widget.d.d(this.f8570e, (-i13) / getHeight(), i6 / getWidth());
                if (!this.f8571f.isFinished()) {
                    this.f8571f.onRelease();
                }
            }
        } else if (i14 > scrollRange && z6) {
            androidx.core.widget.d.d(this.f8571f, i13 / getHeight(), 1.0f - (i6 / getWidth()));
            if (!this.f8570e.isFinished()) {
                this.f8570e.onRelease();
            }
        }
        if (this.f8570e.isFinished() && this.f8571f.isFinished()) {
            z5 = z7;
        } else {
            postInvalidateOnAnimation();
        }
        if (z5 && i7 == 0 && (velocityTracker = this.f8577l) != null) {
            velocityTracker.clear();
        }
        if (i7 == 1) {
            a0(i7);
            this.f8570e.onRelease();
            this.f8571f.onRelease();
        }
        return i12;
    }

    private void Q(View view) {
        view.getDrawingRect(this.f8568c);
        offsetDescendantRectToMyCoords(view, this.f8568c);
        int iG = g(this.f8568c);
        if (iG != 0) {
            scrollBy(0, iG);
        }
    }

    private boolean R(Rect rect, boolean z4) {
        int iG = g(rect);
        boolean z5 = iG != 0;
        if (z5) {
            if (z4) {
                scrollBy(0, iG);
                return z5;
            }
            T(0, iG);
        }
        return z5;
    }

    private boolean S(EdgeEffect edgeEffect, int i5) {
        if (i5 > 0) {
            return true;
        }
        return x(-i5) < androidx.core.widget.d.b(edgeEffect) * ((float) getHeight());
    }

    private void U(int i5, int i6, int i7, boolean z4) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f8567b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f8569d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i6 + scrollY, Math.max(0, height - height2))) - scrollY, i7);
            N(z4);
        } else {
            if (!this.f8569d.isFinished()) {
                a();
            }
            scrollBy(i5, i6);
        }
        this.f8567b = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean Z(MotionEvent motionEvent) {
        boolean z4;
        if (androidx.core.widget.d.b(this.f8570e) != 0.0f) {
            androidx.core.widget.d.d(this.f8570e, 0.0f, motionEvent.getX() / getWidth());
            z4 = true;
        } else {
            z4 = false;
        }
        if (androidx.core.widget.d.b(this.f8571f) == 0.0f) {
            return z4;
        }
        androidx.core.widget.d.d(this.f8571f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void a() {
        this.f8569d.abortAnimation();
        a0(1);
    }

    private boolean d() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    private boolean e() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    private static int f(int i5, int i6, int i7) {
        if (i6 >= i7 || i5 < 0) {
            return 0;
        }
        return i6 + i5 > i7 ? i7 - i6 : i5;
    }

    private void q(int i5) {
        if (i5 != 0) {
            if (this.f8579n) {
                T(0, i5);
            } else {
                scrollBy(0, i5);
            }
        }
    }

    private boolean r(int i5) {
        if (androidx.core.widget.d.b(this.f8570e) != 0.0f) {
            if (S(this.f8570e, i5)) {
                this.f8570e.onAbsorb(i5);
                return true;
            }
            v(-i5);
            return true;
        }
        if (androidx.core.widget.d.b(this.f8571f) == 0.0f) {
            return false;
        }
        int i6 = -i5;
        if (S(this.f8571f, i6)) {
            this.f8571f.onAbsorb(i6);
            return true;
        }
        v(i6);
        return true;
    }

    private void s() {
        this.f8583r = -1;
        this.f8576k = false;
        L();
        a0(0);
        this.f8570e.onRelease();
        this.f8571f.onRelease();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    private View u(boolean z4, int i5, int i6) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z5 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = focusables.get(i7);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top < i6) {
                boolean z6 = i5 < top && bottom < i6;
                if (view == null) {
                    view = view2;
                    z5 = z6;
                } else {
                    boolean z7 = (z4 && top < view.getTop()) || (!z4 && bottom > view.getBottom());
                    if (z5) {
                        if (z6 && z7) {
                            view = view2;
                        }
                    } else if (z6) {
                        view = view2;
                        z5 = true;
                    } else if (z7) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private float x(int i5) {
        double dLog = Math.log((Math.abs(i5) * 0.35f) / (this.f8566a * 0.015f));
        float f5 = f8560D;
        return (float) (((double) (this.f8566a * 0.015f)) * Math.exp((((double) f5) / (((double) f5) - 1.0d)) * dLog));
    }

    private boolean z(int i5, int i6) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i6 >= childAt.getTop() - scrollY && i6 < childAt.getBottom() - scrollY && i5 >= childAt.getLeft() && i5 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    boolean J(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z4) {
        boolean z5;
        boolean z6;
        int i13;
        int overScrollMode = getOverScrollMode();
        boolean z7 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z8 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z9 = overScrollMode == 0 || (overScrollMode == 1 && z7);
        boolean z10 = overScrollMode == 0 || (overScrollMode == 1 && z8);
        int i14 = i7 + i5;
        int i15 = !z9 ? 0 : i11;
        int i16 = i8 + i6;
        int i17 = !z10 ? 0 : i12;
        int i18 = -i15;
        int i19 = i15 + i9;
        int i20 = -i17;
        int i21 = i17 + i10;
        if (i14 > i19) {
            i14 = i19;
            z5 = true;
        } else if (i14 < i18) {
            z5 = true;
            i14 = i18;
        } else {
            z5 = false;
        }
        if (i16 > i21) {
            i16 = i21;
            z6 = true;
        } else if (i16 < i20) {
            z6 = true;
            i16 = i20;
        } else {
            z6 = false;
        }
        if (!z6 || y(1)) {
            i13 = i14;
        } else {
            int i22 = i14;
            this.f8569d.springBack(i22, i16, 0, 0, 0, getScrollRange());
            i13 = i22;
        }
        onOverScrolled(i13, i16, z5, z6);
        return z5 || z6;
    }

    public boolean K(int i5) {
        boolean z4 = i5 == 130;
        int height = getHeight();
        if (z4) {
            this.f8568c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f8568c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f8568c.top = getScrollY() - height;
            Rect rect2 = this.f8568c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f8568c;
        int i6 = rect3.top;
        int i7 = height + i6;
        rect3.bottom = i7;
        return O(i5, i6, i7);
    }

    public final void T(int i5, int i6) {
        U(i5, i6, 250, false);
    }

    public final void V(int i5, int i6) {
        W(i5, i6, 250, false);
    }

    void W(int i5, int i6, int i7, boolean z4) {
        U(i5 - getScrollX(), i6 - getScrollY(), i7, z4);
    }

    void X(int i5, int i6, boolean z4) {
        W(i5, i6, 250, z4);
    }

    public boolean Y(int i5, int i6) {
        return this.f8590y.p(i5, i6);
    }

    public void a0(int i5) {
        this.f8590y.r(i5);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean c(int i5) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i5);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !G(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i5 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i5 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i5 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            P(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f8568c);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f8568c);
            P(g(this.f8568c), 0, 1, true);
            viewFindNextFocus.requestFocus(i5);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && E(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f8569d.isFinished()) {
            return;
        }
        this.f8569d.computeScrollOffset();
        int currY = this.f8569d.getCurrY();
        int iH = h(currY - this.f8587v);
        this.f8587v = currY;
        int[] iArr = this.f8585t;
        iArr[1] = 0;
        l(0, iH, iArr, null, 1);
        int i5 = iH - this.f8585t[1];
        int scrollRange = getScrollRange();
        if (p047j0.a.d()) {
            c.a(this, Math.abs(this.f8569d.getCurrVelocity()));
        }
        if (i5 != 0) {
            int scrollY = getScrollY();
            J(0, i5, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i6 = i5 - scrollY2;
            int[] iArr2 = this.f8585t;
            iArr2[1] = 0;
            p(0, scrollY2, 0, i6, this.f8584s, 1, iArr2);
            i5 = i6 - this.f8585t[1];
        }
        if (i5 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i5 < 0) {
                    if (this.f8570e.isFinished()) {
                        this.f8570e.onAbsorb((int) this.f8569d.getCurrVelocity());
                    }
                } else if (this.f8571f.isFinished()) {
                    this.f8571f.onAbsorb((int) this.f8569d.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f8569d.isFinished()) {
            a0(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || t(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z4) {
        return this.f8590y.a(f5, f6, z4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return this.f8590y.b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return l(i5, i6, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return this.f8590y.f(i5, i6, i7, i8, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f8570e.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f8570e.setSize(width, height);
            if (this.f8570e.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f8571f.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f8571f.setSize(width2, height2);
        if (this.f8571f.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    protected int g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i6 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i5 - verticalFadingEdgeLength : i5;
        int i7 = rect.bottom;
        if (i7 > i6 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i6, (childAt.getBottom() + layoutParams.bottomMargin) - i5);
        }
        if (rect.top >= scrollY || i7 >= i6) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i6 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f8589x.a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    float getVerticalScrollFactorCompat() {
        if (this.f8591z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f8591z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f8591z;
    }

    int h(int i5) {
        int height = getHeight();
        if (i5 > 0 && androidx.core.widget.d.b(this.f8570e) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * androidx.core.widget.d.d(this.f8570e, ((-i5) * 4.0f) / height, 0.5f));
            if (iRound != i5) {
                this.f8570e.finish();
            }
            return i5 - iRound;
        }
        if (i5 >= 0 || androidx.core.widget.d.b(this.f8571f) == 0.0f) {
            return i5;
        }
        float f5 = height;
        int iRound2 = Math.round((f5 / 4.0f) * androidx.core.widget.d.d(this.f8571f, (i5 * 4.0f) / f5, 0.5f));
        if (iRound2 != i5) {
            this.f8571f.finish();
        }
        return i5 - iRound2;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return y(0);
    }

    @Override // Ta.D
    public void i(View view, View view2, int i5, int i6) {
        this.f8589x.c(view, view2, i5, i6);
        Y(2, i6);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f8590y.l();
    }

    @Override // Ta.D
    public void j(View view, int i5) {
        this.f8589x.e(view, i5);
        a0(i5);
    }

    @Override // Ta.D
    public void k(View view, int i5, int i6, int[] iArr, int i7) {
        l(i5, i6, iArr, null, i7);
    }

    public boolean l(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        return this.f8590y.d(i5, i6, iArr, iArr2, i7);
    }

    @Override // Ta.E
    public void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        H(i8, i9, iArr);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i5, int i6) {
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // Ta.D
    public void n(View view, int i5, int i6, int i7, int i8, int i9) {
        H(i8, i9, null);
    }

    @Override // Ta.D
    public boolean o(View view, View view2, int i5, int i6) {
        return (i5 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8574i = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i5;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f8576k) {
            if (A.a(motionEvent, 2)) {
                i5 = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (A.a(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i5 = 26;
                axisValue = axisValue2;
            } else {
                i5 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                P(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, A.a(motionEvent, 8194));
                if (i5 != 0) {
                    this.f8565C.g(motionEvent, i5);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z4 = true;
        if (action == 2 && this.f8576k) {
            return true;
        }
        int i5 = action & 255;
        if (i5 == 0) {
            int y4 = (int) motionEvent.getY();
            if (z((int) motionEvent.getX(), y4)) {
                this.f8572g = y4;
                this.f8583r = motionEvent.getPointerId(0);
                A();
                this.f8577l.addMovement(motionEvent);
                this.f8569d.computeScrollOffset();
                if (!Z(motionEvent) && this.f8569d.isFinished()) {
                    z4 = false;
                }
                this.f8576k = z4;
                Y(2, 0);
            } else {
                if (!Z(motionEvent) && this.f8569d.isFinished()) {
                    z4 = false;
                }
                this.f8576k = z4;
                L();
            }
        } else if (i5 == 1) {
            this.f8576k = false;
            this.f8583r = -1;
            L();
            if (this.f8569d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            a0(0);
        } else if (i5 == 2) {
            int i6 = this.f8583r;
            if (i6 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i6);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i6 + " in onInterceptTouchEvent");
                } else {
                    int y5 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y5 - this.f8572g) > this.f8580o && (2 & getNestedScrollAxes()) == 0) {
                        this.f8576k = true;
                        this.f8572g = y5;
                        C();
                        this.f8577l.addMovement(motionEvent);
                        this.f8586u = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i5 == 3) {
            this.f8576k = false;
            this.f8583r = -1;
            L();
            if (this.f8569d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            a0(0);
        } else if (i5 == 6) {
            I(motionEvent);
        }
        return this.f8576k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        super.onLayout(z4, i5, i6, i7, i8);
        int measuredHeight = 0;
        this.f8573h = false;
        View view = this.f8575j;
        if (view != null && F(view, this)) {
            Q(this.f8575j);
        }
        this.f8575j = null;
        if (!this.f8574i) {
            if (this.f8588w != null) {
                scrollTo(getScrollX(), this.f8588w.f8593a);
                this.f8588w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iF = f(scrollY, paddingTop, measuredHeight);
            if (iF != scrollY) {
                scrollTo(getScrollX(), iF);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f8574i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (this.f8578m && View.MeasureSpec.getMode(i6) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        if (z4) {
            return false;
        }
        dispatchNestedFling(0.0f, f6, true);
        v((int) f6);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return dispatchNestedPreFling(f5, f6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        k(view, i5, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        H(i8, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        i(view, view2, i5, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i5, int i6, boolean z4, boolean z5) {
        super.scrollTo(i5, i6);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (i5 == 2) {
            i5 = 130;
        } else if (i5 == 1) {
            i5 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i5) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i5);
        if (viewFindNextFocus == null || E(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i5, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        this.f8588w = fVar;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.f8593a = getScrollY();
        return fVar;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i5, int i6, int i7, int i8) {
        super.onScrollChanged(i5, i6, i7, i8);
        e eVar = this.f8563A;
        if (eVar != null) {
            eVar.a(this, i5, i6, i7, i8);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !G(viewFindFocus, 0, i8)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f8568c);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f8568c);
        q(g(this.f8568c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        return o(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        j(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        C();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8586u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f8586u);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f8577l;
                velocityTracker.computeCurrentVelocity(1000, this.f8582q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f8583r);
                if (Math.abs(yVelocity) >= this.f8581p) {
                    if (!r(yVelocity)) {
                        int i5 = -yVelocity;
                        float f5 = i5;
                        if (!dispatchNestedPreFling(0.0f, f5)) {
                            dispatchNestedFling(0.0f, f5, true);
                            v(i5);
                        }
                    }
                } else if (this.f8569d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                s();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f8583r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f8583r + " in onTouchEvent");
                } else {
                    int y4 = (int) motionEvent.getY(iFindPointerIndex);
                    int i6 = this.f8572g - y4;
                    int iM = i6 - M(i6, motionEvent.getX(iFindPointerIndex));
                    if (!this.f8576k && Math.abs(iM) > this.f8580o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f8576k = true;
                        iM = iM > 0 ? iM - this.f8580o : iM + this.f8580o;
                    }
                    if (this.f8576k) {
                        int iP = P(iM, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f8572g = y4 - iP;
                        this.f8586u += iP;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f8576k && getChildCount() > 0 && this.f8569d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                s();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f8572g = (int) motionEvent.getY(actionIndex);
                this.f8583r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                I(motionEvent);
                this.f8572g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f8583r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f8576k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f8569d.isFinished()) {
                a();
            }
            D((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.f8577l;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public void p(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        this.f8590y.e(i5, i6, i7, i8, iArr, i9, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f8573h) {
            this.f8575j = view2;
        } else {
            Q(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return R(rect, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        if (z4) {
            L();
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f8573h = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i5, int i6) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iF = f(i5, width, width2);
            int iF2 = f(i6, height, height2);
            if (iF == getScrollX() && iF2 == getScrollY()) {
                return;
            }
            super.scrollTo(iF, iF2);
        }
    }

    public void setFillViewport(boolean z4) {
        if (z4 != this.f8578m) {
            this.f8578m = z4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        this.f8590y.m(z4);
    }

    public void setOnScrollChangeListener(e eVar) {
        this.f8563A = eVar;
    }

    public void setSmoothScrollingEnabled(boolean z4) {
        this.f8579n = z4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i5) {
        return Y(i5, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        a0(0);
    }

    public boolean t(KeyEvent keyEvent) {
        this.f8568c.setEmpty();
        if (!e()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? w(33) : c(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? w(130) : c(130);
            }
            if (keyCode == 62) {
                K(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return w(33);
            }
            if (keyCode == 93) {
                return w(130);
            }
            if (keyCode == 122) {
                K(33);
                return false;
            }
            if (keyCode == 123) {
                K(130);
                return false;
            }
        }
        return false;
    }

    public void v(int i5) {
        if (getChildCount() > 0) {
            this.f8569d.fling(getScrollX(), getScrollY(), 0, i5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            N(true);
            if (p047j0.a.d()) {
                c.a(this, Math.abs(this.f8569d.getCurrVelocity()));
            }
        }
    }

    public boolean w(int i5) {
        int childCount;
        boolean z4 = i5 == 130;
        int height = getHeight();
        Rect rect = this.f8568c;
        rect.top = 0;
        rect.bottom = height;
        if (z4 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f8568c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f8568c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f8568c;
        return O(i5, rect3.top, rect3.bottom);
    }

    public boolean y(int i5) {
        return this.f8590y.k(i5);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f8568c = new Rect();
        this.f8573h = true;
        this.f8574i = false;
        this.f8575j = null;
        this.f8576k = false;
        this.f8579n = true;
        this.f8583r = -1;
        this.f8584s = new int[2];
        this.f8585t = new int[2];
        d dVar = new d();
        this.f8564B = dVar;
        this.f8565C = new C1306o(getContext(), dVar);
        this.f8570e = androidx.core.widget.d.a(context, attributeSet);
        this.f8571f = androidx.core.widget.d.a(context, attributeSet);
        this.f8566a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        B();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8562F, i5, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f8589x = new F(this);
        this.f8590y = new C(this);
        setNestedScrollingEnabled(true);
        Q.k0(this, f8561E);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5) {
        if (getChildCount() <= 0) {
            super.addView(view, i5);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i5, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
