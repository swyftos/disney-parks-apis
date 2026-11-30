package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class MotionLayout extends ConstraintLayout implements b0 {
    public static boolean R0;
    private g4.b A;
    private int[] A0;
    private e B;
    int B0;
    private androidx.constraintlayout.motion.widget.b C;
    private boolean C0;
    boolean D;
    int D0;
    int E;
    HashMap<View, g4.e> E0;
    int F;
    private int F0;
    int G;
    private int G0;
    int H;
    private int H0;
    boolean I;
    Rect I0;
    float J;
    private boolean J0;
    float K;
    l K0;
    long L;
    g L0;
    float M;
    private boolean M0;
    private boolean N;
    private RectF N0;
    private ArrayList<MotionHelper> O;
    private View O0;
    private Matrix P0;
    private ArrayList<MotionHelper> Q;
    ArrayList<Integer> Q0;
    private ArrayList<MotionHelper> R;
    private CopyOnWriteArrayList<k> S;
    private int T;
    private long V;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f6420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Interpolator f6421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Interpolator f6422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f6423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f6425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6427h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f6428h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    HashMap<View, m> f6431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f6432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6433m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f6434m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f6435n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    boolean f6436n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6437o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected boolean f6438o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f6439p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f6440p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f6441q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    int f6442q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6443r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    int f6444r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f6445s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    int f6446s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f6447t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    int f6448t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private k f6449u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    int f6450u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6451v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    float f6452v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6453w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private c4.d f6454w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6455x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f6456x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    f f6457y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private j f6458y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6459z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private Runnable f6460z0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f6458y0.a();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f6462a;

        b(MotionLayout motionLayout, View view) {
            this.f6462a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6462a.setNestedScrollingEnabled(true);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f6458y0.a();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6464a;

        static {
            int[] iArr = new int[l.values().length];
            f6464a = iArr;
            try {
                iArr[l.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6464a[l.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6464a[l.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6464a[l.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class e extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6465a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f6466b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f6467c;

        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.n
        public float a() {
            return MotionLayout.this.f6423d;
        }

        public void b(float f6, float f7, float f8) {
            this.f6465a = f6;
            this.f6466b = f7;
            this.f6467c = f8;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7;
            float f8;
            float f9 = this.f6465a;
            if (f9 > 0.0f) {
                float f10 = this.f6467c;
                if (f9 / f10 < f6) {
                    f6 = f9 / f10;
                }
                MotionLayout.this.f6423d = f9 - (f10 * f6);
                f7 = (f9 * f6) - (((f10 * f6) * f6) / 2.0f);
                f8 = this.f6466b;
            } else {
                float f11 = this.f6467c;
                if ((-f9) / f11 < f6) {
                    f6 = (-f9) / f11;
                }
                MotionLayout.this.f6423d = (f11 * f6) + f9;
                f7 = (f9 * f6) + (((f11 * f6) * f6) / 2.0f);
                f8 = this.f6466b;
            }
            return f7 + f8;
        }
    }

    private class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f6469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f6470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float[] f6471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f6472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f6473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Paint f6474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Paint f6475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Paint f6476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Paint f6477i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float[] f6478j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        DashPathEffect f6484p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f6485q;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f6488t;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final int f6479k = -21965;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final int f6480l = -2067046;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final int f6481m = -13391360;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final int f6482n = 1996488704;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f6483o = 10;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Rect f6486r = new Rect();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f6487s = false;

        public f() {
            this.f6488t = 1;
            Paint paint = new Paint();
            this.f6473e = paint;
            paint.setAntiAlias(true);
            this.f6473e.setColor(-21965);
            this.f6473e.setStrokeWidth(2.0f);
            Paint paint2 = this.f6473e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f6474f = paint3;
            paint3.setAntiAlias(true);
            this.f6474f.setColor(-2067046);
            this.f6474f.setStrokeWidth(2.0f);
            this.f6474f.setStyle(style);
            Paint paint4 = new Paint();
            this.f6475g = paint4;
            paint4.setAntiAlias(true);
            this.f6475g.setColor(-13391360);
            this.f6475g.setStrokeWidth(2.0f);
            this.f6475g.setStyle(style);
            Paint paint5 = new Paint();
            this.f6476h = paint5;
            paint5.setAntiAlias(true);
            this.f6476h.setColor(-13391360);
            this.f6476h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f6478j = new float[8];
            Paint paint6 = new Paint();
            this.f6477i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f6484p = dashPathEffect;
            this.f6475g.setPathEffect(dashPathEffect);
            this.f6471c = new float[100];
            this.f6470b = new int[50];
            if (this.f6487s) {
                this.f6473e.setStrokeWidth(8.0f);
                this.f6477i.setStrokeWidth(8.0f);
                this.f6474f.setStrokeWidth(8.0f);
                this.f6488t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.f6469a, this.f6473e);
        }

        private void d(Canvas canvas) {
            boolean z5 = false;
            boolean z6 = false;
            for (int i6 = 0; i6 < this.f6485q; i6++) {
                int i7 = this.f6470b[i6];
                if (i7 == 1) {
                    z5 = true;
                }
                if (i7 == 0) {
                    z6 = true;
                }
            }
            if (z5) {
                g(canvas);
            }
            if (z6) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.f6469a;
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = fArr[fArr.length - 2];
            float f9 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f6, f8), Math.max(f7, f9), Math.max(f6, f8), Math.max(f7, f9), this.f6475g);
            canvas.drawLine(Math.min(f6, f8), Math.min(f7, f9), Math.min(f6, f8), Math.max(f7, f9), this.f6475g);
        }

        private void f(Canvas canvas, float f6, float f7) {
            float[] fArr = this.f6469a;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[fArr.length - 2];
            float f11 = fArr[fArr.length - 1];
            float fMin = Math.min(f8, f10);
            float fMax = Math.max(f9, f11);
            float fMin2 = f6 - Math.min(f8, f10);
            float fMax2 = Math.max(f9, f11) - f7;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f10 - f8))) + 0.5d)) / 100.0f);
            l(str, this.f6476h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f6486r.width() / 2)) + fMin, f7 - 20.0f, this.f6476h);
            canvas.drawLine(f6, f7, Math.min(f8, f10), f7, this.f6475g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f11 - f9))) + 0.5d)) / 100.0f);
            l(str2, this.f6476h);
            canvas.drawText(str2, f6 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f6486r.height() / 2)), this.f6476h);
            canvas.drawLine(f6, f7, f6, Math.max(f9, f11), this.f6475g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.f6469a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f6475g);
        }

        private void h(Canvas canvas, float f6, float f7) {
            float[] fArr = this.f6469a;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[fArr.length - 2];
            float f11 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f8 - f10, f9 - f11);
            float f12 = f10 - f8;
            float f13 = f11 - f9;
            float f14 = (((f6 - f8) * f12) + ((f7 - f9) * f13)) / (fHypot * fHypot);
            float f15 = f8 + (f12 * f14);
            float f16 = f9 + (f14 * f13);
            Path path = new Path();
            path.moveTo(f6, f7);
            path.lineTo(f15, f16);
            float fHypot2 = (float) Math.hypot(f15 - f6, f16 - f7);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            l(str, this.f6476h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f6486r.width() / 2), -20.0f, this.f6476h);
            canvas.drawLine(f6, f7, f15, f16, this.f6475g);
        }

        private void i(Canvas canvas, float f6, float f7, int i6, int i7) {
            String str = "" + (((int) (((double) (((f6 - (i6 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i6))) + 0.5d)) / 100.0f);
            l(str, this.f6476h);
            canvas.drawText(str, ((f6 / 2.0f) - (this.f6486r.width() / 2)) + 0.0f, f7 - 20.0f, this.f6476h);
            canvas.drawLine(f6, f7, Math.min(0.0f, 1.0f), f7, this.f6475g);
            String str2 = "" + (((int) (((double) (((f7 - (i7 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i7))) + 0.5d)) / 100.0f);
            l(str2, this.f6476h);
            canvas.drawText(str2, f6 + 5.0f, 0.0f - ((f7 / 2.0f) - (this.f6486r.height() / 2)), this.f6476h);
            canvas.drawLine(f6, f7, f6, Math.max(0.0f, 1.0f), this.f6475g);
        }

        private void j(Canvas canvas, m mVar) {
            this.f6472d.reset();
            for (int i6 = 0; i6 <= 50; i6++) {
                mVar.e(i6 / 50, this.f6478j, 0);
                Path path = this.f6472d;
                float[] fArr = this.f6478j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f6472d;
                float[] fArr2 = this.f6478j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f6472d;
                float[] fArr3 = this.f6478j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f6472d;
                float[] fArr4 = this.f6478j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f6472d.close();
            }
            this.f6473e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f6472d, this.f6473e);
            canvas.translate(-2.0f, -2.0f);
            this.f6473e.setColor(-65536);
            canvas.drawPath(this.f6472d, this.f6473e);
        }

        private void k(Canvas canvas, int i6, int i7, m mVar) {
            int width;
            int height;
            View view = mVar.f6643b;
            if (view != null) {
                width = view.getWidth();
                height = mVar.f6643b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i8 = 1; i8 < i7 - 1; i8++) {
                if (i6 != 4 || this.f6470b[i8 - 1] != 0) {
                    float[] fArr = this.f6471c;
                    int i9 = i8 * 2;
                    float f6 = fArr[i9];
                    float f7 = fArr[i9 + 1];
                    this.f6472d.reset();
                    this.f6472d.moveTo(f6, f7 + 10.0f);
                    this.f6472d.lineTo(f6 + 10.0f, f7);
                    this.f6472d.lineTo(f6, f7 - 10.0f);
                    this.f6472d.lineTo(f6 - 10.0f, f7);
                    this.f6472d.close();
                    int i10 = i8 - 1;
                    mVar.q(i10);
                    if (i6 == 4) {
                        int i11 = this.f6470b[i10];
                        if (i11 == 1) {
                            h(canvas, f6 - 0.0f, f7 - 0.0f);
                        } else if (i11 == 0) {
                            f(canvas, f6 - 0.0f, f7 - 0.0f);
                        } else if (i11 == 2) {
                            i(canvas, f6 - 0.0f, f7 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f6472d, this.f6477i);
                    }
                    if (i6 == 2) {
                        h(canvas, f6 - 0.0f, f7 - 0.0f);
                    }
                    if (i6 == 3) {
                        f(canvas, f6 - 0.0f, f7 - 0.0f);
                    }
                    if (i6 == 6) {
                        i(canvas, f6 - 0.0f, f7 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f6472d, this.f6477i);
                }
            }
            float[] fArr2 = this.f6469a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f6474f);
                float[] fArr3 = this.f6469a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f6474f);
            }
        }

        public void a(Canvas canvas, HashMap<View, m> map, int i6, int i7) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i7 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f6426g) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f6476h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f6473e);
            }
            for (m mVar : map.values()) {
                int iM = mVar.m();
                if (i7 > 0 && iM == 0) {
                    iM = 1;
                }
                if (iM != 0) {
                    this.f6485q = mVar.c(this.f6471c, this.f6470b);
                    if (iM >= 1) {
                        int i8 = i6 / 16;
                        float[] fArr = this.f6469a;
                        if (fArr == null || fArr.length != i8 * 2) {
                            this.f6469a = new float[i8 * 2];
                            this.f6472d = new Path();
                        }
                        int i9 = this.f6488t;
                        canvas.translate(i9, i9);
                        this.f6473e.setColor(1996488704);
                        this.f6477i.setColor(1996488704);
                        this.f6474f.setColor(1996488704);
                        this.f6475g.setColor(1996488704);
                        mVar.d(this.f6469a, i8);
                        b(canvas, iM, this.f6485q, mVar);
                        this.f6473e.setColor(-21965);
                        this.f6474f.setColor(-2067046);
                        this.f6477i.setColor(-2067046);
                        this.f6475g.setColor(-13391360);
                        int i10 = this.f6488t;
                        canvas.translate(-i10, -i10);
                        b(canvas, iM, this.f6485q, mVar);
                        if (iM == 5) {
                            j(canvas, mVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i6, int i7, m mVar) {
            if (i6 == 4) {
                d(canvas);
            }
            if (i6 == 2) {
                g(canvas);
            }
            if (i6 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i6, i7, mVar);
        }

        void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f6486r);
        }
    }

    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e4.f f6490a = new e4.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e4.f f6491b = new e4.f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.constraintlayout.widget.c f6492c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.c f6493d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6494e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6495f;

        g() {
        }

        private void b(int i6, int i7) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.f6425f == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                e4.f fVar = this.f6491b;
                androidx.constraintlayout.widget.c cVar = this.f6493d;
                motionLayout2.resolveSystem(fVar, optimizationLevel, (cVar == null || cVar.f6946d == 0) ? i6 : i7, (cVar == null || cVar.f6946d == 0) ? i7 : i6);
                androidx.constraintlayout.widget.c cVar2 = this.f6492c;
                if (cVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    e4.f fVar2 = this.f6490a;
                    int i8 = cVar2.f6946d;
                    int i9 = i8 == 0 ? i6 : i7;
                    if (i8 == 0) {
                        i6 = i7;
                    }
                    motionLayout3.resolveSystem(fVar2, optimizationLevel, i9, i6);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.c cVar3 = this.f6492c;
            if (cVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                e4.f fVar3 = this.f6490a;
                int i10 = cVar3.f6946d;
                motionLayout4.resolveSystem(fVar3, optimizationLevel, i10 == 0 ? i6 : i7, i10 == 0 ? i7 : i6);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            e4.f fVar4 = this.f6491b;
            androidx.constraintlayout.widget.c cVar4 = this.f6493d;
            int i11 = (cVar4 == null || cVar4.f6946d == 0) ? i6 : i7;
            if (cVar4 == null || cVar4.f6946d == 0) {
                i6 = i7;
            }
            motionLayout5.resolveSystem(fVar4, optimizationLevel, i11, i6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void j(e4.f fVar, androidx.constraintlayout.widget.c cVar) {
            SparseArray<e4.e> sparseArray = new SparseArray<>();
            Constraints.a aVar = new Constraints.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, fVar);
            sparseArray.put(MotionLayout.this.getId(), fVar);
            if (cVar != null && cVar.f6946d != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.resolveSystem(this.f6491b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            for (e4.e eVar : fVar.v1()) {
                eVar.D0(true);
                sparseArray.put(((View) eVar.u()).getId(), eVar);
            }
            for (e4.e eVar2 : fVar.v1()) {
                View view = (View) eVar2.u();
                cVar.l(view.getId(), aVar);
                eVar2.o1(cVar.H(view.getId()));
                eVar2.P0(cVar.C(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cVar.j((ConstraintHelper) view, eVar2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).x();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, eVar2, aVar, sparseArray);
                if (cVar.G(view.getId()) == 1) {
                    eVar2.n1(view.getVisibility());
                } else {
                    eVar2.n1(cVar.F(view.getId()));
                }
            }
            for (e4.e eVar3 : fVar.v1()) {
                if (eVar3 instanceof e4.m) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) eVar3.u();
                    e4.i iVar = (e4.i) eVar3;
                    constraintHelper.w(fVar, iVar, sparseArray);
                    ((e4.m) iVar).y1();
                }
            }
        }

        public void a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f6431k.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = MotionLayout.this.getChildAt(i6);
                m mVar = new m(childAt);
                int id = childAt.getId();
                iArr[i6] = id;
                sparseArray.put(id, mVar);
                MotionLayout.this.f6431k.put(childAt, mVar);
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt2 = MotionLayout.this.getChildAt(i7);
                m mVar2 = MotionLayout.this.f6431k.get(childAt2);
                if (mVar2 != null) {
                    if (this.f6492c != null) {
                        e4.e eVarD = d(this.f6490a, childAt2);
                        if (eVarD != null) {
                            mVar2.C(MotionLayout.this.b0(eVarD), this.f6492c, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.f6455x != 0) {
                            androidx.constraintlayout.motion.widget.a.b();
                            androidx.constraintlayout.motion.widget.a.d(childAt2);
                            childAt2.getClass();
                        }
                    } else if (MotionLayout.this.C0) {
                        g4.e eVar = MotionLayout.this.E0.get(childAt2);
                        MotionLayout motionLayout = MotionLayout.this;
                        mVar2.D(eVar, childAt2, motionLayout.D0, motionLayout.F0, MotionLayout.this.G0);
                    }
                    if (this.f6493d != null) {
                        e4.e eVarD2 = d(this.f6491b, childAt2);
                        if (eVarD2 != null) {
                            mVar2.z(MotionLayout.this.b0(eVarD2), this.f6493d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.f6455x != 0) {
                            androidx.constraintlayout.motion.widget.a.b();
                            androidx.constraintlayout.motion.widget.a.d(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
            }
            for (int i8 = 0; i8 < childCount; i8++) {
                m mVar3 = (m) sparseArray.get(iArr[i8]);
                int iH = mVar3.h();
                if (iH != -1) {
                    mVar3.G((m) sparseArray.get(iH));
                }
            }
        }

        void c(e4.f fVar, e4.f fVar2) {
            e4.e jVar;
            ArrayList<e4.e> arrayListV1 = fVar.v1();
            HashMap<e4.e, e4.e> map = new HashMap<>();
            map.put(fVar, fVar2);
            fVar2.v1().clear();
            fVar2.n(fVar, map);
            for (e4.e eVar : arrayListV1) {
                if (eVar instanceof e4.a) {
                    jVar = new e4.a();
                } else if (eVar instanceof e4.h) {
                    jVar = new e4.h();
                } else if (eVar instanceof e4.g) {
                    jVar = new e4.g();
                } else if (eVar instanceof e4.l) {
                    jVar = new e4.l();
                } else {
                    jVar = eVar instanceof e4.i ? new e4.j() : new e4.e();
                }
                fVar2.c(jVar);
                map.put(eVar, jVar);
            }
            for (e4.e eVar2 : arrayListV1) {
                map.get(eVar2).n(eVar2, map);
            }
        }

        e4.e d(e4.f fVar, View view) {
            if (fVar.u() == view) {
                return fVar;
            }
            ArrayList<e4.e> arrayListV1 = fVar.v1();
            int size = arrayListV1.size();
            for (int i6 = 0; i6 < size; i6++) {
                e4.e eVar = arrayListV1.get(i6);
                if (eVar.u() == view) {
                    return eVar;
                }
            }
            return null;
        }

        void e(e4.f fVar, androidx.constraintlayout.widget.c cVar, androidx.constraintlayout.widget.c cVar2) {
            this.f6492c = cVar;
            this.f6493d = cVar2;
            this.f6490a = new e4.f();
            this.f6491b = new e4.f();
            this.f6490a.a2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.N1());
            this.f6491b.a2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.N1());
            this.f6490a.y1();
            this.f6491b.y1();
            c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f6490a);
            c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f6491b);
            if (MotionLayout.this.f6437o > 0.5d) {
                if (cVar != null) {
                    j(this.f6490a, cVar);
                }
                j(this.f6491b, cVar2);
            } else {
                j(this.f6491b, cVar2);
                if (cVar != null) {
                    j(this.f6490a, cVar);
                }
            }
            this.f6490a.d2(MotionLayout.this.isRtl());
            this.f6490a.f2();
            this.f6491b.d2(MotionLayout.this.isRtl());
            this.f6491b.f2();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    e4.f fVar2 = this.f6490a;
                    e4.e.b bVar = e4.e.b.WRAP_CONTENT;
                    fVar2.T0(bVar);
                    this.f6491b.T0(bVar);
                }
                if (layoutParams.height == -2) {
                    e4.f fVar3 = this.f6490a;
                    e4.e.b bVar2 = e4.e.b.WRAP_CONTENT;
                    fVar3.k1(bVar2);
                    this.f6491b.k1(bVar2);
                }
            }
        }

        public boolean f(int i6, int i7) {
            return (i6 == this.f6494e && i7 == this.f6495f) ? false : true;
        }

        public void g(int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f6448t0 = mode;
            motionLayout.f6450u0 = mode2;
            motionLayout.getOptimizationLevel();
            b(i6, i7);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                b(i6, i7);
                MotionLayout.this.f6440p0 = this.f6490a.Y();
                MotionLayout.this.f6442q0 = this.f6490a.z();
                MotionLayout.this.f6444r0 = this.f6491b.Y();
                MotionLayout.this.f6446s0 = this.f6491b.z();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f6438o0 = (motionLayout2.f6440p0 == motionLayout2.f6444r0 && motionLayout2.f6442q0 == motionLayout2.f6446s0) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i8 = motionLayout3.f6440p0;
            int i9 = motionLayout3.f6442q0;
            int i10 = motionLayout3.f6448t0;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                i8 = (int) (i8 + (motionLayout3.f6452v0 * (motionLayout3.f6444r0 - i8)));
            }
            int i11 = i8;
            int i12 = motionLayout3.f6450u0;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                i9 = (int) (i9 + (motionLayout3.f6452v0 * (motionLayout3.f6446s0 - i9)));
            }
            MotionLayout.this.resolveMeasuredDimension(i6, i7, i11, i9, this.f6490a.V1() || this.f6491b.V1(), this.f6490a.T1() || this.f6491b.T1());
        }

        public void h() {
            g(MotionLayout.this.f6427h, MotionLayout.this.f6429i);
            MotionLayout.this.a0();
        }

        public void i(int i6, int i7) {
            this.f6494e = i6;
            this.f6495f = i7;
        }
    }

    protected interface h {
        void c();

        void d(MotionEvent motionEvent);

        float e();

        void f(int i6);

        float g();
    }

    private static class i implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static i f6497b = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        VelocityTracker f6498a;

        private i() {
        }

        public static i a() {
            f6497b.f6498a = VelocityTracker.obtain();
            return f6497b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void c() {
            VelocityTracker velocityTracker = this.f6498a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f6498a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void d(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f6498a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float e() {
            VelocityTracker velocityTracker = this.f6498a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void f(int i6) {
            VelocityTracker velocityTracker = this.f6498a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i6);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float g() {
            VelocityTracker velocityTracker = this.f6498a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }
    }

    class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6499a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f6500b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6501c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6502d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f6503e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f6504f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f6505g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f6506h = "motion.EndState";

        j() {
        }

        void a() {
            int i6 = this.f6501c;
            if (i6 != -1 || this.f6502d != -1) {
                if (i6 == -1) {
                    MotionLayout.this.g0(this.f6502d);
                } else {
                    int i7 = this.f6502d;
                    if (i7 == -1) {
                        MotionLayout.this.setState(i6, -1, -1);
                    } else {
                        MotionLayout.this.Z(i6, i7);
                    }
                }
                MotionLayout.this.setState(l.SETUP);
            }
            if (Float.isNaN(this.f6500b)) {
                if (Float.isNaN(this.f6499a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f6499a);
            } else {
                MotionLayout.this.Y(this.f6499a, this.f6500b);
                this.f6499a = Float.NaN;
                this.f6500b = Float.NaN;
                this.f6501c = -1;
                this.f6502d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f6499a);
            bundle.putFloat("motion.velocity", this.f6500b);
            bundle.putInt("motion.StartState", this.f6501c);
            bundle.putInt("motion.EndState", this.f6502d);
            return bundle;
        }

        public void c() {
            this.f6502d = MotionLayout.this.f6426g;
            this.f6501c = MotionLayout.this.f6424e;
            this.f6500b = MotionLayout.this.getVelocity();
            this.f6499a = MotionLayout.this.getProgress();
        }

        public void d(int i6) {
            this.f6502d = i6;
        }

        public void e(float f6) {
            this.f6499a = f6;
        }

        public void f(int i6) {
            this.f6501c = i6;
        }

        public void g(Bundle bundle) {
            this.f6499a = bundle.getFloat("motion.progress");
            this.f6500b = bundle.getFloat("motion.velocity");
            this.f6501c = bundle.getInt("motion.StartState");
            this.f6502d = bundle.getInt("motion.EndState");
        }

        public void h(float f6) {
            this.f6500b = f6;
        }
    }

    public interface k {
        void a(MotionLayout motionLayout, int i6, int i7, float f6);

        void b(MotionLayout motionLayout, int i6);

        void c(MotionLayout motionLayout, int i6, int i7);

        void d(MotionLayout motionLayout, int i6, boolean z5, float f6);
    }

    enum l {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6422c = null;
        this.f6423d = 0.0f;
        this.f6424e = -1;
        this.f6425f = -1;
        this.f6426g = -1;
        this.f6427h = 0;
        this.f6429i = 0;
        this.f6430j = true;
        this.f6431k = new HashMap<>();
        this.f6432l = 0L;
        this.f6433m = 1.0f;
        this.f6435n = 0.0f;
        this.f6437o = 0.0f;
        this.f6441q = 0.0f;
        this.f6445s = false;
        this.f6447t = false;
        this.f6455x = 0;
        this.f6459z = false;
        this.A = new g4.b();
        this.B = new e();
        this.D = true;
        this.I = false;
        this.N = false;
        this.O = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = 0;
        this.V = -1L;
        this.W = 0.0f;
        this.f6428h0 = 0;
        this.f6434m0 = 0.0f;
        this.f6436n0 = false;
        this.f6438o0 = false;
        this.f6454w0 = new c4.d();
        this.f6456x0 = false;
        this.f6460z0 = null;
        this.A0 = null;
        this.B0 = 0;
        this.C0 = false;
        this.D0 = 0;
        this.E0 = new HashMap<>();
        this.I0 = new Rect();
        this.J0 = false;
        this.K0 = l.UNDEFINED;
        this.L0 = new g();
        this.M0 = false;
        this.N0 = new RectF();
        this.O0 = null;
        this.P0 = null;
        this.Q0 = new ArrayList<>();
        S(attributeSet);
    }

    private boolean B(View view, MotionEvent motionEvent, float f6, float f7) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f6, f7);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f6, -f7);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f6, f7);
        if (this.P0 == null) {
            this.P0 = new Matrix();
        }
        matrix.invert(this.P0);
        motionEventObtain.transform(this.P0);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    private void C() {
        p pVar = this.f6420a;
        if (pVar == null) {
            return;
        }
        int iE = pVar.E();
        p pVar2 = this.f6420a;
        D(iE, pVar2.k(pVar2.E()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (p.b bVar : this.f6420a.n()) {
            p.b bVar2 = this.f6420a.f6691c;
            E(bVar);
            int iA = bVar.A();
            int iY = bVar.y();
            androidx.constraintlayout.motion.widget.a.c(getContext(), iA);
            androidx.constraintlayout.motion.widget.a.c(getContext(), iY);
            sparseIntArray.get(iA);
            sparseIntArray2.get(iY);
            sparseIntArray.put(iA, iY);
            sparseIntArray2.put(iY, iA);
            this.f6420a.k(iA);
            this.f6420a.k(iY);
        }
    }

    private void D(int i6, androidx.constraintlayout.widget.c cVar) {
        androidx.constraintlayout.motion.widget.a.c(getContext(), i6);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (cVar.B(childAt.getId()) == null) {
                androidx.constraintlayout.motion.widget.a.d(childAt);
            }
        }
        int[] iArrD = cVar.D();
        for (int i8 = 0; i8 < iArrD.length; i8++) {
            int i9 = iArrD[i8];
            androidx.constraintlayout.motion.widget.a.c(getContext(), i9);
            findViewById(iArrD[i8]);
            cVar.C(i9);
            cVar.H(i9);
        }
    }

    private void E(p.b bVar) {
        bVar.A();
        bVar.y();
    }

    private void F() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            m mVar = this.f6431k.get(childAt);
            if (mVar != null) {
                mVar.B(childAt);
            }
        }
    }

    private void I() {
        boolean z5;
        float fSignum = Math.signum(this.f6441q - this.f6437o);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f6421b;
        float interpolation = this.f6437o + (!(interpolator instanceof g4.b) ? (((nanoTime - this.f6439p) * fSignum) * 1.0E-9f) / this.f6433m : 0.0f);
        if (this.f6443r) {
            interpolation = this.f6441q;
        }
        if ((fSignum <= 0.0f || interpolation < this.f6441q) && (fSignum > 0.0f || interpolation > this.f6441q)) {
            z5 = false;
        } else {
            interpolation = this.f6441q;
            z5 = true;
        }
        if (interpolator != null && !z5) {
            interpolation = this.f6459z ? interpolator.getInterpolation((nanoTime - this.f6432l) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f6441q) || (fSignum <= 0.0f && interpolation <= this.f6441q)) {
            interpolation = this.f6441q;
        }
        this.f6452v0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f6422c;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f6 = interpolation;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            m mVar = this.f6431k.get(childAt);
            if (mVar != null) {
                mVar.u(childAt, f6, nanoTime2, this.f6454w0);
            }
        }
        if (this.f6438o0) {
            requestLayout();
        }
    }

    private void J() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if ((this.f6449u == null && ((copyOnWriteArrayList = this.S) == null || copyOnWriteArrayList.isEmpty())) || this.f6434m0 == this.f6435n) {
            return;
        }
        if (this.f6428h0 != -1) {
            k kVar = this.f6449u;
            if (kVar != null) {
                kVar.c(this, this.f6424e, this.f6426g);
            }
            CopyOnWriteArrayList<k> copyOnWriteArrayList2 = this.S;
            if (copyOnWriteArrayList2 != null) {
                Iterator<k> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().c(this, this.f6424e, this.f6426g);
                }
            }
            this.f6436n0 = true;
        }
        this.f6428h0 = -1;
        float f6 = this.f6435n;
        this.f6434m0 = f6;
        k kVar2 = this.f6449u;
        if (kVar2 != null) {
            kVar2.a(this, this.f6424e, this.f6426g, f6);
        }
        CopyOnWriteArrayList<k> copyOnWriteArrayList3 = this.S;
        if (copyOnWriteArrayList3 != null) {
            Iterator<k> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().a(this, this.f6424e, this.f6426g, this.f6435n);
            }
        }
        this.f6436n0 = true;
    }

    private boolean R(float f6, float f7, View view, MotionEvent motionEvent) {
        boolean z5;
        if (!(view instanceof ViewGroup)) {
            z5 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z5 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (R((childAt.getLeft() + f6) - view.getScrollX(), (childAt.getTop() + f7) - view.getScrollY(), childAt, motionEvent)) {
                z5 = true;
                break;
            }
            childCount--;
        }
        if (!z5) {
            this.N0.set(f6, f7, (view.getRight() + f6) - view.getLeft(), (view.getBottom() + f7) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.N0.contains(motionEvent.getX(), motionEvent.getY())) && B(view, motionEvent, -f6, -f7)) {
                return true;
            }
        }
        return z5;
    }

    private void S(AttributeSet attributeSet) {
        p pVar;
        R0 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.W8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z5 = true;
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == androidx.constraintlayout.widget.f.Z8) {
                    this.f6420a = new p(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.f.Y8) {
                    this.f6425f = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.f.b9) {
                    this.f6441q = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f6445s = true;
                } else if (index == androidx.constraintlayout.widget.f.X8) {
                    z5 = typedArrayObtainStyledAttributes.getBoolean(index, z5);
                } else if (index == androidx.constraintlayout.widget.f.c9) {
                    if (this.f6455x == 0) {
                        this.f6455x = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == androidx.constraintlayout.widget.f.a9) {
                    this.f6455x = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z5) {
                this.f6420a = null;
            }
        }
        if (this.f6455x != 0) {
            C();
        }
        if (this.f6425f != -1 || (pVar = this.f6420a) == null) {
            return;
        }
        this.f6425f = pVar.E();
        this.f6424e = this.f6420a.E();
        this.f6426g = this.f6420a.p();
    }

    private void W() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if (this.f6449u == null && ((copyOnWriteArrayList = this.S) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f6436n0 = false;
        for (Integer num : this.Q0) {
            k kVar = this.f6449u;
            if (kVar != null) {
                kVar.b(this, num.intValue());
            }
            CopyOnWriteArrayList<k> copyOnWriteArrayList2 = this.S;
            if (copyOnWriteArrayList2 != null) {
                Iterator<k> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().b(this, num.intValue());
                }
            }
        }
        this.Q0.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        int childCount = getChildCount();
        this.L0.a();
        this.f6445s = true;
        SparseArray sparseArray = new SparseArray();
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            sparseArray.put(childAt.getId(), this.f6431k.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int i8 = this.f6420a.i();
        if (i8 != -1) {
            for (int i9 = 0; i9 < childCount; i9++) {
                m mVar = this.f6431k.get(getChildAt(i9));
                if (mVar != null) {
                    mVar.A(i8);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f6431k.size()];
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            m mVar2 = this.f6431k.get(getChildAt(i11));
            if (mVar2.h() != -1) {
                sparseBooleanArray.put(mVar2.h(), true);
                iArr[i10] = mVar2.h();
                i10++;
            }
        }
        if (this.R != null) {
            for (int i12 = 0; i12 < i10; i12++) {
                m mVar3 = this.f6431k.get(findViewById(iArr[i12]));
                if (mVar3 != null) {
                    this.f6420a.s(mVar3);
                }
            }
            Iterator<MotionHelper> it = this.R.iterator();
            while (it.hasNext()) {
                it.next().E(this, this.f6431k);
            }
            for (int i13 = 0; i13 < i10; i13++) {
                m mVar4 = this.f6431k.get(findViewById(iArr[i13]));
                if (mVar4 != null) {
                    mVar4.F(width, height, this.f6433m, getNanoTime());
                }
            }
        } else {
            for (int i14 = 0; i14 < i10; i14++) {
                m mVar5 = this.f6431k.get(findViewById(iArr[i14]));
                if (mVar5 != null) {
                    this.f6420a.s(mVar5);
                    mVar5.F(width, height, this.f6433m, getNanoTime());
                }
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            m mVar6 = this.f6431k.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && mVar6 != null) {
                this.f6420a.s(mVar6);
                mVar6.F(width, height, this.f6433m, getNanoTime());
            }
        }
        float fD = this.f6420a.D();
        if (fD != 0.0f) {
            boolean z5 = ((double) fD) < 0.0d;
            float fAbs = Math.abs(fD);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i16 = 0; i16 < childCount; i16++) {
                m mVar7 = this.f6431k.get(getChildAt(i16));
                if (!Float.isNaN(mVar7.f6654m)) {
                    for (int i17 = 0; i17 < childCount; i17++) {
                        m mVar8 = this.f6431k.get(getChildAt(i17));
                        if (!Float.isNaN(mVar8.f6654m)) {
                            fMin = Math.min(fMin, mVar8.f6654m);
                            fMax = Math.max(fMax, mVar8.f6654m);
                        }
                    }
                    while (i6 < childCount) {
                        m mVar9 = this.f6431k.get(getChildAt(i6));
                        if (!Float.isNaN(mVar9.f6654m)) {
                            mVar9.f6656o = 1.0f / (1.0f - fAbs);
                            if (z5) {
                                mVar9.f6655n = fAbs - (((fMax - mVar9.f6654m) / (fMax - fMin)) * fAbs);
                            } else {
                                mVar9.f6655n = fAbs - (((mVar9.f6654m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i6++;
                    }
                    return;
                }
                float fN = mVar7.n();
                float fO = mVar7.o();
                float f6 = z5 ? fO - fN : fO + fN;
                fMin2 = Math.min(fMin2, f6);
                fMax2 = Math.max(fMax2, f6);
            }
            while (i6 < childCount) {
                m mVar10 = this.f6431k.get(getChildAt(i6));
                float fN2 = mVar10.n();
                float fO2 = mVar10.o();
                float f7 = z5 ? fO2 - fN2 : fO2 + fN2;
                mVar10.f6656o = 1.0f / (1.0f - fAbs);
                mVar10.f6655n = fAbs - (((f7 - fMin2) * fAbs) / (fMax2 - fMin2));
                i6++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect b0(e4.e eVar) {
        this.I0.top = eVar.a0();
        this.I0.left = eVar.Z();
        Rect rect = this.I0;
        int iY = eVar.Y();
        Rect rect2 = this.I0;
        rect.right = iY + rect2.left;
        int iZ = eVar.z();
        Rect rect3 = this.I0;
        rect2.bottom = iZ + rect3.top;
        return rect3;
    }

    private static boolean m0(float f6, float f7, float f8) {
        if (f6 > 0.0f) {
            float f9 = f6 / f8;
            return f7 + ((f6 * f9) - (((f8 * f9) * f9) / 2.0f)) > 1.0f;
        }
        float f10 = (-f6) / f8;
        return f7 + ((f6 * f10) + (((f8 * f10) * f10) / 2.0f)) < 0.0f;
    }

    void A(float f6) {
        p pVar = this.f6420a;
        if (pVar == null) {
            return;
        }
        float f7 = this.f6437o;
        float f8 = this.f6435n;
        if (f7 != f8 && this.f6443r) {
            this.f6437o = f8;
        }
        float f9 = this.f6437o;
        if (f9 == f6) {
            return;
        }
        this.f6459z = false;
        this.f6441q = f6;
        this.f6433m = pVar.o() / 1000.0f;
        setProgress(this.f6441q);
        this.f6421b = null;
        this.f6422c = this.f6420a.r();
        this.f6443r = false;
        this.f6432l = getNanoTime();
        this.f6445s = true;
        this.f6435n = f9;
        this.f6437o = f9;
        invalidate();
    }

    void G(boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            m mVar = this.f6431k.get(getChildAt(i6));
            if (mVar != null) {
                mVar.f(z5);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0219  */
    /* JADX WARN: Code duplicated, block: B:180:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[PHI: r3
  0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    void H(boolean z5) {
        boolean z6;
        char c6;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i6;
        int i7;
        int i8;
        int i9;
        View childAt;
        m mVar;
        boolean z7;
        if (this.f6439p == -1) {
            this.f6439p = getNanoTime();
        }
        float f6 = this.f6437o;
        if (f6 > 0.0f && f6 < 1.0f) {
            this.f6425f = -1;
        }
        boolean z8 = false;
        if (this.N || (this.f6445s && (z5 || this.f6441q != f6))) {
            float fSignum = Math.signum(this.f6441q - f6);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.f6421b;
            float f7 = !(interpolator3 instanceof n) ? (((nanoTime2 - this.f6439p) * fSignum) * 1.0E-9f) / this.f6433m : 0.0f;
            float f8 = this.f6437o + f7;
            if (this.f6443r) {
                f8 = this.f6441q;
            }
            if ((fSignum <= 0.0f || f8 < this.f6441q) && (fSignum > 0.0f || f8 > this.f6441q)) {
                z6 = false;
            } else {
                f8 = this.f6441q;
                this.f6445s = false;
                z6 = true;
            }
            this.f6437o = f8;
            this.f6435n = f8;
            this.f6439p = nanoTime2;
            if (interpolator3 == null || z6) {
                this.f6423d = f7;
            } else {
                if (this.f6459z) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.f6432l) * 1.0E-9f);
                    Interpolator interpolator4 = this.f6421b;
                    g4.b bVar = this.A;
                    c6 = interpolator4 == bVar ? bVar.c() ? (char) 2 : (char) 1 : (char) 0;
                    this.f6437o = interpolation2;
                    this.f6439p = nanoTime2;
                    Interpolator interpolator5 = this.f6421b;
                    if (interpolator5 instanceof n) {
                        float fA = ((n) interpolator5).a();
                        this.f6423d = fA;
                        if (Math.abs(fA) * this.f6433m <= 1.0E-5f && c6 == 2) {
                            this.f6445s = false;
                        }
                        if (fA > 0.0f && interpolation2 >= 1.0f) {
                            this.f6437o = 1.0f;
                            this.f6445s = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= 0.0f || interpolation2 > 0.0f) {
                            f8 = interpolation2;
                        } else {
                            this.f6437o = 0.0f;
                            this.f6445s = false;
                            f8 = 0.0f;
                        }
                    } else {
                        f8 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f8);
                    Interpolator interpolator6 = this.f6421b;
                    if (interpolator6 instanceof n) {
                        this.f6423d = ((n) interpolator6).a();
                    } else {
                        this.f6423d = ((interpolator6.getInterpolation(f8 + f7) - interpolation3) * fSignum) / f7;
                    }
                    f8 = interpolation3;
                }
                if (Math.abs(this.f6423d) > 1.0E-5f) {
                    setState(l.MOVING);
                }
                if (c6 != 1) {
                    if ((fSignum <= 0.0f && f8 >= this.f6441q) || (fSignum <= 0.0f && f8 <= this.f6441q)) {
                        f8 = this.f6441q;
                        this.f6445s = false;
                    }
                    if (f8 < 1.0f || f8 <= 0.0f) {
                        this.f6445s = false;
                        setState(l.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.N = false;
                nanoTime = getNanoTime();
                this.f6452v0 = f8;
                interpolator = this.f6422c;
                if (interpolator == null) {
                    interpolation = f8;
                } else {
                    interpolation = interpolator.getInterpolation(f8);
                }
                interpolator2 = this.f6422c;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f6433m) + f8);
                    this.f6423d = interpolation4;
                    this.f6423d = interpolation4 - this.f6422c.getInterpolation(f8);
                }
                for (i6 = 0; i6 < childCount; i6++) {
                    childAt = getChildAt(i6);
                    mVar = this.f6431k.get(childAt);
                    if (mVar != null) {
                        this.N |= mVar.u(childAt, interpolation, nanoTime, this.f6454w0);
                    }
                }
                boolean z9 = (fSignum <= 0.0f && f8 >= this.f6441q) || (fSignum <= 0.0f && f8 <= this.f6441q);
                if (!this.N && !this.f6445s && z9) {
                    setState(l.FINISHED);
                }
                if (this.f6438o0) {
                    requestLayout();
                }
                this.N = (!z9) | this.N;
                if (f8 <= 0.0f && (i9 = this.f6424e) != -1 && this.f6425f != i9) {
                    this.f6425f = i9;
                    this.f6420a.k(i9).g(this);
                    setState(l.FINISHED);
                    z8 = true;
                }
                if (f8 >= 1.0d) {
                    i7 = this.f6425f;
                    i8 = this.f6426g;
                    if (i7 != i8) {
                        this.f6425f = i8;
                        this.f6420a.k(i8).g(this);
                        setState(l.FINISHED);
                        z8 = true;
                    }
                }
                if (!this.N || this.f6445s) {
                    invalidate();
                } else if ((fSignum > 0.0f && f8 == 1.0f) || (fSignum < 0.0f && f8 == 0.0f)) {
                    setState(l.FINISHED);
                }
                if (!this.N && !this.f6445s && ((fSignum > 0.0f && f8 == 1.0f) || (fSignum < 0.0f && f8 == 0.0f))) {
                    V();
                }
            }
            c6 = 0;
            if (Math.abs(this.f6423d) > 1.0E-5f) {
                setState(l.MOVING);
            }
            if (c6 != 1) {
                if (fSignum <= 0.0f) {
                    f8 = this.f6441q;
                    this.f6445s = false;
                } else {
                    f8 = this.f6441q;
                    this.f6445s = false;
                }
                if (f8 < 1.0f) {
                    this.f6445s = false;
                    setState(l.FINISHED);
                } else {
                    this.f6445s = false;
                    setState(l.FINISHED);
                }
            }
            childCount = getChildCount();
            this.N = false;
            nanoTime = getNanoTime();
            this.f6452v0 = f8;
            interpolator = this.f6422c;
            if (interpolator == null) {
                interpolation = f8;
            } else {
                interpolation = interpolator.getInterpolation(f8);
            }
            interpolator2 = this.f6422c;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f6433m) + f8);
                this.f6423d = interpolation5;
                this.f6423d = interpolation5 - this.f6422c.getInterpolation(f8);
            }
            while (i6 < childCount) {
                childAt = getChildAt(i6);
                mVar = this.f6431k.get(childAt);
                if (mVar != null) {
                    this.N |= mVar.u(childAt, interpolation, nanoTime, this.f6454w0);
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.N) {
                setState(l.FINISHED);
            }
            if (this.f6438o0) {
                requestLayout();
            }
            this.N = (!z9) | this.N;
            if (f8 <= 0.0f) {
                this.f6425f = i9;
                this.f6420a.k(i9).g(this);
                setState(l.FINISHED);
                z8 = true;
            }
            if (f8 >= 1.0d) {
                i7 = this.f6425f;
                i8 = this.f6426g;
                if (i7 != i8) {
                    this.f6425f = i8;
                    this.f6420a.k(i8).g(this);
                    setState(l.FINISHED);
                    z8 = true;
                }
            }
            if (this.N) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.N) {
                V();
            }
        }
        float f9 = this.f6437o;
        if (f9 < 1.0f) {
            if (f9 <= 0.0f) {
                int i10 = this.f6425f;
                int i11 = this.f6424e;
                z7 = i10 == i11 ? z8 : true;
                this.f6425f = i11;
            }
            this.M0 |= z8;
            if (z8 && !this.f6456x0) {
                requestLayout();
            }
            this.f6435n = this.f6437o;
        }
        int i12 = this.f6425f;
        int i13 = this.f6426g;
        z7 = i12 == i13 ? z8 : true;
        this.f6425f = i13;
        z8 = z7;
        this.M0 |= z8;
        if (z8) {
            requestLayout();
        }
        this.f6435n = this.f6437o;
    }

    protected void K() {
        int iIntValue;
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if ((this.f6449u != null || ((copyOnWriteArrayList = this.S) != null && !copyOnWriteArrayList.isEmpty())) && this.f6428h0 == -1) {
            this.f6428h0 = this.f6425f;
            if (this.Q0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.Q0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i6 = this.f6425f;
            if (iIntValue != i6 && i6 != -1) {
                this.Q0.add(Integer.valueOf(i6));
            }
        }
        W();
        Runnable runnable = this.f6460z0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.A0;
        if (iArr == null || this.B0 <= 0) {
            return;
        }
        g0(iArr[0]);
        int[] iArr2 = this.A0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.B0--;
    }

    public void L(int i6, boolean z5, float f6) {
        k kVar = this.f6449u;
        if (kVar != null) {
            kVar.d(this, i6, z5, f6);
        }
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.S;
        if (copyOnWriteArrayList != null) {
            Iterator<k> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().d(this, i6, z5, f6);
            }
        }
    }

    void M(int i6, float f6, float f7, float f8, float[] fArr) {
        HashMap<View, m> map = this.f6431k;
        View viewById = getViewById(i6);
        m mVar = map.get(viewById);
        if (mVar != null) {
            mVar.l(f6, f7, f8, fArr);
            float y5 = viewById.getY();
            this.f6451v = f6;
            this.f6453w = y5;
            return;
        }
        if (viewById != null) {
            viewById.getContext().getResources().getResourceName(i6);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(i6);
    }

    public androidx.constraintlayout.widget.c N(int i6) {
        p pVar = this.f6420a;
        if (pVar == null) {
            return null;
        }
        return pVar.k(i6);
    }

    m P(int i6) {
        return this.f6431k.get(findViewById(i6));
    }

    public p.b Q(int i6) {
        return this.f6420a.F(i6);
    }

    public boolean T() {
        return this.f6430j;
    }

    protected h U() {
        return i.a();
    }

    void V() {
        p pVar = this.f6420a;
        if (pVar == null) {
            return;
        }
        if (pVar.g(this, this.f6425f)) {
            requestLayout();
            return;
        }
        int i6 = this.f6425f;
        if (i6 != -1) {
            this.f6420a.f(this, i6);
        }
        if (this.f6420a.a0()) {
            this.f6420a.Y();
        }
    }

    public void X() {
        this.L0.h();
        invalidate();
    }

    public void Y(float f6, float f7) {
        if (!isAttachedToWindow()) {
            if (this.f6458y0 == null) {
                this.f6458y0 = new j();
            }
            this.f6458y0.e(f6);
            this.f6458y0.h(f7);
            return;
        }
        setProgress(f6);
        setState(l.MOVING);
        this.f6423d = f7;
        if (f7 != 0.0f) {
            A(f7 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f6 == 0.0f || f6 == 1.0f) {
                return;
            }
            A(f6 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void Z(int i6, int i7) {
        if (!isAttachedToWindow()) {
            if (this.f6458y0 == null) {
                this.f6458y0 = new j();
            }
            this.f6458y0.f(i6);
            this.f6458y0.d(i7);
            return;
        }
        p pVar = this.f6420a;
        if (pVar != null) {
            this.f6424e = i6;
            this.f6426g = i7;
            pVar.W(i6, i7);
            this.L0.e(this.mLayoutWidget, this.f6420a.k(i6), this.f6420a.k(i7));
            X();
            this.f6437o = 0.0f;
            f0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    public void c0(int i6, float f6, float f7) {
        float f8;
        if (this.f6420a == null || this.f6437o == f6) {
            return;
        }
        this.f6459z = true;
        this.f6432l = getNanoTime();
        this.f6433m = this.f6420a.o() / 1000.0f;
        this.f6441q = f6;
        this.f6445s = true;
        if (i6 == 0 || i6 == 1 || i6 == 2) {
            if (i6 != 1 || i6 == 7) {
                f8 = 0.0f;
            } else {
                if (i6 == 2 || i6 == 6) {
                    f6 = 1.0f;
                }
                f8 = f6;
            }
            if (this.f6420a.j() == 0) {
                this.A.b(this.f6437o, f8, f7, this.f6433m, this.f6420a.t(), this.f6420a.u());
            } else {
                this.A.d(this.f6437o, f8, f7, this.f6420a.A(), this.f6420a.B(), this.f6420a.z(), this.f6420a.C(), this.f6420a.y());
            }
            int i7 = this.f6425f;
            this.f6441q = f8;
            this.f6425f = i7;
            this.f6421b = this.A;
        } else if (i6 == 4) {
            this.B.b(f7, this.f6437o, this.f6420a.t());
            this.f6421b = this.B;
        } else if (i6 != 5) {
            if (i6 == 6 || i6 == 7) {
                if (i6 != 1) {
                    f8 = 0.0f;
                } else {
                    f8 = 0.0f;
                }
                if (this.f6420a.j() == 0) {
                    this.A.b(this.f6437o, f8, f7, this.f6433m, this.f6420a.t(), this.f6420a.u());
                } else {
                    this.A.d(this.f6437o, f8, f7, this.f6420a.A(), this.f6420a.B(), this.f6420a.z(), this.f6420a.C(), this.f6420a.y());
                }
                int i8 = this.f6425f;
                this.f6441q = f8;
                this.f6425f = i8;
                this.f6421b = this.A;
            }
        } else if (m0(f7, this.f6437o, this.f6420a.t())) {
            this.B.b(f7, this.f6437o, this.f6420a.t());
            this.f6421b = this.B;
        } else {
            this.A.b(this.f6437o, f6, f7, this.f6433m, this.f6420a.t(), this.f6420a.u());
            this.f6423d = 0.0f;
            int i9 = this.f6425f;
            this.f6441q = f6;
            this.f6425f = i9;
            this.f6421b = this.A;
        }
        this.f6443r = false;
        this.f6432l = getNanoTime();
        invalidate();
    }

    public void d0() {
        A(1.0f);
        this.f6460z0 = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        t tVar;
        ArrayList<MotionHelper> arrayList = this.R;
        if (arrayList != null) {
            Iterator<MotionHelper> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().D(canvas);
            }
        }
        H(false);
        p pVar = this.f6420a;
        if (pVar != null && (tVar = pVar.f6707s) != null) {
            tVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.f6420a == null) {
            return;
        }
        if ((this.f6455x & 1) == 1 && !isInEditMode()) {
            this.T++;
            long nanoTime = getNanoTime();
            long j6 = this.V;
            if (j6 != -1) {
                long j7 = nanoTime - j6;
                if (j7 > 200000000) {
                    this.W = ((int) ((this.T / (j7 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.T = 0;
                    this.V = nanoTime;
                }
            } else {
                this.V = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.W + " fps " + androidx.constraintlayout.motion.widget.a.e(this, this.f6424e) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(androidx.constraintlayout.motion.widget.a.e(this, this.f6426g));
            sb.append(" (progress: ");
            sb.append(progress);
            sb.append(" ) state=");
            int i6 = this.f6425f;
            sb.append(i6 == -1 ? "undefined" : androidx.constraintlayout.motion.widget.a.e(this, i6));
            String string = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f6455x > 1) {
            if (this.f6457y == null) {
                this.f6457y = new f();
            }
            this.f6457y.a(canvas, this.f6431k, this.f6420a.o(), this.f6455x);
        }
        ArrayList<MotionHelper> arrayList2 = this.R;
        if (arrayList2 != null) {
            Iterator<MotionHelper> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().C(canvas);
            }
        }
    }

    public void e0(Runnable runnable) {
        A(1.0f);
        this.f6460z0 = runnable;
    }

    public void f0() {
        A(0.0f);
    }

    public void g0(int i6) {
        if (isAttachedToWindow()) {
            h0(i6, -1, -1);
            return;
        }
        if (this.f6458y0 == null) {
            this.f6458y0 = new j();
        }
        this.f6458y0.d(i6);
    }

    public int[] getConstraintSetIds() {
        p pVar = this.f6420a;
        if (pVar == null) {
            return null;
        }
        return pVar.m();
    }

    public int getCurrentState() {
        return this.f6425f;
    }

    public ArrayList<p.b> getDefinedTransitions() {
        p pVar = this.f6420a;
        if (pVar == null) {
            return null;
        }
        return pVar.n();
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.C == null) {
            this.C = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.C;
    }

    public int getEndState() {
        return this.f6426g;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f6437o;
    }

    public p getScene() {
        return this.f6420a;
    }

    public int getStartState() {
        return this.f6424e;
    }

    public float getTargetPosition() {
        return this.f6441q;
    }

    public Bundle getTransitionState() {
        if (this.f6458y0 == null) {
            this.f6458y0 = new j();
        }
        this.f6458y0.c();
        return this.f6458y0.b();
    }

    public long getTransitionTimeMs() {
        p pVar = this.f6420a;
        if (pVar != null) {
            this.f6433m = pVar.o() / 1000.0f;
        }
        return (long) (this.f6433m * 1000.0f);
    }

    public float getVelocity() {
        return this.f6423d;
    }

    public void h0(int i6, int i7, int i8) {
        i0(i6, i7, i8, -1);
    }

    public void i0(int i6, int i7, int i8, int i9) {
        androidx.constraintlayout.widget.h hVar;
        int iA;
        p pVar = this.f6420a;
        if (pVar != null && (hVar = pVar.f6690b) != null && (iA = hVar.a(this.f6425f, i6, i7, i8)) != -1) {
            i6 = iA;
        }
        int i10 = this.f6425f;
        if (i10 == i6) {
            return;
        }
        if (this.f6424e == i6) {
            A(0.0f);
            if (i9 > 0) {
                this.f6433m = i9 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f6426g == i6) {
            A(1.0f);
            if (i9 > 0) {
                this.f6433m = i9 / 1000.0f;
                return;
            }
            return;
        }
        this.f6426g = i6;
        if (i10 != -1) {
            Z(i10, i6);
            A(1.0f);
            this.f6437o = 0.0f;
            d0();
            if (i9 > 0) {
                this.f6433m = i9 / 1000.0f;
                return;
            }
            return;
        }
        this.f6459z = false;
        this.f6441q = 1.0f;
        this.f6435n = 0.0f;
        this.f6437o = 0.0f;
        this.f6439p = getNanoTime();
        this.f6432l = getNanoTime();
        this.f6443r = false;
        this.f6421b = null;
        if (i9 == -1) {
            this.f6433m = this.f6420a.o() / 1000.0f;
        }
        this.f6424e = -1;
        this.f6420a.W(-1, this.f6426g);
        SparseArray sparseArray = new SparseArray();
        if (i9 == 0) {
            this.f6433m = this.f6420a.o() / 1000.0f;
        } else if (i9 > 0) {
            this.f6433m = i9 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f6431k.clear();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            this.f6431k.put(childAt, new m(childAt));
            sparseArray.put(childAt.getId(), this.f6431k.get(childAt));
        }
        this.f6445s = true;
        this.L0.e(this.mLayoutWidget, null, this.f6420a.k(i6));
        X();
        this.L0.a();
        F();
        int width = getWidth();
        int height = getHeight();
        if (this.R != null) {
            for (int i12 = 0; i12 < childCount; i12++) {
                m mVar = this.f6431k.get(getChildAt(i12));
                if (mVar != null) {
                    this.f6420a.s(mVar);
                }
            }
            Iterator<MotionHelper> it = this.R.iterator();
            while (it.hasNext()) {
                it.next().E(this, this.f6431k);
            }
            for (int i13 = 0; i13 < childCount; i13++) {
                m mVar2 = this.f6431k.get(getChildAt(i13));
                if (mVar2 != null) {
                    mVar2.F(width, height, this.f6433m, getNanoTime());
                }
            }
        } else {
            for (int i14 = 0; i14 < childCount; i14++) {
                m mVar3 = this.f6431k.get(getChildAt(i14));
                if (mVar3 != null) {
                    this.f6420a.s(mVar3);
                    mVar3.F(width, height, this.f6433m, getNanoTime());
                }
            }
        }
        float fD = this.f6420a.D();
        if (fD != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i15 = 0; i15 < childCount; i15++) {
                m mVar4 = this.f6431k.get(getChildAt(i15));
                float fO = mVar4.o() + mVar4.n();
                fMin = Math.min(fMin, fO);
                fMax = Math.max(fMax, fO);
            }
            for (int i16 = 0; i16 < childCount; i16++) {
                m mVar5 = this.f6431k.get(getChildAt(i16));
                float fN = mVar5.n();
                float fO2 = mVar5.o();
                mVar5.f6656o = 1.0f / (1.0f - fD);
                mVar5.f6655n = fD - ((((fN + fO2) - fMin) * fD) / (fMax - fMin));
            }
        }
        this.f6435n = 0.0f;
        this.f6437o = 0.0f;
        this.f6445s = true;
        invalidate();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public void j0() {
        this.L0.e(this.mLayoutWidget, this.f6420a.k(this.f6424e), this.f6420a.k(this.f6426g));
        X();
    }

    public void k0(int i6, androidx.constraintlayout.widget.c cVar) {
        p pVar = this.f6420a;
        if (pVar != null) {
            pVar.T(i6, cVar);
        }
        j0();
        if (this.f6425f == i6) {
            cVar.i(this);
        }
    }

    public void l0(int i6, View... viewArr) {
        p pVar = this.f6420a;
        if (pVar != null) {
            pVar.b0(i6, viewArr);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i6) {
        p.b bVar;
        if (i6 == 0) {
            this.f6420a = null;
            return;
        }
        try {
            p pVar = new p(getContext(), this, i6);
            this.f6420a = pVar;
            if (this.f6425f == -1) {
                this.f6425f = pVar.E();
                this.f6424e = this.f6420a.E();
                this.f6426g = this.f6420a.p();
            }
            if (!isAttachedToWindow()) {
                this.f6420a = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.H0 = display == null ? 0 : display.getRotation();
                p pVar2 = this.f6420a;
                if (pVar2 != null) {
                    androidx.constraintlayout.widget.c cVarK = pVar2.k(this.f6425f);
                    this.f6420a.S(this);
                    ArrayList<MotionHelper> arrayList = this.R;
                    if (arrayList != null) {
                        Iterator<MotionHelper> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().B(this);
                        }
                    }
                    if (cVarK != null) {
                        cVarK.i(this);
                    }
                    this.f6424e = this.f6425f;
                }
                V();
                j jVar = this.f6458y0;
                if (jVar != null) {
                    if (this.J0) {
                        post(new a());
                        return;
                    } else {
                        jVar.a();
                        return;
                    }
                }
                p pVar3 = this.f6420a;
                if (pVar3 == null || (bVar = pVar3.f6691c) == null || bVar.x() != 4) {
                    return;
                }
                d0();
                setState(l.SETUP);
                setState(l.MOVING);
            } catch (Exception e6) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e6);
            }
        } catch (Exception e7) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        p.b bVar;
        int i6;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.H0 = display.getRotation();
        }
        p pVar = this.f6420a;
        if (pVar != null && (i6 = this.f6425f) != -1) {
            androidx.constraintlayout.widget.c cVarK = pVar.k(i6);
            this.f6420a.S(this);
            ArrayList<MotionHelper> arrayList = this.R;
            if (arrayList != null) {
                Iterator<MotionHelper> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().B(this);
                }
            }
            if (cVarK != null) {
                cVarK.i(this);
            }
            this.f6424e = this.f6425f;
        }
        V();
        j jVar = this.f6458y0;
        if (jVar != null) {
            if (this.J0) {
                post(new c());
                return;
            } else {
                jVar.a();
                return;
            }
        }
        p pVar2 = this.f6420a;
        if (pVar2 == null || (bVar = pVar2.f6691c) == null || bVar.x() != 4) {
            return;
        }
        d0();
        setState(l.SETUP);
        setState(l.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        q qVarB;
        int iQ;
        RectF rectFP;
        p pVar = this.f6420a;
        if (pVar != null && this.f6430j) {
            t tVar = pVar.f6707s;
            if (tVar != null) {
                tVar.g(motionEvent);
            }
            p.b bVar = this.f6420a.f6691c;
            if (bVar != null && bVar.C() && (qVarB = bVar.B()) != null && ((motionEvent.getAction() != 0 || (rectFP = qVarB.p(this, new RectF())) == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) && (iQ = qVarB.q()) != -1)) {
                View view = this.O0;
                if (view == null || view.getId() != iQ) {
                    this.O0 = findViewById(iQ);
                }
                View view2 = this.O0;
                if (view2 != null) {
                    this.N0.set(view2.getLeft(), this.O0.getTop(), this.O0.getRight(), this.O0.getBottom());
                    if (this.N0.contains(motionEvent.getX(), motionEvent.getY()) && !R(this.O0.getLeft(), this.O0.getTop(), this.O0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.f6456x0 = true;
        try {
            if (this.f6420a == null) {
                super.onLayout(z5, i6, i7, i8, i9);
                return;
            }
            int i10 = i8 - i6;
            int i11 = i9 - i7;
            if (this.G != i10 || this.H != i11) {
                X();
                H(true);
            }
            this.G = i10;
            this.H = i11;
            this.E = i10;
            this.F = i11;
        } finally {
            this.f6456x0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f6420a == null) {
            super.onMeasure(i6, i7);
            return;
        }
        boolean z5 = false;
        boolean z6 = (this.f6427h == i6 && this.f6429i == i7) ? false : true;
        if (this.M0) {
            this.M0 = false;
            V();
            W();
            z6 = true;
        }
        if (this.mDirtyHierarchy) {
            z6 = true;
        }
        this.f6427h = i6;
        this.f6429i = i7;
        int iE = this.f6420a.E();
        int iP = this.f6420a.p();
        if ((z6 || this.L0.f(iE, iP)) && this.f6424e != -1) {
            super.onMeasure(i6, i7);
            this.L0.e(this.mLayoutWidget, this.f6420a.k(iE), this.f6420a.k(iP));
            this.L0.h();
            this.L0.i(iE, iP);
        } else {
            if (z6) {
                super.onMeasure(i6, i7);
            }
            z5 = true;
        }
        if (this.f6438o0 || z5) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iY = this.mLayoutWidget.Y() + getPaddingLeft() + getPaddingRight();
            int iZ = this.mLayoutWidget.z() + paddingTop;
            int i8 = this.f6448t0;
            if (i8 == Integer.MIN_VALUE || i8 == 0) {
                int i9 = this.f6440p0;
                iY = (int) (i9 + (this.f6452v0 * (this.f6444r0 - i9)));
                requestLayout();
            }
            int i10 = this.f6450u0;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                int i11 = this.f6442q0;
                iZ = (int) (i11 + (this.f6452v0 * (this.f6446s0 - i11)));
                requestLayout();
            }
            setMeasuredDimension(iY, iZ);
        }
        I();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // androidx.core.view.a0
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        p.b bVar;
        q qVarB;
        int iQ;
        p pVar = this.f6420a;
        if (pVar == null || (bVar = pVar.f6691c) == null || !bVar.C()) {
            return;
        }
        int i9 = -1;
        if (!bVar.C() || (qVarB = bVar.B()) == null || (iQ = qVarB.q()) == -1 || view.getId() == iQ) {
            if (pVar.v()) {
                q qVarB2 = bVar.B();
                if (qVarB2 != null && (qVarB2.e() & 4) != 0) {
                    i9 = i7;
                }
                float f6 = this.f6435n;
                if ((f6 == 1.0f || f6 == 0.0f) && view.canScrollVertically(i9)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float fW = pVar.w(i6, i7);
                float f7 = this.f6437o;
                if ((f7 <= 0.0f && fW < 0.0f) || (f7 >= 1.0f && fW > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new b(this, view));
                    return;
                }
            }
            float f8 = this.f6435n;
            long nanoTime = getNanoTime();
            float f9 = i6;
            this.J = f9;
            float f10 = i7;
            this.K = f10;
            this.M = (float) ((nanoTime - this.L) * 1.0E-9d);
            this.L = nanoTime;
            pVar.O(f9, f10);
            if (f8 != this.f6435n) {
                iArr[0] = i6;
                iArr[1] = i7;
            }
            H(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.I = true;
        }
    }

    @Override // androidx.core.view.a0
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
    }

    @Override // androidx.core.view.a0
    public void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        this.L = getNanoTime();
        this.M = 0.0f;
        this.J = 0.0f;
        this.K = 0.0f;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        p pVar = this.f6420a;
        if (pVar != null) {
            pVar.V(isRtl());
        }
    }

    @Override // androidx.core.view.a0
    public boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        p.b bVar;
        p pVar = this.f6420a;
        return (pVar == null || (bVar = pVar.f6691c) == null || bVar.B() == null || (this.f6420a.f6691c.B().e() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.a0
    public void onStopNestedScroll(View view, int i6) {
        p pVar = this.f6420a;
        if (pVar != null) {
            float f6 = this.M;
            if (f6 == 0.0f) {
                return;
            }
            pVar.P(this.J / f6, this.K / f6);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p pVar = this.f6420a;
        if (pVar == null || !this.f6430j || !pVar.a0()) {
            return super.onTouchEvent(motionEvent);
        }
        p.b bVar = this.f6420a.f6691c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f6420a.Q(motionEvent, getCurrentState(), this);
        if (this.f6420a.f6691c.D(4)) {
            return this.f6420a.f6691c.B().r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.S == null) {
                this.S = new CopyOnWriteArrayList<>();
            }
            this.S.add(motionHelper);
            if (motionHelper.A()) {
                if (this.O == null) {
                    this.O = new ArrayList<>();
                }
                this.O.add(motionHelper);
            }
            if (motionHelper.z()) {
                if (this.Q == null) {
                    this.Q = new ArrayList<>();
                }
                this.Q.add(motionHelper);
            }
            if (motionHelper.y()) {
                if (this.R == null) {
                    this.R = new ArrayList<>();
                }
                this.R.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.O;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.Q;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void parseLayoutDescription(int i6) {
        this.mConstraintLayoutSpec = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        p pVar;
        p.b bVar;
        if (!this.f6438o0 && this.f6425f == -1 && (pVar = this.f6420a) != null && (bVar = pVar.f6691c) != null) {
            int iZ = bVar.z();
            if (iZ == 0) {
                return;
            }
            if (iZ == 2) {
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    this.f6431k.get(getChildAt(i6)).w();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i6) {
        this.f6455x = i6;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z5) {
        this.J0 = z5;
    }

    public void setInteractionEnabled(boolean z5) {
        this.f6430j = z5;
    }

    public void setInterpolatedProgress(float f6) {
        if (this.f6420a != null) {
            setState(l.MOVING);
            Interpolator interpolatorR = this.f6420a.r();
            if (interpolatorR != null) {
                setProgress(interpolatorR.getInterpolation(f6));
                return;
            }
        }
        setProgress(f6);
    }

    public void setOnHide(float f6) {
        ArrayList<MotionHelper> arrayList = this.Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.Q.get(i6).setProgress(f6);
            }
        }
    }

    public void setOnShow(float f6) {
        ArrayList<MotionHelper> arrayList = this.O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.O.get(i6).setProgress(f6);
            }
        }
    }

    public void setProgress(float f6) {
        if (f6 >= 0.0f) {
            int i6 = (f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.f6458y0 == null) {
                this.f6458y0 = new j();
            }
            this.f6458y0.e(f6);
            return;
        }
        if (f6 <= 0.0f) {
            if (this.f6437o == 1.0f && this.f6425f == this.f6426g) {
                setState(l.MOVING);
            }
            this.f6425f = this.f6424e;
            if (this.f6437o == 0.0f) {
                setState(l.FINISHED);
            }
        } else if (f6 >= 1.0f) {
            if (this.f6437o == 0.0f && this.f6425f == this.f6424e) {
                setState(l.MOVING);
            }
            this.f6425f = this.f6426g;
            if (this.f6437o == 1.0f) {
                setState(l.FINISHED);
            }
        } else {
            this.f6425f = -1;
            setState(l.MOVING);
        }
        if (this.f6420a == null) {
            return;
        }
        this.f6443r = true;
        this.f6441q = f6;
        this.f6435n = f6;
        this.f6439p = -1L;
        this.f6432l = -1L;
        this.f6421b = null;
        this.f6445s = true;
        invalidate();
    }

    public void setScene(p pVar) {
        this.f6420a = pVar;
        pVar.V(isRtl());
        X();
    }

    void setStartState(int i6) {
        if (isAttachedToWindow()) {
            this.f6425f = i6;
            return;
        }
        if (this.f6458y0 == null) {
            this.f6458y0 = new j();
        }
        this.f6458y0.f(i6);
        this.f6458y0.d(i6);
    }

    void setState(l lVar) {
        l lVar2 = l.FINISHED;
        if (lVar == lVar2 && this.f6425f == -1) {
            return;
        }
        l lVar3 = this.K0;
        this.K0 = lVar;
        l lVar4 = l.MOVING;
        if (lVar3 == lVar4 && lVar == lVar4) {
            J();
        }
        int i6 = d.f6464a[lVar3.ordinal()];
        if (i6 != 1 && i6 != 2) {
            if (i6 == 3 && lVar == lVar2) {
                K();
                return;
            }
            return;
        }
        if (lVar == lVar4) {
            J();
        }
        if (lVar == lVar2) {
            K();
        }
    }

    public void setTransition(int i6) {
        float f6;
        if (this.f6420a != null) {
            p.b bVarQ = Q(i6);
            this.f6424e = bVarQ.A();
            this.f6426g = bVarQ.y();
            if (!isAttachedToWindow()) {
                if (this.f6458y0 == null) {
                    this.f6458y0 = new j();
                }
                this.f6458y0.f(this.f6424e);
                this.f6458y0.d(this.f6426g);
                return;
            }
            int i7 = this.f6425f;
            if (i7 == this.f6424e) {
                f6 = 0.0f;
            } else {
                f6 = i7 == this.f6426g ? 1.0f : Float.NaN;
            }
            this.f6420a.X(bVarQ);
            this.L0.e(this.mLayoutWidget, this.f6420a.k(this.f6424e), this.f6420a.k(this.f6426g));
            X();
            if (this.f6437o != f6) {
                if (f6 == 0.0f) {
                    G(true);
                    this.f6420a.k(this.f6424e).i(this);
                } else if (f6 == 1.0f) {
                    G(false);
                    this.f6420a.k(this.f6426g).i(this);
                }
            }
            this.f6437o = Float.isNaN(f6) ? 0.0f : f6;
            if (!Float.isNaN(f6)) {
                setProgress(f6);
            } else {
                androidx.constraintlayout.motion.widget.a.b();
                f0();
            }
        }
    }

    public void setTransitionDuration(int i6) {
        p pVar = this.f6420a;
        if (pVar == null) {
            return;
        }
        pVar.U(i6);
    }

    public void setTransitionListener(k kVar) {
        this.f6449u = kVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f6458y0 == null) {
            this.f6458y0 = new j();
        }
        this.f6458y0.g(bundle);
        if (isAttachedToWindow()) {
            this.f6458y0.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.c(context, this.f6424e) + "->" + androidx.constraintlayout.motion.widget.a.c(context, this.f6426g) + " (pos:" + this.f6437o + " Dpos/Dt:" + this.f6423d;
    }

    @Override // androidx.core.view.b0
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (this.I || i6 != 0 || i7 != 0) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
        }
        this.I = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i6, int i7, int i8) {
        setState(l.SETUP);
        this.f6425f = i6;
        this.f6424e = -1;
        this.f6426g = -1;
        androidx.constraintlayout.widget.b bVar = this.mConstraintLayoutSpec;
        if (bVar != null) {
            bVar.d(i6, i7, i8);
            return;
        }
        p pVar = this.f6420a;
        if (pVar != null) {
            pVar.k(i6).i(this);
        }
    }

    protected void setTransition(p.b bVar) {
        this.f6420a.X(bVar);
        setState(l.SETUP);
        if (this.f6425f == this.f6420a.p()) {
            this.f6437o = 1.0f;
            this.f6435n = 1.0f;
            this.f6441q = 1.0f;
        } else {
            this.f6437o = 0.0f;
            this.f6435n = 0.0f;
            this.f6441q = 0.0f;
        }
        this.f6439p = bVar.D(1) ? -1L : getNanoTime();
        int iE = this.f6420a.E();
        int iP = this.f6420a.p();
        if (iE == this.f6424e && iP == this.f6426g) {
            return;
        }
        this.f6424e = iE;
        this.f6426g = iP;
        this.f6420a.W(iE, iP);
        this.L0.e(this.mLayoutWidget, this.f6420a.k(this.f6424e), this.f6420a.k(this.f6426g));
        this.L0.i(this.f6424e, this.f6426g);
        this.L0.h();
        X();
    }
}
