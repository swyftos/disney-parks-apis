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
import androidx.recyclerview.R$dimen;
import java.util.ArrayList;
import java.util.List;
import p159m0.Q;

/* JADX INFO: compiled from: ItemTouchHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l extends RecyclerView.o implements RecyclerView.r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private f f21785A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Rect f21787C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f21788D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f21792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f21793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f21794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f21795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f21796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f21797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f21798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f21799k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    e f21801m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f21803o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21805q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    RecyclerView f21806r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    VelocityTracker f21808t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<RecyclerView.F> f21809u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<Integer> f21810v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    p159m0.r f21814z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<View> f21789a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f21790b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RecyclerView.F f21791c = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f21800l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f21802n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    List<g> f21804p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Runnable f21807s = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RecyclerView.k f21811w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View f21812x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f21813y = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final RecyclerView.t f21786B = new b();

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            if (lVar.f21791c == null || !lVar.y()) {
                return;
            }
            l lVar2 = l.this;
            RecyclerView.F f10 = lVar2.f21791c;
            if (f10 != null) {
                lVar2.t(f10);
            }
            l lVar3 = l.this;
            lVar3.f21806r.removeCallbacks(lVar3.f21807s);
            Q.c0(l.this.f21806r, this);
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class b implements RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
            l.this.f21814z.a(motionEvent);
            VelocityTracker velocityTracker = l.this.f21808t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (l.this.f21800l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(l.this.f21800l);
            if (iFindPointerIndex >= 0) {
                l.this.i(actionMasked, motionEvent, iFindPointerIndex);
            }
            l lVar = l.this;
            RecyclerView.F f10 = lVar.f21791c;
            if (f10 == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        lVar.E(motionEvent, lVar.f21803o, iFindPointerIndex);
                        l.this.t(f10);
                        l lVar2 = l.this;
                        lVar2.f21806r.removeCallbacks(lVar2.f21807s);
                        l.this.f21807s.run();
                        l.this.f21806r.invalidate();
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
                    if (pointerId == lVar3.f21800l) {
                        lVar3.f21800l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        l lVar4 = l.this;
                        lVar4.E(motionEvent, lVar4.f21803o, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = lVar.f21808t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            l.this.z(null, 0);
            l.this.f21800l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            g gVarM;
            l.this.f21814z.a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                l.this.f21800l = motionEvent.getPointerId(0);
                l.this.f21792d = motionEvent.getX();
                l.this.f21793e = motionEvent.getY();
                l.this.u();
                l lVar = l.this;
                if (lVar.f21791c == null && (gVarM = lVar.m(motionEvent)) != null) {
                    l lVar2 = l.this;
                    lVar2.f21792d -= gVarM.f21834j;
                    lVar2.f21793e -= gVarM.f21835k;
                    lVar2.l(gVarM.f21829e, true);
                    if (l.this.f21789a.remove(gVarM.f21829e.itemView)) {
                        l lVar3 = l.this;
                        lVar3.f21801m.clearView(lVar3.f21806r, gVarM.f21829e);
                    }
                    l.this.z(gVarM.f21829e, gVarM.f21830f);
                    l lVar4 = l.this;
                    lVar4.E(motionEvent, lVar4.f21803o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                l lVar5 = l.this;
                lVar5.f21800l = -1;
                lVar5.z(null, 0);
            } else {
                int i10 = l.this.f21800l;
                if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    l.this.i(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = l.this.f21808t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return l.this.f21791c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void e(boolean z10) {
            if (z10) {
                l.this.z(null, 0);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class c extends g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f21817o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f21818p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.F f10, int i10, int i11, float f11, float f12, float f13, float f14, int i12, RecyclerView.F f15) {
            super(f10, i10, i11, f11, f12, f13, f14);
            this.f21817o = i12;
            this.f21818p = f15;
        }

        @Override // androidx.recyclerview.widget.l.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f21836l) {
                return;
            }
            if (this.f21817o <= 0) {
                l lVar = l.this;
                lVar.f21801m.clearView(lVar.f21806r, this.f21818p);
            } else {
                l.this.f21789a.add(this.f21818p.itemView);
                this.f21833i = true;
                int i10 = this.f21817o;
                if (i10 > 0) {
                    l.this.v(this, i10);
                }
            }
            l lVar2 = l.this;
            View view = lVar2.f21812x;
            View view2 = this.f21818p.itemView;
            if (view == view2) {
                lVar2.x(view2);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f21820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21821b;

        d(g gVar, int i10) {
            this.f21820a = gVar;
            this.f21821b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = l.this.f21806r;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            g gVar = this.f21820a;
            if (gVar.f21836l || gVar.f21829e.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.m itemAnimator = l.this.f21806r.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.q(null)) && !l.this.r()) {
                l.this.f21801m.onSwiped(this.f21820a.f21829e, this.f21821b);
            } else {
                l.this.f21806r.post(this);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    private class f extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21823a = true;

        f() {
        }

        void a() {
            this.f21823a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewN;
            RecyclerView.F fT0;
            if (!this.f21823a || (viewN = l.this.n(motionEvent)) == null || (fT0 = l.this.f21806r.t0(viewN)) == null) {
                return;
            }
            l lVar = l.this;
            if (lVar.f21801m.hasDragFlag(lVar.f21806r, fT0)) {
                int pointerId = motionEvent.getPointerId(0);
                int i10 = l.this.f21800l;
                if (pointerId == i10) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    l lVar2 = l.this;
                    lVar2.f21792d = x10;
                    lVar2.f21793e = y10;
                    lVar2.f21797i = 0.0f;
                    lVar2.f21796h = 0.0f;
                    if (lVar2.f21801m.isLongPressDragEnabled()) {
                        l.this.z(fT0, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    public interface h {
        void d(View view, View view2, int i10, int i11);
    }

    public l(e eVar) {
        this.f21801m = eVar;
    }

    private void A() {
        this.f21805q = ViewConfiguration.get(this.f21806r.getContext()).getScaledTouchSlop();
        this.f21806r.o(this);
        this.f21806r.r(this.f21786B);
        this.f21806r.q(this);
        B();
    }

    private void B() {
        this.f21785A = new f();
        this.f21814z = new p159m0.r(this.f21806r.getContext(), this.f21785A);
    }

    private void C() {
        f fVar = this.f21785A;
        if (fVar != null) {
            fVar.a();
            this.f21785A = null;
        }
        if (this.f21814z != null) {
            this.f21814z = null;
        }
    }

    private int D(RecyclerView.F f10) {
        if (this.f21802n == 2) {
            return 0;
        }
        int movementFlags = this.f21801m.getMovementFlags(this.f21806r, f10);
        int iConvertToAbsoluteDirection = (this.f21801m.convertToAbsoluteDirection(movementFlags, Q.y(this.f21806r)) & 65280) >> 8;
        if (iConvertToAbsoluteDirection == 0) {
            return 0;
        }
        int i10 = (movementFlags & 65280) >> 8;
        if (Math.abs(this.f21796h) > Math.abs(this.f21797i)) {
            int iH = h(f10, iConvertToAbsoluteDirection);
            if (iH > 0) {
                return (i10 & iH) == 0 ? e.convertToRelativeDirection(iH, Q.y(this.f21806r)) : iH;
            }
            int iJ = j(f10, iConvertToAbsoluteDirection);
            if (iJ > 0) {
                return iJ;
            }
        } else {
            int iJ2 = j(f10, iConvertToAbsoluteDirection);
            if (iJ2 > 0) {
                return iJ2;
            }
            int iH2 = h(f10, iConvertToAbsoluteDirection);
            if (iH2 > 0) {
                return (i10 & iH2) == 0 ? e.convertToRelativeDirection(iH2, Q.y(this.f21806r)) : iH2;
            }
        }
        return 0;
    }

    private int h(RecyclerView.F f10, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = this.f21796h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f21808t;
        if (velocityTracker != null && this.f21800l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f21801m.getSwipeVelocityThreshold(this.f21795g));
            float xVelocity = this.f21808t.getXVelocity(this.f21800l);
            float yVelocity = this.f21808t.getYVelocity(this.f21800l);
            int i12 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i12 & i10) != 0 && i11 == i12 && fAbs >= this.f21801m.getSwipeEscapeVelocity(this.f21794f) && fAbs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float width = this.f21806r.getWidth() * this.f21801m.getSwipeThreshold(f10);
        if ((i10 & i11) == 0 || Math.abs(this.f21796h) <= width) {
            return 0;
        }
        return i11;
    }

    private int j(RecyclerView.F f10, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = this.f21797i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f21808t;
        if (velocityTracker != null && this.f21800l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f21801m.getSwipeVelocityThreshold(this.f21795g));
            float xVelocity = this.f21808t.getXVelocity(this.f21800l);
            float yVelocity = this.f21808t.getYVelocity(this.f21800l);
            int i12 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i12 & i10) != 0 && i12 == i11 && fAbs >= this.f21801m.getSwipeEscapeVelocity(this.f21794f) && fAbs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float height = this.f21806r.getHeight() * this.f21801m.getSwipeThreshold(f10);
        if ((i10 & i11) == 0 || Math.abs(this.f21797i) <= height) {
            return 0;
        }
        return i11;
    }

    private void k() {
        this.f21806r.q1(this);
        this.f21806r.s1(this.f21786B);
        this.f21806r.r1(this);
        for (int size = this.f21804p.size() - 1; size >= 0; size--) {
            g gVar = this.f21804p.get(0);
            gVar.a();
            this.f21801m.clearView(this.f21806r, gVar.f21829e);
        }
        this.f21804p.clear();
        this.f21812x = null;
        this.f21813y = -1;
        w();
        C();
    }

    private List<RecyclerView.F> o(RecyclerView.F f10) {
        RecyclerView.F f11 = f10;
        List<RecyclerView.F> list = this.f21809u;
        if (list == null) {
            this.f21809u = new ArrayList();
            this.f21810v = new ArrayList();
        } else {
            list.clear();
            this.f21810v.clear();
        }
        int boundingBoxMargin = this.f21801m.getBoundingBoxMargin();
        int iRound = Math.round(this.f21798j + this.f21796h) - boundingBoxMargin;
        int iRound2 = Math.round(this.f21799k + this.f21797i) - boundingBoxMargin;
        int i10 = boundingBoxMargin * 2;
        int width = f11.itemView.getWidth() + iRound + i10;
        int height = f11.itemView.getHeight() + iRound2 + i10;
        int i11 = (iRound + width) / 2;
        int i12 = (iRound2 + height) / 2;
        RecyclerView.p layoutManager = this.f21806r.getLayoutManager();
        int iU = layoutManager.U();
        int i13 = 0;
        while (i13 < iU) {
            View viewT = layoutManager.T(i13);
            if (viewT != f11.itemView && viewT.getBottom() >= iRound2 && viewT.getTop() <= height && viewT.getRight() >= iRound && viewT.getLeft() <= width) {
                RecyclerView.F fT0 = this.f21806r.t0(viewT);
                if (this.f21801m.canDropOver(this.f21806r, this.f21791c, fT0)) {
                    int iAbs = Math.abs(i11 - ((viewT.getLeft() + viewT.getRight()) / 2));
                    int iAbs2 = Math.abs(i12 - ((viewT.getTop() + viewT.getBottom()) / 2));
                    int i14 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.f21809u.size();
                    int i15 = 0;
                    for (int i16 = 0; i16 < size && i14 > this.f21810v.get(i16).intValue(); i16++) {
                        i15++;
                    }
                    this.f21809u.add(i15, fT0);
                    this.f21810v.add(i15, Integer.valueOf(i14));
                }
            }
            i13++;
            f11 = f10;
        }
        return this.f21809u;
    }

    private RecyclerView.F p(MotionEvent motionEvent) {
        View viewN;
        RecyclerView.p layoutManager = this.f21806r.getLayoutManager();
        int i10 = this.f21800l;
        if (i10 == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        float x10 = motionEvent.getX(iFindPointerIndex) - this.f21792d;
        float y10 = motionEvent.getY(iFindPointerIndex) - this.f21793e;
        float fAbs = Math.abs(x10);
        float fAbs2 = Math.abs(y10);
        int i11 = this.f21805q;
        if (fAbs < i11 && fAbs2 < i11) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.v()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.w()) && (viewN = n(motionEvent)) != null) {
            return this.f21806r.t0(viewN);
        }
        return null;
    }

    private void q(float[] fArr) {
        if ((this.f21803o & 12) != 0) {
            fArr[0] = (this.f21798j + this.f21796h) - this.f21791c.itemView.getLeft();
        } else {
            fArr[0] = this.f21791c.itemView.getTranslationX();
        }
        if ((this.f21803o & 3) != 0) {
            fArr[1] = (this.f21799k + this.f21797i) - this.f21791c.itemView.getTop();
        } else {
            fArr[1] = this.f21791c.itemView.getTranslationY();
        }
    }

    private static boolean s(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    private void w() {
        VelocityTracker velocityTracker = this.f21808t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21808t = null;
        }
    }

    void E(MotionEvent motionEvent, int i10, int i11) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f21792d;
        this.f21796h = f10;
        this.f21797i = y10 - this.f21793e;
        if ((i10 & 4) == 0) {
            this.f21796h = Math.max(0.0f, f10);
        }
        if ((i10 & 8) == 0) {
            this.f21796h = Math.min(0.0f, this.f21796h);
        }
        if ((i10 & 1) == 0) {
            this.f21797i = Math.max(0.0f, this.f21797i);
        }
        if ((i10 & 2) == 0) {
            this.f21797i = Math.min(0.0f, this.f21797i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void b(View view) {
        x(view);
        RecyclerView.F fT0 = this.f21806r.t0(view);
        if (fT0 == null) {
            return;
        }
        RecyclerView.F f10 = this.f21791c;
        if (f10 != null && fT0 == f10) {
            z(null, 0);
            return;
        }
        l(fT0, false);
        if (this.f21789a.remove(fT0.itemView)) {
            this.f21801m.clearView(this.f21806r, fT0);
        }
    }

    public void g(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f21806r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            k();
        }
        this.f21806r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f21794f = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_velocity);
            this.f21795g = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_max_velocity);
            A();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    @SuppressLint({"UnknownNullness"})
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.B b10) {
        rect.setEmpty();
    }

    void i(int i10, MotionEvent motionEvent, int i11) {
        RecyclerView.F fP;
        int absoluteMovementFlags;
        if (this.f21791c != null || i10 != 2 || this.f21802n == 2 || !this.f21801m.isItemViewSwipeEnabled() || this.f21806r.getScrollState() == 1 || (fP = p(motionEvent)) == null || (absoluteMovementFlags = (this.f21801m.getAbsoluteMovementFlags(this.f21806r, fP) & 65280) >> 8) == 0) {
            return;
        }
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f21792d;
        float f11 = y10 - this.f21793e;
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        int i12 = this.f21805q;
        if (fAbs >= i12 || fAbs2 >= i12) {
            if (fAbs > fAbs2) {
                if (f10 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                    return;
                }
                if (f10 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                    return;
                }
            } else {
                if (f11 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                    return;
                }
                if (f11 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                    return;
                }
            }
            this.f21797i = 0.0f;
            this.f21796h = 0.0f;
            this.f21800l = motionEvent.getPointerId(0);
            z(fP, 1);
        }
    }

    void l(RecyclerView.F f10, boolean z10) {
        for (int size = this.f21804p.size() - 1; size >= 0; size--) {
            g gVar = this.f21804p.get(size);
            if (gVar.f21829e == f10) {
                gVar.f21836l |= z10;
                if (!gVar.f21837m) {
                    gVar.a();
                }
                this.f21804p.remove(size);
                return;
            }
        }
    }

    g m(MotionEvent motionEvent) {
        if (this.f21804p.isEmpty()) {
            return null;
        }
        View viewN = n(motionEvent);
        for (int size = this.f21804p.size() - 1; size >= 0; size--) {
            g gVar = this.f21804p.get(size);
            if (gVar.f21829e.itemView == viewN) {
                return gVar;
            }
        }
        return null;
    }

    View n(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.F f10 = this.f21791c;
        if (f10 != null) {
            View view = f10.itemView;
            if (s(view, x10, y10, this.f21798j + this.f21796h, this.f21799k + this.f21797i)) {
                return view;
            }
        }
        for (int size = this.f21804p.size() - 1; size >= 0; size--) {
            g gVar = this.f21804p.get(size);
            View view2 = gVar.f21829e.itemView;
            if (s(view2, x10, y10, gVar.f21834j, gVar.f21835k)) {
                return view2;
            }
        }
        return this.f21806r.d0(x10, y10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    @SuppressLint({"UnknownNullness"})
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
        float f10;
        float f11;
        this.f21813y = -1;
        if (this.f21791c != null) {
            q(this.f21790b);
            float[] fArr = this.f21790b;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f21801m.onDraw(canvas, recyclerView, this.f21791c, this.f21804p, this.f21802n, f10, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
        float f10;
        float f11;
        if (this.f21791c != null) {
            q(this.f21790b);
            float[] fArr = this.f21790b;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f21801m.onDrawOver(canvas, recyclerView, this.f21791c, this.f21804p, this.f21802n, f10, f11);
    }

    boolean r() {
        int size = this.f21804p.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f21804p.get(i10).f21837m) {
                return true;
            }
        }
        return false;
    }

    void t(RecyclerView.F f10) {
        if (!this.f21806r.isLayoutRequested() && this.f21802n == 2) {
            float moveThreshold = this.f21801m.getMoveThreshold(f10);
            int i10 = (int) (this.f21798j + this.f21796h);
            int i11 = (int) (this.f21799k + this.f21797i);
            if (Math.abs(i11 - f10.itemView.getTop()) >= f10.itemView.getHeight() * moveThreshold || Math.abs(i10 - f10.itemView.getLeft()) >= f10.itemView.getWidth() * moveThreshold) {
                List<RecyclerView.F> listO = o(f10);
                if (listO.size() == 0) {
                    return;
                }
                RecyclerView.F fChooseDropTarget = this.f21801m.chooseDropTarget(f10, listO, i10, i11);
                if (fChooseDropTarget == null) {
                    this.f21809u.clear();
                    this.f21810v.clear();
                    return;
                }
                int absoluteAdapterPosition = fChooseDropTarget.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = f10.getAbsoluteAdapterPosition();
                if (this.f21801m.onMove(this.f21806r, f10, fChooseDropTarget)) {
                    this.f21801m.onMoved(this.f21806r, f10, absoluteAdapterPosition2, fChooseDropTarget, absoluteAdapterPosition, i10, i11);
                }
            }
        }
    }

    void u() {
        VelocityTracker velocityTracker = this.f21808t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f21808t = VelocityTracker.obtain();
    }

    void v(g gVar, int i10) {
        this.f21806r.post(new d(gVar, i10));
    }

    void x(View view) {
        if (view == this.f21812x) {
            this.f21812x = null;
            if (this.f21811w != null) {
                this.f21806r.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    boolean y() {
        int iInterpolateOutOfBoundsScroll;
        int iInterpolateOutOfBoundsScroll2;
        if (this.f21791c == null) {
            this.f21788D = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f21788D;
        long j11 = j10 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j10;
        RecyclerView.p layoutManager = this.f21806r.getLayoutManager();
        if (this.f21787C == null) {
            this.f21787C = new Rect();
        }
        layoutManager.u(this.f21791c.itemView, this.f21787C);
        if (layoutManager.v()) {
            int i10 = (int) (this.f21798j + this.f21796h);
            int paddingLeft = (i10 - this.f21787C.left) - this.f21806r.getPaddingLeft();
            float f10 = this.f21796h;
            if ((f10 >= 0.0f || paddingLeft >= 0) && (f10 <= 0.0f || (paddingLeft = ((i10 + this.f21791c.itemView.getWidth()) + this.f21787C.right) - (this.f21806r.getWidth() - this.f21806r.getPaddingRight())) <= 0)) {
                iInterpolateOutOfBoundsScroll = 0;
            } else {
                iInterpolateOutOfBoundsScroll = paddingLeft;
            }
        } else {
            iInterpolateOutOfBoundsScroll = 0;
        }
        if (layoutManager.w()) {
            int i11 = (int) (this.f21799k + this.f21797i);
            iInterpolateOutOfBoundsScroll2 = (i11 - this.f21787C.top) - this.f21806r.getPaddingTop();
            float f11 = this.f21797i;
            if ((f11 >= 0.0f || iInterpolateOutOfBoundsScroll2 >= 0) && (f11 <= 0.0f || (iInterpolateOutOfBoundsScroll2 = ((i11 + this.f21791c.itemView.getHeight()) + this.f21787C.bottom) - (this.f21806r.getHeight() - this.f21806r.getPaddingBottom())) <= 0)) {
                iInterpolateOutOfBoundsScroll2 = 0;
            }
        } else {
            iInterpolateOutOfBoundsScroll2 = 0;
        }
        if (iInterpolateOutOfBoundsScroll != 0) {
            iInterpolateOutOfBoundsScroll = this.f21801m.interpolateOutOfBoundsScroll(this.f21806r, this.f21791c.itemView.getWidth(), iInterpolateOutOfBoundsScroll, this.f21806r.getWidth(), j11);
        }
        int i12 = iInterpolateOutOfBoundsScroll;
        if (iInterpolateOutOfBoundsScroll2 != 0) {
            iInterpolateOutOfBoundsScroll2 = this.f21801m.interpolateOutOfBoundsScroll(this.f21806r, this.f21791c.itemView.getHeight(), iInterpolateOutOfBoundsScroll2, this.f21806r.getHeight(), j11);
        }
        if (i12 == 0 && iInterpolateOutOfBoundsScroll2 == 0) {
            this.f21788D = Long.MIN_VALUE;
            return false;
        }
        if (this.f21788D == Long.MIN_VALUE) {
            this.f21788D = jCurrentTimeMillis;
        }
        this.f21806r.scrollBy(i12, iInterpolateOutOfBoundsScroll2);
        return true;
    }

    void z(RecyclerView.F f10, int i10) {
        boolean z10;
        float fSignum;
        float fSignum2;
        if (f10 == this.f21791c && i10 == this.f21802n) {
            return;
        }
        this.f21788D = Long.MIN_VALUE;
        int i11 = this.f21802n;
        l(f10, true);
        this.f21802n = i10;
        if (i10 == 2) {
            if (f10 == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f21812x = f10.itemView;
            f();
        }
        int i12 = (1 << ((i10 * 8) + 8)) - 1;
        RecyclerView.F f11 = this.f21791c;
        boolean z11 = false;
        if (f11 != null) {
            if (f11.itemView.getParent() != null) {
                int iD = i11 == 2 ? 0 : D(f11);
                w();
                int i13 = 4;
                if (iD == 1 || iD == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f21797i) * this.f21806r.getHeight();
                } else if (iD == 4 || iD == 8 || iD == 16 || iD == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.f21796h) * this.f21806r.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                if (i11 == 2) {
                    i13 = 8;
                } else if (iD > 0) {
                    i13 = 2;
                }
                q(this.f21790b);
                float[] fArr = this.f21790b;
                float f12 = fArr[0];
                float f13 = fArr[1];
                z10 = false;
                c cVar = new c(f11, i13, i11, f12, f13, fSignum, fSignum2, iD, f11);
                cVar.b(this.f21801m.getAnimationDuration(this.f21806r, i13, fSignum - f12, fSignum2 - f13));
                this.f21804p.add(cVar);
                cVar.d();
                z11 = true;
            } else {
                z10 = false;
                x(f11.itemView);
                this.f21801m.clearView(this.f21806r, f11);
                z11 = false;
            }
            this.f21791c = null;
        } else {
            z10 = false;
        }
        if (f10 != null) {
            this.f21803o = (this.f21801m.getAbsoluteMovementFlags(this.f21806r, f10) & i12) >> (this.f21802n * 8);
            this.f21798j = f10.itemView.getLeft();
            this.f21799k = f10.itemView.getTop();
            this.f21791c = f10;
            if (i10 == 2) {
                f10.itemView.performHapticFeedback(z10 ? 1 : 0);
            }
        }
        ViewParent parent = this.f21806r.getParent();
        if (parent != null) {
            if (this.f21791c != null) {
                z10 = true;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
        if (!z11) {
            this.f21806r.getLayoutManager().D1();
        }
        this.f21801m.onSelectedChanged(this.f21791c, this.f21802n);
        this.f21806r.invalidate();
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
            public float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        public static int convertToRelativeDirection(int i10, int i11) {
            int i12;
            int i13 = i10 & 789516;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 << 2;
            } else {
                int i15 = i13 << 1;
                i14 |= (-789517) & i15;
                i12 = (i15 & 789516) << 2;
            }
            return i14 | i12;
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R$dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int i10, int i11) {
            return i11 << (i10 * 8);
        }

        public static int makeMovementFlags(int i10, int i11) {
            return makeFlag(2, i10) | makeFlag(1, i11) | makeFlag(0, i11 | i10);
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.F f10, RecyclerView.F f11) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public RecyclerView.F chooseDropTarget(RecyclerView.F f10, List<RecyclerView.F> list, int i10, int i11) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = f10.itemView.getWidth() + i10;
            int height = f10.itemView.getHeight() + i11;
            int left2 = i10 - f10.itemView.getLeft();
            int top2 = i11 - f10.itemView.getTop();
            int size = list.size();
            RecyclerView.F f11 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.F f12 = list.get(i13);
                if (left2 > 0 && (right = f12.itemView.getRight() - width) < 0 && f12.itemView.getRight() > f10.itemView.getRight() && (iAbs4 = Math.abs(right)) > i12) {
                    f11 = f12;
                    i12 = iAbs4;
                }
                if (left2 < 0 && (left = f12.itemView.getLeft() - i10) > 0 && f12.itemView.getLeft() < f10.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i12) {
                    f11 = f12;
                    i12 = iAbs3;
                }
                if (top2 < 0 && (top = f12.itemView.getTop() - i11) > 0 && f12.itemView.getTop() < f10.itemView.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    f11 = f12;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = f12.itemView.getBottom() - height) < 0 && f12.itemView.getBottom() > f10.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    f11 = f12;
                    i12 = iAbs;
                }
            }
            return f11;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.F f10) {
            n.f21840a.a(f10.itemView);
        }

        public int convertToAbsoluteDirection(int i10, int i11) {
            int i12;
            int i13 = i10 & 3158064;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 >> 2;
            } else {
                int i15 = i13 >> 1;
                i14 |= (-3158065) & i15;
                i12 = (3158064 & i15) >> 2;
            }
            return i12 | i14;
        }

        final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.F f10) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, f10), Q.y(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i10, float f10, float f11) {
            RecyclerView.m itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i10 == 8 ? 200L : 250L;
            }
            return i10 == 8 ? itemAnimator.n() : itemAnimator.o();
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public float getMoveThreshold(RecyclerView.F f10) {
            return 0.5f;
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.F f10);

        public float getSwipeThreshold(RecyclerView.F f10) {
            return 0.5f;
        }

        boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.F f10) {
            return (getAbsoluteMovementFlags(recyclerView, f10) & 16711680) != 0;
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            int iSignum = (int) (((int) (((int) Math.signum(i11)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)))) * sDragScrollInterpolator.getInterpolation(j10 <= 2000 ? j10 / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i11 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        public abstract boolean isItemViewSwipeEnabled();

        public abstract boolean isLongPressDragEnabled();

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.F f10, float f11, float f12, int i10, boolean z10) {
            n.f21840a.c(canvas, recyclerView, f10.itemView, f11, f12, i10, z10);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.F f10, float f11, float f12, int i10, boolean z10) {
            n.f21840a.d(canvas, recyclerView, f10.itemView, f11, f12, i10, z10);
        }

        void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.F f10, List<g> list, int i10, float f11, float f12) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = list.get(i11);
                gVar.e();
                int iSave = canvas.save();
                onChildDraw(canvas, recyclerView, gVar.f21829e, gVar.f21834j, gVar.f21835k, gVar.f21830f, false);
                canvas.restoreToCount(iSave);
            }
            if (f10 != null) {
                int iSave2 = canvas.save();
                onChildDraw(canvas, recyclerView, f10, f11, f12, i10, true);
                canvas.restoreToCount(iSave2);
            }
        }

        void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.F f10, List<g> list, int i10, float f11, float f12) {
            int size = list.size();
            boolean z10 = false;
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = list.get(i11);
                int iSave = canvas.save();
                onChildDrawOver(canvas, recyclerView, gVar.f21829e, gVar.f21834j, gVar.f21835k, gVar.f21830f, false);
                canvas.restoreToCount(iSave);
            }
            if (f10 != null) {
                int iSave2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, f10, f11, f12, i10, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                g gVar2 = list.get(i12);
                boolean z11 = gVar2.f21837m;
                if (z11 && !gVar2.f21833i) {
                    list.remove(i12);
                } else if (!z11) {
                    z10 = true;
                }
            }
            if (z10) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.F f10, RecyclerView.F f11);

        /* JADX WARN: Multi-variable type inference failed */
        public void onMoved(RecyclerView recyclerView, RecyclerView.F f10, int i10, RecyclerView.F f11, int i11, int i12, int i13) {
            RecyclerView.p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof h) {
                ((h) layoutManager).d(f10.itemView, f11.itemView, i12, i13);
                return;
            }
            if (layoutManager.v()) {
                if (layoutManager.b0(f11.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.C1(i11);
                }
                if (layoutManager.e0(f11.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.C1(i11);
                }
            }
            if (layoutManager.w()) {
                if (layoutManager.f0(f11.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.C1(i11);
                }
                if (layoutManager.Z(f11.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.C1(i11);
                }
            }
        }

        public void onSelectedChanged(RecyclerView.F f10, int i10) {
            if (f10 != null) {
                n.f21840a.b(f10.itemView);
            }
        }

        public abstract void onSwiped(RecyclerView.F f10, int i10);

        public float getSwipeEscapeVelocity(float f10) {
            return f10;
        }

        public float getSwipeVelocityThreshold(float f10) {
            return f10;
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    static class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f21825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f21826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f21827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f21828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final RecyclerView.F f21829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f21830f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final ValueAnimator f21831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f21832h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f21833i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f21834j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f21835k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f21836l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f21837m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f21838n;

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        g(RecyclerView.F f10, int i10, int i11, float f11, float f12, float f13, float f14) {
            this.f21830f = i11;
            this.f21832h = i10;
            this.f21829e = f10;
            this.f21825a = f11;
            this.f21826b = f12;
            this.f21827c = f13;
            this.f21828d = f14;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f21831g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat.setTarget(f10.itemView);
            valueAnimatorOfFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.f21831g.cancel();
        }

        public void b(long j10) {
            this.f21831g.setDuration(j10);
        }

        public void c(float f10) {
            this.f21838n = f10;
        }

        public void d() {
            this.f21829e.setIsRecyclable(false);
            this.f21831g.start();
        }

        public void e() {
            float f10 = this.f21825a;
            float f11 = this.f21827c;
            if (f10 == f11) {
                this.f21834j = this.f21829e.itemView.getTranslationX();
            } else {
                this.f21834j = f10 + (this.f21838n * (f11 - f10));
            }
            float f12 = this.f21826b;
            float f13 = this.f21828d;
            if (f12 == f13) {
                this.f21835k = this.f21829e.itemView.getTranslationY();
            } else {
                this.f21835k = f12 + (this.f21838n * (f13 - f12));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f21837m) {
                this.f21829e.setIsRecyclable(true);
            }
            this.f21837m = true;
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
