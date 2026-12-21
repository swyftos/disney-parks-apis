package androidx.constraintlayout.motion.widget;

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
import p159m0.E;

/* JADX INFO: compiled from: MotionLayout.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j extends ConstraintLayout implements E {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static boolean f17263N0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    float f17264A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    boolean f17265A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f17266B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    protected boolean f17267B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f17268C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    float f17269C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f17270D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f17271D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f17272E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private c f17273E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    HashMap<View, g> f17274F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private Runnable f17275F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f17276G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private int[] f17277G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f17278H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    int f17279H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    float f17280I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f17281I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    float f17282J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f17283J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    e f17284K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f17285L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    ArrayList<Integer> f17286M0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f17287V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    float f17288W;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f17289i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f17290j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private d f17291k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    int f17292l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f17293m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private androidx.constraintlayout.motion.widget.b f17294n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f17295o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    float f17296p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    float f17297q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    long f17298r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    float f17299s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f17300t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ArrayList<h> f17301u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ArrayList<h> f17302v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ArrayList<h> f17303w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private CopyOnWriteArrayList<d> f17304x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Interpolator f17305y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f17306y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Interpolator f17307z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private float f17308z0;

    /* JADX INFO: compiled from: MotionLayout.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.f17273E0.a();
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17310a;

        static {
            int[] iArr = new int[e.values().length];
            f17310a = iArr;
            try {
                iArr[e.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17310a[e.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17310a[e.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17310a[e.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f17311a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f17312b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f17313c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f17314d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f17315e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f17316f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f17317g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f17318h = "motion.EndState";

        c() {
        }

        void a() {
            int i10 = this.f17313c;
            if (i10 != -1 || this.f17314d != -1) {
                if (i10 == -1) {
                    j.this.V(this.f17314d);
                } else {
                    int i11 = this.f17314d;
                    if (i11 == -1) {
                        j.this.R(i10, -1, -1);
                    } else {
                        j.this.S(i10, i11);
                    }
                }
                j.this.setState(e.SETUP);
            }
            if (Float.isNaN(this.f17312b)) {
                if (Float.isNaN(this.f17311a)) {
                    return;
                }
                j.this.setProgress(this.f17311a);
            } else {
                j.this.Q(this.f17311a, this.f17312b);
                this.f17311a = Float.NaN;
                this.f17312b = Float.NaN;
                this.f17313c = -1;
                this.f17314d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f17311a);
            bundle.putFloat("motion.velocity", this.f17312b);
            bundle.putInt("motion.StartState", this.f17313c);
            bundle.putInt("motion.EndState", this.f17314d);
            return bundle;
        }

        public void c() {
            this.f17314d = j.this.f17270D;
            this.f17313c = j.this.f17266B;
            this.f17312b = j.this.getVelocity();
            this.f17311a = j.this.getProgress();
        }

        public void d(int i10) {
            this.f17314d = i10;
        }

        public void e(float f10) {
            this.f17311a = f10;
        }

        public void f(int i10) {
            this.f17313c = i10;
        }

        public void g(Bundle bundle) {
            this.f17311a = bundle.getFloat("motion.progress");
            this.f17312b = bundle.getFloat("motion.velocity");
            this.f17313c = bundle.getInt("motion.StartState");
            this.f17314d = bundle.getInt("motion.EndState");
        }

        public void h(float f10) {
            this.f17312b = f10;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    public interface d {
        void a(j jVar, int i10, int i11, float f10);

        void b(j jVar, int i10);

        void c(j jVar, int i10, int i11);
    }

    /* JADX INFO: compiled from: MotionLayout.java */
    enum e {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    private void M() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.f17291k0 == null && ((copyOnWriteArrayList = this.f17304x0) == null || copyOnWriteArrayList.isEmpty())) || this.f17308z0 == this.f17280I) {
            return;
        }
        if (this.f17306y0 != -1) {
            d dVar = this.f17291k0;
            if (dVar != null) {
                dVar.c(this, this.f17266B, this.f17270D);
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f17304x0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<d> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().c(this, this.f17266B, this.f17270D);
                }
            }
            this.f17265A0 = true;
        }
        this.f17306y0 = -1;
        float f10 = this.f17280I;
        this.f17308z0 = f10;
        d dVar2 = this.f17291k0;
        if (dVar2 != null) {
            dVar2.a(this, this.f17266B, this.f17270D, f10);
        }
        CopyOnWriteArrayList<d> copyOnWriteArrayList3 = this.f17304x0;
        if (copyOnWriteArrayList3 != null) {
            Iterator<d> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().a(this, this.f17266B, this.f17270D, this.f17280I);
            }
        }
        this.f17265A0 = true;
    }

    private void P() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if (this.f17291k0 == null && ((copyOnWriteArrayList = this.f17304x0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f17265A0 = false;
        for (Integer num : this.f17286M0) {
            d dVar = this.f17291k0;
            if (dVar != null) {
                dVar.b(this, num.intValue());
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f17304x0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<d> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().b(this, num.intValue());
                }
            }
        }
        this.f17286M0.clear();
    }

    void L(boolean z10) {
        boolean z11;
        int i10;
        float interpolation;
        boolean z12;
        if (this.f17287V == -1) {
            this.f17287V = getNanoTime();
        }
        float f10 = this.f17282J;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f17268C = -1;
        }
        boolean z13 = false;
        if (this.f17300t0 || (this.f17290j0 && (z10 || this.f17288W != f10))) {
            float fSignum = Math.signum(this.f17288W - f10);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f17305y;
            float f11 = !(interpolator instanceof i) ? (((nanoTime - this.f17287V) * fSignum) * 1.0E-9f) / this.f17278H : 0.0f;
            float f12 = this.f17282J + f11;
            if (this.f17289i0) {
                f12 = this.f17288W;
            }
            if ((fSignum <= 0.0f || f12 < this.f17288W) && (fSignum > 0.0f || f12 > this.f17288W)) {
                z11 = false;
            } else {
                f12 = this.f17288W;
                this.f17290j0 = false;
                z11 = true;
            }
            this.f17282J = f12;
            this.f17280I = f12;
            this.f17287V = nanoTime;
            if (interpolator == null || z11) {
                this.f17264A = f11;
            } else {
                if (this.f17293m0) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f17276G) * 1.0E-9f);
                    Interpolator interpolator2 = this.f17305y;
                    if (interpolator2 == null) {
                        throw null;
                    }
                    this.f17282J = interpolation;
                    this.f17287V = nanoTime;
                    if (interpolator2 instanceof i) {
                        float fA = ((i) interpolator2).a();
                        this.f17264A = fA;
                        Math.abs(fA);
                        if (fA > 0.0f && interpolation >= 1.0f) {
                            this.f17282J = 1.0f;
                            this.f17290j0 = false;
                            interpolation = 1.0f;
                        }
                        if (fA < 0.0f && interpolation <= 0.0f) {
                            this.f17282J = 0.0f;
                            this.f17290j0 = false;
                            f12 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                    Interpolator interpolator3 = this.f17305y;
                    if (interpolator3 instanceof i) {
                        this.f17264A = ((i) interpolator3).a();
                    } else {
                        this.f17264A = ((interpolator3.getInterpolation(f12 + f11) - interpolation) * fSignum) / f11;
                    }
                }
                f12 = interpolation;
            }
            if (Math.abs(this.f17264A) > 1.0E-5f) {
                setState(e.MOVING);
            }
            if ((fSignum > 0.0f && f12 >= this.f17288W) || (fSignum <= 0.0f && f12 <= this.f17288W)) {
                f12 = this.f17288W;
                this.f17290j0 = false;
            }
            if (f12 >= 1.0f || f12 <= 0.0f) {
                this.f17290j0 = false;
                setState(e.FINISHED);
            }
            int childCount = getChildCount();
            this.f17300t0 = false;
            long nanoTime2 = getNanoTime();
            this.f17269C0 = f12;
            Interpolator interpolator4 = this.f17307z;
            float interpolation2 = interpolator4 == null ? f12 : interpolator4.getInterpolation(f12);
            Interpolator interpolator5 = this.f17307z;
            if (interpolator5 != null) {
                float interpolation3 = interpolator5.getInterpolation((fSignum / this.f17278H) + f12);
                this.f17264A = interpolation3;
                this.f17264A = interpolation3 - this.f17307z.getInterpolation(f12);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = this.f17274F.get(childAt);
                if (gVar != null) {
                    this.f17300t0 = gVar.c(childAt, interpolation2, nanoTime2, null) | this.f17300t0;
                }
            }
            boolean z14 = (fSignum > 0.0f && f12 >= this.f17288W) || (fSignum <= 0.0f && f12 <= this.f17288W);
            if (!this.f17300t0 && !this.f17290j0 && z14) {
                setState(e.FINISHED);
            }
            if (this.f17267B0) {
                requestLayout();
            }
            boolean z15 = (!z14) | this.f17300t0;
            this.f17300t0 = z15;
            if (f12 <= 0.0f && (i10 = this.f17266B) != -1 && this.f17268C != i10) {
                this.f17268C = i10;
                throw null;
            }
            if (f12 >= 1.0d) {
                int i12 = this.f17268C;
                int i13 = this.f17270D;
                if (i12 != i13) {
                    this.f17268C = i13;
                    throw null;
                }
            }
            if (z15 || this.f17290j0) {
                invalidate();
            } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                setState(e.FINISHED);
            }
            if (!this.f17300t0 && !this.f17290j0 && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                O();
            }
        }
        float f13 = this.f17282J;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.f17268C;
                int i15 = this.f17266B;
                z12 = i14 != i15;
                this.f17268C = i15;
            }
            this.f17285L0 |= z13;
            if (z13 && !this.f17271D0) {
                requestLayout();
            }
            this.f17280I = this.f17282J;
        }
        int i16 = this.f17268C;
        int i17 = this.f17270D;
        z12 = i16 != i17;
        this.f17268C = i17;
        z13 = z12;
        this.f17285L0 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f17280I = this.f17282J;
    }

    protected void N() {
        int iIntValue;
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.f17291k0 != null || ((copyOnWriteArrayList = this.f17304x0) != null && !copyOnWriteArrayList.isEmpty())) && this.f17306y0 == -1) {
            this.f17306y0 = this.f17268C;
            if (this.f17286M0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.f17286M0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i10 = this.f17268C;
            if (iIntValue != i10 && i10 != -1) {
                this.f17286M0.add(Integer.valueOf(i10));
            }
        }
        P();
        Runnable runnable = this.f17275F0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f17277G0;
        if (iArr == null || this.f17279H0 <= 0) {
            return;
        }
        V(iArr[0]);
        int[] iArr2 = this.f17277G0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f17279H0--;
    }

    public void Q(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.f17273E0 == null) {
                this.f17273E0 = new c();
            }
            this.f17273E0.e(f10);
            this.f17273E0.h(f11);
            return;
        }
        setProgress(f10);
        setState(e.MOVING);
        this.f17264A = f11;
        if (f11 != 0.0f) {
            K(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            K(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void R(int i10, int i11, int i12) {
        setState(e.SETUP);
        this.f17268C = i10;
        this.f17266B = -1;
        this.f17270D = -1;
        androidx.constraintlayout.widget.c cVar = this.f17358k;
        if (cVar != null) {
            cVar.d(i10, i11, i12);
        }
    }

    public void S(int i10, int i11) {
        if (isAttachedToWindow()) {
            return;
        }
        if (this.f17273E0 == null) {
            this.f17273E0 = new c();
        }
        this.f17273E0.f(i10);
        this.f17273E0.d(i11);
    }

    public void T() {
        K(1.0f);
        this.f17275F0 = null;
    }

    public void V(int i10) {
        if (isAttachedToWindow()) {
            W(i10, -1, -1);
            return;
        }
        if (this.f17273E0 == null) {
            this.f17273E0 = new c();
        }
        this.f17273E0.d(i10);
    }

    public void W(int i10, int i11, int i12) {
        X(i10, i11, i12, -1);
    }

    public void X(int i10, int i11, int i12, int i13) {
        int i14 = this.f17268C;
        if (i14 == i10) {
            return;
        }
        if (this.f17266B == i10) {
            K(0.0f);
            if (i13 > 0) {
                this.f17278H = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f17270D == i10) {
            K(1.0f);
            if (i13 > 0) {
                this.f17278H = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f17270D = i10;
        if (i14 != -1) {
            S(i14, i10);
            K(1.0f);
            this.f17282J = 0.0f;
            T();
            if (i13 > 0) {
                this.f17278H = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f17293m0 = false;
        this.f17288W = 1.0f;
        this.f17280I = 0.0f;
        this.f17282J = 0.0f;
        this.f17287V = getNanoTime();
        this.f17276G = getNanoTime();
        this.f17289i0 = false;
        this.f17305y = null;
        if (i13 == -1) {
            throw null;
        }
        this.f17266B = -1;
        throw null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        ArrayList<h> arrayList = this.f17303w0;
        if (arrayList != null) {
            Iterator<h> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().w(canvas);
            }
        }
        L(false);
        super.dispatchDraw(canvas);
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.f17268C;
    }

    public ArrayList<l.a> getDefinedTransitions() {
        return null;
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.f17294n0 == null) {
            this.f17294n0 = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.f17294n0;
    }

    public int getEndState() {
        return this.f17270D;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f17282J;
    }

    public l getScene() {
        return null;
    }

    public int getStartState() {
        return this.f17266B;
    }

    public float getTargetPosition() {
        return this.f17288W;
    }

    public Bundle getTransitionState() {
        if (this.f17273E0 == null) {
            this.f17273E0 = new c();
        }
        this.f17273E0.c();
        return this.f17273E0.b();
    }

    public long getTransitionTimeMs() {
        return (long) (this.f17278H * 1000.0f);
    }

    public float getVelocity() {
        return this.f17264A;
    }

    @Override // p159m0.D
    public void i(View view, View view2, int i10, int i11) {
        this.f17298r0 = getNanoTime();
        this.f17299s0 = 0.0f;
        this.f17296p0 = 0.0f;
        this.f17297q0 = 0.0f;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // p159m0.E
    public void n(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f17295o0 || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.f17295o0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f17281I0 = display.getRotation();
        }
        O();
        c cVar = this.f17273E0;
        if (cVar != null) {
            if (this.f17283J0) {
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
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f17271D0 = true;
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } finally {
            this.f17271D0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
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
            if (this.f17304x0 == null) {
                this.f17304x0 = new CopyOnWriteArrayList<>();
            }
            this.f17304x0.add(hVar);
            if (hVar.v()) {
                if (this.f17301u0 == null) {
                    this.f17301u0 = new ArrayList<>();
                }
                this.f17301u0.add(hVar);
            }
            if (hVar.u()) {
                if (this.f17302v0 == null) {
                    this.f17302v0 = new ArrayList<>();
                }
                this.f17302v0.add(hVar);
            }
            if (hVar.t()) {
                if (this.f17303w0 == null) {
                    this.f17303w0 = new ArrayList<>();
                }
                this.f17303w0.add(hVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<h> arrayList = this.f17301u0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<h> arrayList2 = this.f17302v0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // p159m0.D
    public boolean p(View view, View view2, int i10, int i11) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public void setDebugMode(int i10) {
        this.f17292l0 = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f17283J0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f17272E = z10;
    }

    public void setInterpolatedProgress(float f10) {
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<h> arrayList = this.f17302v0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f17302v0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<h> arrayList = this.f17301u0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f17301u0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f17273E0 == null) {
                this.f17273E0 = new c();
            }
            this.f17273E0.e(f10);
            return;
        }
        if (f10 <= 0.0f) {
            if (this.f17282J == 1.0f && this.f17268C == this.f17270D) {
                setState(e.MOVING);
            }
            this.f17268C = this.f17266B;
            if (this.f17282J == 0.0f) {
                setState(e.FINISHED);
                return;
            }
            return;
        }
        if (f10 < 1.0f) {
            this.f17268C = -1;
            setState(e.MOVING);
            return;
        }
        if (this.f17282J == 0.0f && this.f17268C == this.f17266B) {
            setState(e.MOVING);
        }
        this.f17268C = this.f17270D;
        if (this.f17282J == 1.0f) {
            setState(e.FINISHED);
        }
    }

    public void setScene(l lVar) {
        x();
        throw null;
    }

    void setStartState(int i10) {
        if (isAttachedToWindow()) {
            this.f17268C = i10;
            return;
        }
        if (this.f17273E0 == null) {
            this.f17273E0 = new c();
        }
        this.f17273E0.f(i10);
        this.f17273E0.d(i10);
    }

    void setState(e eVar) {
        e eVar2 = e.FINISHED;
        if (eVar == eVar2 && this.f17268C == -1) {
            return;
        }
        e eVar3 = this.f17284K0;
        this.f17284K0 = eVar;
        e eVar4 = e.MOVING;
        if (eVar3 == eVar4 && eVar == eVar4) {
            M();
        }
        int i10 = b.f17310a[eVar3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && eVar == eVar2) {
                N();
                return;
            }
            return;
        }
        if (eVar == eVar4) {
            M();
        }
        if (eVar == eVar2) {
            N();
        }
    }

    public void setTransition(int i10) {
    }

    public void setTransitionDuration(int i10) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(d dVar) {
        this.f17291k0 = dVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f17273E0 == null) {
            this.f17273E0 = new c();
        }
        this.f17273E0.g(bundle);
        if (isAttachedToWindow()) {
            this.f17273E0.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.a(context, this.f17266B) + "->" + androidx.constraintlayout.motion.widget.a.a(context, this.f17270D) + " (pos:" + this.f17282J + " Dpos/Dt:" + this.f17264A;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void z(int i10) {
        this.f17358k = null;
    }

    protected void setTransition(l.a aVar) {
        throw null;
    }

    void O() {
    }

    void K(float f10) {
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
    }

    @Override // p159m0.D
    public void j(View view, int i10) {
    }

    @Override // p159m0.D
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
    }

    @Override // p159m0.D
    public void o(View view, int i10, int i11, int i12, int i13, int i14) {
    }
}
