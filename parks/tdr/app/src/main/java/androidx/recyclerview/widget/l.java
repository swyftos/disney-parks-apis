package androidx.recyclerview.widget;

import Ta.Q;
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
import androidx.recyclerview.R$dimen;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ItemTouchHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l extends RecyclerView.o implements RecyclerView.r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private f f12433A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Rect f12435C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f12436D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f12440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f12441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f12443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f12444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f12445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f12446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f12447k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    e f12449m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f12451o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    RecyclerView f12454r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    VelocityTracker f12456t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<RecyclerView.F> f12457u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<Integer> f12458v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Ta.r f12462z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<View> f12437a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f12438b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RecyclerView.F f12439c = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12448l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12450n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    List<g> f12452p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Runnable f12455s = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RecyclerView.k f12459w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View f12460x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f12461y = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final RecyclerView.t f12434B = new b();

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            if (lVar.f12439c == null || !lVar.y()) {
                return;
            }
            l lVar2 = l.this;
            RecyclerView.F f5 = lVar2.f12439c;
            if (f5 != null) {
                lVar2.t(f5);
            }
            l lVar3 = l.this;
            lVar3.f12454r.removeCallbacks(lVar3.f12455s);
            Q.c0(l.this.f12454r, this);
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class b implements RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
            l.this.f12462z.a(motionEvent);
            VelocityTracker velocityTracker = l.this.f12456t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (l.this.f12448l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(l.this.f12448l);
            if (iFindPointerIndex >= 0) {
                l.this.i(actionMasked, motionEvent, iFindPointerIndex);
            }
            l lVar = l.this;
            RecyclerView.F f5 = lVar.f12439c;
            if (f5 == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        lVar.E(motionEvent, lVar.f12451o, iFindPointerIndex);
                        l.this.t(f5);
                        l lVar2 = l.this;
                        lVar2.f12454r.removeCallbacks(lVar2.f12455s);
                        l.this.f12455s.run();
                        l.this.f12454r.invalidate();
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
                    if (pointerId == lVar3.f12448l) {
                        lVar3.f12448l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        l lVar4 = l.this;
                        lVar4.E(motionEvent, lVar4.f12451o, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = lVar.f12456t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            l.this.z(null, 0);
            l.this.f12448l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            g gVarM;
            l.this.f12462z.a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                l.this.f12448l = motionEvent.getPointerId(0);
                l.this.f12440d = motionEvent.getX();
                l.this.f12441e = motionEvent.getY();
                l.this.u();
                l lVar = l.this;
                if (lVar.f12439c == null && (gVarM = lVar.m(motionEvent)) != null) {
                    l lVar2 = l.this;
                    lVar2.f12440d -= gVarM.f12482j;
                    lVar2.f12441e -= gVarM.f12483k;
                    lVar2.l(gVarM.f12477e, true);
                    if (l.this.f12437a.remove(gVarM.f12477e.itemView)) {
                        l lVar3 = l.this;
                        lVar3.f12449m.clearView(lVar3.f12454r, gVarM.f12477e);
                    }
                    l.this.z(gVarM.f12477e, gVarM.f12478f);
                    l lVar4 = l.this;
                    lVar4.E(motionEvent, lVar4.f12451o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                l lVar5 = l.this;
                lVar5.f12448l = -1;
                lVar5.z(null, 0);
            } else {
                int i5 = l.this.f12448l;
                if (i5 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i5)) >= 0) {
                    l.this.i(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = l.this.f12456t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return l.this.f12439c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void e(boolean z4) {
            if (z4) {
                l.this.z(null, 0);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class c extends g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f12465o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f12466p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.F f5, int i5, int i6, float f6, float f7, float f8, float f9, int i7, RecyclerView.F f10) {
            super(f5, i5, i6, f6, f7, f8, f9);
            this.f12465o = i7;
            this.f12466p = f10;
        }

        @Override // androidx.recyclerview.widget.l.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f12484l) {
                return;
            }
            if (this.f12465o <= 0) {
                l lVar = l.this;
                lVar.f12449m.clearView(lVar.f12454r, this.f12466p);
            } else {
                l.this.f12437a.add(this.f12466p.itemView);
                this.f12481i = true;
                int i5 = this.f12465o;
                if (i5 > 0) {
                    l.this.v(this, i5);
                }
            }
            l lVar2 = l.this;
            View view = lVar2.f12460x;
            View view2 = this.f12466p.itemView;
            if (view == view2) {
                lVar2.x(view2);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f12468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12469b;

        d(g gVar, int i5) {
            this.f12468a = gVar;
            this.f12469b = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = l.this.f12454r;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            g gVar = this.f12468a;
            if (gVar.f12484l || gVar.f12477e.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.m itemAnimator = l.this.f12454r.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.q(null)) && !l.this.r()) {
                l.this.f12449m.onSwiped(this.f12468a.f12477e, this.f12469b);
            } else {
                l.this.f12454r.post(this);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    private class f extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12471a = true;

        f() {
        }

        void a() {
            this.f12471a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewN;
            RecyclerView.F fR0;
            if (!this.f12471a || (viewN = l.this.n(motionEvent)) == null || (fR0 = l.this.f12454r.r0(viewN)) == null) {
                return;
            }
            l lVar = l.this;
            if (lVar.f12449m.hasDragFlag(lVar.f12454r, fR0)) {
                int pointerId = motionEvent.getPointerId(0);
                int i5 = l.this.f12448l;
                if (pointerId == i5) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                    float x4 = motionEvent.getX(iFindPointerIndex);
                    float y4 = motionEvent.getY(iFindPointerIndex);
                    l lVar2 = l.this;
                    lVar2.f12440d = x4;
                    lVar2.f12441e = y4;
                    lVar2.f12445i = 0.0f;
                    lVar2.f12444h = 0.0f;
                    if (lVar2.f12449m.isLongPressDragEnabled()) {
                        l.this.z(fR0, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    public interface h {
        void d(View view, View view2, int i5, int i6);
    }

    public l(e eVar) {
        this.f12449m = eVar;
    }

    private void A() {
        this.f12453q = ViewConfiguration.get(this.f12454r.getContext()).getScaledTouchSlop();
        this.f12454r.n(this);
        this.f12454r.q(this.f12434B);
        this.f12454r.p(this);
        B();
    }

    private void B() {
        this.f12433A = new f();
        this.f12462z = new Ta.r(this.f12454r.getContext(), this.f12433A);
    }

    private void C() {
        f fVar = this.f12433A;
        if (fVar != null) {
            fVar.a();
            this.f12433A = null;
        }
        if (this.f12462z != null) {
            this.f12462z = null;
        }
    }

    private int D(RecyclerView.F f5) {
        if (this.f12450n == 2) {
            return 0;
        }
        int movementFlags = this.f12449m.getMovementFlags(this.f12454r, f5);
        int iConvertToAbsoluteDirection = (this.f12449m.convertToAbsoluteDirection(movementFlags, Q.y(this.f12454r)) & 65280) >> 8;
        if (iConvertToAbsoluteDirection == 0) {
            return 0;
        }
        int i5 = (movementFlags & 65280) >> 8;
        if (Math.abs(this.f12444h) > Math.abs(this.f12445i)) {
            int iH = h(f5, iConvertToAbsoluteDirection);
            if (iH > 0) {
                return (i5 & iH) == 0 ? e.convertToRelativeDirection(iH, Q.y(this.f12454r)) : iH;
            }
            int iJ = j(f5, iConvertToAbsoluteDirection);
            if (iJ > 0) {
                return iJ;
            }
        } else {
            int iJ2 = j(f5, iConvertToAbsoluteDirection);
            if (iJ2 > 0) {
                return iJ2;
            }
            int iH2 = h(f5, iConvertToAbsoluteDirection);
            if (iH2 > 0) {
                return (i5 & iH2) == 0 ? e.convertToRelativeDirection(iH2, Q.y(this.f12454r)) : iH2;
            }
        }
        return 0;
    }

    private int h(RecyclerView.F f5, int i5) {
        if ((i5 & 12) == 0) {
            return 0;
        }
        int i6 = this.f12444h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f12456t;
        if (velocityTracker != null && this.f12448l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f12449m.getSwipeVelocityThreshold(this.f12443g));
            float xVelocity = this.f12456t.getXVelocity(this.f12448l);
            float yVelocity = this.f12456t.getYVelocity(this.f12448l);
            int i7 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i7 & i5) != 0 && i6 == i7 && fAbs >= this.f12449m.getSwipeEscapeVelocity(this.f12442f) && fAbs > Math.abs(yVelocity)) {
                return i7;
            }
        }
        float width = this.f12454r.getWidth() * this.f12449m.getSwipeThreshold(f5);
        if ((i5 & i6) == 0 || Math.abs(this.f12444h) <= width) {
            return 0;
        }
        return i6;
    }

    private int j(RecyclerView.F f5, int i5) {
        if ((i5 & 3) == 0) {
            return 0;
        }
        int i6 = this.f12445i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f12456t;
        if (velocityTracker != null && this.f12448l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f12449m.getSwipeVelocityThreshold(this.f12443g));
            float xVelocity = this.f12456t.getXVelocity(this.f12448l);
            float yVelocity = this.f12456t.getYVelocity(this.f12448l);
            int i7 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i7 & i5) != 0 && i7 == i6 && fAbs >= this.f12449m.getSwipeEscapeVelocity(this.f12442f) && fAbs > Math.abs(xVelocity)) {
                return i7;
            }
        }
        float height = this.f12454r.getHeight() * this.f12449m.getSwipeThreshold(f5);
        if ((i5 & i6) == 0 || Math.abs(this.f12445i) <= height) {
            return 0;
        }
        return i6;
    }

    private void k() {
        this.f12454r.q1(this);
        this.f12454r.s1(this.f12434B);
        this.f12454r.r1(this);
        for (int size = this.f12452p.size() - 1; size >= 0; size--) {
            g gVar = this.f12452p.get(0);
            gVar.a();
            this.f12449m.clearView(this.f12454r, gVar.f12477e);
        }
        this.f12452p.clear();
        this.f12460x = null;
        this.f12461y = -1;
        w();
        C();
    }

    private List<RecyclerView.F> o(RecyclerView.F f5) {
        RecyclerView.F f6 = f5;
        List<RecyclerView.F> list = this.f12457u;
        if (list == null) {
            this.f12457u = new ArrayList();
            this.f12458v = new ArrayList();
        } else {
            list.clear();
            this.f12458v.clear();
        }
        int boundingBoxMargin = this.f12449m.getBoundingBoxMargin();
        int iRound = Math.round(this.f12446j + this.f12444h) - boundingBoxMargin;
        int iRound2 = Math.round(this.f12447k + this.f12445i) - boundingBoxMargin;
        int i5 = boundingBoxMargin * 2;
        int width = f6.itemView.getWidth() + iRound + i5;
        int height = f6.itemView.getHeight() + iRound2 + i5;
        int i6 = (iRound + width) / 2;
        int i7 = (iRound2 + height) / 2;
        RecyclerView.p layoutManager = this.f12454r.getLayoutManager();
        int iU = layoutManager.U();
        int i8 = 0;
        while (i8 < iU) {
            View viewT = layoutManager.T(i8);
            if (viewT != f6.itemView && viewT.getBottom() >= iRound2 && viewT.getTop() <= height && viewT.getRight() >= iRound && viewT.getLeft() <= width) {
                RecyclerView.F fR0 = this.f12454r.r0(viewT);
                if (this.f12449m.canDropOver(this.f12454r, this.f12439c, fR0)) {
                    int iAbs = Math.abs(i6 - ((viewT.getLeft() + viewT.getRight()) / 2));
                    int iAbs2 = Math.abs(i7 - ((viewT.getTop() + viewT.getBottom()) / 2));
                    int i9 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.f12457u.size();
                    int i10 = 0;
                    for (int i11 = 0; i11 < size && i9 > this.f12458v.get(i11).intValue(); i11++) {
                        i10++;
                    }
                    this.f12457u.add(i10, fR0);
                    this.f12458v.add(i10, Integer.valueOf(i9));
                }
            }
            i8++;
            f6 = f5;
        }
        return this.f12457u;
    }

    private RecyclerView.F p(MotionEvent motionEvent) {
        View viewN;
        RecyclerView.p layoutManager = this.f12454r.getLayoutManager();
        int i5 = this.f12448l;
        if (i5 == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i5);
        float x4 = motionEvent.getX(iFindPointerIndex) - this.f12440d;
        float y4 = motionEvent.getY(iFindPointerIndex) - this.f12441e;
        float fAbs = Math.abs(x4);
        float fAbs2 = Math.abs(y4);
        int i6 = this.f12453q;
        if (fAbs < i6 && fAbs2 < i6) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.v()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.w()) && (viewN = n(motionEvent)) != null) {
            return this.f12454r.r0(viewN);
        }
        return null;
    }

    private void q(float[] fArr) {
        if ((this.f12451o & 12) != 0) {
            fArr[0] = (this.f12446j + this.f12444h) - this.f12439c.itemView.getLeft();
        } else {
            fArr[0] = this.f12439c.itemView.getTranslationX();
        }
        if ((this.f12451o & 3) != 0) {
            fArr[1] = (this.f12447k + this.f12445i) - this.f12439c.itemView.getTop();
        } else {
            fArr[1] = this.f12439c.itemView.getTranslationY();
        }
    }

    private static boolean s(View view, float f5, float f6, float f7, float f8) {
        return f5 >= f7 && f5 <= f7 + ((float) view.getWidth()) && f6 >= f8 && f6 <= f8 + ((float) view.getHeight());
    }

    private void w() {
        VelocityTracker velocityTracker = this.f12456t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f12456t = null;
        }
    }

    void E(MotionEvent motionEvent, int i5, int i6) {
        float x4 = motionEvent.getX(i6);
        float y4 = motionEvent.getY(i6);
        float f5 = x4 - this.f12440d;
        this.f12444h = f5;
        this.f12445i = y4 - this.f12441e;
        if ((i5 & 4) == 0) {
            this.f12444h = Math.max(0.0f, f5);
        }
        if ((i5 & 8) == 0) {
            this.f12444h = Math.min(0.0f, this.f12444h);
        }
        if ((i5 & 1) == 0) {
            this.f12445i = Math.max(0.0f, this.f12445i);
        }
        if ((i5 & 2) == 0) {
            this.f12445i = Math.min(0.0f, this.f12445i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void b(View view) {
        x(view);
        RecyclerView.F fR0 = this.f12454r.r0(view);
        if (fR0 == null) {
            return;
        }
        RecyclerView.F f5 = this.f12439c;
        if (f5 != null && fR0 == f5) {
            z(null, 0);
            return;
        }
        l(fR0, false);
        if (this.f12437a.remove(fR0.itemView)) {
            this.f12449m.clearView(this.f12454r, fR0);
        }
    }

    public void g(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f12454r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            k();
        }
        this.f12454r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f12442f = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_velocity);
            this.f12443g = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_max_velocity);
            A();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    @SuppressLint({"UnknownNullness"})
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.B b5) {
        rect.setEmpty();
    }

    void i(int i5, MotionEvent motionEvent, int i6) {
        RecyclerView.F fP;
        int absoluteMovementFlags;
        if (this.f12439c != null || i5 != 2 || this.f12450n == 2 || !this.f12449m.isItemViewSwipeEnabled() || this.f12454r.getScrollState() == 1 || (fP = p(motionEvent)) == null || (absoluteMovementFlags = (this.f12449m.getAbsoluteMovementFlags(this.f12454r, fP) & 65280) >> 8) == 0) {
            return;
        }
        float x4 = motionEvent.getX(i6);
        float y4 = motionEvent.getY(i6);
        float f5 = x4 - this.f12440d;
        float f6 = y4 - this.f12441e;
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f6);
        int i7 = this.f12453q;
        if (fAbs >= i7 || fAbs2 >= i7) {
            if (fAbs > fAbs2) {
                if (f5 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                    return;
                }
                if (f5 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                    return;
                }
            } else {
                if (f6 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                    return;
                }
                if (f6 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                    return;
                }
            }
            this.f12445i = 0.0f;
            this.f12444h = 0.0f;
            this.f12448l = motionEvent.getPointerId(0);
            z(fP, 1);
        }
    }

    void l(RecyclerView.F f5, boolean z4) {
        for (int size = this.f12452p.size() - 1; size >= 0; size--) {
            g gVar = this.f12452p.get(size);
            if (gVar.f12477e == f5) {
                gVar.f12484l |= z4;
                if (!gVar.f12485m) {
                    gVar.a();
                }
                this.f12452p.remove(size);
                return;
            }
        }
    }

    g m(MotionEvent motionEvent) {
        if (this.f12452p.isEmpty()) {
            return null;
        }
        View viewN = n(motionEvent);
        for (int size = this.f12452p.size() - 1; size >= 0; size--) {
            g gVar = this.f12452p.get(size);
            if (gVar.f12477e.itemView == viewN) {
                return gVar;
            }
        }
        return null;
    }

    View n(MotionEvent motionEvent) {
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        RecyclerView.F f5 = this.f12439c;
        if (f5 != null) {
            View view = f5.itemView;
            if (s(view, x4, y4, this.f12446j + this.f12444h, this.f12447k + this.f12445i)) {
                return view;
            }
        }
        for (int size = this.f12452p.size() - 1; size >= 0; size--) {
            g gVar = this.f12452p.get(size);
            View view2 = gVar.f12477e.itemView;
            if (s(view2, x4, y4, gVar.f12482j, gVar.f12483k)) {
                return view2;
            }
        }
        return this.f12454r.b0(x4, y4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    @SuppressLint({"UnknownNullness"})
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b5) {
        float f5;
        float f6;
        this.f12461y = -1;
        if (this.f12439c != null) {
            q(this.f12438b);
            float[] fArr = this.f12438b;
            float f7 = fArr[0];
            f6 = fArr[1];
            f5 = f7;
        } else {
            f5 = 0.0f;
            f6 = 0.0f;
        }
        this.f12449m.onDraw(canvas, recyclerView, this.f12439c, this.f12452p, this.f12450n, f5, f6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b5) {
        float f5;
        float f6;
        if (this.f12439c != null) {
            q(this.f12438b);
            float[] fArr = this.f12438b;
            float f7 = fArr[0];
            f6 = fArr[1];
            f5 = f7;
        } else {
            f5 = 0.0f;
            f6 = 0.0f;
        }
        this.f12449m.onDrawOver(canvas, recyclerView, this.f12439c, this.f12452p, this.f12450n, f5, f6);
    }

    boolean r() {
        int size = this.f12452p.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!this.f12452p.get(i5).f12485m) {
                return true;
            }
        }
        return false;
    }

    void t(RecyclerView.F f5) {
        if (!this.f12454r.isLayoutRequested() && this.f12450n == 2) {
            float moveThreshold = this.f12449m.getMoveThreshold(f5);
            int i5 = (int) (this.f12446j + this.f12444h);
            int i6 = (int) (this.f12447k + this.f12445i);
            if (Math.abs(i6 - f5.itemView.getTop()) >= f5.itemView.getHeight() * moveThreshold || Math.abs(i5 - f5.itemView.getLeft()) >= f5.itemView.getWidth() * moveThreshold) {
                List<RecyclerView.F> listO = o(f5);
                if (listO.size() == 0) {
                    return;
                }
                RecyclerView.F fChooseDropTarget = this.f12449m.chooseDropTarget(f5, listO, i5, i6);
                if (fChooseDropTarget == null) {
                    this.f12457u.clear();
                    this.f12458v.clear();
                    return;
                }
                int absoluteAdapterPosition = fChooseDropTarget.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = f5.getAbsoluteAdapterPosition();
                if (this.f12449m.onMove(this.f12454r, f5, fChooseDropTarget)) {
                    this.f12449m.onMoved(this.f12454r, f5, absoluteAdapterPosition2, fChooseDropTarget, absoluteAdapterPosition, i5, i6);
                }
            }
        }
    }

    void u() {
        VelocityTracker velocityTracker = this.f12456t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f12456t = VelocityTracker.obtain();
    }

    void v(g gVar, int i5) {
        this.f12454r.post(new d(gVar, i5));
    }

    void x(View view) {
        if (view == this.f12460x) {
            this.f12460x = null;
            if (this.f12459w != null) {
                this.f12454r.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    boolean y() {
        int iInterpolateOutOfBoundsScroll;
        int iInterpolateOutOfBoundsScroll2;
        if (this.f12439c == null) {
            this.f12436D = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j5 = this.f12436D;
        long j6 = j5 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j5;
        RecyclerView.p layoutManager = this.f12454r.getLayoutManager();
        if (this.f12435C == null) {
            this.f12435C = new Rect();
        }
        layoutManager.u(this.f12439c.itemView, this.f12435C);
        if (layoutManager.v()) {
            int i5 = (int) (this.f12446j + this.f12444h);
            int paddingLeft = (i5 - this.f12435C.left) - this.f12454r.getPaddingLeft();
            float f5 = this.f12444h;
            if ((f5 >= 0.0f || paddingLeft >= 0) && (f5 <= 0.0f || (paddingLeft = ((i5 + this.f12439c.itemView.getWidth()) + this.f12435C.right) - (this.f12454r.getWidth() - this.f12454r.getPaddingRight())) <= 0)) {
                iInterpolateOutOfBoundsScroll = 0;
            } else {
                iInterpolateOutOfBoundsScroll = paddingLeft;
            }
        } else {
            iInterpolateOutOfBoundsScroll = 0;
        }
        if (layoutManager.w()) {
            int i6 = (int) (this.f12447k + this.f12445i);
            iInterpolateOutOfBoundsScroll2 = (i6 - this.f12435C.top) - this.f12454r.getPaddingTop();
            float f6 = this.f12445i;
            if ((f6 >= 0.0f || iInterpolateOutOfBoundsScroll2 >= 0) && (f6 <= 0.0f || (iInterpolateOutOfBoundsScroll2 = ((i6 + this.f12439c.itemView.getHeight()) + this.f12435C.bottom) - (this.f12454r.getHeight() - this.f12454r.getPaddingBottom())) <= 0)) {
                iInterpolateOutOfBoundsScroll2 = 0;
            }
        } else {
            iInterpolateOutOfBoundsScroll2 = 0;
        }
        if (iInterpolateOutOfBoundsScroll != 0) {
            iInterpolateOutOfBoundsScroll = this.f12449m.interpolateOutOfBoundsScroll(this.f12454r, this.f12439c.itemView.getWidth(), iInterpolateOutOfBoundsScroll, this.f12454r.getWidth(), j6);
        }
        int i7 = iInterpolateOutOfBoundsScroll;
        if (iInterpolateOutOfBoundsScroll2 != 0) {
            iInterpolateOutOfBoundsScroll2 = this.f12449m.interpolateOutOfBoundsScroll(this.f12454r, this.f12439c.itemView.getHeight(), iInterpolateOutOfBoundsScroll2, this.f12454r.getHeight(), j6);
        }
        if (i7 == 0 && iInterpolateOutOfBoundsScroll2 == 0) {
            this.f12436D = Long.MIN_VALUE;
            return false;
        }
        if (this.f12436D == Long.MIN_VALUE) {
            this.f12436D = jCurrentTimeMillis;
        }
        this.f12454r.scrollBy(i7, iInterpolateOutOfBoundsScroll2);
        return true;
    }

    void z(RecyclerView.F f5, int i5) {
        boolean z4;
        float fSignum;
        float fSignum2;
        if (f5 == this.f12439c && i5 == this.f12450n) {
            return;
        }
        this.f12436D = Long.MIN_VALUE;
        int i6 = this.f12450n;
        l(f5, true);
        this.f12450n = i5;
        if (i5 == 2) {
            if (f5 == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f12460x = f5.itemView;
            f();
        }
        int i7 = (1 << ((i5 * 8) + 8)) - 1;
        RecyclerView.F f6 = this.f12439c;
        boolean z5 = false;
        if (f6 != null) {
            if (f6.itemView.getParent() != null) {
                int iD = i6 == 2 ? 0 : D(f6);
                w();
                int i8 = 4;
                if (iD == 1 || iD == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f12445i) * this.f12454r.getHeight();
                } else if (iD == 4 || iD == 8 || iD == 16 || iD == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.f12444h) * this.f12454r.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                if (i6 == 2) {
                    i8 = 8;
                } else if (iD > 0) {
                    i8 = 2;
                }
                q(this.f12438b);
                float[] fArr = this.f12438b;
                float f7 = fArr[0];
                float f8 = fArr[1];
                z4 = false;
                c cVar = new c(f6, i8, i6, f7, f8, fSignum, fSignum2, iD, f6);
                cVar.b(this.f12449m.getAnimationDuration(this.f12454r, i8, fSignum - f7, fSignum2 - f8));
                this.f12452p.add(cVar);
                cVar.d();
                z5 = true;
            } else {
                z4 = false;
                x(f6.itemView);
                this.f12449m.clearView(this.f12454r, f6);
                z5 = false;
            }
            this.f12439c = null;
        } else {
            z4 = false;
        }
        if (f5 != null) {
            this.f12451o = (this.f12449m.getAbsoluteMovementFlags(this.f12454r, f5) & i7) >> (this.f12450n * 8);
            this.f12446j = f5.itemView.getLeft();
            this.f12447k = f5.itemView.getTop();
            this.f12439c = f5;
            if (i5 == 2) {
                f5.itemView.performHapticFeedback(z4 ? 1 : 0);
            }
        }
        ViewParent parent = this.f12454r.getParent();
        if (parent != null) {
            if (this.f12439c != null) {
                z4 = true;
            }
            parent.requestDisallowInterceptTouchEvent(z4);
        }
        if (!z5) {
            this.f12454r.getLayoutManager().D1();
        }
        this.f12449m.onSelectedChanged(this.f12439c, this.f12450n);
        this.f12454r.invalidate();
    }

    private void f() {
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    public static abstract class e {
        private static final Interpolator sDragScrollInterpolator = new a();
        private static final Interpolator sDragViewScrollCapInterpolator = new b();
        private int mCachedMaxScrollSpeed = -1;

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class a implements Interpolator {
            a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f5) {
                return f5 * f5 * f5 * f5 * f5;
            }
        }

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f5) {
                float f6 = f5 - 1.0f;
                return (f6 * f6 * f6 * f6 * f6) + 1.0f;
            }
        }

        public static int convertToRelativeDirection(int i5, int i6) {
            int i7;
            int i8 = i5 & 789516;
            if (i8 == 0) {
                return i5;
            }
            int i9 = i5 & (~i8);
            if (i6 == 0) {
                i7 = i8 << 2;
            } else {
                int i10 = i8 << 1;
                i9 |= (-789517) & i10;
                i7 = (i10 & 789516) << 2;
            }
            return i9 | i7;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R$dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int i5, int i6) {
            return i6 << (i5 * 8);
        }

        public static int makeMovementFlags(int i5, int i6) {
            return makeFlag(2, i5) | makeFlag(1, i6) | makeFlag(0, i6 | i5);
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.F f5, RecyclerView.F f6) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public RecyclerView.F chooseDropTarget(RecyclerView.F f5, List<RecyclerView.F> list, int i5, int i6) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = f5.itemView.getWidth() + i5;
            int height = f5.itemView.getHeight() + i6;
            int left2 = i5 - f5.itemView.getLeft();
            int top2 = i6 - f5.itemView.getTop();
            int size = list.size();
            RecyclerView.F f6 = null;
            int i7 = -1;
            for (int i8 = 0; i8 < size; i8++) {
                RecyclerView.F f7 = list.get(i8);
                if (left2 > 0 && (right = f7.itemView.getRight() - width) < 0 && f7.itemView.getRight() > f5.itemView.getRight() && (iAbs4 = Math.abs(right)) > i7) {
                    f6 = f7;
                    i7 = iAbs4;
                }
                if (left2 < 0 && (left = f7.itemView.getLeft() - i5) > 0 && f7.itemView.getLeft() < f5.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i7) {
                    f6 = f7;
                    i7 = iAbs3;
                }
                if (top2 < 0 && (top = f7.itemView.getTop() - i6) > 0 && f7.itemView.getTop() < f5.itemView.getTop() && (iAbs2 = Math.abs(top)) > i7) {
                    f6 = f7;
                    i7 = iAbs2;
                }
                if (top2 > 0 && (bottom = f7.itemView.getBottom() - height) < 0 && f7.itemView.getBottom() > f5.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i7) {
                    f6 = f7;
                    i7 = iAbs;
                }
            }
            return f6;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.F f5) {
            n.f12488a.a(f5.itemView);
        }

        public int convertToAbsoluteDirection(int i5, int i6) {
            int i7;
            int i8 = i5 & 3158064;
            if (i8 == 0) {
                return i5;
            }
            int i9 = i5 & (~i8);
            if (i6 == 0) {
                i7 = i8 >> 2;
            } else {
                int i10 = i8 >> 1;
                i9 |= (-3158065) & i10;
                i7 = (3158064 & i10) >> 2;
            }
            return i7 | i9;
        }

        final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.F f5) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, f5), Q.y(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i5, float f5, float f6) {
            RecyclerView.m itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i5 == 8 ? 200L : 250L;
            }
            return i5 == 8 ? itemAnimator.n() : itemAnimator.o();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public float getMoveThreshold(RecyclerView.F f5) {
            return 0.5f;
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.F f5);

        public float getSwipeThreshold(RecyclerView.F f5) {
            return 0.5f;
        }

        boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.F f5) {
            return (getAbsoluteMovementFlags(recyclerView, f5) & 16711680) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i5, int i6, int i7, long j5) {
            int iSignum = (int) (((int) (((int) Math.signum(i6)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i6) * 1.0f) / i5)))) * sDragScrollInterpolator.getInterpolation(j5 <= 2000 ? j5 / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i6 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        public abstract boolean isItemViewSwipeEnabled();

        public abstract boolean isLongPressDragEnabled();

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.F f5, float f6, float f7, int i5, boolean z4) {
            n.f12488a.c(canvas, recyclerView, f5.itemView, f6, f7, i5, z4);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.F f5, float f6, float f7, int i5, boolean z4) {
            n.f12488a.d(canvas, recyclerView, f5.itemView, f6, f7, i5, z4);
        }

        void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.F f5, List<g> list, int i5, float f6, float f7) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                g gVar = list.get(i6);
                gVar.e();
                int iSave = canvas.save();
                onChildDraw(canvas, recyclerView, gVar.f12477e, gVar.f12482j, gVar.f12483k, gVar.f12478f, false);
                canvas.restoreToCount(iSave);
            }
            if (f5 != null) {
                int iSave2 = canvas.save();
                onChildDraw(canvas, recyclerView, f5, f6, f7, i5, true);
                canvas.restoreToCount(iSave2);
            }
        }

        void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.F f5, List<g> list, int i5, float f6, float f7) {
            int size = list.size();
            boolean z4 = false;
            for (int i6 = 0; i6 < size; i6++) {
                g gVar = list.get(i6);
                int iSave = canvas.save();
                onChildDrawOver(canvas, recyclerView, gVar.f12477e, gVar.f12482j, gVar.f12483k, gVar.f12478f, false);
                canvas.restoreToCount(iSave);
            }
            if (f5 != null) {
                int iSave2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, f5, f6, f7, i5, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i7 = size - 1; i7 >= 0; i7--) {
                g gVar2 = list.get(i7);
                boolean z5 = gVar2.f12485m;
                if (z5 && !gVar2.f12481i) {
                    list.remove(i7);
                } else if (!z5) {
                    z4 = true;
                }
            }
            if (z4) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.F f5, RecyclerView.F f6);

        /* JADX WARN: Multi-variable type inference failed */
        public void onMoved(RecyclerView recyclerView, RecyclerView.F f5, int i5, RecyclerView.F f6, int i6, int i7, int i8) {
            RecyclerView.p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof h) {
                ((h) layoutManager).d(f5.itemView, f6.itemView, i7, i8);
                return;
            }
            if (layoutManager.v()) {
                if (layoutManager.b0(f6.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.C1(i6);
                }
                if (layoutManager.e0(f6.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.C1(i6);
                }
            }
            if (layoutManager.w()) {
                if (layoutManager.f0(f6.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.C1(i6);
                }
                if (layoutManager.Z(f6.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.C1(i6);
                }
            }
        }

        public void onSelectedChanged(RecyclerView.F f5, int i5) {
            if (f5 != null) {
                n.f12488a.b(f5.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.F f5, int i5);

        public float getSwipeEscapeVelocity(float f5) {
            return f5;
        }

        public float getSwipeVelocityThreshold(float f5) {
            return f5;
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    static class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f12473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f12474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f12475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f12476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final RecyclerView.F f12477e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f12478f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final ValueAnimator f12479g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f12480h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f12481i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f12482j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f12483k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f12484l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f12485m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f12486n;

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        g(RecyclerView.F f5, int i5, int i6, float f6, float f7, float f8, float f9) {
            this.f12478f = i6;
            this.f12480h = i5;
            this.f12477e = f5;
            this.f12473a = f6;
            this.f12474b = f7;
            this.f12475c = f8;
            this.f12476d = f9;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f12479g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat.setTarget(f5.itemView);
            valueAnimatorOfFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.f12479g.cancel();
        }

        public void b(long j5) {
            this.f12479g.setDuration(j5);
        }

        public void c(float f5) {
            this.f12486n = f5;
        }

        public void d() {
            this.f12477e.setIsRecyclable(false);
            this.f12479g.start();
        }

        public void e() {
            float f5 = this.f12473a;
            float f6 = this.f12475c;
            if (f5 == f6) {
                this.f12482j = this.f12477e.itemView.getTranslationX();
            } else {
                this.f12482j = f5 + (this.f12486n * (f6 - f5));
            }
            float f7 = this.f12474b;
            float f8 = this.f12476d;
            if (f7 == f8) {
                this.f12483k = this.f12477e.itemView.getTranslationY();
            } else {
                this.f12483k = f7 + (this.f12486n * (f8 - f7));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f12485m) {
                this.f12477e.setIsRecyclable(true);
            }
            this.f12485m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void d(View view) {
    }
}
