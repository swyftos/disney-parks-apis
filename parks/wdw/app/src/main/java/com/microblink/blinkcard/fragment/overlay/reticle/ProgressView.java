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
public class ProgressView extends View {
    private final Handler a;
    private Runnable b;
    private boolean c;
    b d;
    private Paint e;
    private int f;
    private Float g;
    private RectF h;

    public class a extends pg0.a {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ProgressView.this.d.h();
            ProgressView.this.d();
        }
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (this.d.e() || !this.c) {
            return;
        }
        Runnable runnable = this.b;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: pg0.i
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
        this.a.post(new Runnable() { // from class: pg0.h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (this.d.e() || !this.c) {
            return;
        }
        this.d.j();
    }

    @Override // android.view.View
    @SuppressLint({"CanvasSize"})
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.h == null) {
            this.h = new RectF((canvas.getWidth() / 2.0f) - this.g.floatValue(), (canvas.getHeight() / 2.0f) - this.g.floatValue(), this.g.floatValue() + (canvas.getWidth() / 2.0f), this.g.floatValue() + (canvas.getHeight() / 2.0f));
        }
        float f = this.d.f();
        float fI = this.d.i();
        this.e.setAlpha(this.f);
        canvas.drawArc(this.h, 0.0f, fI * 360.0f, false, this.e);
        this.e.setAlpha(this.d.c() * 255);
        canvas.drawArc(this.h, f * 360.0f, 45.0f, false, this.e);
    }

    public void g() {
        this.h = null;
    }

    public void setAnimationEnabled(boolean z) {
        this.c = z;
        if (z && !this.d.e()) {
            d();
        } else {
            if (this.c) {
                return;
            }
            this.d.k();
        }
    }

    public void setup(int i) {
        Paint paint = new Paint();
        this.e = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.e.setColor(i);
        this.e.setAlpha(127);
        this.e.setStrokeWidth(6.0f);
        this.e.setAntiAlias(true);
        this.g = Float.valueOf(getContext().getResources().getDimension(e.mb_inner_reticle_margin));
        this.f = this.e.getAlpha();
        b bVar = new b(this);
        this.d = bVar;
        bVar.g(new a());
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Handler(Looper.getMainLooper());
        this.c = true;
        this.h = null;
    }
}
