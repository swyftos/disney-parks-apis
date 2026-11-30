package androidx.customview.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.core.view.r0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f7391x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7393b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f7395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f7396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f7397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f7398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f7399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f7400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f7401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f7403l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f7404m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f7405n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f7407p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f7408q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f7409r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0098c f7410s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f7411t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f7412u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f7413v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7394c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f7414w = new b();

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
            c.this.K(0);
        }
    }

    /* JADX INFO: renamed from: androidx.customview.widget.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0098c {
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

    private c(Context context, ViewGroup viewGroup, AbstractC0098c abstractC0098c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0098c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f7413v = viewGroup;
        this.f7410s = abstractC0098c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i6 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f7407p = i6;
        this.f7406o = i6;
        this.f7393b = viewConfiguration.getScaledTouchSlop();
        this.f7404m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7405n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7409r = new OverScroller(context, f7391x);
    }

    private boolean D(int i6) {
        return C(i6);
    }

    private void G() {
        this.f7403l.computeCurrentVelocity(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL, this.f7404m);
        p(g(this.f7403l.getXVelocity(this.f7394c), this.f7405n, this.f7404m), g(this.f7403l.getYVelocity(this.f7394c), this.f7405n, this.f7404m));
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
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.customview.widget.c$c] */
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
    private void H(float f6, float f7, int i6) {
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
        int[] iArr = this.f7400i;
        iArr[i6] = (iArr[i6] | r8) == true ? 1 : 0;
        this.f7410s.f(r8, i6);
    }

    private void I(float f6, float f7, int i6) {
        s(i6);
        float[] fArr = this.f7395d;
        this.f7397f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f7396e;
        this.f7398g[i6] = f7;
        fArr2[i6] = f7;
        this.f7399h[i6] = y((int) f6, (int) f7);
        this.f7402k |= 1 << i6;
    }

    private void J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if (D(pointerId)) {
                float x5 = motionEvent.getX(i6);
                float y5 = motionEvent.getY(i6);
                this.f7397f[pointerId] = x5;
                this.f7398g[pointerId] = y5;
            }
        }
    }

    private boolean c(float f6, float f7, int i6, int i7) {
        float fAbs = Math.abs(f6);
        float fAbs2 = Math.abs(f7);
        if ((this.f7399h[i6] & i7) == i7 && (this.f7408q & i7) != 0 && (this.f7401j[i6] & i7) != i7 && (this.f7400i[i6] & i7) != i7) {
            int i8 = this.f7393b;
            if (fAbs > i8 || fAbs2 > i8) {
                if (fAbs < fAbs2 * 0.5f && this.f7410s.g(i7)) {
                    int[] iArr = this.f7401j;
                    iArr[i6] = iArr[i6] | i7;
                    return false;
                }
                if ((this.f7400i[i6] & i7) == 0 && fAbs > this.f7393b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean f(View view, float f6, float f7) {
        if (view == null) {
            return false;
        }
        boolean z5 = this.f7410s.d(view) > 0;
        boolean z6 = this.f7410s.e(view) > 0;
        if (z5 && z6) {
            float f8 = (f6 * f6) + (f7 * f7);
            int i6 = this.f7393b;
            return f8 > ((float) (i6 * i6));
        }
        if (z5) {
            return Math.abs(f6) > ((float) this.f7393b);
        }
        return z6 && Math.abs(f7) > ((float) this.f7393b);
    }

    private float g(float f6, float f7, float f8) {
        float fAbs = Math.abs(f6);
        if (fAbs < f7) {
            return 0.0f;
        }
        if (fAbs > f8) {
            return f6 > 0.0f ? f8 : -f8;
        }
        return f6;
    }

    private int h(int i6, int i7, int i8) {
        int iAbs = Math.abs(i6);
        if (iAbs < i7) {
            return 0;
        }
        if (iAbs > i8) {
            return i6 > 0 ? i8 : -i8;
        }
        return i6;
    }

    private void i() {
        float[] fArr = this.f7395d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f7396e, 0.0f);
        Arrays.fill(this.f7397f, 0.0f);
        Arrays.fill(this.f7398g, 0.0f);
        Arrays.fill(this.f7399h, 0);
        Arrays.fill(this.f7400i, 0);
        Arrays.fill(this.f7401j, 0);
        this.f7402k = 0;
    }

    private void j(int i6) {
        if (this.f7395d == null || !C(i6)) {
            return;
        }
        this.f7395d[i6] = 0.0f;
        this.f7396e[i6] = 0.0f;
        this.f7397f[i6] = 0.0f;
        this.f7398g[i6] = 0.0f;
        this.f7399h[i6] = 0;
        this.f7400i[i6] = 0;
        this.f7401j[i6] = 0;
        this.f7402k = (~(1 << i6)) & this.f7402k;
    }

    private int k(int i6, int i7, int i8) {
        if (i6 == 0) {
            return 0;
        }
        int width = this.f7413v.getWidth();
        float f6 = width / 2;
        float fQ = f6 + (q(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int iAbs = Math.abs(i7);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fQ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int iH = h(i8, (int) this.f7405n, (int) this.f7404m);
        int iH2 = h(i9, (int) this.f7405n, (int) this.f7404m);
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        int iAbs3 = Math.abs(iH);
        int iAbs4 = Math.abs(iH2);
        int i10 = iAbs3 + iAbs4;
        int i11 = iAbs + iAbs2;
        if (iH != 0) {
            f6 = iAbs3;
            f7 = i10;
        } else {
            f6 = iAbs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (iH2 != 0) {
            f8 = iAbs4;
            f9 = i10;
        } else {
            f8 = iAbs2;
            f9 = i11;
        }
        return (int) ((k(i6, iH, this.f7410s.d(view)) * f10) + (k(i7, iH2, this.f7410s.e(view)) * (f8 / f9)));
    }

    public static c n(ViewGroup viewGroup, float f6, AbstractC0098c abstractC0098c) {
        c cVarO = o(viewGroup, abstractC0098c);
        cVarO.f7393b = (int) (cVarO.f7393b * (1.0f / f6));
        return cVarO;
    }

    public static c o(ViewGroup viewGroup, AbstractC0098c abstractC0098c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0098c);
    }

    private void p(float f6, float f7) {
        this.f7412u = true;
        this.f7410s.l(this.f7411t, f6, f7);
        this.f7412u = false;
        if (this.f7392a == 1) {
            K(0);
        }
    }

    private float q(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    private void r(int i6, int i7, int i8, int i9) {
        int left = this.f7411t.getLeft();
        int top = this.f7411t.getTop();
        if (i8 != 0) {
            i6 = this.f7410s.a(this.f7411t, i6, i8);
            r0.X(this.f7411t, i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f7410s.b(this.f7411t, i7, i9);
            r0.Y(this.f7411t, i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f7410s.k(this.f7411t, i10, i11, i10 - left, i11 - top);
    }

    private void s(int i6) {
        float[] fArr = this.f7395d;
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
                float[] fArr6 = this.f7396e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f7397f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f7398g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f7399h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f7400i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f7401j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f7395d = fArr2;
            this.f7396e = fArr3;
            this.f7397f = fArr4;
            this.f7398g = fArr5;
            this.f7399h = iArr;
            this.f7400i = iArr2;
            this.f7401j = iArr3;
        }
    }

    private boolean u(int i6, int i7, int i8, int i9) {
        int left = this.f7411t.getLeft();
        int top = this.f7411t.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f7409r.abortAnimation();
            K(0);
            return false;
        }
        this.f7409r.startScroll(left, top, i10, i11, l(this.f7411t, i10, i11, i8, i9));
        K(2);
        return true;
    }

    private int y(int i6, int i7) {
        int i8 = i6 < this.f7413v.getLeft() + this.f7406o ? 1 : 0;
        if (i7 < this.f7413v.getTop() + this.f7406o) {
            i8 |= 4;
        }
        if (i6 > this.f7413v.getRight() - this.f7406o) {
            i8 |= 2;
        }
        return i7 > this.f7413v.getBottom() - this.f7406o ? i8 | 8 : i8;
    }

    public int A() {
        return this.f7392a;
    }

    public boolean B(int i6, int i7) {
        return E(this.f7411t, i6, i7);
    }

    public boolean C(int i6) {
        return (this.f7402k & (1 << i6)) != 0;
    }

    public boolean E(View view, int i6, int i7) {
        return view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom();
    }

    public void F(MotionEvent motionEvent) {
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f7403l == null) {
            this.f7403l = VelocityTracker.obtain();
        }
        this.f7403l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewT = t((int) x5, (int) y5);
            I(x5, y5, pointerId);
            R(viewT, pointerId);
            int i8 = this.f7399h[pointerId];
            int i9 = this.f7408q;
            if ((i8 & i9) != 0) {
                this.f7410s.h(i8 & i9, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f7392a == 1) {
                G();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f7392a == 1) {
                if (D(this.f7394c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f7394c);
                    float x6 = motionEvent.getX(iFindPointerIndex);
                    float y6 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f7397f;
                    int i10 = this.f7394c;
                    int i11 = (int) (x6 - fArr[i10]);
                    int i12 = (int) (y6 - this.f7398g[i10]);
                    r(this.f7411t.getLeft() + i11, this.f7411t.getTop() + i12, i11, i12);
                    J(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i7 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i7);
                if (D(pointerId2)) {
                    float x7 = motionEvent.getX(i7);
                    float y7 = motionEvent.getY(i7);
                    float f6 = x7 - this.f7395d[pointerId2];
                    float f7 = y7 - this.f7396e[pointerId2];
                    H(f6, f7, pointerId2);
                    if (this.f7392a != 1) {
                        View viewT2 = t((int) x7, (int) y7);
                        if (f(viewT2, f6, f7) && R(viewT2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i7++;
            }
            J(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f7392a == 1) {
                p(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x8 = motionEvent.getX(actionIndex);
            float y8 = motionEvent.getY(actionIndex);
            I(x8, y8, pointerId3);
            if (this.f7392a != 0) {
                if (B((int) x8, (int) y8)) {
                    R(this.f7411t, pointerId3);
                    return;
                }
                return;
            } else {
                R(t((int) x8, (int) y8), pointerId3);
                int i13 = this.f7399h[pointerId3];
                int i14 = this.f7408q;
                if ((i13 & i14) != 0) {
                    this.f7410s.h(i13 & i14, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f7392a == 1 && pointerId4 == this.f7394c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i7 >= pointerCount2) {
                    i6 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i7);
                if (pointerId5 != this.f7394c) {
                    View viewT3 = t((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                    View view = this.f7411t;
                    if (viewT3 == view && R(view, pointerId5)) {
                        i6 = this.f7394c;
                        break;
                    }
                }
                i7++;
            }
            if (i6 == -1) {
                G();
            }
        }
        j(pointerId4);
    }

    void K(int i6) {
        this.f7413v.removeCallbacks(this.f7414w);
        if (this.f7392a != i6) {
            this.f7392a = i6;
            this.f7410s.j(i6);
            if (this.f7392a == 0) {
                this.f7411t = null;
            }
        }
    }

    public void L(int i6) {
        this.f7406o = i6;
    }

    public void M(int i6) {
        this.f7408q = i6;
    }

    public void N(float f6) {
        this.f7405n = f6;
    }

    public boolean O(int i6, int i7) {
        if (this.f7412u) {
            return u(i6, i7, (int) this.f7403l.getXVelocity(this.f7394c), (int) this.f7403l.getYVelocity(this.f7394c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    public boolean P(MotionEvent motionEvent) {
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f7403l == null) {
            this.f7403l = VelocityTracker.obtain();
        }
        this.f7403l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            I(x5, y5, pointerId);
            View viewT2 = t((int) x5, (int) y5);
            if (viewT2 == this.f7411t && this.f7392a == 2) {
                R(viewT2, pointerId);
            }
            int i6 = this.f7399h[pointerId];
            int i7 = this.f7408q;
            if ((i6 & i7) != 0) {
                this.f7410s.h(i6 & i7, pointerId);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x6 = motionEvent.getX(actionIndex);
                float y6 = motionEvent.getY(actionIndex);
                I(x6, y6, pointerId2);
                int i8 = this.f7392a;
                if (i8 == 0) {
                    int i9 = this.f7399h[pointerId2];
                    int i10 = this.f7408q;
                    if ((i9 & i10) != 0) {
                        this.f7410s.h(i9 & i10, pointerId2);
                    }
                } else if (i8 == 2 && (viewT = t((int) x6, (int) y6)) == this.f7411t) {
                    R(viewT, pointerId2);
                }
            } else if (actionMasked == 6) {
                j(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f7395d != null && this.f7396e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount; i11++) {
                int pointerId3 = motionEvent.getPointerId(i11);
                if (D(pointerId3)) {
                    float x7 = motionEvent.getX(i11);
                    float y7 = motionEvent.getY(i11);
                    float f6 = x7 - this.f7395d[pointerId3];
                    float f7 = y7 - this.f7396e[pointerId3];
                    View viewT3 = t((int) x7, (int) y7);
                    boolean z5 = viewT3 != null && f(viewT3, f6, f7);
                    if (!z5) {
                        H(f6, f7, pointerId3);
                        if (this.f7392a != 1) {
                            break;
                        }
                    } else {
                        int left = viewT3.getLeft();
                        int i12 = (int) f6;
                        int iA = this.f7410s.a(viewT3, left + i12, i12);
                        int top = viewT3.getTop();
                        int i13 = (int) f7;
                        int iB = this.f7410s.b(viewT3, top + i13, i13);
                        int iD = this.f7410s.d(viewT3);
                        int iE = this.f7410s.e(viewT3);
                        if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                            break;
                        }
                        H(f6, f7, pointerId3);
                        if (this.f7392a != 1 || (z5 && R(viewT3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            J(motionEvent);
        }
        return this.f7392a == 1;
    }

    public boolean Q(View view, int i6, int i7) {
        this.f7411t = view;
        this.f7394c = -1;
        boolean zU = u(i6, i7, 0, 0);
        if (!zU && this.f7392a == 0 && this.f7411t != null) {
            this.f7411t = null;
        }
        return zU;
    }

    boolean R(View view, int i6) {
        if (view == this.f7411t && this.f7394c == i6) {
            return true;
        }
        if (view == null || !this.f7410s.m(view, i6)) {
            return false;
        }
        this.f7394c = i6;
        b(view, i6);
        return true;
    }

    public void a() {
        this.f7394c = -1;
        i();
        VelocityTracker velocityTracker = this.f7403l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7403l = null;
        }
    }

    public void b(View view, int i6) {
        if (view.getParent() == this.f7413v) {
            this.f7411t = view;
            this.f7394c = i6;
            this.f7410s.i(view, i6);
            K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f7413v + ")");
    }

    public boolean d(int i6) {
        int length = this.f7395d.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (e(i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i6, int i7) {
        if (!C(i7)) {
            return false;
        }
        boolean z5 = (i6 & 1) == 1;
        boolean z6 = (i6 & 2) == 2;
        float f6 = this.f7397f[i7] - this.f7395d[i7];
        float f7 = this.f7398g[i7] - this.f7396e[i7];
        if (z5 && z6) {
            float f8 = (f6 * f6) + (f7 * f7);
            int i8 = this.f7393b;
            return f8 > ((float) (i8 * i8));
        }
        if (z5) {
            return Math.abs(f6) > ((float) this.f7393b);
        }
        return z6 && Math.abs(f7) > ((float) this.f7393b);
    }

    public boolean m(boolean z5) {
        if (this.f7392a == 2) {
            boolean zComputeScrollOffset = this.f7409r.computeScrollOffset();
            int currX = this.f7409r.getCurrX();
            int currY = this.f7409r.getCurrY();
            int left = currX - this.f7411t.getLeft();
            int top = currY - this.f7411t.getTop();
            if (left != 0) {
                r0.X(this.f7411t, left);
            }
            if (top != 0) {
                r0.Y(this.f7411t, top);
            }
            if (left != 0 || top != 0) {
                this.f7410s.k(this.f7411t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f7409r.getFinalX() && currY == this.f7409r.getFinalY()) {
                this.f7409r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z5) {
                    this.f7413v.post(this.f7414w);
                } else {
                    K(0);
                }
            }
        }
        return this.f7392a == 2;
    }

    public View t(int i6, int i7) {
        for (int childCount = this.f7413v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f7413v.getChildAt(this.f7410s.c(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f7411t;
    }

    public int w() {
        return this.f7407p;
    }

    public int x() {
        return this.f7406o;
    }

    public int z() {
        return this.f7393b;
    }
}
