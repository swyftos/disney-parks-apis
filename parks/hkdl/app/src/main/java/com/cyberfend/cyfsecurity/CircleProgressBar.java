package com.cyberfend.cyfsecurity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import hq0.f0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class CircleProgressBar extends View {
    private float a;
    private float b;
    private int c;
    private int d;
    private RectF e;
    private Paint f;
    private Paint g;
    private int h;
    private Handler i;

    /* JADX INFO: Incorrect field signature: Lint; */
    private Runnable j;

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 20.0f;
        this.b = BitmapDescriptorFactory.HUE_RED;
        this.c = 100;
        this.d = 270;
        this.h = 0;
        this.i = new Handler();
        this.j = new e(this);
        a(context);
    }

    private void a(Context context) {
        try {
            this.e = new RectF();
            Paint paint = new Paint(1);
            this.f = paint;
            paint.setColor(context.getResources().getColor(gk.a.b));
            Paint paint2 = this.f;
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            Paint paint3 = new Paint(1);
            this.g = paint3;
            paint3.setColor(androidx.core.content.a.getColor(context, gk.a.c));
            this.g.setStyle(style);
            this.i.postDelayed(this.j, 100L);
        } catch (Exception e) {
            f0.b(e);
        }
    }

    static /* synthetic */ int c(CircleProgressBar circleProgressBar) {
        int i = circleProgressBar.h;
        circleProgressBar.h = i + 1;
        return i;
    }

    static /* synthetic */ float d(CircleProgressBar circleProgressBar) {
        float f = circleProgressBar.b;
        circleProgressBar.b = 1.0f + f;
        return f;
    }

    public void g() {
        try {
            Handler handler = this.i;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            canvas.drawOval(this.e, this.f);
            canvas.drawArc(this.e, this.d, (this.b * 360.0f) / this.c, true, this.g);
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        try {
            int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
            setMeasuredDimension(iMin, iMin);
            RectF rectF = this.e;
            float f = this.a;
            float f2 = iMin;
            rectF.set((f / 2.0f) + BitmapDescriptorFactory.HUE_RED, (f / 2.0f) + BitmapDescriptorFactory.HUE_RED, f2 - (f / 2.0f), f2 - (f / 2.0f));
        } catch (Exception e) {
            f0.b(e);
        }
    }

    public synchronized void setProgress(float f) {
        try {
            try {
                this.b = f * this.c;
                this.h = 0;
                Handler handler = this.i;
                if (handler != null) {
                    handler.postDelayed(this.j, 100L);
                }
                postInvalidate();
            } catch (Exception e) {
                f0.b(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setProgressBarColor(int i) {
        try {
            this.g.setColor(i);
            this.f.setColor(Color.argb(Math.round(Color.alpha(i) * 0.25f), Color.red(i), Color.green(i), Color.blue(i)));
        } catch (Exception e) {
            f0.b(e);
        }
    }
}
