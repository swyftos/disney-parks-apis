package com.microblink.blinkcard.fragment.overlay.reticle;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import wg0.e;

/* JADX INFO: loaded from: classes3.dex */
public class PageIndicatorView extends View {
    private int a;
    private Paint b;
    private float c;
    private float d;
    private int e;

    public PageIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(int i, int i2) {
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.b.setColor(i);
        this.b.setAntiAlias(true);
        this.a = Math.min(i2, 8);
        Resources resources = getContext().getResources();
        this.d = resources.getDimension(e.mb_page_indicator_radius);
        this.c = resources.getDimension(e.mb_page_indicator_margin);
    }

    @Override // android.view.View
    @SuppressLint({"CanvasSize"})
    public void draw(Canvas canvas) {
        float f;
        super.draw(canvas);
        float width = canvas.getWidth() / 2.0f;
        float height = canvas.getHeight() / 2.0f;
        int i = this.a;
        if (i <= 1) {
            if (i == 1) {
                canvas.drawCircle(width, height, this.d, this.b);
                return;
            }
            return;
        }
        int i2 = i / 2;
        int i3 = 0;
        while (true) {
            int i4 = this.a;
            if (i3 >= i4) {
                return;
            }
            if (i3 < i2) {
                f = width - (((this.d + this.c) * ((i4 - 1) - (i3 * 2))) / 2.0f);
            } else {
                f = (i4 % 2 == 0 || i3 != i2) ? (((this.d + this.c) * ((i4 - 1) - (((i4 - i3) - 1) * 2))) / 2.0f) + width : width;
            }
            if (getResources().getConfiguration().getLayoutDirection() == 1) {
                if ((this.a - i3) - 1 != this.e) {
                    this.b.setAlpha(60);
                } else {
                    this.b.setAlpha(255);
                }
            } else if (i3 != this.e) {
                this.b.setAlpha(60);
            } else {
                this.b.setAlpha(255);
            }
            canvas.drawCircle(f, height, this.d, this.b);
            i3++;
        }
    }

    public void setActivePage(int i) {
        this.e = i;
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
    }
}
