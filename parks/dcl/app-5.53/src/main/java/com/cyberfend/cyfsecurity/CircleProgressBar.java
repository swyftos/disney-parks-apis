package com.cyberfend.cyfsecurity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CircleProgressBar extends View {
    public static char[] Ain;
    private int AxrfTH;
    private Handler FLcFMm;
    private Paint FaINiS;
    private float FnBzpg;
    private float UBlKVF;
    private int VDPAjq;
    private float eCNGci;
    private RectF hNUjLD;
    private int hPvszq;
    private Paint wAqcHk;
    private Runnable wNhmVx;
    private int wmAvCG;

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.eCNGci = 20.0f;
        this.FnBzpg = 20.0f;
        this.UBlKVF = 0.0f;
        this.AxrfTH = 100;
        this.wmAvCG = 0;
        this.VDPAjq = 270;
        this.hPvszq = 0;
        this.FLcFMm = new Handler();
        this.wNhmVx = new Runnable() { // from class: com.cyberfend.cyfsecurity.CircleProgressBar.1
            @Override // java.lang.Runnable
            public void run() {
                if (CircleProgressBar.this.hPvszq < 9) {
                    CircleProgressBar.access$008(CircleProgressBar.this);
                    CircleProgressBar.access$108(CircleProgressBar.this);
                    CircleProgressBar.this.postInvalidate();
                    CircleProgressBar.this.FLcFMm.postDelayed(CircleProgressBar.this.wNhmVx, 100L);
                }
            }
        };
        hNWRkd(context);
    }

    static /* synthetic */ int access$008(CircleProgressBar circleProgressBar) {
        int i = circleProgressBar.hPvszq;
        circleProgressBar.hPvszq = i + 1;
        return i;
    }

    static /* synthetic */ float access$108(CircleProgressBar circleProgressBar) {
        float f = circleProgressBar.UBlKVF;
        circleProgressBar.UBlKVF = 1.0f + f;
        return f;
    }

    private void hNWRkd(Context context) {
        this.hNUjLD = new RectF();
        Paint paint = new Paint(1);
        this.FaINiS = paint;
        paint.setColor(context.getResources().getColor(R$color.akamaiCCAcolorProgressBackground));
        Paint paint2 = this.FaINiS;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.wAqcHk = paint3;
        paint3.setColor(context.getResources().getColor(R$color.akamaiCCAcolorProgressForeground));
        this.wAqcHk.setStyle(style);
        this.FLcFMm.postDelayed(this.wNhmVx, 100L);
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String zw(String str) {
        if (Ain == null) {
            Ain = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 19) % 63;
                Ain[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ Ain[i3])));
        }
        return new String(cArr);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawOval(this.hNUjLD, this.FaINiS);
        canvas.drawArc(this.hNUjLD, this.VDPAjq, (this.UBlKVF * 360.0f) / this.AxrfTH, true, this.wAqcHk);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        setMeasuredDimension(iMin, iMin);
        RectF rectF = this.hNUjLD;
        float f = this.FnBzpg;
        float f2 = iMin;
        rectF.set((f / 2.0f) + 0.0f, (f / 2.0f) + 0.0f, f2 - (f / 2.0f), f2 - (f / 2.0f));
    }

    public void progressFinished() {
        this.FLcFMm.removeCallbacksAndMessages(null);
    }

    public synchronized void setProgress(float f) {
        this.UBlKVF = f * this.AxrfTH;
        this.hPvszq = 0;
        this.FLcFMm.postDelayed(this.wNhmVx, 100L);
        postInvalidate();
    }

    public void setProgressBarColor(int i) {
        this.wAqcHk.setColor(i);
        this.FaINiS.setColor(Color.argb(Math.round(Color.alpha(i) * 0.25f), Color.red(i), Color.green(i), Color.blue(i)));
    }
}
