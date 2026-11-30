package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.my_plans_ui.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MerlinCurveOverlay;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "lastWidth", "", "lastHeight", "isTopCurve", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "updatePath", OTUXParamsKeys.OT_UX_WIDTH, "", OTUXParamsKeys.OT_UX_HEIGHT, "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MerlinCurveOverlay extends View {
    private final boolean isTopCurve;
    private int lastHeight;
    private int lastWidth;

    @NotNull
    private final Paint paint;

    @NotNull
    private final Path path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MerlinCurveOverlay(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MerlinCurveOverlay, 0, 0);
        try {
            this.isTopCurve = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MerlinCurveOverlay_merlinIsTopCurve, false);
            paint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MerlinCurveOverlay_merlinCurveColor, -1));
            typedArrayObtainStyledAttributes.recycle();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            paint.setStyle(Paint.Style.FILL);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private final void updatePath(float width, float height) {
        this.path.reset();
        float f = height / 2.0f;
        this.path.moveTo(width, 0.0f);
        this.path.addArc(width - height, -f, width, f, 0.0f, 90.0f);
        this.path.lineTo(f, f);
        this.path.addArc(0.0f, f, height, height + f, 270.0f, -90.0f);
        this.path.lineTo(width, height);
        this.path.lineTo(width, 0.0f);
        this.path.close();
        if (this.isTopCurve) {
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, -1.0f, 0.0f, f);
            this.path.transform(matrix);
        }
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.lastWidth != getWidth() || this.lastHeight != getHeight()) {
            this.lastWidth = getWidth();
            int height = getHeight();
            this.lastHeight = height;
            updatePath(this.lastWidth, height);
        }
        canvas.drawPath(this.path, this.paint);
    }
}
