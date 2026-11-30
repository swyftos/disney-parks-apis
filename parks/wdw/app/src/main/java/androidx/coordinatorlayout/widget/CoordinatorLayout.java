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
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.o;
import androidx.core.view.r0;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import x4.i;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements a0, b0 {
    static final Class<?>[] CONSTRUCTOR_PARAMS;
    static final int EVENT_NESTED_SCROLL = 1;
    static final int EVENT_PRE_DRAW = 0;
    static final int EVENT_VIEW_REMOVED = 2;
    static final String TAG = "CoordinatorLayout";
    static final Comparator<View> TOP_SORTED_CHILDREN_COMPARATOR;
    private static final int TYPE_ON_INTERCEPT = 0;
    private static final int TYPE_ON_TOUCH = 1;
    static final String WIDGET_PACKAGE_NAME;
    static final ThreadLocal<Map<String, Constructor<c>>> sConstructors;
    private static final x4.g<Rect> sRectPool;
    private d0 mApplyWindowInsetsListener;
    private final int[] mBehaviorConsumed;
    private View mBehaviorTouchView;
    private final androidx.coordinatorlayout.widget.a<View> mChildDag;
    private final List<View> mDependencySortedChildren;
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private l1 mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final c0 mNestedScrollingParentHelper;
    private View mNestedScrollingTarget;
    private final int[] mNestedScrollingV2ConsumedCompat;
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;
    private g mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List<View> mTempDependenciesList;
    private final List<View> mTempList1;

    class a implements d0 {
        a() {
        }

        @Override // androidx.core.view.d0
        public l1 a(View view, l1 l1Var) {
            return CoordinatorLayout.this.setWindowInsets(l1Var);
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public static Object getTag(View view) {
            return ((f) view.getLayoutParams()).f7080r;
        }

        public static void setTag(View view, Object obj) {
            ((f) view.getLayoutParams()).f7080r = obj;
        }

        public boolean blocksInteractionBelow(CoordinatorLayout coordinatorLayout, V v5) {
            return getScrimOpacity(coordinatorLayout, v5) > 0.0f;
        }

        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, V v5, Rect rect) {
            return false;
        }

        public int getScrimColor(CoordinatorLayout coordinatorLayout, V v5) {
            return -16777216;
        }

        public float getScrimOpacity(CoordinatorLayout coordinatorLayout, V v5) {
            return 0.0f;
        }

        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, V v5, View view) {
            return false;
        }

        public l1 onApplyWindowInsets(CoordinatorLayout coordinatorLayout, V v5, l1 l1Var) {
            return l1Var;
        }

        public void onAttachedToLayoutParams(f fVar) {
        }

        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, V v5, View view) {
            return false;
        }

        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, V v5, View view) {
        }

        public void onDetachedFromLayoutParams() {
        }

        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
            return false;
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v5, int i6) {
            return false;
        }

        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, int i8, int i9) {
            return false;
        }

        public boolean onNestedFling(CoordinatorLayout coordinatorLayout, V v5, View view, float f6, float f7, boolean z5) {
            return false;
        }

        public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v5, View view, float f6, float f7) {
            return false;
        }

        @Deprecated
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int[] iArr) {
        }

        @Deprecated
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9) {
        }

        @Deprecated
        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6) {
        }

        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, V v5, Rect rect, boolean z5) {
            return false;
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v5, Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v5) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6) {
            return false;
        }

        @Deprecated
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view) {
        }

        public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int[] iArr, int i8) {
            if (i8 == 0) {
                onNestedPreScroll(coordinatorLayout, v5, view, i6, i7, iArr);
            }
        }

        @Deprecated
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9, int i10) {
            if (i10 == 0) {
                onNestedScroll(coordinatorLayout, v5, view, i6, i7, i8, i9);
            }
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6, int i7) {
            if (i7 == 0) {
                onNestedScrollAccepted(coordinatorLayout, v5, view, view2, i6);
            }
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6, int i7) {
            if (i7 == 0) {
                return onStartNestedScroll(coordinatorLayout, v5, view, view2, i6);
            }
            return false;
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view, int i6) {
            if (i6 == 0) {
                onStopNestedScroll(coordinatorLayout, v5, view);
            }
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
            onNestedScroll(coordinatorLayout, v5, view, i6, i7, i8, i9, i10);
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
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.mOnHierarchyChangeListener;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.onChildViewsChanged(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.mOnHierarchyChangeListener;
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
            CoordinatorLayout.this.onChildViewsChanged(0);
            return true;
        }
    }

    static class h implements Comparator<View> {
        h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fO = r0.O(view);
            float fO2 = r0.O(view2);
            if (fO > fO2) {
                return -1;
            }
            return fO < fO2 ? 1 : 0;
        }
    }

    static {
        Package r6 = CoordinatorLayout.class.getPackage();
        WIDGET_PACKAGE_NAME = r6 != null ? r6.getName() : null;
        TOP_SORTED_CHILDREN_COMPARATOR = new h();
        CONSTRUCTOR_PARAMS = new Class[]{Context.class, AttributeSet.class};
        sConstructors = new ThreadLocal<>();
        sRectPool = new i(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    private static Rect acquireTempRect() {
        Rect rectAcquire = sRectPool.acquire();
        return rectAcquire == null ? new Rect() : rectAcquire;
    }

    private static int clamp(int i6, int i7, int i8) {
        if (i6 < i7) {
            return i7;
        }
        return i6 > i8 ? i8 : i6;
    }

    private void constrainChildRect(f fVar, Rect rect, int i6, int i7) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i6) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i7) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i6 + iMax, i7 + iMax2);
    }

    private l1 dispatchApplyWindowInsetsToBehaviors(l1 l1Var) {
        c cVarF;
        if (l1Var.t()) {
            return l1Var;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (r0.w(childAt) && (cVarF = ((f) childAt.getLayoutParams()).f()) != null) {
                l1Var = cVarF.onApplyWindowInsets(this, childAt, l1Var);
                if (l1Var.t()) {
                    return l1Var;
                }
            }
        }
        return l1Var;
    }

    private void getDesiredAnchoredChildRectWithoutConstraints(View view, int i6, Rect rect, Rect rect2, f fVar, int i7, int i8) {
        int iWidth;
        int iHeight;
        int iB = o.b(resolveAnchoredChildGravity(fVar.f7065c), i6);
        int iB2 = o.b(resolveGravity(fVar.f7066d), i6);
        int i9 = iB & 7;
        int i10 = iB & 112;
        int i11 = iB2 & 7;
        int i12 = iB2 & 112;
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

    private int getKeyline(int i6) {
        int[] iArr = this.mKeylines;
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

    private void getTopSortedChildren(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i6) : i6));
        }
        Comparator<View> comparator = TOP_SORTED_CHILDREN_COMPARATOR;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean hasDependencies(View view) {
        return this.mChildDag.j(view);
    }

    private void layoutChild(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        Rect rectAcquireTempRect = acquireTempRect();
        rectAcquireTempRect.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.mLastInsets != null && r0.w(this) && !r0.w(view)) {
            rectAcquireTempRect.left += this.mLastInsets.l();
            rectAcquireTempRect.top += this.mLastInsets.n();
            rectAcquireTempRect.right -= this.mLastInsets.m();
            rectAcquireTempRect.bottom -= this.mLastInsets.k();
        }
        Rect rectAcquireTempRect2 = acquireTempRect();
        o.a(resolveGravity(fVar.f7065c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectAcquireTempRect, rectAcquireTempRect2, i6);
        view.layout(rectAcquireTempRect2.left, rectAcquireTempRect2.top, rectAcquireTempRect2.right, rectAcquireTempRect2.bottom);
        releaseTempRect(rectAcquireTempRect);
        releaseTempRect(rectAcquireTempRect2);
    }

    private void layoutChildWithAnchor(View view, View view2, int i6) {
        Rect rectAcquireTempRect = acquireTempRect();
        Rect rectAcquireTempRect2 = acquireTempRect();
        try {
            getDescendantRect(view2, rectAcquireTempRect);
            getDesiredAnchoredChildRect(view, i6, rectAcquireTempRect, rectAcquireTempRect2);
            view.layout(rectAcquireTempRect2.left, rectAcquireTempRect2.top, rectAcquireTempRect2.right, rectAcquireTempRect2.bottom);
        } finally {
            releaseTempRect(rectAcquireTempRect);
            releaseTempRect(rectAcquireTempRect2);
        }
    }

    private void layoutChildWithKeyline(View view, int i6, int i7) {
        int i8;
        f fVar = (f) view.getLayoutParams();
        int iB = o.b(resolveKeylineGravity(fVar.f7065c), i7);
        int i9 = iB & 7;
        int i10 = iB & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i7 == 1) {
            i6 = width - i6;
        }
        int keyline = getKeyline(i6) - measuredWidth;
        if (i9 == 1) {
            keyline += measuredWidth / 2;
        } else if (i9 == 5) {
            keyline += measuredWidth;
        }
        if (i10 != 16) {
            i8 = i10 != 80 ? 0 : measuredHeight;
        } else {
            i8 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(keyline, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private void offsetChildByInset(View view, Rect rect, int i6) {
        boolean z5;
        boolean z6;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        if (r0.T(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            Rect rectAcquireTempRect = acquireTempRect();
            Rect rectAcquireTempRect2 = acquireTempRect();
            rectAcquireTempRect2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (cVarF == null || !cVarF.getInsetDodgeRect(this, view, rectAcquireTempRect)) {
                rectAcquireTempRect.set(rectAcquireTempRect2);
            } else if (!rectAcquireTempRect2.contains(rectAcquireTempRect)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectAcquireTempRect.toShortString() + " | Bounds:" + rectAcquireTempRect2.toShortString());
            }
            releaseTempRect(rectAcquireTempRect2);
            if (rectAcquireTempRect.isEmpty()) {
                releaseTempRect(rectAcquireTempRect);
                return;
            }
            int iB = o.b(fVar.f7070h, i6);
            boolean z7 = true;
            if ((iB & 48) != 48 || (i11 = (rectAcquireTempRect.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f7072j) >= (i12 = rect.top)) {
                z5 = false;
            } else {
                setInsetOffsetY(view, i12 - i11);
                z5 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectAcquireTempRect.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f7072j) < (i10 = rect.bottom)) {
                setInsetOffsetY(view, height - i10);
                z5 = true;
            }
            if (!z5) {
                setInsetOffsetY(view, 0);
            }
            if ((iB & 3) != 3 || (i8 = (rectAcquireTempRect.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f7071i) >= (i9 = rect.left)) {
                z6 = false;
            } else {
                setInsetOffsetX(view, i9 - i8);
                z6 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectAcquireTempRect.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f7071i) >= (i7 = rect.right)) {
                z7 = z6;
            } else {
                setInsetOffsetX(view, width - i7);
            }
            if (!z7) {
                setInsetOffsetX(view, 0);
            }
            releaseTempRect(rectAcquireTempRect);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c parseBehavior(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = WIDGET_PACKAGE_NAME;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = sConstructors;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(CONSTRUCTOR_PARAMS);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e6) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e6);
        }
    }

    private boolean performIntercept(MotionEvent motionEvent, int i6) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.mTempList1;
        getTopSortedChildren(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zOnInterceptTouchEvent = false;
        boolean z5 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view = list.get(i7);
            f fVar = (f) view.getLayoutParams();
            c cVarF = fVar.f();
            if (!(zOnInterceptTouchEvent || z5) || actionMasked == 0) {
                if (!zOnInterceptTouchEvent && cVarF != null) {
                    if (i6 == 0) {
                        zOnInterceptTouchEvent = cVarF.onInterceptTouchEvent(this, view, motionEvent);
                    } else if (i6 == 1) {
                        zOnInterceptTouchEvent = cVarF.onTouchEvent(this, view, motionEvent);
                    }
                    if (zOnInterceptTouchEvent) {
                        this.mBehaviorTouchView = view;
                    }
                }
                boolean zC = fVar.c();
                boolean zI = fVar.i(this, view);
                z5 = zI && !zC;
                if (zI && !z5) {
                    break;
                }
            } else if (cVarF != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i6 == 0) {
                    cVarF.onInterceptTouchEvent(this, view, motionEventObtain);
                } else if (i6 == 1) {
                    cVarF.onTouchEvent(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zOnInterceptTouchEvent;
    }

    private void prepareChildren() {
        this.mDependencySortedChildren.clear();
        this.mChildDag.c();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f resolvedLayoutParams = getResolvedLayoutParams(childAt);
            resolvedLayoutParams.d(this, childAt);
            this.mChildDag.b(childAt);
            for (int i7 = 0; i7 < childCount; i7++) {
                if (i7 != i6) {
                    View childAt2 = getChildAt(i7);
                    if (resolvedLayoutParams.b(this, childAt, childAt2)) {
                        if (!this.mChildDag.d(childAt2)) {
                            this.mChildDag.b(childAt2);
                        }
                        this.mChildDag.a(childAt2, childAt);
                    }
                }
            }
        }
        this.mDependencySortedChildren.addAll(this.mChildDag.i());
        Collections.reverse(this.mDependencySortedChildren);
    }

    private static void releaseTempRect(Rect rect) {
        rect.setEmpty();
        sRectPool.a(rect);
    }

    private void resetTouchBehaviors(boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (cVarF != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z5) {
                    cVarF.onInterceptTouchEvent(this, childAt, motionEventObtain);
                } else {
                    cVarF.onTouchEvent(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            ((f) getChildAt(i7).getLayoutParams()).m();
        }
        this.mBehaviorTouchView = null;
        this.mDisallowInterceptReset = false;
    }

    private static int resolveAnchoredChildGravity(int i6) {
        if (i6 == 0) {
            return 17;
        }
        return i6;
    }

    private static int resolveGravity(int i6) {
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        return (i6 & 112) == 0 ? i6 | 48 : i6;
    }

    private static int resolveKeylineGravity(int i6) {
        if (i6 == 0) {
            return 8388661;
        }
        return i6;
    }

    private void setInsetOffsetX(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        int i7 = fVar.f7071i;
        if (i7 != i6) {
            r0.X(view, i6 - i7);
            fVar.f7071i = i6;
        }
    }

    private void setInsetOffsetY(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        int i7 = fVar.f7072j;
        if (i7 != i6) {
            r0.Y(view, i6 - i7);
            fVar.f7072j = i6;
        }
    }

    private void setupForInsets() {
        if (!r0.w(this)) {
            r0.A0(this, null);
            return;
        }
        if (this.mApplyWindowInsetsListener == null) {
            this.mApplyWindowInsetsListener = new a();
        }
        r0.A0(this, this.mApplyWindowInsetsListener);
        setSystemUiVisibility(1280);
    }

    void addPreDrawListener() {
        if (this.mIsAttachedToWindow) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        this.mNeedsPreDrawListener = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public void dispatchDependentViewsChanged(View view) {
        List listG = this.mChildDag.g(view);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (int i6 = 0; i6 < listG.size(); i6++) {
            View view2 = (View) listG.get(i6);
            c cVarF = ((f) view2.getLayoutParams()).f();
            if (cVarF != null) {
                cVarF.onDependentViewChanged(this, view2, view);
            }
        }
    }

    public boolean doViewsOverlap(View view, View view2) {
        boolean z5 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect rectAcquireTempRect = acquireTempRect();
        getChildRect(view, view.getParent() != this, rectAcquireTempRect);
        Rect rectAcquireTempRect2 = acquireTempRect();
        getChildRect(view2, view2.getParent() != this, rectAcquireTempRect2);
        try {
            if (rectAcquireTempRect.left <= rectAcquireTempRect2.right && rectAcquireTempRect.top <= rectAcquireTempRect2.bottom && rectAcquireTempRect.right >= rectAcquireTempRect2.left && rectAcquireTempRect.bottom >= rectAcquireTempRect2.top) {
                z5 = true;
            }
            return z5;
        } finally {
            releaseTempRect(rectAcquireTempRect);
            releaseTempRect(rectAcquireTempRect2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f7063a;
        if (cVar != null) {
            float scrimOpacity = cVar.getScrimOpacity(this, view);
            if (scrimOpacity > 0.0f) {
                if (this.mScrimPaint == null) {
                    this.mScrimPaint = new Paint();
                }
                this.mScrimPaint.setColor(fVar.f7063a.getScrimColor(this, view));
                this.mScrimPaint.setAlpha(clamp(Math.round(scrimOpacity * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.mScrimPaint);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mStatusBarBackground;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    void ensurePreDrawListener() {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            if (hasDependencies(getChildAt(i6))) {
                z5 = true;
                break;
            }
        }
        if (z5 != this.mNeedsPreDrawListener) {
            if (z5) {
                addPreDrawListener();
            } else {
                removePreDrawListener();
            }
        }
    }

    void getChildRect(View view, boolean z5, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z5) {
            getDescendantRect(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List<View> getDependencies(View view) {
        List<View> listH = this.mChildDag.h(view);
        this.mTempDependenciesList.clear();
        if (listH != null) {
            this.mTempDependenciesList.addAll(listH);
        }
        return this.mTempDependenciesList;
    }

    final List<View> getDependencySortedChildren() {
        prepareChildren();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    public List<View> getDependents(View view) {
        List listG = this.mChildDag.g(view);
        this.mTempDependenciesList.clear();
        if (listG != null) {
            this.mTempDependenciesList.addAll(listG);
        }
        return this.mTempDependenciesList;
    }

    void getDescendantRect(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    void getDesiredAnchoredChildRect(View view, int i6, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        getDesiredAnchoredChildRectWithoutConstraints(view, i6, rect, rect2, fVar, measuredWidth, measuredHeight);
        constrainChildRect(fVar, rect2, measuredWidth, measuredHeight);
    }

    void getLastChildRect(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    public final l1 getLastWindowInsets() {
        return this.mLastInsets;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.mNestedScrollingParentHelper.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    f getResolvedLayoutParams(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f7064b) {
            if (view instanceof b) {
                fVar.o(((b) view).getBehavior());
                fVar.f7064b = true;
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
            fVar.f7064b = true;
        }
        return fVar;
    }

    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    public boolean isPointInChildBounds(View view, int i6, int i7) {
        Rect rectAcquireTempRect = acquireTempRect();
        getDescendantRect(view, rectAcquireTempRect);
        try {
            return rectAcquireTempRect.contains(i6, i7);
        } finally {
            releaseTempRect(rectAcquireTempRect);
        }
    }

    void offsetChildToAnchor(View view, int i6) {
        c cVarF;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f7073k != null) {
            Rect rectAcquireTempRect = acquireTempRect();
            Rect rectAcquireTempRect2 = acquireTempRect();
            Rect rectAcquireTempRect3 = acquireTempRect();
            getDescendantRect(fVar.f7073k, rectAcquireTempRect);
            getChildRect(view, false, rectAcquireTempRect2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            getDesiredAnchoredChildRectWithoutConstraints(view, i6, rectAcquireTempRect, rectAcquireTempRect3, fVar, measuredWidth, measuredHeight);
            boolean z5 = (rectAcquireTempRect3.left == rectAcquireTempRect2.left && rectAcquireTempRect3.top == rectAcquireTempRect2.top) ? false : true;
            constrainChildRect(fVar, rectAcquireTempRect3, measuredWidth, measuredHeight);
            int i7 = rectAcquireTempRect3.left - rectAcquireTempRect2.left;
            int i8 = rectAcquireTempRect3.top - rectAcquireTempRect2.top;
            if (i7 != 0) {
                r0.X(view, i7);
            }
            if (i8 != 0) {
                r0.Y(view, i8);
            }
            if (z5 && (cVarF = fVar.f()) != null) {
                cVarF.onDependentViewChanged(this, view, fVar.f7073k);
            }
            releaseTempRect(rectAcquireTempRect);
            releaseTempRect(rectAcquireTempRect2);
            releaseTempRect(rectAcquireTempRect3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        resetTouchBehaviors(false);
        if (this.mNeedsPreDrawListener) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        if (this.mLastInsets == null && r0.w(this)) {
            r0.k0(this);
        }
        this.mIsAttachedToWindow = true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    final void onChildViewsChanged(int i6) {
        int i7;
        c cVarF;
        boolean zOnDependentViewChanged;
        int iZ = r0.z(this);
        int size = this.mDependencySortedChildren.size();
        Rect rectAcquireTempRect = acquireTempRect();
        Rect rectAcquireTempRect2 = acquireTempRect();
        Rect rectAcquireTempRect3 = acquireTempRect();
        for (int i8 = 0; i8 < size; i8++) {
            View view = this.mDependencySortedChildren.get(i8);
            f fVar = (f) view.getLayoutParams();
            if (i6 != 0 || view.getVisibility() != 8) {
                for (int i9 = 0; i9 < i8; i9++) {
                    if (fVar.f7074l == this.mDependencySortedChildren.get(i9)) {
                        offsetChildToAnchor(view, iZ);
                    }
                }
                getChildRect(view, true, rectAcquireTempRect2);
                if (fVar.f7069g != 0 && !rectAcquireTempRect2.isEmpty()) {
                    int iB = o.b(fVar.f7069g, iZ);
                    int i10 = iB & 112;
                    if (i10 == 48) {
                        rectAcquireTempRect.top = Math.max(rectAcquireTempRect.top, rectAcquireTempRect2.bottom);
                    } else if (i10 == 80) {
                        rectAcquireTempRect.bottom = Math.max(rectAcquireTempRect.bottom, getHeight() - rectAcquireTempRect2.top);
                    }
                    int i11 = iB & 7;
                    if (i11 == 3) {
                        rectAcquireTempRect.left = Math.max(rectAcquireTempRect.left, rectAcquireTempRect2.right);
                    } else if (i11 == 5) {
                        rectAcquireTempRect.right = Math.max(rectAcquireTempRect.right, getWidth() - rectAcquireTempRect2.left);
                    }
                }
                if (fVar.f7070h != 0 && view.getVisibility() == 0) {
                    offsetChildByInset(view, rectAcquireTempRect, iZ);
                }
                if (i6 != 2) {
                    getLastChildRect(view, rectAcquireTempRect3);
                    if (!rectAcquireTempRect3.equals(rectAcquireTempRect2)) {
                        recordLastChildRect(view, rectAcquireTempRect2);
                        for (i7 = i8 + 1; i7 < size; i7++) {
                            View view2 = this.mDependencySortedChildren.get(i7);
                            f fVar2 = (f) view2.getLayoutParams();
                            cVarF = fVar2.f();
                            if (cVarF == null && cVarF.layoutDependsOn(this, view2, view)) {
                                if (i6 == 0 && fVar2.g()) {
                                    fVar2.k();
                                } else {
                                    if (i6 != 2) {
                                        zOnDependentViewChanged = cVarF.onDependentViewChanged(this, view2, view);
                                    } else {
                                        cVarF.onDependentViewRemoved(this, view2, view);
                                        zOnDependentViewChanged = true;
                                    }
                                    if (i6 == 1) {
                                        fVar2.p(zOnDependentViewChanged);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i7 < size) {
                        View view3 = this.mDependencySortedChildren.get(i7);
                        f fVar3 = (f) view3.getLayoutParams();
                        cVarF = fVar3.f();
                        if (cVarF == null) {
                        }
                    }
                }
            }
        }
        releaseTempRect(rectAcquireTempRect);
        releaseTempRect(rectAcquireTempRect2);
        releaseTempRect(rectAcquireTempRect3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        resetTouchBehaviors(false);
        if (this.mNeedsPreDrawListener && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        View view = this.mNestedScrollingTarget;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.mIsAttachedToWindow = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.mDrawStatusBarBackground || this.mStatusBarBackground == null) {
            return;
        }
        l1 l1Var = this.mLastInsets;
        int iN = l1Var != null ? l1Var.n() : 0;
        if (iN > 0) {
            this.mStatusBarBackground.setBounds(0, 0, getWidth(), iN);
            this.mStatusBarBackground.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            resetTouchBehaviors(true);
        }
        boolean zPerformIntercept = performIntercept(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zPerformIntercept;
        }
        resetTouchBehaviors(true);
        return zPerformIntercept;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        c cVarF;
        int iZ = r0.z(this);
        int size = this.mDependencySortedChildren.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = this.mDependencySortedChildren.get(i10);
            if (view.getVisibility() != 8 && ((cVarF = ((f) view.getLayoutParams()).f()) == null || !cVarF.onLayoutChild(this, view, iZ))) {
                onLayoutChild(view, iZ);
            }
        }
    }

    public void onLayoutChild(View view, int i6) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f7073k;
        if (view2 != null) {
            layoutChildWithAnchor(view, view2, i6);
            return;
        }
        int i7 = fVar.f7067e;
        if (i7 >= 0) {
            layoutChildWithKeyline(view, i7, i6);
        } else {
            layoutChild(view, i6);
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
        boolean zOnMeasureChild;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.prepareChildren();
        coordinatorLayout.ensurePreDrawListener();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iZ = r0.z(coordinatorLayout);
        boolean z5 = iZ == 1;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z6 = coordinatorLayout.mLastInsets != null && r0.w(coordinatorLayout);
        int size3 = coordinatorLayout.mDependencySortedChildren.size();
        int i22 = 0;
        int iCombineMeasuredStates = 0;
        while (i22 < size3) {
            View view2 = coordinatorLayout.mDependencySortedChildren.get(i22);
            int i23 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i13 = size3;
                i9 = i22;
                i14 = paddingLeft;
                i11 = iZ;
                suggestedMinimumWidth = i23;
                i18 = paddingRight;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i24 = fVar.f7067e;
                if (i24 < 0 || mode == 0) {
                    i8 = suggestedMinimumHeight;
                } else {
                    int keyline = coordinatorLayout.getKeyline(i24);
                    int iB = o.b(resolveKeylineGravity(fVar.f7065c), iZ) & 7;
                    i8 = suggestedMinimumHeight;
                    if ((iB != 3 || z5) && !(iB == 5 && z5)) {
                        if ((iB == 5 && !z5) || (iB == 3 && z5)) {
                            iMax = Math.max(0, keyline - paddingLeft);
                        }
                        if (z6 || r0.w(view2)) {
                            iMakeMeasureSpec = i6;
                            iMakeMeasureSpec2 = i7;
                        } else {
                            int iL = coordinatorLayout.mLastInsets.l() + coordinatorLayout.mLastInsets.m();
                            int iN = coordinatorLayout.mLastInsets.n() + coordinatorLayout.mLastInsets.k();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iL, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iN, mode2);
                        }
                        cVarF = fVar.f();
                        if (cVarF != null) {
                            i13 = size3;
                            int i25 = iMakeMeasureSpec;
                            view = view2;
                            int i26 = i8;
                            i11 = iZ;
                            i12 = i26;
                            i14 = paddingLeft;
                            i15 = i23;
                            i18 = paddingRight;
                            i19 = iCombineMeasuredStates;
                            int i27 = iMakeMeasureSpec2;
                            zOnMeasureChild = cVarF.onMeasureChild(this, view, i25, i10, i27, 0);
                            i17 = i25;
                            i16 = i27;
                            if (zOnMeasureChild) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                            int iMax2 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i28 = i8;
                            i11 = iZ;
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
                        coordinatorLayout.onMeasureChild(view3, i17, i10, i16, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - keyline);
                    }
                    int i29 = i22;
                    i10 = iMax;
                    i9 = i29;
                    if (z6) {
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
                        i11 = iZ;
                        i12 = i211;
                        i14 = paddingLeft;
                        i15 = i23;
                        i18 = paddingRight;
                        i19 = iCombineMeasuredStates;
                        int i212 = iMakeMeasureSpec2;
                        zOnMeasureChild = cVarF.onMeasureChild(this, view, i210, i10, i212, 0);
                        i17 = i210;
                        i16 = i212;
                        if (zOnMeasureChild) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax4 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i213 = i8;
                        i11 = iZ;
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
                    coordinatorLayout.onMeasureChild(view4, i17, i10, i16, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax5 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i9 = i22;
                i10 = 0;
                if (z6) {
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
                    i11 = iZ;
                    i12 = i215;
                    i14 = paddingLeft;
                    i15 = i23;
                    i18 = paddingRight;
                    i19 = iCombineMeasuredStates;
                    int i216 = iMakeMeasureSpec2;
                    zOnMeasureChild = cVarF.onMeasureChild(this, view, i214, i10, i216, 0);
                    i17 = i214;
                    i16 = i216;
                    if (zOnMeasureChild) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax6 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i217 = i8;
                    i11 = iZ;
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
                coordinatorLayout.onMeasureChild(view5, i17, i10, i16, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i15, i20 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax7 = Math.max(i12, i21 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i19, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i22 = i9 + 1;
            paddingLeft = i14;
            paddingRight = i18;
            iZ = i11;
            size3 = i13;
        }
        int i30 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i6, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i7, i30 << 16));
    }

    public void onMeasureChild(View view, int i6, int i7, int i8, int i9) {
        measureChildWithMargins(view, i6, i7, i8, i9);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f8;
        float f9;
        boolean z6;
        int childCount = getChildCount();
        int i6 = 0;
        boolean zOnNestedFling = false;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f8 = f6;
                f9 = f7;
                z6 = z5;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (cVarF = fVar.f()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f8 = f6;
                    f9 = f7;
                    z6 = z5;
                    zOnNestedFling |= cVarF.onNestedFling(coordinatorLayout, childAt, view2, f8, f9, z6);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f8 = f6;
                    f9 = f7;
                    z6 = z5;
                }
            }
            i6++;
            this = coordinatorLayout;
            view = view2;
            f6 = f8;
            f7 = f9;
            z5 = z6;
        }
        CoordinatorLayout coordinatorLayout2 = this;
        if (zOnNestedFling) {
            coordinatorLayout2.onChildViewsChanged(1);
        }
        return zOnNestedFling;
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
        boolean zOnNestedPreFling = false;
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
                    zOnNestedPreFling |= cVarF.onNestedPreFling(coordinatorLayout, childAt, view2, f8, f9);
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
        return zOnNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        onNestedPreScroll(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        onNestedScroll(view, i6, i7, i8, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        onNestedScrollAccepted(view, view2, i6, 0);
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
        SparseArray<Parcelable> sparseArray = savedState.f7060c;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            c cVarF = getResolvedLayoutParams(childAt).f();
            if (id != -1 && cVarF != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVarF.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            c cVarF = ((f) childAt.getLayoutParams()).f();
            if (id != -1 && cVarF != null && (parcelableOnSaveInstanceState = cVarF.onSaveInstanceState(this, childAt)) != null) {
                sparseArray.append(id, parcelableOnSaveInstanceState);
            }
        }
        savedState.f7060c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return onStartNestedScroll(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zPerformIntercept;
        boolean zOnTouchEvent;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.mBehaviorTouchView == null) {
            zPerformIntercept = performIntercept(motionEvent, 1);
            if (!zPerformIntercept) {
                zOnTouchEvent = false;
            }
            motionEventObtain = null;
            if (this.mBehaviorTouchView == null) {
                zOnTouchEvent |= super.onTouchEvent(motionEvent);
            } else if (zPerformIntercept) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zOnTouchEvent;
            }
            resetTouchBehaviors(false);
            return zOnTouchEvent;
        }
        zPerformIntercept = false;
        c cVarF = ((f) this.mBehaviorTouchView.getLayoutParams()).f();
        if (cVarF != null) {
            zOnTouchEvent = cVarF.onTouchEvent(this, this.mBehaviorTouchView, motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        motionEventObtain = null;
        if (this.mBehaviorTouchView == null) {
            zOnTouchEvent |= super.onTouchEvent(motionEvent);
        } else if (zPerformIntercept) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        resetTouchBehaviors(false);
        return zOnTouchEvent;
    }

    void recordLastChildRect(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void removePreDrawListener() {
        if (this.mIsAttachedToWindow && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        this.mNeedsPreDrawListener = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        c cVarF = ((f) view.getLayoutParams()).f();
        if (cVarF == null || !cVarF.onRequestChildRectangleOnScreen(this, view, rect, z5)) {
            return super.requestChildRectangleOnScreen(view, rect, z5);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (!z5 || this.mDisallowInterceptReset) {
            return;
        }
        resetTouchBehaviors(false);
        this.mDisallowInterceptReset = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z5) {
        super.setFitsSystemWindows(z5);
        setupForInsets();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.mOnHierarchyChangeListener = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.mStatusBarBackground;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.mStatusBarBackground = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.mStatusBarBackground.setState(getDrawableState());
                }
                n4.a.m(this.mStatusBarBackground, r0.z(this));
                this.mStatusBarBackground.setVisible(getVisibility() == 0, false);
                this.mStatusBarBackground.setCallback(this);
            }
            r0.e0(this);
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
        boolean z5 = i6 == 0;
        Drawable drawable = this.mStatusBarBackground;
        if (drawable == null || drawable.isVisible() == z5) {
            return;
        }
        this.mStatusBarBackground.setVisible(z5, false);
    }

    final l1 setWindowInsets(l1 l1Var) {
        if (x4.d.a(this.mLastInsets, l1Var)) {
            return l1Var;
        }
        this.mLastInsets = l1Var;
        boolean z5 = false;
        boolean z6 = l1Var != null && l1Var.n() > 0;
        this.mDrawStatusBarBackground = z6;
        if (!z6 && getBackground() == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        l1 l1VarDispatchApplyWindowInsetsToBehaviors = dispatchApplyWindowInsetsToBehaviors(l1Var);
        requestLayout();
        return l1VarDispatchApplyWindowInsetsToBehaviors;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mStatusBarBackground;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h4.a.coordinatorLayoutStyle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // androidx.core.view.a0
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        c cVarF;
        int childCount = getChildCount();
        boolean z5 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i8) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.onNestedPreScroll(this, childAt, view, i6, i7, iArr2, i8);
                    int[] iArr3 = this.mBehaviorConsumed;
                    iMax = i6 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    iMax2 = i7 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z5) {
            onChildViewsChanged(1);
        }
    }

    @Override // androidx.core.view.a0
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        onNestedScroll(view, i6, i7, i8, i9, 0, this.mNestedScrollingV2ConsumedCompat);
    }

    @Override // androidx.core.view.a0
    public void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        c cVarF;
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i8;
        int i9;
        this.mNestedScrollingParentHelper.c(view, view2, i6, i7);
        this.mNestedScrollingTarget = view2;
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
                cVarF.onNestedScrollAccepted(coordinatorLayout, childAt, view3, view4, i8, i9);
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

    @Override // androidx.core.view.a0
    public boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVarF = fVar.f();
                if (cVarF != null) {
                    boolean zOnStartNestedScroll = cVarF.onStartNestedScroll(this, childAt, view, view2, i6, i7);
                    z5 |= zOnStartNestedScroll;
                    fVar.r(i7, zOnStartNestedScroll);
                } else {
                    fVar.r(i7, false);
                }
            }
        }
        return z5;
    }

    @Override // androidx.core.view.a0
    public void onStopNestedScroll(View view, int i6) {
        this.mNestedScrollingParentHelper.e(view, i6);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i6)) {
                c cVarF = fVar.f();
                if (cVarF != null) {
                    cVarF.onStopNestedScroll(this, childAt, view, i6);
                }
                fVar.l(i6);
                fVar.k();
            }
        }
        this.mNestedScrollingTarget = null;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i6);
        this.mDependencySortedChildren = new ArrayList();
        this.mChildDag = new androidx.coordinatorlayout.widget.a<>();
        this.mTempList1 = new ArrayList();
        this.mTempDependenciesList = new ArrayList();
        this.mBehaviorConsumed = new int[2];
        this.mNestedScrollingV2ConsumedCompat = new int[2];
        this.mNestedScrollingParentHelper = new c0(this);
        if (i6 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h4.c.CoordinatorLayout, 0, h4.b.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h4.c.CoordinatorLayout, i6, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i6 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, h4.c.CoordinatorLayout, attributeSet, typedArray, 0, h4.b.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, h4.c.CoordinatorLayout, attributeSet, typedArray, i6, 0);
        }
        int resourceId = typedArray.getResourceId(h4.c.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.mKeylines = resources.getIntArray(resourceId);
            float f6 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.mKeylines.length;
            for (int i7 = 0; i7 < length; i7++) {
                int[] iArr = coordinatorLayout.mKeylines;
                iArr[i7] = (int) (iArr[i7] * f6);
            }
        }
        coordinatorLayout.mStatusBarBackground = typedArray.getDrawable(h4.c.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        coordinatorLayout.setupForInsets();
        super.setOnHierarchyChangeListener(coordinatorLayout.new e());
        if (r0.x(coordinatorLayout) == 0) {
            r0.v0(coordinatorLayout, 1);
        }
    }

    @Override // android.view.ViewGroup
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // androidx.core.view.b0
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        c cVarF;
        int childCount = getChildCount();
        boolean z5 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i10) && (cVarF = fVar.f()) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarF.onNestedScroll(this, childAt, view, i6, i7, i8, i9, i10, iArr2);
                    int[] iArr3 = this.mBehaviorConsumed;
                    iMax = i8 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    iMax2 = i9 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z5) {
            onChildViewsChanged(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new f((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new f(layoutParams);
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SparseArray<Parcelable> f7060c;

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
            this.f7060c = new SparseArray<>(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                this.f7060c.append(iArr[i7], parcelableArray[i7]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            SparseArray<Parcelable> sparseArray = this.f7060c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr[i7] = this.f7060c.keyAt(i7);
                parcelableArr[i7] = this.f7060c.valueAt(i7);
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
        c f7063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f7064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f7066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f7067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7070h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f7071i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f7072j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f7073k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f7074l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f7075m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f7076n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f7077o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f7078p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f7079q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f7080r;

        public f(int i6, int i7) {
            super(i6, i7);
            this.f7064b = false;
            this.f7065c = 0;
            this.f7066d = 0;
            this.f7067e = -1;
            this.f7068f = -1;
            this.f7069g = 0;
            this.f7070h = 0;
            this.f7079q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f7068f);
            this.f7073k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f7074l = null;
                    this.f7073k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f7068f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f7074l = null;
                this.f7073k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f7074l = null;
                    this.f7073k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f7074l = viewFindViewById;
        }

        private boolean s(View view, int i6) {
            int iB = o.b(((f) view.getLayoutParams()).f7069g, i6);
            return iB != 0 && (o.b(this.f7070h, i6) & iB) == iB;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f7073k.getId() != this.f7068f) {
                return false;
            }
            View view2 = this.f7073k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f7074l = null;
                    this.f7073k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f7074l = view2;
            return true;
        }

        boolean a() {
            return this.f7073k == null && this.f7068f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f7074l || s(view2, r0.z(coordinatorLayout))) {
                return true;
            }
            c cVar = this.f7063a;
            return cVar != null && cVar.layoutDependsOn(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f7063a == null) {
                this.f7075m = false;
            }
            return this.f7075m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f7068f == -1) {
                this.f7074l = null;
                this.f7073k = null;
                return null;
            }
            if (this.f7073k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f7073k;
        }

        public int e() {
            return this.f7068f;
        }

        public c f() {
            return this.f7063a;
        }

        boolean g() {
            return this.f7078p;
        }

        Rect h() {
            return this.f7079q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z5 = this.f7075m;
            if (z5) {
                return true;
            }
            c cVar = this.f7063a;
            boolean zBlocksInteractionBelow = (cVar != null ? cVar.blocksInteractionBelow(coordinatorLayout, view) : false) | z5;
            this.f7075m = zBlocksInteractionBelow;
            return zBlocksInteractionBelow;
        }

        boolean j(int i6) {
            if (i6 == 0) {
                return this.f7076n;
            }
            if (i6 != 1) {
                return false;
            }
            return this.f7077o;
        }

        void k() {
            this.f7078p = false;
        }

        void l(int i6) {
            r(i6, false);
        }

        void m() {
            this.f7075m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f7063a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.onDetachedFromLayoutParams();
                }
                this.f7063a = cVar;
                this.f7080r = null;
                this.f7064b = true;
                if (cVar != null) {
                    cVar.onAttachedToLayoutParams(this);
                }
            }
        }

        void p(boolean z5) {
            this.f7078p = z5;
        }

        void q(Rect rect) {
            this.f7079q.set(rect);
        }

        void r(int i6, boolean z5) {
            if (i6 == 0) {
                this.f7076n = z5;
            } else {
                if (i6 != 1) {
                    return;
                }
                this.f7077o = z5;
            }
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7064b = false;
            this.f7065c = 0;
            this.f7066d = 0;
            this.f7067e = -1;
            this.f7068f = -1;
            this.f7069g = 0;
            this.f7070h = 0;
            this.f7079q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h4.c.CoordinatorLayout_Layout);
            this.f7065c = typedArrayObtainStyledAttributes.getInteger(h4.c.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f7068f = typedArrayObtainStyledAttributes.getResourceId(h4.c.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f7066d = typedArrayObtainStyledAttributes.getInteger(h4.c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f7067e = typedArrayObtainStyledAttributes.getInteger(h4.c.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f7069g = typedArrayObtainStyledAttributes.getInt(h4.c.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f7070h = typedArrayObtainStyledAttributes.getInt(h4.c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(h4.c.CoordinatorLayout_Layout_layout_behavior);
            this.f7064b = zHasValue;
            if (zHasValue) {
                this.f7063a = CoordinatorLayout.parseBehavior(context, attributeSet, typedArrayObtainStyledAttributes.getString(h4.c.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f7063a;
            if (cVar != null) {
                cVar.onAttachedToLayoutParams(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f7064b = false;
            this.f7065c = 0;
            this.f7066d = 0;
            this.f7067e = -1;
            this.f7068f = -1;
            this.f7069g = 0;
            this.f7070h = 0;
            this.f7079q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7064b = false;
            this.f7065c = 0;
            this.f7066d = 0;
            this.f7067e = -1;
            this.f7068f = -1;
            this.f7069g = 0;
            this.f7070h = 0;
            this.f7079q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7064b = false;
            this.f7065c = 0;
            this.f7066d = 0;
            this.f7067e = -1;
            this.f7068f = -1;
            this.f7069g = 0;
            this.f7070h = 0;
            this.f7079q = new Rect();
        }
    }
}
