package androidx.constraintlayout.motion.widget;

import Ta.E;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MotionLayout.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j extends ConstraintLayout implements E {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static boolean f7911N0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    float f7912A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    boolean f7913A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f7914B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    protected boolean f7915B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f7916C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    float f7917C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f7918D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f7919D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f7920E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private c f7921E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    HashMap<View, g> f7922F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private Runnable f7923F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f7924G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private int[] f7925G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f7926H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    int f7927H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    float f7928I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f7929I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    float f7930J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f7931J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    e f7932K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f7933L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    ArrayList<Integer> f7934M0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f7935V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    float f7936W;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f7937i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f7938j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private d f7939k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    int f7940l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f7941m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private androidx.constraintlayout.motion.widget.b f7942n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f7943o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    float f7944p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    float f7945q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    long f7946r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    float f7947s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f7948t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ArrayList<h> f7949u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ArrayList<h> f7950v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ArrayList<h> f7951w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private CopyOnWriteArrayList<d> f7952x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Interpolator f7953y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f7954y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Interpolator f7955z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private float f7956z0;

    /* JADX INFO: compiled from: MotionLayout.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.f7921E0.a();
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7958a;

        static {
            int[] iArr = new int[e.values().length];
            f7958a = iArr;
            try {
                iArr[e.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7958a[e.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7958a[e.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7958a[e.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f7959a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7960b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7961c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7962d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f7963e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f7964f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f7965g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f7966h = "motion.EndState";

        c() {
        }

        void a() {
            int i5 = this.f7961c;
            if (i5 != -1 || this.f7962d != -1) {
                if (i5 == -1) {
                    j.this.T(this.f7962d);
                } else {
                    int i6 = this.f7962d;
                    if (i6 == -1) {
                        j.this.Q(i5, -1, -1);
                    } else {
                        j.this.R(i5, i6);
                    }
                }
                j.this.setState(e.SETUP);
            }
            if (Float.isNaN(this.f7960b)) {
                if (Float.isNaN(this.f7959a)) {
                    return;
                }
                j.this.setProgress(this.f7959a);
            } else {
                j.this.P(this.f7959a, this.f7960b);
                this.f7959a = Float.NaN;
                this.f7960b = Float.NaN;
                this.f7961c = -1;
                this.f7962d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f7959a);
            bundle.putFloat("motion.velocity", this.f7960b);
            bundle.putInt("motion.StartState", this.f7961c);
            bundle.putInt("motion.EndState", this.f7962d);
            return bundle;
        }

        public void c() {
            this.f7962d = j.this.f7918D;
            this.f7961c = j.this.f7914B;
            this.f7960b = j.this.getVelocity();
            this.f7959a = j.this.getProgress();
        }

        public void d(int i5) {
            this.f7962d = i5;
        }

        public void e(float f5) {
            this.f7959a = f5;
        }

        public void f(int i5) {
            this.f7961c = i5;
        }

        public void g(Bundle bundle) {
            this.f7959a = bundle.getFloat("motion.progress");
            this.f7960b = bundle.getFloat("motion.velocity");
            this.f7961c = bundle.getInt("motion.StartState");
            this.f7962d = bundle.getInt("motion.EndState");
        }

        public void h(float f5) {
            this.f7960b = f5;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    public interface d {
        void a(j jVar, int i5, int i6, float f5);

        void b(j jVar, int i5);

        void c(j jVar, int i5, int i6);
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    enum e {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    private void L() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.f7939k0 == null && ((copyOnWriteArrayList = this.f7952x0) == null || copyOnWriteArrayList.isEmpty())) || this.f7956z0 == this.f7928I) {
            return;
        }
        if (this.f7954y0 != -1) {
            d dVar = this.f7939k0;
            if (dVar != null) {
                dVar.c(this, this.f7914B, this.f7918D);
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f7952x0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<d> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().c(this, this.f7914B, this.f7918D);
                }
            }
            this.f7913A0 = true;
        }
        this.f7954y0 = -1;
        float f5 = this.f7928I;
        this.f7956z0 = f5;
        d dVar2 = this.f7939k0;
        if (dVar2 != null) {
            dVar2.a(this, this.f7914B, this.f7918D, f5);
        }
        CopyOnWriteArrayList<d> copyOnWriteArrayList3 = this.f7952x0;
        if (copyOnWriteArrayList3 != null) {
            Iterator<d> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().a(this, this.f7914B, this.f7918D, this.f7928I);
            }
        }
        this.f7913A0 = true;
    }

    private void O() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if (this.f7939k0 == null && ((copyOnWriteArrayList = this.f7952x0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f7913A0 = false;
        for (Integer num : this.f7934M0) {
            d dVar = this.f7939k0;
            if (dVar != null) {
                dVar.b(this, num.intValue());
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f7952x0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<d> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().b(this, num.intValue());
                }
            }
        }
        this.f7934M0.clear();
    }

    void K(boolean z4) {
        boolean z5;
        int i5;
        float interpolation;
        boolean z6;
        if (this.f7935V == -1) {
            this.f7935V = getNanoTime();
        }
        float f5 = this.f7930J;
        if (f5 > 0.0f && f5 < 1.0f) {
            this.f7916C = -1;
        }
        boolean z7 = false;
        if (this.f7948t0 || (this.f7938j0 && (z4 || this.f7936W != f5))) {
            float fSignum = Math.signum(this.f7936W - f5);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f7953y;
            float f6 = !(interpolator instanceof i) ? (((nanoTime - this.f7935V) * fSignum) * 1.0E-9f) / this.f7926H : 0.0f;
            float f7 = this.f7930J + f6;
            if (this.f7937i0) {
                f7 = this.f7936W;
            }
            if ((fSignum <= 0.0f || f7 < this.f7936W) && (fSignum > 0.0f || f7 > this.f7936W)) {
                z5 = false;
            } else {
                f7 = this.f7936W;
                this.f7938j0 = false;
                z5 = true;
            }
            this.f7930J = f7;
            this.f7928I = f7;
            this.f7935V = nanoTime;
            if (interpolator == null || z5) {
                this.f7912A = f6;
            } else {
                if (this.f7941m0) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f7924G) * 1.0E-9f);
                    Interpolator interpolator2 = this.f7953y;
                    if (interpolator2 == null) {
                        throw null;
                    }
                    this.f7930J = interpolation;
                    this.f7935V = nanoTime;
                    if (interpolator2 instanceof i) {
                        float fA = ((i) interpolator2).a();
                        this.f7912A = fA;
                        Math.abs(fA);
                        if (fA > 0.0f && interpolation >= 1.0f) {
                            this.f7930J = 1.0f;
                            this.f7938j0 = false;
                            interpolation = 1.0f;
                        }
                        if (fA < 0.0f && interpolation <= 0.0f) {
                            this.f7930J = 0.0f;
                            this.f7938j0 = false;
                            f7 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f7);
                    Interpolator interpolator3 = this.f7953y;
                    if (interpolator3 instanceof i) {
                        this.f7912A = ((i) interpolator3).a();
                    } else {
                        this.f7912A = ((interpolator3.getInterpolation(f7 + f6) - interpolation) * fSignum) / f6;
                    }
                }
                f7 = interpolation;
            }
            if (Math.abs(this.f7912A) > 1.0E-5f) {
                setState(e.MOVING);
            }
            if ((fSignum > 0.0f && f7 >= this.f7936W) || (fSignum <= 0.0f && f7 <= this.f7936W)) {
                f7 = this.f7936W;
                this.f7938j0 = false;
            }
            if (f7 >= 1.0f || f7 <= 0.0f) {
                this.f7938j0 = false;
                setState(e.FINISHED);
            }
            int childCount = getChildCount();
            this.f7948t0 = false;
            long nanoTime2 = getNanoTime();
            this.f7917C0 = f7;
            Interpolator interpolator4 = this.f7955z;
            float interpolation2 = interpolator4 == null ? f7 : interpolator4.getInterpolation(f7);
            Interpolator interpolator5 = this.f7955z;
            if (interpolator5 != null) {
                float interpolation3 = interpolator5.getInterpolation((fSignum / this.f7926H) + f7);
                this.f7912A = interpolation3;
                this.f7912A = interpolation3 - this.f7955z.getInterpolation(f7);
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                g gVar = this.f7922F.get(childAt);
                if (gVar != null) {
                    this.f7948t0 = gVar.c(childAt, interpolation2, nanoTime2, null) | this.f7948t0;
                }
            }
            boolean z8 = (fSignum > 0.0f && f7 >= this.f7936W) || (fSignum <= 0.0f && f7 <= this.f7936W);
            if (!this.f7948t0 && !this.f7938j0 && z8) {
                setState(e.FINISHED);
            }
            if (this.f7915B0) {
                requestLayout();
            }
            boolean z9 = (!z8) | this.f7948t0;
            this.f7948t0 = z9;
            if (f7 <= 0.0f && (i5 = this.f7914B) != -1 && this.f7916C != i5) {
                this.f7916C = i5;
                throw null;
            }
            if (f7 >= 1.0d) {
                int i7 = this.f7916C;
                int i8 = this.f7918D;
                if (i7 != i8) {
                    this.f7916C = i8;
                    throw null;
                }
            }
            if (z9 || this.f7938j0) {
                invalidate();
            } else if ((fSignum > 0.0f && f7 == 1.0f) || (fSignum < 0.0f && f7 == 0.0f)) {
                setState(e.FINISHED);
            }
            if (!this.f7948t0 && !this.f7938j0 && ((fSignum > 0.0f && f7 == 1.0f) || (fSignum < 0.0f && f7 == 0.0f))) {
                N();
            }
        }
        float f8 = this.f7930J;
        if (f8 < 1.0f) {
            if (f8 <= 0.0f) {
                int i9 = this.f7916C;
                int i10 = this.f7914B;
                z6 = i9 != i10;
                this.f7916C = i10;
            }
            this.f7933L0 |= z7;
            if (z7 && !this.f7919D0) {
                requestLayout();
            }
            this.f7928I = this.f7930J;
        }
        int i11 = this.f7916C;
        int i12 = this.f7918D;
        z6 = i11 != i12;
        this.f7916C = i12;
        z7 = z6;
        this.f7933L0 |= z7;
        if (z7) {
            requestLayout();
        }
        this.f7928I = this.f7930J;
    }

    protected void M() {
        int iIntValue;
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.f7939k0 != null || ((copyOnWriteArrayList = this.f7952x0) != null && !copyOnWriteArrayList.isEmpty())) && this.f7954y0 == -1) {
            this.f7954y0 = this.f7916C;
            if (this.f7934M0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.f7934M0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i5 = this.f7916C;
            if (iIntValue != i5 && i5 != -1) {
                this.f7934M0.add(Integer.valueOf(i5));
            }
        }
        O();
        Runnable runnable = this.f7923F0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f7925G0;
        if (iArr == null || this.f7927H0 <= 0) {
            return;
        }
        T(iArr[0]);
        int[] iArr2 = this.f7925G0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f7927H0--;
    }

    public void P(float f5, float f6) {
        if (!isAttachedToWindow()) {
            if (this.f7921E0 == null) {
                this.f7921E0 = new c();
            }
            this.f7921E0.e(f5);
            this.f7921E0.h(f6);
            return;
        }
        setProgress(f5);
        setState(e.MOVING);
        this.f7912A = f6;
        if (f6 != 0.0f) {
            J(f6 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f5 == 0.0f || f5 == 1.0f) {
                return;
            }
            J(f5 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void Q(int i5, int i6, int i7) {
        setState(e.SETUP);
        this.f7916C = i5;
        this.f7914B = -1;
        this.f7918D = -1;
        androidx.constraintlayout.widget.c cVar = this.f8006k;
        if (cVar != null) {
            cVar.d(i5, i6, i7);
        }
    }

    public void R(int i5, int i6) {
        if (isAttachedToWindow()) {
            return;
        }
        if (this.f7921E0 == null) {
            this.f7921E0 = new c();
        }
        this.f7921E0.f(i5);
        this.f7921E0.d(i6);
    }

    public void S() {
        J(1.0f);
        this.f7923F0 = null;
    }

    public void T(int i5) {
        if (isAttachedToWindow()) {
            U(i5, -1, -1);
            return;
        }
        if (this.f7921E0 == null) {
            this.f7921E0 = new c();
        }
        this.f7921E0.d(i5);
    }

    public void U(int i5, int i6, int i7) {
        V(i5, i6, i7, -1);
    }

    public void V(int i5, int i6, int i7, int i8) {
        int i9 = this.f7916C;
        if (i9 == i5) {
            return;
        }
        if (this.f7914B == i5) {
            J(0.0f);
            if (i8 > 0) {
                this.f7926H = i8 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f7918D == i5) {
            J(1.0f);
            if (i8 > 0) {
                this.f7926H = i8 / 1000.0f;
                return;
            }
            return;
        }
        this.f7918D = i5;
        if (i9 != -1) {
            R(i9, i5);
            J(1.0f);
            this.f7930J = 0.0f;
            S();
            if (i8 > 0) {
                this.f7926H = i8 / 1000.0f;
                return;
            }
            return;
        }
        this.f7941m0 = false;
        this.f7936W = 1.0f;
        this.f7928I = 0.0f;
        this.f7930J = 0.0f;
        this.f7935V = getNanoTime();
        this.f7924G = getNanoTime();
        this.f7937i0 = false;
        this.f7953y = null;
        if (i8 == -1) {
            throw null;
        }
        this.f7914B = -1;
        throw null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        ArrayList<h> arrayList = this.f7951w0;
        if (arrayList != null) {
            Iterator<h> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().w(canvas);
            }
        }
        K(false);
        super.dispatchDraw(canvas);
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.f7916C;
    }

    public ArrayList<l.a> getDefinedTransitions() {
        return null;
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.f7942n0 == null) {
            this.f7942n0 = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.f7942n0;
    }

    public int getEndState() {
        return this.f7918D;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f7930J;
    }

    public l getScene() {
        return null;
    }

    public int getStartState() {
        return this.f7914B;
    }

    public float getTargetPosition() {
        return this.f7936W;
    }

    public Bundle getTransitionState() {
        if (this.f7921E0 == null) {
            this.f7921E0 = new c();
        }
        this.f7921E0.c();
        return this.f7921E0.b();
    }

    public long getTransitionTimeMs() {
        return (long) (this.f7926H * 1000.0f);
    }

    public float getVelocity() {
        return this.f7912A;
    }

    @Override // Ta.D
    public void i(View view, View view2, int i5, int i6) {
        this.f7946r0 = getNanoTime();
        this.f7947s0 = 0.0f;
        this.f7944p0 = 0.0f;
        this.f7945q0 = 0.0f;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // Ta.E
    public void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        if (this.f7943o0 || i5 != 0 || i6 != 0) {
            iArr[0] = iArr[0] + i7;
            iArr[1] = iArr[1] + i8;
        }
        this.f7943o0 = false;
    }

    @Override // Ta.D
    public boolean o(View view, View view2, int i5, int i6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f7929I0 = display.getRotation();
        }
        N();
        c cVar = this.f7921E0;
        if (cVar != null) {
            if (this.f7931J0) {
                post(new a());
            } else {
                cVar.a();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        this.f7919D0 = true;
        try {
            super.onLayout(z4, i5, i6, i7, i8);
        } finally {
            this.f7919D0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof h) {
            h hVar = (h) view;
            if (this.f7952x0 == null) {
                this.f7952x0 = new CopyOnWriteArrayList<>();
            }
            this.f7952x0.add(hVar);
            if (hVar.v()) {
                if (this.f7949u0 == null) {
                    this.f7949u0 = new ArrayList<>();
                }
                this.f7949u0.add(hVar);
            }
            if (hVar.u()) {
                if (this.f7950v0 == null) {
                    this.f7950v0 = new ArrayList<>();
                }
                this.f7950v0.add(hVar);
            }
            if (hVar.t()) {
                if (this.f7951w0 == null) {
                    this.f7951w0 = new ArrayList<>();
                }
                this.f7951w0.add(hVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<h> arrayList = this.f7949u0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<h> arrayList2 = this.f7950v0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public void setDebugMode(int i5) {
        this.f7940l0 = i5;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z4) {
        this.f7931J0 = z4;
    }

    public void setInteractionEnabled(boolean z4) {
        this.f7920E = z4;
    }

    public void setInterpolatedProgress(float f5) {
        setProgress(f5);
    }

    public void setOnHide(float f5) {
        ArrayList<h> arrayList = this.f7950v0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f7950v0.get(i5).setProgress(f5);
            }
        }
    }

    public void setOnShow(float f5) {
        ArrayList<h> arrayList = this.f7949u0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f7949u0.get(i5).setProgress(f5);
            }
        }
    }

    public void setProgress(float f5) {
        if (f5 < 0.0f || f5 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f7921E0 == null) {
                this.f7921E0 = new c();
            }
            this.f7921E0.e(f5);
            return;
        }
        if (f5 <= 0.0f) {
            if (this.f7930J == 1.0f && this.f7916C == this.f7918D) {
                setState(e.MOVING);
            }
            this.f7916C = this.f7914B;
            if (this.f7930J == 0.0f) {
                setState(e.FINISHED);
                return;
            }
            return;
        }
        if (f5 < 1.0f) {
            this.f7916C = -1;
            setState(e.MOVING);
            return;
        }
        if (this.f7930J == 0.0f && this.f7916C == this.f7914B) {
            setState(e.MOVING);
        }
        this.f7916C = this.f7918D;
        if (this.f7930J == 1.0f) {
            setState(e.FINISHED);
        }
    }

    public void setScene(l lVar) {
        w();
        throw null;
    }

    void setStartState(int i5) {
        if (isAttachedToWindow()) {
            this.f7916C = i5;
            return;
        }
        if (this.f7921E0 == null) {
            this.f7921E0 = new c();
        }
        this.f7921E0.f(i5);
        this.f7921E0.d(i5);
    }

    void setState(e eVar) {
        e eVar2 = e.FINISHED;
        if (eVar == eVar2 && this.f7916C == -1) {
            return;
        }
        e eVar3 = this.f7932K0;
        this.f7932K0 = eVar;
        e eVar4 = e.MOVING;
        if (eVar3 == eVar4 && eVar == eVar4) {
            L();
        }
        int i5 = b.f7958a[eVar3.ordinal()];
        if (i5 != 1 && i5 != 2) {
            if (i5 == 3 && eVar == eVar2) {
                M();
                return;
            }
            return;
        }
        if (eVar == eVar4) {
            L();
        }
        if (eVar == eVar2) {
            M();
        }
    }

    public void setTransition(int i5) {
    }

    public void setTransitionDuration(int i5) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(d dVar) {
        this.f7939k0 = dVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f7921E0 == null) {
            this.f7921E0 = new c();
        }
        this.f7921E0.g(bundle);
        if (isAttachedToWindow()) {
            this.f7921E0.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.a(context, this.f7914B) + "->" + androidx.constraintlayout.motion.widget.a.a(context, this.f7918D) + " (pos:" + this.f7930J + " Dpos/Dt:" + this.f7912A;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void y(int i5) {
        this.f8006k = null;
    }

    protected void setTransition(l.a aVar) {
        throw null;
    }

    void N() {
    }

    void J(float f5) {
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i5) {
    }

    @Override // Ta.D
    public void j(View view, int i5) {
    }

    @Override // Ta.D
    public void k(View view, int i5, int i6, int[] iArr, int i7) {
    }

    @Override // Ta.D
    public void n(View view, int i5, int i6, int i7, int i8, int i9) {
    }
}
