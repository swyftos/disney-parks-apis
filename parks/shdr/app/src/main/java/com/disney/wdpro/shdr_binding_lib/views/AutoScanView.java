package com.disney.wdpro.shdr_binding_lib.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.font.DisneyFonts;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/views/AutoScanView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "maskPaint", "Landroid/graphics/Paint;", "animPaint", "lineOffsetCount", "", "linePadding", "halfScanSquareSize", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "drawMaskArea", "scanRect", "Landroid/graphics/Rect;", "drawOutlineRoundRectBitmap", "drawScanAnimation", "drawTipText", "dp2px", "dpVal", "sp2px", "", "spValue", "Companion", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutoScanView extends View {
    private static final long ANIMATION_FRAME_DELAY_TIME = 10;
    private static final int ANIMATION_MOVE_STEP = 8;
    private static final int ANIMATION_TOP_START_PADDING = 50;
    private static final double CENTER_POINT_HEIGHT_SCALE = 0.43d;
    private static final double CENTER_POINT_WIDTH_SCALE = 0.5d;
    private static final int RECT_OUTLINE_PADDING = 4;
    private static final double SCAN_SQUARE_HALF_LENGTH = 0.28d;
    private static final int TEXT_LEFT_RIGHT_PADDING = 55;
    private static final int TEXT_RECT_HEIGHT = 300;
    private static final float TEXT_SIZE_SP = 14.0f;
    private static final int TEXT_TOP_PADDING = 20;

    @Inject
    public ACPUtils acpUtils;
    private Paint animPaint;
    private int halfScanSquareSize;
    private int lineOffsetCount;
    private int linePadding;
    private Paint maskPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoScanView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maskPaint = new Paint();
        this.animPaint = new Paint();
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider");
        ((BindingUIComponentProvider) applicationContext).getBindingUIComponent().inject(this);
        this.maskPaint.setAntiAlias(true);
        this.maskPaint.setColor(context.getResources().getColor(R.color.default_color_fade_out));
        this.animPaint.setAntiAlias(true);
        this.linePadding = dp2px(4);
    }

    private final int dp2px(int dpVal) {
        return (int) TypedValue.applyDimension(1, dpVal, getResources().getDisplayMetrics());
    }

    private final void drawMaskArea(Canvas canvas, Rect scanRect) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), scanRect.top + this.linePadding, this.maskPaint);
        float f = scanRect.top;
        int i = this.linePadding;
        canvas.drawRect(0.0f, f + i, scanRect.left + i, getHeight(), this.maskPaint);
        float f2 = scanRect.right;
        int i2 = this.linePadding;
        canvas.drawRect(f2 - i2, scanRect.top + i2, getWidth(), getHeight(), this.maskPaint);
        float f3 = scanRect.left;
        int i3 = this.linePadding;
        canvas.drawRect(f3 + i3, scanRect.bottom - i3, scanRect.right - i3, getHeight(), this.maskPaint);
    }

    private final void drawOutlineRoundRectBitmap(Canvas canvas, Rect scanRect) {
        canvas.drawBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), com.disney.wdpro.shdr_binding_lib.R.drawable.bg_scan_focus), (Rect) null, scanRect, (Paint) null);
    }

    private final void drawScanAnimation(Canvas canvas, Rect scanRect) {
        int i = scanRect.left;
        int i2 = this.linePadding;
        canvas.clipRect(i + i2, scanRect.top + i2, scanRect.right - i2, scanRect.bottom - i2);
        if (this.lineOffsetCount > (scanRect.bottom - scanRect.top) + dp2px(50)) {
            this.lineOffsetCount = 0;
        } else {
            this.lineOffsetCount += 8;
            Rect rect = new Rect();
            rect.left = scanRect.left;
            int iDp2px = scanRect.top - dp2px(50);
            int i3 = this.lineOffsetCount;
            rect.top = iDp2px + i3;
            rect.right = scanRect.right;
            rect.bottom = scanRect.top + i3;
            int i4 = rect.left;
            this.animPaint.setShader(new LinearGradient(i4, rect.top, i4, rect.bottom, 0, getContext().getColor(com.disney.wdpro.shdr_binding_lib.R.color.shdr_mulan_activate_blue_transparent), Shader.TileMode.CLAMP));
            canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, this.animPaint);
        }
        postInvalidateDelayed(ANIMATION_FRAME_DELAY_TIME, scanRect.left, scanRect.top, scanRect.right, scanRect.bottom);
    }

    private final void drawTipText(Canvas canvas, Rect scanRect) {
        RectF rectF = new RectF(dp2px(55), scanRect.bottom + dp2px(20), getWidth() - dp2px(55), scanRect.bottom + 300);
        TextPaint textPaint = new TextPaint();
        textPaint.setTypeface(DisneyFonts.getAvenirRomanTypeface(getContext()));
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(sp2px(TEXT_SIZE_SP));
        textPaint.setColor(-1);
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        String string = getContext().getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StaticLayout staticLayout = new StaticLayout(string, textPaint, (int) rectF.width(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        canvas.save();
        textPaint.setTextAlign(align);
        canvas.translate(rectF.left + (rectF.width() / 2), rectF.top);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    private final float sp2px(float spValue) {
        return (spValue * getResources().getDisplayMetrics().scaledDensity) + 0.5f;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Point point = new Point((int) (((double) getWidth()) * 0.5d), (int) (((double) getHeight()) * CENTER_POINT_HEIGHT_SCALE));
        this.halfScanSquareSize = (int) (((double) getWidth()) * SCAN_SQUARE_HALF_LENGTH);
        int i = point.x;
        int i2 = this.halfScanSquareSize;
        int i3 = point.y;
        Rect rect = new Rect(i - i2, i3 - i2, i + i2, i3 + i2);
        drawMaskArea(canvas, rect);
        drawOutlineRoundRectBitmap(canvas, rect);
        drawScanAnimation(canvas, rect);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }
}
