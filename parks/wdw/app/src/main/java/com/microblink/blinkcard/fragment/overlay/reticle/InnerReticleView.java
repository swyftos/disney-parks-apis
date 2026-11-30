package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import wg0.e;

/* JADX INFO: loaded from: classes3.dex */
public class InnerReticleView extends View {
    private final Handler a;
    private Runnable b;
    private boolean c;
    com.microblink.blinkcard.fragment.overlay.reticle.a d;
    private Paint e;
    private Float f;
    private RectF g;

    public class a extends pg0.a {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InnerReticleView.this.d.e();
            InnerReticleView.this.d();
        }
    }

    public InnerReticleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (this.d.i() || !this.c) {
            return;
        }
        Runnable runnable = this.b;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: pg0.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        };
        this.b = runnable2;
        this.a.postDelayed(runnable2, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.a.post(new Runnable() { // from class: pg0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (this.d.i() || !this.c) {
            return;
        }
        this.d.h();
    }

    @Override // android.view.View
    @SuppressLint({"CanvasSize"})
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.g == null) {
            this.g = new RectF((canvas.getWidth() / 2.0f) - this.f.floatValue(), (canvas.getHeight() / 2.0f) - this.f.floatValue(), this.f.floatValue() + (canvas.getWidth() / 2.0f), this.f.floatValue() + (canvas.getHeight() / 2.0f));
        }
        float fC = this.d.c();
        float f = this.d.f() * 180.0f;
        float f2 = fC * 45.0f;
        canvas.drawArc(this.g, (67.5f * fC) + f, f2, false, this.e);
        canvas.drawArc(this.g, (157.5f * fC) + f, f2, false, this.e);
        canvas.drawArc(this.g, (247.5f * fC) + f, f2, false, this.e);
        canvas.drawArc(this.g, (fC * 337.5f) + f, f2, false, this.e);
    }

    public void g() {
        this.g = null;
    }

    public void setAnimationEnabled(boolean z) {
        this.c = z;
        if (z && !this.d.i()) {
            d();
        } else {
            if (this.c) {
                return;
            }
            this.d.j();
        }
    }

    public void setup(int i) {
        Paint paint = new Paint();
        this.e = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.e.setColor(i);
        this.e.setAlpha(127);
        this.e.setStrokeWidth(7.0f);
        this.e.setAntiAlias(true);
        this.f = Float.valueOf(getContext().getResources().getDimension(e.mb_inner_reticle_margin));
        com.microblink.blinkcard.fragment.overlay.reticle.a aVar = new com.microblink.blinkcard.fragment.overlay.reticle.a(this);
        this.d = aVar;
        aVar.g(new a());
    }

    public InnerReticleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Handler(Looper.getMainLooper());
        this.c = true;
        this.g = null;
    }
}
