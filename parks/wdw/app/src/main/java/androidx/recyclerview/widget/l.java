package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.r0;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class l extends RecyclerView.p implements RecyclerView.s {
    private f A;
    private Rect C;
    private long D;
    float d;
    float e;
    private float f;
    private float g;
    float h;
    float i;
    private float j;
    private float k;
    e m;
    int o;
    private int q;
    RecyclerView r;
    VelocityTracker t;
    private List<RecyclerView.g0> u;
    private List<Integer> v;
    GestureDetector z;
    final List<View> a = new ArrayList();
    private final float[] b = new float[2];
    RecyclerView.g0 c = null;
    int l = -1;
    private int n = 0;
    List<g> p = new ArrayList();
    final Runnable s = new a();
    private RecyclerView.l w = null;
    View x = null;
    int y = -1;
    private final RecyclerView.u B = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            if (lVar.c == null || !lVar.t()) {
                return;
            }
            l lVar2 = l.this;
            RecyclerView.g0 g0Var = lVar2.c;
            if (g0Var != null) {
                lVar2.o(g0Var);
            }
            l lVar3 = l.this;
            lVar3.r.removeCallbacks(lVar3.s);
            r0.f0(l.this.r, this);
        }
    }

    class b implements RecyclerView.u {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            g gVarH;
            l.this.z.onTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                l.this.l = motionEvent.getPointerId(0);
                l.this.d = motionEvent.getX();
                l.this.e = motionEvent.getY();
                l.this.p();
                l lVar = l.this;
                if (lVar.c == null && (gVarH = lVar.h(motionEvent)) != null) {
                    l lVar2 = l.this;
                    lVar2.d -= gVarH.j;
                    lVar2.e -= gVarH.k;
                    lVar2.g(gVarH.e, true);
                    if (l.this.a.remove(gVarH.e.itemView)) {
                        l lVar3 = l.this;
                        lVar3.m.clearView(lVar3.r, gVarH.e);
                    }
                    l.this.u(gVarH.e, gVarH.f);
                    l lVar4 = l.this;
                    lVar4.z(motionEvent, lVar4.o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                l lVar5 = l.this;
                lVar5.l = -1;
                lVar5.u(null, 0);
            } else {
                int i = l.this.l;
                if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    l.this.d(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = l.this.t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return l.this.c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
            if (z) {
                l.this.u(null, 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            l.this.z.onTouchEvent(motionEvent);
            VelocityTracker velocityTracker = l.this.t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (l.this.l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(l.this.l);
            if (iFindPointerIndex >= 0) {
                l.this.d(actionMasked, motionEvent, iFindPointerIndex);
            }
            l lVar = l.this;
            RecyclerView.g0 g0Var = lVar.c;
            if (g0Var == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        lVar.z(motionEvent, lVar.o, iFindPointerIndex);
                        l.this.o(g0Var);
                        l lVar2 = l.this;
                        lVar2.r.removeCallbacks(lVar2.s);
                        l.this.s.run();
                        l.this.r.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    l lVar3 = l.this;
                    if (pointerId == lVar3.l) {
                        lVar3.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        l lVar4 = l.this;
                        lVar4.z(motionEvent, lVar4.o, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = lVar.t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            l.this.u(null, 0);
            l.this.l = -1;
        }
    }

    class c extends g {
        final /* synthetic */ int o;
        final /* synthetic */ RecyclerView.g0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.g0 g0Var, int i, int i2, float f, float f2, float f3, float f4, int i3, RecyclerView.g0 g0Var2) {
            super(g0Var, i, i2, f, f2, f3, f4);
            this.o = i3;
            this.p = g0Var2;
        }

        @Override // androidx.recyclerview.widget.l.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.l) {
                return;
            }
            if (this.o <= 0) {
                l lVar = l.this;
                lVar.m.clearView(lVar.r, this.p);
            } else {
                l.this.a.add(this.p.itemView);
                this.i = true;
                int i = this.o;
                if (i > 0) {
                    l.this.q(this, i);
                }
            }
            l lVar2 = l.this;
            View view = lVar2.x;
            View view2 = this.p.itemView;
            if (view == view2) {
                lVar2.s(view2);
            }
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ int b;

        d(g gVar, int i) {
            this.a = gVar;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = l.this.r;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            g gVar = this.a;
            if (gVar.l || gVar.e.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.n itemAnimator = l.this.r.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.isRunning(null)) && !l.this.m()) {
                l.this.m.onSwiped(this.a.e, this.b);
            } else {
                l.this.r.post(this);
            }
        }
    }

    public static abstract class e {
        private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
        public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
        public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 250;
        private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000;
        static final int RELATIVE_DIR_FLAGS = 3158064;
        private static final Interpolator sDragScrollInterpolator = new a();
        private static final Interpolator sDragViewScrollCapInterpolator = new b();
        private int mCachedMaxScrollSpeed = -1;

        class a implements Interpolator {
            a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        }

        public static int convertToRelativeDirection(int i, int i2) {
            int i3;
            int i4 = i & ABS_HORIZONTAL_DIR_FLAGS;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i10 = i4 << 1;
                i5 |= (-789517) & i10;
                i3 = (i10 & ABS_HORIZONTAL_DIR_FLAGS) << 2;
            }
            return i5 | i3;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(f9.b.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int i, int i2) {
            return i2 << (i * 8);
        }

        public static int makeMovementFlags(int i, int i2) {
            return makeFlag(2, i) | makeFlag(1, i2) | makeFlag(0, i2 | i);
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public RecyclerView.g0 chooseDropTarget(RecyclerView.g0 g0Var, List<RecyclerView.g0> list, int i, int i2) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = g0Var.itemView.getWidth() + i;
            int height = g0Var.itemView.getHeight() + i2;
            int left2 = i - g0Var.itemView.getLeft();
            int top2 = i2 - g0Var.itemView.getTop();
            int size = list.size();
            RecyclerView.g0 g0Var2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.g0 g0Var3 = list.get(i4);
                if (left2 > 0 && (right = g0Var3.itemView.getRight() - width) < 0 && g0Var3.itemView.getRight() > g0Var.itemView.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                    g0Var2 = g0Var3;
                    i3 = iAbs4;
                }
                if (left2 < 0 && (left = g0Var3.itemView.getLeft() - i) > 0 && g0Var3.itemView.getLeft() < g0Var.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i3) {
                    g0Var2 = g0Var3;
                    i3 = iAbs3;
                }
                if (top2 < 0 && (top = g0Var3.itemView.getTop() - i2) > 0 && g0Var3.itemView.getTop() < g0Var.itemView.getTop() && (iAbs2 = Math.abs(top)) > i3) {
                    g0Var2 = g0Var3;
                    i3 = iAbs2;
                }
                if (top2 > 0 && (bottom = g0Var3.itemView.getBottom() - height) < 0 && g0Var3.itemView.getBottom() > g0Var.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i3) {
                    g0Var2 = g0Var3;
                    i3 = iAbs;
                }
            }
            return g0Var2;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.g0 g0Var) {
            n.a.c(g0Var.itemView);
        }

        public int convertToAbsoluteDirection(int i, int i2) {
            int i3;
            int i4 = i & RELATIVE_DIR_FLAGS;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i10 = i4 >> 1;
                i5 |= (-3158065) & i10;
                i3 = (RELATIVE_DIR_FLAGS & i10) >> 2;
            }
            return i3 | i5;
        }

        final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.g0 g0Var) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, g0Var), recyclerView.getLayoutDirection());
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.n itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            return i == 8 ? itemAnimator.getMoveDuration() : itemAnimator.getRemoveDuration();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public float getMoveThreshold(RecyclerView.g0 g0Var) {
            return 0.5f;
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.g0 g0Var);

        public float getSwipeEscapeVelocity(float f) {
            return f;
        }

        public float getSwipeThreshold(RecyclerView.g0 g0Var) {
            return 0.5f;
        }

        public float getSwipeVelocityThreshold(float f) {
            return f;
        }

        boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.g0 g0Var) {
            return (getAbsoluteMovementFlags(recyclerView, g0Var) & 16711680) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            int iSignum = (int) (((int) (((int) Math.signum(i2)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)))) * sDragScrollInterpolator.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i2 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        public boolean isItemViewSwipeEnabled() {
            return true;
        }

        public boolean isLongPressDragEnabled() {
            return true;
        }

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.g0 g0Var, float f, float f2, int i, boolean z) {
            n.a.b(canvas, recyclerView, g0Var.itemView, f, f2, i, z);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.g0 g0Var, float f, float f2, int i, boolean z) {
            n.a.d(canvas, recyclerView, g0Var.itemView, f, f2, i, z);
        }

        void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.g0 g0Var, List<g> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                g gVar = list.get(i2);
                gVar.e();
                int iSave = canvas.save();
                onChildDraw(canvas, recyclerView, gVar.e, gVar.j, gVar.k, gVar.f, false);
                canvas.restoreToCount(iSave);
            }
            if (g0Var != null) {
                int iSave2 = canvas.save();
                onChildDraw(canvas, recyclerView, g0Var, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
        }

        void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.g0 g0Var, List<g> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                g gVar = list.get(i2);
                int iSave = canvas.save();
                onChildDrawOver(canvas, recyclerView, gVar.e, gVar.j, gVar.k, gVar.f, false);
                canvas.restoreToCount(iSave);
            }
            if (g0Var != null) {
                int iSave2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, g0Var, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                g gVar2 = list.get(i3);
                boolean z2 = gVar2.m;
                if (z2 && !gVar2.i) {
                    list.remove(i3);
                } else if (!z2) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2);

        /* JADX WARN: Multi-variable type inference failed */
        public void onMoved(RecyclerView recyclerView, RecyclerView.g0 g0Var, int i, RecyclerView.g0 g0Var2, int i2, int i3, int i4) {
            RecyclerView.q layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof i) {
                ((i) layoutManager).prepareForDrop(g0Var.itemView, g0Var2.itemView, i3, i4);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(g0Var2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedRight(g0Var2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(g0Var2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedBottom(g0Var2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
        }

        public void onSelectedChanged(RecyclerView.g0 g0Var, int i) {
            if (g0Var != null) {
                n.a.a(g0Var.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.g0 g0Var, int i);
    }

    private class f extends GestureDetector.SimpleOnGestureListener {
        private boolean a = true;

        f() {
        }

        void a() {
            this.a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewI;
            RecyclerView.g0 childViewHolder;
            if (!this.a || (viewI = l.this.i(motionEvent)) == null || (childViewHolder = l.this.r.getChildViewHolder(viewI)) == null) {
                return;
            }
            l lVar = l.this;
            if (lVar.m.hasDragFlag(lVar.r, childViewHolder)) {
                int pointerId = motionEvent.getPointerId(0);
                int i = l.this.l;
                if (pointerId == i) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    l lVar2 = l.this;
                    lVar2.d = x;
                    lVar2.e = y;
                    lVar2.i = 0.0f;
                    lVar2.h = 0.0f;
                    if (lVar2.m.isLongPressDragEnabled()) {
                        l.this.u(childViewHolder, 2);
                    }
                }
            }
        }
    }

    static class g implements Animator.AnimatorListener {
        final float a;
        final float b;
        final float c;
        final float d;
        final RecyclerView.g0 e;
        final int f;
        final ValueAnimator g;
        final int h;
        boolean i;
        float j;
        float k;
        boolean l = false;
        boolean m = false;
        private float n;

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        g(RecyclerView.g0 g0Var, int i, int i2, float f, float f2, float f3, float f4) {
            this.f = i2;
            this.h = i;
            this.e = g0Var;
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat.setTarget(g0Var.itemView);
            valueAnimatorOfFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.g.cancel();
        }

        public void b(long j) {
            this.g.setDuration(j);
        }

        public void c(float f) {
            this.n = f;
        }

        public void d() {
            this.e.setIsRecyclable(false);
            this.g.start();
        }

        public void e() {
            float f = this.a;
            float f2 = this.c;
            if (f == f2) {
                this.j = this.e.itemView.getTranslationX();
            } else {
                this.j = f + (this.n * (f2 - f));
            }
            float f3 = this.b;
            float f4 = this.d;
            if (f3 == f4) {
                this.k = this.e.itemView.getTranslationY();
            } else {
                this.k = f3 + (this.n * (f4 - f3));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.m) {
                this.e.setIsRecyclable(true);
            }
            this.m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static abstract class h extends e {
        private int mDefaultDragDirs;
        private int mDefaultSwipeDirs;

        public h(int i, int i2) {
            this.mDefaultSwipeDirs = i2;
            this.mDefaultDragDirs = i;
        }

        public int a(RecyclerView recyclerView, RecyclerView.g0 g0Var) {
            return this.mDefaultDragDirs;
        }

        public int b(RecyclerView recyclerView, RecyclerView.g0 g0Var) {
            return this.mDefaultSwipeDirs;
        }

        @Override // androidx.recyclerview.widget.l.e
        public int getMovementFlags(RecyclerView recyclerView, RecyclerView.g0 g0Var) {
            return e.makeMovementFlags(a(recyclerView, g0Var), b(recyclerView, g0Var));
        }
    }

    public interface i {
        void prepareForDrop(View view, View view2, int i, int i2);
    }

    public l(e eVar) {
        this.m = eVar;
    }

    private void a() {
    }

    private int c(RecyclerView.g0 g0Var, int i2) {
        if ((i2 & 12) == 0) {
            return 0;
        }
        int i3 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, this.m.getSwipeVelocityThreshold(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i4 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i4 & i2) != 0 && i3 == i4 && fAbs >= this.m.getSwipeEscapeVelocity(this.f) && fAbs > Math.abs(yVelocity)) {
                return i4;
            }
        }
        float width = this.r.getWidth() * this.m.getSwipeThreshold(g0Var);
        if ((i2 & i3) == 0 || Math.abs(this.h) <= width) {
            return 0;
        }
        return i3;
    }

    private int e(RecyclerView.g0 g0Var, int i2) {
        if ((i2 & 3) == 0) {
            return 0;
        }
        int i3 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, this.m.getSwipeVelocityThreshold(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i4 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i4 & i2) != 0 && i4 == i3 && fAbs >= this.m.getSwipeEscapeVelocity(this.f) && fAbs > Math.abs(xVelocity)) {
                return i4;
            }
        }
        float height = this.r.getHeight() * this.m.getSwipeThreshold(g0Var);
        if ((i2 & i3) == 0 || Math.abs(this.i) <= height) {
            return 0;
        }
        return i3;
    }

    private void f() {
        this.r.removeItemDecoration(this);
        this.r.removeOnItemTouchListener(this.B);
        this.r.removeOnChildAttachStateChangeListener(this);
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = this.p.get(0);
            gVar.a();
            this.m.clearView(this.r, gVar.e);
        }
        this.p.clear();
        this.x = null;
        this.y = -1;
        r();
        x();
    }

    private List<RecyclerView.g0> j(RecyclerView.g0 g0Var) {
        RecyclerView.g0 g0Var2 = g0Var;
        List<RecyclerView.g0> list = this.u;
        if (list == null) {
            this.u = new ArrayList();
            this.v = new ArrayList();
        } else {
            list.clear();
            this.v.clear();
        }
        int boundingBoxMargin = this.m.getBoundingBoxMargin();
        int iRound = Math.round(this.j + this.h) - boundingBoxMargin;
        int iRound2 = Math.round(this.k + this.i) - boundingBoxMargin;
        int i2 = boundingBoxMargin * 2;
        int width = g0Var2.itemView.getWidth() + iRound + i2;
        int height = g0Var2.itemView.getHeight() + iRound2 + i2;
        int i3 = (iRound + width) / 2;
        int i4 = (iRound2 + height) / 2;
        RecyclerView.q layoutManager = this.r.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = layoutManager.getChildAt(i5);
            if (childAt != g0Var2.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                RecyclerView.g0 childViewHolder = this.r.getChildViewHolder(childAt);
                if (this.m.canDropOver(this.r, this.c, childViewHolder)) {
                    int iAbs = Math.abs(i3 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int iAbs2 = Math.abs(i4 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i10 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.u.size();
                    int i11 = 0;
                    for (int i12 = 0; i12 < size && i10 > this.v.get(i12).intValue(); i12++) {
                        i11++;
                    }
                    this.u.add(i11, childViewHolder);
                    this.v.add(i11, Integer.valueOf(i10));
                }
            }
            i5++;
            g0Var2 = g0Var;
        }
        return this.u;
    }

    private RecyclerView.g0 k(MotionEvent motionEvent) {
        View viewI;
        RecyclerView.q layoutManager = this.r.getLayoutManager();
        int i2 = this.l;
        if (i2 == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i2);
        float x = motionEvent.getX(iFindPointerIndex) - this.d;
        float y = motionEvent.getY(iFindPointerIndex) - this.e;
        float fAbs = Math.abs(x);
        float fAbs2 = Math.abs(y);
        int i3 = this.q;
        if (fAbs < i3 && fAbs2 < i3) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.canScrollVertically()) && (viewI = i(motionEvent)) != null) {
            return this.r.getChildViewHolder(viewI);
        }
        return null;
    }

    private void l(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.itemView.getLeft();
        } else {
            fArr[0] = this.c.itemView.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.itemView.getTop();
        } else {
            fArr[1] = this.c.itemView.getTranslationY();
        }
    }

    private static boolean n(View view, float f2, float f3, float f4, float f5) {
        return f2 >= f4 && f2 <= f4 + ((float) view.getWidth()) && f3 >= f5 && f3 <= f5 + ((float) view.getHeight());
    }

    private void r() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.t = null;
        }
    }

    private void v() {
        this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
        this.r.addItemDecoration(this);
        this.r.addOnItemTouchListener(this.B);
        this.r.addOnChildAttachStateChangeListener(this);
        w();
    }

    private void w() {
        this.A = new f();
        this.z = new GestureDetector(this.r.getContext(), this.A);
    }

    private void x() {
        f fVar = this.A;
        if (fVar != null) {
            fVar.a();
            this.A = null;
        }
        if (this.z != null) {
            this.z = null;
        }
    }

    private int y(RecyclerView.g0 g0Var) {
        if (this.n == 2) {
            return 0;
        }
        int movementFlags = this.m.getMovementFlags(this.r, g0Var);
        int iConvertToAbsoluteDirection = (this.m.convertToAbsoluteDirection(movementFlags, this.r.getLayoutDirection()) & 65280) >> 8;
        if (iConvertToAbsoluteDirection == 0) {
            return 0;
        }
        int i2 = (movementFlags & 65280) >> 8;
        if (Math.abs(this.h) > Math.abs(this.i)) {
            int iC = c(g0Var, iConvertToAbsoluteDirection);
            if (iC > 0) {
                return (i2 & iC) == 0 ? e.convertToRelativeDirection(iC, this.r.getLayoutDirection()) : iC;
            }
            int iE = e(g0Var, iConvertToAbsoluteDirection);
            if (iE > 0) {
                return iE;
            }
        } else {
            int iE2 = e(g0Var, iConvertToAbsoluteDirection);
            if (iE2 > 0) {
                return iE2;
            }
            int iC2 = c(g0Var, iConvertToAbsoluteDirection);
            if (iC2 > 0) {
                return (i2 & iC2) == 0 ? e.convertToRelativeDirection(iC2, this.r.getLayoutDirection()) : iC2;
            }
        }
        return 0;
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            f();
        }
        this.r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f = resources.getDimension(f9.b.item_touch_helper_swipe_escape_velocity);
            this.g = resources.getDimension(f9.b.item_touch_helper_swipe_escape_max_velocity);
            v();
        }
    }

    void d(int i2, MotionEvent motionEvent, int i3) {
        RecyclerView.g0 g0VarK;
        int absoluteMovementFlags;
        if (this.c != null || i2 != 2 || this.n == 2 || !this.m.isItemViewSwipeEnabled() || this.r.getScrollState() == 1 || (g0VarK = k(motionEvent)) == null || (absoluteMovementFlags = (this.m.getAbsoluteMovementFlags(this.r, g0VarK) & 65280) >> 8) == 0) {
            return;
        }
        float x = motionEvent.getX(i3);
        float y = motionEvent.getY(i3);
        float f2 = x - this.d;
        float f3 = y - this.e;
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f3);
        int i4 = this.q;
        if (fAbs >= i4 || fAbs2 >= i4) {
            if (fAbs > fAbs2) {
                if (f2 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                    return;
                }
                if (f2 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                    return;
                }
            } else {
                if (f3 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                    return;
                }
                if (f3 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                    return;
                }
            }
            this.i = 0.0f;
            this.h = 0.0f;
            this.l = motionEvent.getPointerId(0);
            u(g0VarK, 1);
        }
    }

    void g(RecyclerView.g0 g0Var, boolean z) {
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = this.p.get(size);
            if (gVar.e == g0Var) {
                gVar.l |= z;
                if (!gVar.m) {
                    gVar.a();
                }
                this.p.remove(size);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        rect.setEmpty();
    }

    g h(MotionEvent motionEvent) {
        if (this.p.isEmpty()) {
            return null;
        }
        View viewI = i(motionEvent);
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = this.p.get(size);
            if (gVar.e.itemView == viewI) {
                return gVar;
            }
        }
        return null;
    }

    View i(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.g0 g0Var = this.c;
        if (g0Var != null) {
            View view = g0Var.itemView;
            if (n(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = this.p.get(size);
            View view2 = gVar.e.itemView;
            if (n(view2, x, y, gVar.j, gVar.k)) {
                return view2;
            }
        }
        return this.r.findChildViewUnder(x, y);
    }

    boolean m() {
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!this.p.get(i2).m) {
                return true;
            }
        }
        return false;
    }

    void o(RecyclerView.g0 g0Var) {
        if (!this.r.isLayoutRequested() && this.n == 2) {
            float moveThreshold = this.m.getMoveThreshold(g0Var);
            int i2 = (int) (this.j + this.h);
            int i3 = (int) (this.k + this.i);
            if (Math.abs(i3 - g0Var.itemView.getTop()) >= g0Var.itemView.getHeight() * moveThreshold || Math.abs(i2 - g0Var.itemView.getLeft()) >= g0Var.itemView.getWidth() * moveThreshold) {
                List<RecyclerView.g0> listJ = j(g0Var);
                if (listJ.size() == 0) {
                    return;
                }
                RecyclerView.g0 g0VarChooseDropTarget = this.m.chooseDropTarget(g0Var, listJ, i2, i3);
                if (g0VarChooseDropTarget == null) {
                    this.u.clear();
                    this.v.clear();
                    return;
                }
                int absoluteAdapterPosition = g0VarChooseDropTarget.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = g0Var.getAbsoluteAdapterPosition();
                if (this.m.onMove(this.r, g0Var, g0VarChooseDropTarget)) {
                    this.m.onMoved(this.r, g0Var, absoluteAdapterPosition2, g0VarChooseDropTarget, absoluteAdapterPosition, i2, i3);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void onChildViewAttachedToWindow(View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void onChildViewDetachedFromWindow(View view) {
        s(view);
        RecyclerView.g0 childViewHolder = this.r.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        RecyclerView.g0 g0Var = this.c;
        if (g0Var != null && childViewHolder == g0Var) {
            u(null, 0);
            return;
        }
        g(childViewHolder, false);
        if (this.a.remove(childViewHolder.itemView)) {
            this.m.clearView(this.r, childViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        float f2;
        float f3;
        this.y = -1;
        if (this.c != null) {
            l(this.b);
            float[] fArr = this.b;
            float f4 = fArr[0];
            f3 = fArr[1];
            f2 = f4;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        this.m.onDraw(canvas, recyclerView, this.c, this.p, this.n, f2, f3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        float f2;
        float f3;
        if (this.c != null) {
            l(this.b);
            float[] fArr = this.b;
            float f4 = fArr[0];
            f3 = fArr[1];
            f2 = f4;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        this.m.onDrawOver(canvas, recyclerView, this.c, this.p, this.n, f2, f3);
    }

    void p() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.t = VelocityTracker.obtain();
    }

    void q(g gVar, int i2) {
        this.r.post(new d(gVar, i2));
    }

    void s(View view) {
        if (view == this.x) {
            this.x = null;
            if (this.w != null) {
                this.r.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    boolean t() {
        int iInterpolateOutOfBoundsScroll;
        int iInterpolateOutOfBoundsScroll2;
        if (this.c == null) {
            this.D = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.D;
        long j2 = j == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j;
        RecyclerView.q layoutManager = this.r.getLayoutManager();
        if (this.C == null) {
            this.C = new Rect();
        }
        layoutManager.calculateItemDecorationsForChild(this.c.itemView, this.C);
        if (layoutManager.canScrollHorizontally()) {
            int i2 = (int) (this.j + this.h);
            int paddingLeft = (i2 - this.C.left) - this.r.getPaddingLeft();
            float f2 = this.h;
            if ((f2 >= 0.0f || paddingLeft >= 0) && (f2 <= 0.0f || (paddingLeft = ((i2 + this.c.itemView.getWidth()) + this.C.right) - (this.r.getWidth() - this.r.getPaddingRight())) <= 0)) {
                iInterpolateOutOfBoundsScroll = 0;
            } else {
                iInterpolateOutOfBoundsScroll = paddingLeft;
            }
        } else {
            iInterpolateOutOfBoundsScroll = 0;
        }
        if (layoutManager.canScrollVertically()) {
            int i3 = (int) (this.k + this.i);
            iInterpolateOutOfBoundsScroll2 = (i3 - this.C.top) - this.r.getPaddingTop();
            float f3 = this.i;
            if ((f3 >= 0.0f || iInterpolateOutOfBoundsScroll2 >= 0) && (f3 <= 0.0f || (iInterpolateOutOfBoundsScroll2 = ((i3 + this.c.itemView.getHeight()) + this.C.bottom) - (this.r.getHeight() - this.r.getPaddingBottom())) <= 0)) {
                iInterpolateOutOfBoundsScroll2 = 0;
            }
        } else {
            iInterpolateOutOfBoundsScroll2 = 0;
        }
        if (iInterpolateOutOfBoundsScroll != 0) {
            iInterpolateOutOfBoundsScroll = this.m.interpolateOutOfBoundsScroll(this.r, this.c.itemView.getWidth(), iInterpolateOutOfBoundsScroll, this.r.getWidth(), j2);
        }
        int i4 = iInterpolateOutOfBoundsScroll;
        if (iInterpolateOutOfBoundsScroll2 != 0) {
            iInterpolateOutOfBoundsScroll2 = this.m.interpolateOutOfBoundsScroll(this.r, this.c.itemView.getHeight(), iInterpolateOutOfBoundsScroll2, this.r.getHeight(), j2);
        }
        if (i4 == 0 && iInterpolateOutOfBoundsScroll2 == 0) {
            this.D = Long.MIN_VALUE;
            return false;
        }
        if (this.D == Long.MIN_VALUE) {
            this.D = jCurrentTimeMillis;
        }
        this.r.scrollBy(i4, iInterpolateOutOfBoundsScroll2);
        return true;
    }

    void u(RecyclerView.g0 g0Var, int i2) {
        boolean z;
        float fSignum;
        float fSignum2;
        if (g0Var == this.c && i2 == this.n) {
            return;
        }
        this.D = Long.MIN_VALUE;
        int i3 = this.n;
        g(g0Var, true);
        this.n = i2;
        if (i2 == 2) {
            if (g0Var == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.x = g0Var.itemView;
            a();
        }
        int i4 = (1 << ((i2 * 8) + 8)) - 1;
        RecyclerView.g0 g0Var2 = this.c;
        boolean z2 = false;
        if (g0Var2 != null) {
            if (g0Var2.itemView.getParent() != null) {
                int iY = i3 == 2 ? 0 : y(g0Var2);
                r();
                int i5 = 4;
                if (iY == 1 || iY == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.i) * this.r.getHeight();
                } else if (iY == 4 || iY == 8 || iY == 16 || iY == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.h) * this.r.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                if (i3 == 2) {
                    i5 = 8;
                } else if (iY > 0) {
                    i5 = 2;
                }
                l(this.b);
                float[] fArr = this.b;
                float f2 = fArr[0];
                float f3 = fArr[1];
                z = false;
                c cVar = new c(g0Var2, i5, i3, f2, f3, fSignum, fSignum2, iY, g0Var2);
                cVar.b(this.m.getAnimationDuration(this.r, i5, fSignum - f2, fSignum2 - f3));
                this.p.add(cVar);
                cVar.d();
                z2 = true;
            } else {
                z = false;
                s(g0Var2.itemView);
                this.m.clearView(this.r, g0Var2);
                z2 = false;
            }
            this.c = null;
        } else {
            z = false;
        }
        if (g0Var != null) {
            this.o = (this.m.getAbsoluteMovementFlags(this.r, g0Var) & i4) >> (this.n * 8);
            this.j = g0Var.itemView.getLeft();
            this.k = g0Var.itemView.getTop();
            this.c = g0Var;
            if (i2 == 2) {
                g0Var.itemView.performHapticFeedback(z ? 1 : 0);
            }
        }
        ViewParent parent = this.r.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.r.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        this.m.onSelectedChanged(this.c, this.n);
        this.r.invalidate();
    }

    void z(MotionEvent motionEvent, int i2, int i3) {
        float x = motionEvent.getX(i3);
        float y = motionEvent.getY(i3);
        float f2 = x - this.d;
        this.h = f2;
        this.i = y - this.e;
        if ((i2 & 4) == 0) {
            this.h = Math.max(0.0f, f2);
        }
        if ((i2 & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if ((i2 & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i2 & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }
}
