package co.ujet.android.common.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import co.ujet.android.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class TriangleView extends View {
    public int a;
    public int b;
    public int c;
    public final boolean d;
    public Paint e;

    public TriangleView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.e = paint;
        paint.setStyle(Paint.Style.FILL);
        this.e.setColor(this.c);
    }

    public Path getRightTrianglePath() {
        Point point = new Point(0, 0);
        Point point2 = new Point(0, this.b);
        Point point3 = new Point(this.a, 0);
        Path path = new Path();
        path.moveTo(point.x, point.y);
        path.lineTo(point2.x, point2.y);
        path.lineTo(point3.x, point3.y);
        return path;
    }

    public Path getTrianglePath() {
        Point point = new Point(0, 0);
        Point point2 = new Point(this.a, 0);
        Point point3 = new Point(this.a, this.b);
        Path path = new Path();
        path.moveTo(point.x, point.y);
        path.lineTo(point2.x, point2.y);
        path.lineTo(point3.x, point3.y);
        return path;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.d ? getRightTrianglePath() : getTrianglePath(), this.e);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setColor(int i) {
        this.c = i;
        Paint paint = new Paint();
        this.e = paint;
        paint.setStyle(Paint.Style.FILL);
        this.e.setColor(this.c);
    }

    public TriangleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TriangleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.UjetTriangleView, i, 0);
        this.c = typedArrayObtainStyledAttributes.getColor(R.styleable.UjetTriangleView_ujet_triangle_color, -16777216);
        this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetTriangleView_ujet_triangle_is_right, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.e = paint;
        paint.setStyle(Paint.Style.FILL);
        this.e.setColor(this.c);
    }
}
