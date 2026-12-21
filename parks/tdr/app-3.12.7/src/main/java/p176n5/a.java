package p176n5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p015b0.e;

/* JADX INFO: compiled from: ShadowRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f48847i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f48848j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f48849k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f48850l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f48851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f48852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f48853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f48856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f48857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f48858h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f48857g;
        if (z10) {
            int[] iArr = f48849k;
            iArr[0] = 0;
            iArr[1] = this.f48856f;
            iArr[2] = this.f48855e;
            iArr[3] = this.f48854d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f48849k;
            iArr2[0] = 0;
            iArr2[1] = this.f48854d;
            iArr2[2] = this.f48855e;
            iArr2[3] = this.f48856f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f48850l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f48852b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f48849k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f48858h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f48852b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f48847i;
        iArr[0] = this.f48856f;
        iArr[1] = this.f48855e;
        iArr[2] = this.f48854d;
        Paint paint = this.f48853c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f48848j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f48853c);
        canvas.restore();
    }

    public Paint c() {
        return this.f48851a;
    }

    public void d(int i10) {
        this.f48854d = e.j(i10, 68);
        this.f48855e = e.j(i10, 20);
        this.f48856f = e.j(i10, 0);
        this.f48851a.setColor(this.f48854d);
    }

    public a(int i10) {
        this.f48857g = new Path();
        this.f48858h = new Paint();
        this.f48851a = new Paint();
        d(i10);
        this.f48858h.setColor(0);
        Paint paint = new Paint(4);
        this.f48852b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f48853c = new Paint(paint);
    }
}
