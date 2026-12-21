package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\u00020\u0001:\u0001(B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/TicketImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "changed", "left", "top", "right", "bottom", "Lza/G;", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "", "d", "F", "radius", "Landroid/graphics/RectF;", "e", "Landroid/graphics/RectF;", "maskRect", "f", "imageRect", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "imagePaint", "h", "maskPaint", "i", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float radius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final RectF maskRect;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final RectF imageRect;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint imagePaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Paint maskPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f10;
        float f11;
        C4448t.f(canvas, "canvas");
        Matrix imageMatrix = getImageMatrix();
        int width = getWidth();
        int height = getHeight();
        int intrinsicWidth = getDrawable().getIntrinsicWidth();
        int intrinsicHeight = getDrawable().getIntrinsicHeight();
        if (intrinsicWidth * height > intrinsicHeight * width) {
            f10 = height;
            f11 = intrinsicHeight;
        } else {
            f10 = width;
            f11 = intrinsicWidth;
        }
        float f12 = intrinsicHeight;
        float f13 = height;
        imageMatrix.setRectToRect(new RectF(0.0f, f12 - (f13 / (f10 / f11)), intrinsicWidth, f12), new RectF(0.0f, 0.0f, width, f13), Matrix.ScaleToFit.FILL);
        setImageMatrix(imageMatrix);
        canvas.saveLayer(this.maskRect, this.maskPaint);
        RectF rectF = this.maskRect;
        float f14 = this.radius;
        canvas.drawRoundRect(rectF, f14, f14, this.maskPaint);
        canvas.saveLayer(this.imageRect, this.imagePaint);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        float f10 = right;
        float f11 = bottom;
        this.maskRect.set(0.0f, 0.0f, f10, this.radius + f11);
        this.imageRect.set(0.0f, 0.0f, f10, f11);
    }

    public /* synthetic */ TicketImageView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.maskRect = new RectF();
        this.imageRect = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.imagePaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        this.maskPaint = paint2;
        this.radius = getResources().getDisplayMetrics().density * 3.0f;
    }
}
