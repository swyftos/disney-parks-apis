package com.disney.wdpro.support.views;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class k0 {
    private static final int BASE_SETTLE_DURATION = 256;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    private static final int EDGE_SIZE = 20;
    public static final int EDGE_TOP = 4;
    public static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final Interpolator sInterpolator = new Interpolator() { // from class: com.disney.wdpro.support.views.i0
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return k0.b(f);
        }
    };
    private final a mCallback;
    private View mCapturedView;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private final int mEdgeSize;
    private int[] mInitialEdgesTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private final float mMaxVelocity;
    private float mMinVelocity;
    private final ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private final OverScroller mScroller;
    private int mTouchSlop;
    private int mTrackingEdges;
    private VelocityTracker mVelocityTracker;
    private int mActivePointerId = -1;
    private final Runnable mSetIdleRunnable = new Runnable() { // from class: com.disney.wdpro.support.views.j0
        @Override // java.lang.Runnable
        public final void run() {
            this.a.C();
        }
    };

    public static abstract class a {
        private static final int DEFAULT_HORIZONTAL = 0;
        private static final int DEFAULT_VERTICAL = 0;

        public int a(View view, int i, int i2) {
            return 0;
        }

        public abstract int b(View view, int i, int i2);

        public int c(int i) {
            return i;
        }

        public int d(View view) {
            return 0;
        }

        public abstract int e(View view);

        public void f(int i, int i2) {
        }

        public boolean g(int i) {
            return false;
        }

        public void h(int i, int i2) {
        }

        public abstract void i(View view, int i);

        public abstract void j(int i);

        public abstract void k(View view, int i, int i2, int i3, int i4);

        public abstract void l(View view, float f, float f2);

        public abstract boolean m(View view, int i);
    }

    private k0(Context context, ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.mParentView = viewGroup;
        this.mCallback = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mEdgeSize = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMaxVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mMinVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mScroller = new OverScroller(context, interpolator == null ? sInterpolator : interpolator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        M(0);
    }

    private void E(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int pointerId = motionEvent.getPointerId(0);
        View viewU = u((int) x, (int) y);
        K(x, y, pointerId);
        V(viewU, pointerId);
        int i = this.mInitialEdgesTouched[pointerId];
        int i2 = this.mTrackingEdges;
        if ((i & i2) != 0) {
            this.mCallback.h(i & i2, pointerId);
        }
    }

    private void F(MotionEvent motionEvent) {
        if (this.mDragState == 1) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.mLastMotionX;
            int i = this.mActivePointerId;
            int i2 = (int) (x - fArr[i]);
            int i3 = (int) (y - this.mLastMotionY[i]);
            s(this.mCapturedView.getLeft() + i2, this.mCapturedView.getTop() + i3, i2, i3);
            L(motionEvent);
            return;
        }
        int pointerCount = motionEvent.getPointerCount();
        for (int i4 = 0; i4 < pointerCount; i4++) {
            int pointerId = motionEvent.getPointerId(i4);
            float x2 = motionEvent.getX(i4);
            float y2 = motionEvent.getY(i4);
            float f = x2 - this.mInitialMotionX[pointerId];
            float f2 = y2 - this.mInitialMotionY[pointerId];
            J(f, f2, pointerId);
            if (this.mDragState == 1) {
                break;
            }
            View viewU = u((int) this.mInitialMotionX[pointerId], (int) this.mInitialMotionY[pointerId]);
            if (g(viewU, f, f2) && V(viewU, pointerId)) {
                break;
            }
        }
        L(motionEvent);
    }

    private void G(MotionEvent motionEvent, int i) {
        int pointerId = motionEvent.getPointerId(i);
        float x = motionEvent.getX(i);
        float y = motionEvent.getY(i);
        K(x, y, pointerId);
        if (this.mDragState != 0) {
            if (z((int) x, (int) y)) {
                V(this.mCapturedView, pointerId);
            }
        } else {
            V(u((int) x, (int) y), pointerId);
            int i2 = this.mInitialEdgesTouched[pointerId];
            int i3 = this.mTrackingEdges;
            if ((i2 & i3) != 0) {
                this.mCallback.h(i2 & i3, pointerId);
            }
        }
    }

    private void H(MotionEvent motionEvent, int i) {
        int i2;
        int pointerId = motionEvent.getPointerId(i);
        if (this.mDragState == 1 && pointerId == this.mActivePointerId) {
            int pointerCount = motionEvent.getPointerCount();
            int i3 = 0;
            while (true) {
                if (i3 >= pointerCount) {
                    i2 = -1;
                    break;
                }
                int pointerId2 = motionEvent.getPointerId(i3);
                if (pointerId2 != this.mActivePointerId) {
                    View viewU = u((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                    View view = this.mCapturedView;
                    if (viewU == view && V(view, pointerId2)) {
                        i2 = this.mActivePointerId;
                        break;
                    }
                }
                i3++;
            }
            if (i2 == -1) {
                I();
            }
        }
        k(pointerId);
    }

    private void I() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        q(h(this.mVelocityTracker.getXVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity), h(this.mVelocityTracker.getYVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.support.views.k0$a] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void J(float f, float f2, int i) {
        int i2;
        boolean zF = f(f, f2, i, 1);
        ?? r0 = zF;
        if (f(f2, f, i, 4)) {
            r0 = (zF ? 1 : 0) | 4;
        }
        ?? r1 = r0;
        if (f(f, f2, i, 2)) {
            r1 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r2 = r1;
        if (f(f2, f, i, 8)) {
            i2 = (r1 == true ? 1 : 0) | 8;
        }
        if (r2 == 0) {
            r2 = i2;
            return;
        }
        r2 = i2;
        int[] iArr = this.mEdgeDragsInProgress;
        iArr[i] = (iArr[i] | r2) == true ? 1 : 0;
        this.mCallback.f(r2, i);
    }

    private void K(float f, float f2, int i) {
        t(i);
        float[] fArr = this.mInitialMotionX;
        this.mLastMotionX[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.mInitialMotionY;
        this.mLastMotionY[i] = f2;
        fArr2[i] = f2;
        this.mInitialEdgesTouched[i] = w((int) f, (int) f2);
        this.mPointersDown |= 1 << i;
    }

    private void L(MotionEvent motionEvent) {
        float[] fArr;
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            float x = motionEvent.getX(i);
            float y = motionEvent.getY(i);
            float[] fArr2 = this.mLastMotionX;
            if (fArr2 != null && (fArr = this.mLastMotionY) != null && fArr2.length > pointerId && fArr.length > pointerId) {
                fArr2[pointerId] = x;
                fArr[pointerId] = y;
            }
        }
    }

    private void Q(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int pointerId = motionEvent.getPointerId(0);
        K(x, y, pointerId);
        View viewU = u((int) x, (int) y);
        if (viewU == this.mCapturedView && this.mDragState == 2) {
            V(viewU, pointerId);
        }
        int i = this.mInitialEdgesTouched[pointerId];
        int i2 = this.mTrackingEdges;
        if ((i & i2) != 0) {
            this.mCallback.h(i & i2, pointerId);
        }
    }

    private void R(MotionEvent motionEvent) {
        View viewU;
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount && this.mInitialMotionX != null && this.mInitialMotionY != null; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (pointerId < this.mInitialMotionX.length && pointerId < this.mInitialMotionY.length) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                float f = x - this.mInitialMotionX[pointerId];
                float f2 = y - this.mInitialMotionY[pointerId];
                J(f, f2, pointerId);
                if (this.mDragState == 1 || ((viewU = u((int) this.mInitialMotionX[pointerId], (int) this.mInitialMotionY[pointerId])) != null && g(viewU, f, f2) && V(viewU, pointerId))) {
                    break;
                }
            }
        }
        L(motionEvent);
    }

    private void S(MotionEvent motionEvent, int i) {
        View viewU;
        int pointerId = motionEvent.getPointerId(i);
        float x = motionEvent.getX(i);
        float y = motionEvent.getY(i);
        K(x, y, pointerId);
        int i2 = this.mDragState;
        if (i2 != 0) {
            if (i2 == 2 && (viewU = u((int) x, (int) y)) == this.mCapturedView) {
                V(viewU, pointerId);
                return;
            }
            return;
        }
        int i3 = this.mInitialEdgesTouched[pointerId];
        int i4 = this.mTrackingEdges;
        if ((i3 & i4) != 0) {
            this.mCallback.h(i3 & i4, pointerId);
        }
    }

    private void T(MotionEvent motionEvent, int i) {
        k(motionEvent.getPointerId(i));
    }

    public static /* synthetic */ float b(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }

    private boolean f(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.mInitialEdgesTouched[i] & i2) == i2 && (this.mTrackingEdges & i2) != 0 && (this.mEdgeDragsLocked[i] & i2) != i2 && (this.mEdgeDragsInProgress[i] & i2) != i2) {
            int i3 = this.mTouchSlop;
            if (fAbs > i3 || fAbs2 > i3) {
                if (fAbs < fAbs2 * 0.5f && this.mCallback.g(i2)) {
                    int[] iArr = this.mEdgeDragsLocked;
                    iArr[i] = iArr[i] | i2;
                    return false;
                }
                if ((this.mEdgeDragsInProgress[i] & i2) == 0 && fAbs > this.mTouchSlop) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean g(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.mCallback.d(view) > 0;
        boolean z2 = this.mCallback.e(view) > 0;
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i = this.mTouchSlop;
            return f3 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f) > ((float) this.mTouchSlop);
        }
        return z2 && Math.abs(f2) > ((float) this.mTouchSlop);
    }

    private float h(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            return f > 0.0f ? f3 : -f3;
        }
        return f;
    }

    private int i(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i > 0 ? i3 : -i3;
        }
        return i;
    }

    private void j() {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.mInitialMotionY, 0.0f);
        Arrays.fill(this.mLastMotionX, 0.0f);
        Arrays.fill(this.mLastMotionY, 0.0f);
        Arrays.fill(this.mInitialEdgesTouched, 0);
        Arrays.fill(this.mEdgeDragsInProgress, 0);
        Arrays.fill(this.mEdgeDragsLocked, 0);
        this.mPointersDown = 0;
    }

    private void k(int i) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= i) {
            return;
        }
        fArr[i] = 0.0f;
        this.mInitialMotionY[i] = 0.0f;
        this.mLastMotionX[i] = 0.0f;
        this.mLastMotionY[i] = 0.0f;
        this.mInitialEdgesTouched[i] = 0;
        this.mEdgeDragsInProgress[i] = 0;
        this.mEdgeDragsLocked[i] = 0;
        this.mPointersDown = (~(1 << i)) & this.mPointersDown;
    }

    private int l(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.mParentView.getWidth();
        float f = width / 2;
        float fR = f + (r(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fR / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    private int m(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int i5 = i(i3, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int i6 = i(i4, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(i5);
        int iAbs4 = Math.abs(i6);
        int i7 = iAbs3 + iAbs4;
        int i8 = iAbs + iAbs2;
        if (i5 != 0) {
            f = iAbs3;
            f2 = i7;
        } else {
            f = iAbs;
            f2 = i8;
        }
        float f5 = f / f2;
        if (i6 != 0) {
            f3 = iAbs4;
            f4 = i7;
        } else {
            f3 = iAbs2;
            f4 = i8;
        }
        return (int) ((l(i, i5, this.mCallback.d(view)) * f5) + (l(i2, i6, this.mCallback.e(view)) * (f3 / f4)));
    }

    public static k0 o(ViewGroup viewGroup, float f, Interpolator interpolator, a aVar) {
        k0 k0VarP = p(viewGroup, interpolator, aVar);
        k0VarP.mTouchSlop = (int) (k0VarP.mTouchSlop * (1.0f / f));
        return k0VarP;
    }

    public static k0 p(ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        return new k0(viewGroup.getContext(), viewGroup, interpolator, aVar);
    }

    private void q(float f, float f2) {
        this.mReleaseInProgress = true;
        this.mCallback.l(this.mCapturedView, f, f2);
        this.mReleaseInProgress = false;
        if (this.mDragState == 1) {
            M(0);
        }
    }

    private float r(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    private void s(int i, int i2, int i3, int i4) {
        int left = this.mCapturedView.getLeft();
        int top = this.mCapturedView.getTop();
        if (i3 != 0) {
            i = this.mCallback.a(this.mCapturedView, i, i3);
            this.mCapturedView.offsetLeftAndRight(i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.mCallback.b(this.mCapturedView, i2, i4);
            this.mCapturedView.offsetTopAndBottom(i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.mCallback.k(this.mCapturedView, i5, i6, i5 - left, i6 - top);
    }

    private void t(int i) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.mInitialMotionY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.mLastMotionX;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.mLastMotionY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.mInitialEdgesTouched;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.mEdgeDragsInProgress;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.mEdgeDragsLocked;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.mInitialMotionX = fArr2;
            this.mInitialMotionY = fArr3;
            this.mLastMotionX = fArr4;
            this.mLastMotionY = fArr5;
            this.mInitialEdgesTouched = iArr;
            this.mEdgeDragsInProgress = iArr2;
            this.mEdgeDragsLocked = iArr3;
        }
    }

    private boolean v(int i, int i2, int i3, int i4) {
        int left = this.mCapturedView.getLeft();
        int top = this.mCapturedView.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.mScroller.abortAnimation();
            M(0);
            return false;
        }
        this.mScroller.startScroll(left, top, i5, i6, m(this.mCapturedView, i5, i6, i3, i4));
        M(2);
        return true;
    }

    private int w(int i, int i2) {
        int i3 = i < this.mParentView.getLeft() + this.mEdgeSize ? 1 : 0;
        if (i2 < this.mParentView.getTop() + this.mEdgeSize) {
            i3 |= 4;
        }
        if (i > this.mParentView.getRight() - this.mEdgeSize) {
            i3 |= 2;
        }
        return i2 > this.mParentView.getBottom() - this.mEdgeSize ? i3 | 8 : i3;
    }

    public boolean A() {
        return this.mDragState == 1;
    }

    public boolean B(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    public void D(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            d();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            E(motionEvent);
            return;
        }
        if (actionMasked == 1) {
            if (this.mDragState == 1) {
                I();
            }
            d();
        } else {
            if (actionMasked == 2) {
                F(motionEvent);
                return;
            }
            if (actionMasked == 3) {
                if (this.mDragState == 1) {
                    q(0.0f, 0.0f);
                }
                d();
            } else if (actionMasked == 5) {
                G(motionEvent, actionIndex);
            } else {
                if (actionMasked != 6) {
                    return;
                }
                H(motionEvent, actionIndex);
            }
        }
    }

    void M(int i) {
        if (this.mDragState != i) {
            this.mDragState = i;
            this.mCallback.j(i);
            if (this.mDragState == 0) {
                this.mCapturedView = null;
            }
        }
    }

    public void N(float f) {
        this.mMinVelocity = f;
    }

    public boolean O(int i, int i2) {
        if (this.mReleaseInProgress) {
            return v(i, i2, (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public boolean P(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            d();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            Q(motionEvent);
        } else if (actionMasked == 1) {
            d();
        } else if (actionMasked == 2) {
            R(motionEvent);
        } else if (actionMasked == 3) {
            d();
        } else if (actionMasked == 5) {
            S(motionEvent, actionIndex);
        } else if (actionMasked == 6) {
            T(motionEvent, actionIndex);
        }
        return this.mDragState == 1;
    }

    public boolean U(View view, int i, int i2) {
        this.mCapturedView = view;
        this.mActivePointerId = -1;
        return v(i, i2, 0, 0);
    }

    boolean V(View view, int i) {
        if (view == this.mCapturedView && this.mActivePointerId == i) {
            return true;
        }
        if (view == null || !this.mCallback.m(view, i)) {
            return false;
        }
        this.mActivePointerId = i;
        e(view, i);
        return true;
    }

    public void c() {
        d();
        if (this.mDragState == 2) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mScroller.abortAnimation();
            int currX2 = this.mScroller.getCurrX();
            int currY2 = this.mScroller.getCurrY();
            this.mCallback.k(this.mCapturedView, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        M(0);
    }

    public void d() {
        this.mActivePointerId = -1;
        j();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public void e(View view, int i) {
        if (view.getParent() == this.mParentView) {
            this.mCapturedView = view;
            this.mActivePointerId = i;
            this.mCallback.i(view, i);
            M(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.mParentView + ")");
    }

    public boolean n(boolean z) {
        if (this.mCapturedView != null && this.mDragState == 2) {
            boolean zComputeScrollOffset = this.mScroller.computeScrollOffset();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            int left = currX - this.mCapturedView.getLeft();
            int top = currY - this.mCapturedView.getTop();
            if (!zComputeScrollOffset && top != 0) {
                this.mCapturedView.setTop(0);
                return true;
            }
            if (left != 0) {
                this.mCapturedView.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.mCapturedView.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.mCallback.k(this.mCapturedView, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.mScroller.getFinalX() && currY == this.mScroller.getFinalY()) {
                this.mScroller.abortAnimation();
                zComputeScrollOffset = this.mScroller.isFinished();
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.mParentView.post(this.mSetIdleRunnable);
                } else {
                    M(0);
                }
            }
            if (this.mDragState == 2) {
                return true;
            }
        }
        return false;
    }

    public View u(int i, int i2) {
        for (int childCount = this.mParentView.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.mParentView.getChildAt(this.mCallback.c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int x() {
        return this.mTouchSlop;
    }

    public int y() {
        return this.mDragState;
    }

    public boolean z(int i, int i2) {
        return B(this.mCapturedView, i, i2);
    }
}
