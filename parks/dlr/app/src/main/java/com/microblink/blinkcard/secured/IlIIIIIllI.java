package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.view.View;
import com.microblink.blinkcard.util.b;
import dg0.c;
import dg0.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class IlIIIIIllI extends View {
    public final double a;
    public final double b;
    public int c;
    public int d;
    public int e;
    public final g f;
    public final c g;

    public IlIIIIIllI(Context context) {
        super(context, null);
        this.a = 0.11d;
        this.b = 0.11d;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.f = new g();
        this.g = new c();
        setBackgroundColor(0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == -1) {
            this.c = getWidth();
        }
        if (this.d == -1) {
            this.d = getHeight();
        }
        int i = this.c;
        int i2 = (int) ((1.0d - this.a) * ((double) i));
        int i3 = this.d;
        int i4 = (int) ((1.0d - this.b) * ((double) i3));
        this.e = (i - i2) / 2;
        float f = i2;
        float f2 = 0.5f * f;
        float f3 = (20.0f * f2) / 160.0f;
        float f4 = f3 * 2.0f;
        float f5 = f2 / 10.0f;
        float f6 = (f - ((f4 + f5) + f2)) / 2.0f;
        float fRandom = ((i4 - f4) * ((float) Math.random())) + ((i3 - i4) / 2);
        g gVar = this.f;
        int i5 = (int) (this.e + f6);
        int i6 = (int) fRandom;
        int i7 = (int) f4;
        if (!gVar.a) {
            gVar.a = true;
            gVar.b = new Paint();
            gVar.c = Typeface.create(Typeface.SERIF, 0);
            gVar.d = new Paint();
            gVar.e = new Matrix();
            gVar.g = new Paint();
            gVar.h = new Path();
            gVar.i = new Matrix();
        }
        canvas.save();
        canvas.translate(i5, i6);
        float f7 = i7 / 28.0f;
        canvas.scale(f7, f7);
        gVar.b.reset();
        gVar.b.setFlags(129);
        gVar.b.setStyle(Paint.Style.FILL);
        gVar.b.setTypeface(Typeface.DEFAULT);
        gVar.b.setColor(-16777216);
        gVar.b.setTextSize(16.0f);
        gVar.b.setTypeface(gVar.c);
        gVar.b.setStrikeThruText(false);
        gVar.b.setUnderlineText(false);
        canvas.save();
        gVar.d.reset();
        gVar.d.set(gVar.b);
        gVar.d.setColor(0);
        gVar.e.reset();
        canvas.concat(gVar.e);
        gVar.f = canvas.getMatrix();
        canvas.save();
        gVar.g.reset();
        gVar.g.set(gVar.d);
        gVar.g.setColor(-16751886);
        gVar.h.reset();
        gVar.h.moveTo(24.3827f, 5.07476f);
        gVar.h.lineTo(27.551498f, 12.9832f);
        gVar.h.cubicTo(27.6857f, 13.3175f, 27.752499f, 13.6749f, 27.748299f, 14.0351f);
        gVar.h.cubicTo(27.7442f, 14.3953f, 27.669f, 14.7511f, 27.527f, 15.0822f);
        gVar.h.lineTo(24.1737f, 22.916899f);
        gVar.h.cubicTo(24.0322f, 23.2477f, 23.826899f, 23.5473f, 23.5695f, 23.7987f);
        gVar.h.cubicTo(23.312199f, 24.0501f, 23.0079f, 24.248299f, 22.673899f, 24.3821f);
        gVar.h.lineTo(14.7627f, 27.551498f);
        gVar.h.cubicTo(14.428699f, 27.6854f, 14.0716f, 27.752f, 13.7118f, 27.748001f);
        gVar.h.cubicTo(13.3519f, 27.7437f, 12.9964f, 27.668798f, 12.6656f, 27.527f);
        gVar.h.lineTo(4.83068f, 24.173199f);
        gVar.h.cubicTo(4.16282f, 23.8871f, 3.63581f, 23.3477f, 3.36545f, 22.673399f);
        gVar.h.lineTo(0.196661f, 14.7624f);
        gVar.h.cubicTo(0.062792f, 14.428499f, -0.003994f, 14.0715f, 1.85E-4f, 13.7118f);
        gVar.h.cubicTo(0.004364f, 13.352f, 0.079419f, 12.996599f, 0.22101f, 12.665899f);
        gVar.h.lineTo(3.57439f, 4.83055f);
        gVar.h.cubicTo(3.86042f, 4.16274f, 4.39988f, 3.63576f, 5.07423f, 3.3654f);
        gVar.h.lineTo(12.985399f, 0.196649f);
        gVar.h.cubicTo(13.3194f, 0.062764f, 13.6766f, -0.003994f, 14.0364f, 1.85E-4f);
        gVar.h.cubicTo(14.396299f, 0.004364f, 14.7518f, 0.079399f, 15.0826f, 0.221005f);
        gVar.h.lineTo(22.9174f, 3.57434f);
        gVar.h.cubicTo(23.248299f, 3.7159f, 23.548f, 3.92126f, 23.7994f, 4.17871f);
        gVar.h.cubicTo(24.0508f, 4.43618f, 24.249f, 4.74065f, 24.3827f, 5.07476f);
        gVar.h.close();
        gVar.h.moveTo(19.824799f, 19.3016f);
        gVar.h.cubicTo(20.4343f, 18.988f, 21.0992f, 18.645899f, 21.828499f, 18.246399f);
        gVar.h.cubicTo(23.0303f, 17.5914f, 23.9045f, 16.4588f, 24.126299f, 15.4231f);
        gVar.h.cubicTo(24.3699f, 14.3771f, 23.958399f, 13.428499f, 23.1328f, 12.9081f);
        gVar.h.cubicTo(21.248001f, 11.7008f, 20.4739f, 10.1963f, 19.3029f, 7.92072f);
        gVar.h.cubicTo(18.989399f, 7.31148f, 18.6475f, 6.647f, 18.2482f, 5.91812f);
        gVar.h.cubicTo(17.5964f, 4.71573f, 16.4638f, 3.84021f, 15.4281f, 3.62037f);
        gVar.h.cubicTo(14.382001f, 3.37619f, 13.433399f, 3.7883f, 12.913001f, 4.61382f);
        gVar.h.cubicTo(11.705899f, 6.49819f, 10.2019f, 7.27198f, 7.92703f, 8.4423f);
        gVar.h.cubicTo(7.31738f, 8.75595f, 6.65237f, 9.09808f, 5.92286f, 9.4977f);
        gVar.h.cubicTo(4.72045f, 10.153399f, 3.84554f, 11.2859f, 3.62504f, 12.3216f);
        gVar.h.cubicTo(3.38149f, 13.367001f, 3.79297f, 14.316199f, 4.61851f, 14.836f);
        gVar.h.cubicTo(6.50334f, 16.043299f, 7.27748f, 17.5478f, 8.44843f, 19.823399f);
        gVar.h.cubicTo(8.761909f, 20.4326f, 9.103829f, 21.0971f, 9.503119f, 21.826f);
        gVar.h.cubicTo(10.155001f, 23.028399f, 11.287499f, 23.9039f, 12.323299f, 24.1237f);
        gVar.h.cubicTo(13.3693f, 24.367899f, 14.3179f, 23.9564f, 14.8384f, 23.1309f);
        gVar.h.cubicTo(16.0455f, 21.2459f, 17.5497f, 20.4721f, 19.824799f, 19.3016f);
        gVar.h.close();
        gVar.i.reset();
        gVar.f.invert(gVar.i);
        gVar.i.preConcat(gVar.f);
        gVar.i.mapPoints(g.j);
        gVar.h.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(gVar.h, gVar.g);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        this.g.a(canvas, (int) (this.e + f6 + f4 + f5), (int) ((fRandom - (f4 / 4.0f)) + f3), (int) f2, (int) f3);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c = getWidth();
        this.d = getHeight();
        b.k(this, "LogoOverlayView layouting to size: {}x{}", Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
