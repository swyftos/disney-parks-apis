package a5;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.q0;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f567x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f569b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0006c f586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f589v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f570c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f590w = new b();

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.E(0);
        }
    }

    /* JADX INFO: renamed from: a5.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0006c {
        public abstract int a(View view, int i6, int i7);

        public abstract int b(View view, int i6, int i7);

        public int c(int i6) {
            return i6;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i6, int i7) {
        }

        public boolean g(int i6) {
            return false;
        }

        public void h(int i6, int i7) {
        }

        public void i(View view, int i6) {
        }

        public abstract void j(int i6);

        public abstract void k(View view, int i6, int i7, int i8, int i9);

        public abstract void l(View view, float f6, float f7);

        public abstract boolean m(View view, int i6);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0006c abstractC0006c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0006c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f589v = viewGroup;
        this.f586s = abstractC0006c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i6 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f583p = i6;
        this.f582o = i6;
        this.f569b = viewConfiguration.getScaledTouchSlop();
        this.f580m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f581n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f585r = new OverScroller(context, f567x);
    }

    private void A() {
        this.f579l.computeCurrentVelocity(1000, this.f580m);
        n(e(this.f579l.getXVelocity(this.f570c), this.f581n, this.f580m), e(this.f579l.getYVelocity(this.f570c), this.f581n, this.f580m));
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
    /* JADX WARN: Type inference failed for: r2v1, types: [a5.c$c] */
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
    private void B(float f6, float f7, int i6) {
        int i7;
        boolean zC = c(f6, f7, i6, 1);
        ?? r6 = zC;
        if (c(f7, f6, i6, 4)) {
            r6 = (zC ? 1 : 0) | 4;
        }
        ?? r7 = r6;
        if (c(f6, f7, i6, 2)) {
            r7 = (r6 == true ? 1 : 0) | 2;
        }
        ?? r8 = r7;
        if (c(f7, f6, i6, 8)) {
            i7 = (r7 == true ? 1 : 0) | 8;
        }
        if (r8 == 0) {
            r8 = i7;
            return;
        }
        r8 = i7;
        int[] iArr = this.f576i;
        iArr[i6] = (iArr[i6] | r8) == true ? 1 : 0;
        this.f586s.f(r8, i6);
    }

    private void C(float f6, float f7, int i6) {
        q(i6);
        float[] fArr = this.f571d;
        this.f573f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f572e;
        this.f574g[i6] = f7;
        fArr2[i6] = f7;
        this.f575h[i6] = t((int) f6, (int) f7);
        this.f578k |= 1 << i6;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if (x(pointerId)) {
                float x6 = motionEvent.getX(i6);
                float y6 = motionEvent.getY(i6);
                this.f573f[pointerId] = x6;
                this.f574g[pointerId] = y6;
            }
        }
    }

    private boolean c(float f6, float f7, int i6, int i7) {
        float fAbs = Math.abs(f6);
        float fAbs2 = Math.abs(f7);
        if ((this.f575h[i6] & i7) == i7 && (this.f584q & i7) != 0 && (this.f577j[i6] & i7) != i7 && (this.f576i[i6] & i7) != i7) {
            int i8 = this.f569b;
            if (fAbs > i8 || fAbs2 > i8) {
                if (fAbs < fAbs2 * 0.5f && this.f586s.g(i7)) {
                    int[] iArr = this.f577j;
                    iArr[i6] = iArr[i6] | i7;
                    return false;
                }
                if ((this.f576i[i6] & i7) == 0 && fAbs > this.f569b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(View view, float f6, float f7) {
        if (view == null) {
            return false;
        }
        boolean z6 = this.f586s.d(view) > 0;
        boolean z7 = this.f586s.e(view) > 0;
        if (z6 && z7) {
            float f8 = (f6 * f6) + (f7 * f7);
            int i6 = this.f569b;
            return f8 > ((float) (i6 * i6));
        }
        if (z6) {
            return Math.abs(f6) > ((float) this.f569b);
        }
        return z7 && Math.abs(f7) > ((float) this.f569b);
    }

    private float e(float f6, float f7, float f8) {
        float fAbs = Math.abs(f6);
        if (fAbs < f7) {
            return 0.0f;
        }
        if (fAbs > f8) {
            return f6 > 0.0f ? f8 : -f8;
        }
        return f6;
    }

    private int f(int i6, int i7, int i8) {
        int iAbs = Math.abs(i6);
        if (iAbs < i7) {
            return 0;
        }
        if (iAbs > i8) {
            return i6 > 0 ? i8 : -i8;
        }
        return i6;
    }

    private void g() {
        float[] fArr = this.f571d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f572e, 0.0f);
        Arrays.fill(this.f573f, 0.0f);
        Arrays.fill(this.f574g, 0.0f);
        Arrays.fill(this.f575h, 0);
        Arrays.fill(this.f576i, 0);
        Arrays.fill(this.f577j, 0);
        this.f578k = 0;
    }

    private void h(int i6) {
        if (this.f571d == null || !w(i6)) {
            return;
        }
        this.f571d[i6] = 0.0f;
        this.f572e[i6] = 0.0f;
        this.f573f[i6] = 0.0f;
        this.f574g[i6] = 0.0f;
        this.f575h[i6] = 0;
        this.f576i[i6] = 0;
        this.f577j[i6] = 0;
        this.f578k = (~(1 << i6)) & this.f578k;
    }

    private int i(int i6, int i7, int i8) {
        if (i6 == 0) {
            return 0;
        }
        int width = this.f589v.getWidth();
        float f6 = width / 2;
        float fO = f6 + (o(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int iAbs = Math.abs(i7);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fO / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int iF = f(i8, (int) this.f581n, (int) this.f580m);
        int iF2 = f(i9, (int) this.f581n, (int) this.f580m);
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        int iAbs3 = Math.abs(iF);
        int iAbs4 = Math.abs(iF2);
        int i10 = iAbs3 + iAbs4;
        int i11 = iAbs + iAbs2;
        if (iF != 0) {
            f6 = iAbs3;
            f7 = i10;
        } else {
            f6 = iAbs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (iF2 != 0) {
            f8 = iAbs4;
            f9 = i10;
        } else {
            f8 = iAbs2;
            f9 = i11;
        }
        return (int) ((i(i6, iF, this.f586s.d(view)) * f10) + (i(i7, iF2, this.f586s.e(view)) * (f8 / f9)));
    }

    public static c l(ViewGroup viewGroup, float f6, AbstractC0006c abstractC0006c) {
        c cVarM = m(viewGroup, abstractC0006c);
        cVarM.f569b = (int) (cVarM.f569b * (1.0f / f6));
        return cVarM;
    }

    public static c m(ViewGroup viewGroup, AbstractC0006c abstractC0006c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0006c);
    }

    private void n(float f6, float f7) {
        this.f588u = true;
        this.f586s.l(this.f587t, f6, f7);
        this.f588u = false;
        if (this.f568a == 1) {
            E(0);
        }
    }

    private float o(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    private void p(int i6, int i7, int i8, int i9) {
        int left = this.f587t.getLeft();
        int top = this.f587t.getTop();
        if (i8 != 0) {
            i6 = this.f586s.a(this.f587t, i6, i8);
            q0.V(this.f587t, i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f586s.b(this.f587t, i7, i9);
            q0.W(this.f587t, i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f586s.k(this.f587t, i10, i11, i10 - left, i11 - top);
    }

    private void q(int i6) {
        float[] fArr = this.f571d;
        if (fArr == null || fArr.length <= i6) {
            int i7 = i6 + 1;
            float[] fArr2 = new float[i7];
            float[] fArr3 = new float[i7];
            float[] fArr4 = new float[i7];
            float[] fArr5 = new float[i7];
            int[] iArr = new int[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f572e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f573f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f574g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f575h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f576i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f577j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f571d = fArr2;
            this.f572e = fArr3;
            this.f573f = fArr4;
            this.f574g = fArr5;
            this.f575h = iArr;
            this.f576i = iArr2;
            this.f577j = iArr3;
        }
    }

    private boolean s(int i6, int i7, int i8, int i9) {
        int left = this.f587t.getLeft();
        int top = this.f587t.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f585r.abortAnimation();
            E(0);
            return false;
        }
        this.f585r.startScroll(left, top, i10, i11, j(this.f587t, i10, i11, i8, i9));
        E(2);
        return true;
    }

    private int t(int i6, int i7) {
        int i8 = i6 < this.f589v.getLeft() + this.f582o ? 1 : 0;
        if (i7 < this.f589v.getTop() + this.f582o) {
            i8 |= 4;
        }
        if (i6 > this.f589v.getRight() - this.f582o) {
            i8 |= 2;
        }
        return i7 > this.f589v.getBottom() - this.f582o ? i8 | 8 : i8;
    }

    private boolean x(int i6) {
        return w(i6);
    }

    void E(int i6) {
        this.f589v.removeCallbacks(this.f590w);
        if (this.f568a != i6) {
            this.f568a = i6;
            this.f586s.j(i6);
            if (this.f568a == 0) {
                this.f587t = null;
            }
        }
    }

    public boolean F(int i6, int i7) {
        if (this.f588u) {
            return s(i6, i7, (int) this.f579l.getXVelocity(this.f570c), (int) this.f579l.getYVelocity(this.f570c));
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
        if (this.f579l == null) {
            this.f579l = VelocityTracker.obtain();
        }
        this.f579l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            C(x6, y6, pointerId);
            View viewR2 = r((int) x6, (int) y6);
            if (viewR2 == this.f587t && this.f568a == 2) {
                I(viewR2, pointerId);
            }
            int i6 = this.f575h[pointerId];
            int i7 = this.f584q;
            if ((i6 & i7) != 0) {
                this.f586s.h(i6 & i7, pointerId);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x7 = motionEvent.getX(actionIndex);
                float y7 = motionEvent.getY(actionIndex);
                C(x7, y7, pointerId2);
                int i8 = this.f568a;
                if (i8 == 0) {
                    int i9 = this.f575h[pointerId2];
                    int i10 = this.f584q;
                    if ((i9 & i10) != 0) {
                        this.f586s.h(i9 & i10, pointerId2);
                    }
                } else if (i8 == 2 && (viewR = r((int) x7, (int) y7)) == this.f587t) {
                    I(viewR, pointerId2);
                }
            } else if (actionMasked == 6) {
                h(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f571d != null && this.f572e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount; i11++) {
                int pointerId3 = motionEvent.getPointerId(i11);
                if (x(pointerId3)) {
                    float x8 = motionEvent.getX(i11);
                    float y8 = motionEvent.getY(i11);
                    float f6 = x8 - this.f571d[pointerId3];
                    float f7 = y8 - this.f572e[pointerId3];
                    View viewR3 = r((int) x8, (int) y8);
                    boolean z6 = viewR3 != null && d(viewR3, f6, f7);
                    if (!z6) {
                        B(f6, f7, pointerId3);
                        if (this.f568a != 1) {
                            break;
                        }
                    } else {
                        int left = viewR3.getLeft();
                        int i12 = (int) f6;
                        int iA = this.f586s.a(viewR3, left + i12, i12);
                        int top = viewR3.getTop();
                        int i13 = (int) f7;
                        int iB = this.f586s.b(viewR3, top + i13, i13);
                        int iD = this.f586s.d(viewR3);
                        int iE = this.f586s.e(viewR3);
                        if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                            break;
                        }
                        B(f6, f7, pointerId3);
                        if (this.f568a != 1 || (z6 && I(viewR3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            D(motionEvent);
        }
        return this.f568a == 1;
    }

    public boolean H(View view, int i6, int i7) {
        this.f587t = view;
        this.f570c = -1;
        boolean zS = s(i6, i7, 0, 0);
        if (!zS && this.f568a == 0 && this.f587t != null) {
            this.f587t = null;
        }
        return zS;
    }

    boolean I(View view, int i6) {
        if (view == this.f587t && this.f570c == i6) {
            return true;
        }
        if (view == null || !this.f586s.m(view, i6)) {
            return false;
        }
        this.f570c = i6;
        b(view, i6);
        return true;
    }

    public void a() {
        this.f570c = -1;
        g();
        VelocityTracker velocityTracker = this.f579l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f579l = null;
        }
    }

    public void b(View view, int i6) {
        if (view.getParent() == this.f589v) {
            this.f587t = view;
            this.f570c = i6;
            this.f586s.i(view, i6);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f589v + ")");
    }

    public boolean k(boolean z6) {
        if (this.f568a == 2) {
            boolean zComputeScrollOffset = this.f585r.computeScrollOffset();
            int currX = this.f585r.getCurrX();
            int currY = this.f585r.getCurrY();
            int left = currX - this.f587t.getLeft();
            int top = currY - this.f587t.getTop();
            if (left != 0) {
                q0.V(this.f587t, left);
            }
            if (top != 0) {
                q0.W(this.f587t, top);
            }
            if (left != 0 || top != 0) {
                this.f586s.k(this.f587t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f585r.getFinalX() && currY == this.f585r.getFinalY()) {
                this.f585r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z6) {
                    this.f589v.post(this.f590w);
                } else {
                    E(0);
                }
            }
        }
        return this.f568a == 2;
    }

    public View r(int i6, int i7) {
        for (int childCount = this.f589v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f589v.getChildAt(this.f586s.c(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f569b;
    }

    public boolean v(int i6, int i7) {
        return y(this.f587t, i6, i7);
    }

    public boolean w(int i6) {
        return (this.f578k & (1 << i6)) != 0;
    }

    public boolean y(View view, int i6, int i7) {
        return view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom();
    }

    public void z(MotionEvent motionEvent) {
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f579l == null) {
            this.f579l = VelocityTracker.obtain();
        }
        this.f579l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked == 0) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewR = r((int) x6, (int) y6);
            C(x6, y6, pointerId);
            I(viewR, pointerId);
            int i8 = this.f575h[pointerId];
            int i9 = this.f584q;
            if ((i8 & i9) != 0) {
                this.f586s.h(i8 & i9, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f568a == 1) {
                A();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f568a == 1) {
                if (x(this.f570c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f570c);
                    float x7 = motionEvent.getX(iFindPointerIndex);
                    float y7 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f573f;
                    int i10 = this.f570c;
                    int i11 = (int) (x7 - fArr[i10]);
                    int i12 = (int) (y7 - this.f574g[i10]);
                    p(this.f587t.getLeft() + i11, this.f587t.getTop() + i12, i11, i12);
                    D(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i7 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i7);
                if (x(pointerId2)) {
                    float x8 = motionEvent.getX(i7);
                    float y8 = motionEvent.getY(i7);
                    float f6 = x8 - this.f571d[pointerId2];
                    float f7 = y8 - this.f572e[pointerId2];
                    B(f6, f7, pointerId2);
                    if (this.f568a != 1) {
                        View viewR2 = r((int) x8, (int) y8);
                        if (d(viewR2, f6, f7) && I(viewR2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i7++;
            }
            D(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f568a == 1) {
                n(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x9 = motionEvent.getX(actionIndex);
            float y9 = motionEvent.getY(actionIndex);
            C(x9, y9, pointerId3);
            if (this.f568a != 0) {
                if (v((int) x9, (int) y9)) {
                    I(this.f587t, pointerId3);
                    return;
                }
                return;
            } else {
                I(r((int) x9, (int) y9), pointerId3);
                int i13 = this.f575h[pointerId3];
                int i14 = this.f584q;
                if ((i13 & i14) != 0) {
                    this.f586s.h(i13 & i14, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f568a == 1 && pointerId4 == this.f570c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i7 >= pointerCount2) {
                    i6 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i7);
                if (pointerId5 != this.f570c) {
                    View viewR3 = r((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                    View view = this.f587t;
                    if (viewR3 == view && I(view, pointerId5)) {
                        i6 = this.f570c;
                        break;
                    }
                }
                i7++;
            }
            if (i6 == -1) {
                A();
            }
        }
        h(pointerId4);
    }
}
