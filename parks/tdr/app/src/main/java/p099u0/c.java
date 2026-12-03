package p099u0;

import Ta.Q;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f20183x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20185b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f20187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f20188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f20189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f20190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f20191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f20192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f20193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f20195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f20196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f20197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f20198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f20199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f20201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0213c f20202s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f20203t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f20204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f20205v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20186c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f20206w = new b();

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.E(0);
        }
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0213c abstractC0213c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0213c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f20205v = viewGroup;
        this.f20202s = abstractC0213c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i5 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f20199p = i5;
        this.f20198o = i5;
        this.f20185b = viewConfiguration.getScaledTouchSlop();
        this.f20196m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f20197n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f20201r = new OverScroller(context, f20183x);
    }

    private void A() {
        this.f20195l.computeCurrentVelocity(1000, this.f20196m);
        n(e(this.f20195l.getXVelocity(this.f20186c), this.f20197n, this.f20196m), e(this.f20195l.getYVelocity(this.f20186c), this.f20197n, this.f20196m));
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
    /* JADX WARN: Type inference failed for: r2v1, types: [u0.c$c] */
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
    private void B(float f5, float f6, int i5) {
        int i6;
        boolean zC = c(f5, f6, i5, 1);
        ?? r5 = zC;
        if (c(f6, f5, i5, 4)) {
            r5 = (zC ? 1 : 0) | 4;
        }
        ?? r6 = r5;
        if (c(f5, f6, i5, 2)) {
            r6 = (r5 == true ? 1 : 0) | 2;
        }
        ?? r7 = r6;
        if (c(f6, f5, i5, 8)) {
            i6 = (r6 == true ? 1 : 0) | 8;
        }
        if (r7 == 0) {
            r7 = i6;
            return;
        }
        r7 = i6;
        int[] iArr = this.f20192i;
        iArr[i5] = (iArr[i5] | r7) == true ? 1 : 0;
        this.f20202s.f(r7, i5);
    }

    private void C(float f5, float f6, int i5) {
        q(i5);
        float[] fArr = this.f20187d;
        this.f20189f[i5] = f5;
        fArr[i5] = f5;
        float[] fArr2 = this.f20188e;
        this.f20190g[i5] = f6;
        fArr2[i5] = f6;
        this.f20191h[i5] = t((int) f5, (int) f6);
        this.f20194k |= 1 << i5;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i5 = 0; i5 < pointerCount; i5++) {
            int pointerId = motionEvent.getPointerId(i5);
            if (x(pointerId)) {
                float x4 = motionEvent.getX(i5);
                float y4 = motionEvent.getY(i5);
                this.f20189f[pointerId] = x4;
                this.f20190g[pointerId] = y4;
            }
        }
    }

    private boolean c(float f5, float f6, int i5, int i6) {
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f6);
        if ((this.f20191h[i5] & i6) == i6 && (this.f20200q & i6) != 0 && (this.f20193j[i5] & i6) != i6 && (this.f20192i[i5] & i6) != i6) {
            int i7 = this.f20185b;
            if (fAbs > i7 || fAbs2 > i7) {
                if (fAbs < fAbs2 * 0.5f && this.f20202s.g(i6)) {
                    int[] iArr = this.f20193j;
                    iArr[i5] = iArr[i5] | i6;
                    return false;
                }
                if ((this.f20192i[i5] & i6) == 0 && fAbs > this.f20185b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(View view, float f5, float f6) {
        if (view == null) {
            return false;
        }
        boolean z4 = this.f20202s.d(view) > 0;
        boolean z5 = this.f20202s.e(view) > 0;
        if (z4 && z5) {
            float f7 = (f5 * f5) + (f6 * f6);
            int i5 = this.f20185b;
            return f7 > ((float) (i5 * i5));
        }
        if (z4) {
            return Math.abs(f5) > ((float) this.f20185b);
        }
        return z5 && Math.abs(f6) > ((float) this.f20185b);
    }

    private float e(float f5, float f6, float f7) {
        float fAbs = Math.abs(f5);
        if (fAbs < f6) {
            return 0.0f;
        }
        if (fAbs > f7) {
            return f5 > 0.0f ? f7 : -f7;
        }
        return f5;
    }

    private int f(int i5, int i6, int i7) {
        int iAbs = Math.abs(i5);
        if (iAbs < i6) {
            return 0;
        }
        if (iAbs > i7) {
            return i5 > 0 ? i7 : -i7;
        }
        return i5;
    }

    private void g() {
        float[] fArr = this.f20187d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f20188e, 0.0f);
        Arrays.fill(this.f20189f, 0.0f);
        Arrays.fill(this.f20190g, 0.0f);
        Arrays.fill(this.f20191h, 0);
        Arrays.fill(this.f20192i, 0);
        Arrays.fill(this.f20193j, 0);
        this.f20194k = 0;
    }

    private void h(int i5) {
        if (this.f20187d == null || !w(i5)) {
            return;
        }
        this.f20187d[i5] = 0.0f;
        this.f20188e[i5] = 0.0f;
        this.f20189f[i5] = 0.0f;
        this.f20190g[i5] = 0.0f;
        this.f20191h[i5] = 0;
        this.f20192i[i5] = 0;
        this.f20193j[i5] = 0;
        this.f20194k = (~(1 << i5)) & this.f20194k;
    }

    private int i(int i5, int i6, int i7) {
        if (i5 == 0) {
            return 0;
        }
        int width = this.f20205v.getWidth();
        float f5 = width / 2;
        float fO = f5 + (o(Math.min(1.0f, Math.abs(i5) / width)) * f5);
        int iAbs = Math.abs(i6);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fO / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / i7) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i5, int i6, int i7, int i8) {
        float f5;
        float f6;
        float f7;
        float f8;
        int iF = f(i7, (int) this.f20197n, (int) this.f20196m);
        int iF2 = f(i8, (int) this.f20197n, (int) this.f20196m);
        int iAbs = Math.abs(i5);
        int iAbs2 = Math.abs(i6);
        int iAbs3 = Math.abs(iF);
        int iAbs4 = Math.abs(iF2);
        int i9 = iAbs3 + iAbs4;
        int i10 = iAbs + iAbs2;
        if (iF != 0) {
            f5 = iAbs3;
            f6 = i9;
        } else {
            f5 = iAbs;
            f6 = i10;
        }
        float f9 = f5 / f6;
        if (iF2 != 0) {
            f7 = iAbs4;
            f8 = i9;
        } else {
            f7 = iAbs2;
            f8 = i10;
        }
        return (int) ((i(i5, iF, this.f20202s.d(view)) * f9) + (i(i6, iF2, this.f20202s.e(view)) * (f7 / f8)));
    }

    public static c l(ViewGroup viewGroup, float f5, AbstractC0213c abstractC0213c) {
        c cVarM = m(viewGroup, abstractC0213c);
        cVarM.f20185b = (int) (cVarM.f20185b * (1.0f / f5));
        return cVarM;
    }

    public static c m(ViewGroup viewGroup, AbstractC0213c abstractC0213c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0213c);
    }

    private void n(float f5, float f6) {
        this.f20204u = true;
        this.f20202s.l(this.f20203t, f5, f6);
        this.f20204u = false;
        if (this.f20184a == 1) {
            E(0);
        }
    }

    private float o(float f5) {
        return (float) Math.sin((f5 - 0.5f) * 0.47123894f);
    }

    private void p(int i5, int i6, int i7, int i8) {
        int left = this.f20203t.getLeft();
        int top = this.f20203t.getTop();
        if (i7 != 0) {
            i5 = this.f20202s.a(this.f20203t, i5, i7);
            Q.U(this.f20203t, i5 - left);
        }
        int i9 = i5;
        if (i8 != 0) {
            i6 = this.f20202s.b(this.f20203t, i6, i8);
            Q.V(this.f20203t, i6 - top);
        }
        int i10 = i6;
        if (i7 == 0 && i8 == 0) {
            return;
        }
        this.f20202s.k(this.f20203t, i9, i10, i9 - left, i10 - top);
    }

    private void q(int i5) {
        float[] fArr = this.f20187d;
        if (fArr == null || fArr.length <= i5) {
            int i6 = i5 + 1;
            float[] fArr2 = new float[i6];
            float[] fArr3 = new float[i6];
            float[] fArr4 = new float[i6];
            float[] fArr5 = new float[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f20188e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f20189f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f20190g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f20191h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f20192i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f20193j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f20187d = fArr2;
            this.f20188e = fArr3;
            this.f20189f = fArr4;
            this.f20190g = fArr5;
            this.f20191h = iArr;
            this.f20192i = iArr2;
            this.f20193j = iArr3;
        }
    }

    private boolean s(int i5, int i6, int i7, int i8) {
        int left = this.f20203t.getLeft();
        int top = this.f20203t.getTop();
        int i9 = i5 - left;
        int i10 = i6 - top;
        if (i9 == 0 && i10 == 0) {
            this.f20201r.abortAnimation();
            E(0);
            return false;
        }
        this.f20201r.startScroll(left, top, i9, i10, j(this.f20203t, i9, i10, i7, i8));
        E(2);
        return true;
    }

    private int t(int i5, int i6) {
        int i7 = i5 < this.f20205v.getLeft() + this.f20198o ? 1 : 0;
        if (i6 < this.f20205v.getTop() + this.f20198o) {
            i7 |= 4;
        }
        if (i5 > this.f20205v.getRight() - this.f20198o) {
            i7 |= 2;
        }
        return i6 > this.f20205v.getBottom() - this.f20198o ? i7 | 8 : i7;
    }

    private boolean x(int i5) {
        if (w(i5)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i5 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void E(int i5) {
        this.f20205v.removeCallbacks(this.f20206w);
        if (this.f20184a != i5) {
            this.f20184a = i5;
            this.f20202s.j(i5);
            if (this.f20184a == 0) {
                this.f20203t = null;
            }
        }
    }

    public boolean F(int i5, int i6) {
        if (this.f20204u) {
            return s(i5, i6, (int) this.f20195l.getXVelocity(this.f20186c), (int) this.f20195l.getYVelocity(this.f20186c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    public boolean G(MotionEvent motionEvent) {
        View viewR;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f20195l == null) {
            this.f20195l = VelocityTracker.obtain();
        }
        this.f20195l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            C(x4, y4, pointerId);
            View viewR2 = r((int) x4, (int) y4);
            if (viewR2 == this.f20203t && this.f20184a == 2) {
                I(viewR2, pointerId);
            }
            int i5 = this.f20191h[pointerId];
            int i6 = this.f20200q;
            if ((i5 & i6) != 0) {
                this.f20202s.h(i5 & i6, pointerId);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x5 = motionEvent.getX(actionIndex);
                float y5 = motionEvent.getY(actionIndex);
                C(x5, y5, pointerId2);
                int i7 = this.f20184a;
                if (i7 == 0) {
                    int i8 = this.f20191h[pointerId2];
                    int i9 = this.f20200q;
                    if ((i8 & i9) != 0) {
                        this.f20202s.h(i8 & i9, pointerId2);
                    }
                } else if (i7 == 2 && (viewR = r((int) x5, (int) y5)) == this.f20203t) {
                    I(viewR, pointerId2);
                }
            } else if (actionMasked == 6) {
                h(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f20187d != null && this.f20188e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 0; i10 < pointerCount; i10++) {
                int pointerId3 = motionEvent.getPointerId(i10);
                if (x(pointerId3)) {
                    float x6 = motionEvent.getX(i10);
                    float y6 = motionEvent.getY(i10);
                    float f5 = x6 - this.f20187d[pointerId3];
                    float f6 = y6 - this.f20188e[pointerId3];
                    View viewR3 = r((int) x6, (int) y6);
                    boolean z4 = viewR3 != null && d(viewR3, f5, f6);
                    if (!z4) {
                        B(f5, f6, pointerId3);
                        if (this.f20184a != 1) {
                            break;
                        }
                    } else {
                        int left = viewR3.getLeft();
                        int i11 = (int) f5;
                        int iA = this.f20202s.a(viewR3, left + i11, i11);
                        int top = viewR3.getTop();
                        int i12 = (int) f6;
                        int iB = this.f20202s.b(viewR3, top + i12, i12);
                        int iD = this.f20202s.d(viewR3);
                        int iE = this.f20202s.e(viewR3);
                        if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                            break;
                        }
                        B(f5, f6, pointerId3);
                        if (this.f20184a != 1 || (z4 && I(viewR3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            D(motionEvent);
        }
        return this.f20184a == 1;
    }

    public boolean H(View view, int i5, int i6) {
        this.f20203t = view;
        this.f20186c = -1;
        boolean zS = s(i5, i6, 0, 0);
        if (!zS && this.f20184a == 0 && this.f20203t != null) {
            this.f20203t = null;
        }
        return zS;
    }

    boolean I(View view, int i5) {
        if (view == this.f20203t && this.f20186c == i5) {
            return true;
        }
        if (view == null || !this.f20202s.m(view, i5)) {
            return false;
        }
        this.f20186c = i5;
        b(view, i5);
        return true;
    }

    public void a() {
        this.f20186c = -1;
        g();
        VelocityTracker velocityTracker = this.f20195l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f20195l = null;
        }
    }

    public void b(View view, int i5) {
        if (view.getParent() == this.f20205v) {
            this.f20203t = view;
            this.f20186c = i5;
            this.f20202s.i(view, i5);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f20205v + ")");
    }

    public boolean k(boolean z4) {
        if (this.f20184a == 2) {
            boolean zComputeScrollOffset = this.f20201r.computeScrollOffset();
            int currX = this.f20201r.getCurrX();
            int currY = this.f20201r.getCurrY();
            int left = currX - this.f20203t.getLeft();
            int top = currY - this.f20203t.getTop();
            if (left != 0) {
                Q.U(this.f20203t, left);
            }
            if (top != 0) {
                Q.V(this.f20203t, top);
            }
            if (left != 0 || top != 0) {
                this.f20202s.k(this.f20203t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f20201r.getFinalX() && currY == this.f20201r.getFinalY()) {
                this.f20201r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z4) {
                    this.f20205v.post(this.f20206w);
                } else {
                    E(0);
                }
            }
        }
        return this.f20184a == 2;
    }

    public View r(int i5, int i6) {
        for (int childCount = this.f20205v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f20205v.getChildAt(this.f20202s.c(childCount));
            if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && i6 >= childAt.getTop() && i6 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f20185b;
    }

    public boolean v(int i5, int i6) {
        return y(this.f20203t, i5, i6);
    }

    public boolean w(int i5) {
        return (this.f20194k & (1 << i5)) != 0;
    }

    public boolean y(View view, int i5, int i6) {
        return view != null && i5 >= view.getLeft() && i5 < view.getRight() && i6 >= view.getTop() && i6 < view.getBottom();
    }

    public void z(MotionEvent motionEvent) {
        int i5;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f20195l == null) {
            this.f20195l = VelocityTracker.obtain();
        }
        this.f20195l.addMovement(motionEvent);
        int i6 = 0;
        if (actionMasked == 0) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewR = r((int) x4, (int) y4);
            C(x4, y4, pointerId);
            I(viewR, pointerId);
            int i7 = this.f20191h[pointerId];
            int i8 = this.f20200q;
            if ((i7 & i8) != 0) {
                this.f20202s.h(i7 & i8, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f20184a == 1) {
                A();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f20184a == 1) {
                if (x(this.f20186c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f20186c);
                    float x5 = motionEvent.getX(iFindPointerIndex);
                    float y5 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f20189f;
                    int i9 = this.f20186c;
                    int i10 = (int) (x5 - fArr[i9]);
                    int i11 = (int) (y5 - this.f20190g[i9]);
                    p(this.f20203t.getLeft() + i10, this.f20203t.getTop() + i11, i10, i11);
                    D(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i6 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i6);
                if (x(pointerId2)) {
                    float x6 = motionEvent.getX(i6);
                    float y6 = motionEvent.getY(i6);
                    float f5 = x6 - this.f20187d[pointerId2];
                    float f6 = y6 - this.f20188e[pointerId2];
                    B(f5, f6, pointerId2);
                    if (this.f20184a != 1) {
                        View viewR2 = r((int) x6, (int) y6);
                        if (d(viewR2, f5, f6) && I(viewR2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i6++;
            }
            D(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f20184a == 1) {
                n(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x7 = motionEvent.getX(actionIndex);
            float y7 = motionEvent.getY(actionIndex);
            C(x7, y7, pointerId3);
            if (this.f20184a != 0) {
                if (v((int) x7, (int) y7)) {
                    I(this.f20203t, pointerId3);
                    return;
                }
                return;
            } else {
                I(r((int) x7, (int) y7), pointerId3);
                int i12 = this.f20191h[pointerId3];
                int i13 = this.f20200q;
                if ((i12 & i13) != 0) {
                    this.f20202s.h(i12 & i13, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f20184a == 1 && pointerId4 == this.f20186c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i6 >= pointerCount2) {
                    i5 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i6);
                if (pointerId5 != this.f20186c) {
                    View viewR3 = r((int) motionEvent.getX(i6), (int) motionEvent.getY(i6));
                    View view = this.f20203t;
                    if (viewR3 == view && I(view, pointerId5)) {
                        i5 = this.f20186c;
                        break;
                    }
                }
                i6++;
            }
            if (i5 == -1) {
                A();
            }
        }
        h(pointerId4);
    }

    /* JADX INFO: renamed from: u0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class AbstractC0213c {
        public abstract int a(View view, int i5, int i6);

        public abstract int b(View view, int i5, int i6);

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public boolean g(int i5) {
            return false;
        }

        public abstract void l(View view, float f5, float f6);

        public abstract boolean m(View view, int i5);

        public int c(int i5) {
            return i5;
        }

        public void j(int i5) {
        }

        public void f(int i5, int i6) {
        }

        public void h(int i5, int i6) {
        }

        public void i(View view, int i5) {
        }

        public void k(View view, int i5, int i6, int i7, int i8) {
        }
    }
}
