package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f31650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f31652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f31653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f31655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<c> f31656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f31657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f31658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f31659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f31660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f31661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f31662m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f31663n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f31664o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f31665p;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void b(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }

    private void c(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f10 = width;
        float fCos = (this.f31665p * ((float) Math.cos(this.f31664o))) + f10;
        float f11 = height;
        float fSin = (this.f31665p * ((float) Math.sin(this.f31664o))) + f11;
        this.f31659j.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f31657h, this.f31659j);
        double dSin = Math.sin(this.f31664o);
        double dCos = Math.cos(this.f31664o);
        double d10 = this.f31665p - this.f31657h;
        this.f31659j.setStrokeWidth(this.f31661l);
        canvas.drawLine(f10, f11, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f31659j);
        canvas.drawCircle(f10, f11, this.f31658i, this.f31659j);
    }

    private int e(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private Pair<Float, Float> h(float f10) {
        float f11 = f();
        if (Math.abs(f11 - f10) > 180.0f) {
            if (f11 > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (f11 < 180.0f && f10 > 180.0f) {
                f11 += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(f11), Float.valueOf(f10));
    }

    private boolean i(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fE = e(f10, f11);
        boolean z13 = false;
        boolean z14 = f() != fE;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f31651b) {
            z13 = true;
        }
        l(fE, z13);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f31662m = f11;
        this.f31664o = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        float width = (getWidth() / 2) + (this.f31665p * ((float) Math.cos(this.f31664o)));
        float fSin = height + (this.f31665p * ((float) Math.sin(this.f31664o)));
        RectF rectF = this.f31660k;
        int i10 = this.f31657h;
        rectF.set(width - i10, fSin - i10, width + i10, fSin + i10);
        Iterator<c> it = this.f31656g.iterator();
        while (it.hasNext()) {
            it.next().b(f11, z10);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f31656g.add(cVar);
    }

    public RectF d() {
        return this.f31660k;
    }

    public float f() {
        return this.f31662m;
    }

    public int g() {
        return this.f31657h;
    }

    public void j(int i10) {
        this.f31665p = i10;
        invalidate();
    }

    public void k(float f10) {
        l(f10, false);
    }

    public void l(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f31650a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            m(f10, false);
            return;
        }
        Pair<Float, Float> pairH = h(f10);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pairH.first).floatValue(), ((Float) pairH.second).floatValue());
        this.f31650a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f31650a.addUpdateListener(new a());
        this.f31650a.addListener(new b());
        this.f31650a.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        k(f());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f31652c = x10;
            this.f31653d = y10;
            this.f31654e = true;
            this.f31663n = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f31652c);
            int i11 = (int) (y10 - this.f31653d);
            this.f31654e = (i10 * i10) + (i11 * i11) > this.f31655f;
            z11 = this.f31663n;
            z12 = actionMasked == 1;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f31663n = i(x10, y10, z11, z10, z12) | this.f31663n;
        return true;
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f31656g = new ArrayList();
        Paint paint = new Paint();
        this.f31659j = paint;
        this.f31660k = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i10, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.f31665p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f31657h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f31661l = resources.getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.f31658i = resources.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        k(0.0f);
        this.f31655f = ViewConfiguration.get(context).getScaledTouchSlop();
        Q.v0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
