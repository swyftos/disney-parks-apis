package com.disney.wdpro.facialpass.ui.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.support.util.DensityUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class RealNameOverlayView extends View {
    private static final float DENSITY = 1.5f;
    private static final float GUIDE_FONT_SIZE = 20.0f;
    private static final int GUIDE_STROKE_WIDTH = 2;
    private static final float TEXT_FONT_SIZE_SP = 14.0f;
    private static final float TEXT_LINE_HEIGHT_SP = 20.0f;
    private Paint backgroundPaint;
    private Rect guide;
    private Paint guidePaint;
    private GuideRectCallback guideRectCallback;
    private RectF idCardOutlineRectF;
    private Path lockedBackgroundPath;
    private OverlayHolder overlayHolder;
    private int previewType;
    private float scale;
    private int textId;
    private float textLineSpacingAdd;
    private float textLineSpacingMult;
    private TextPaint textPaint;

    public interface GuideRectCallback {
        Rect getGuideRect();
    }

    public static class OverlayHolder {
        public int overlayHeight;
        public Rect overlayRect;
        public int overlayWidth;
    }

    public RealNameOverlayView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textId = -1;
        this.scale = 1.0f;
        this.guidePaint = null;
        this.backgroundPaint = null;
        this.textPaint = null;
        this.textLineSpacingAdd = 0.0f;
        this.textLineSpacingMult = 1.0f;
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.facialpass.ui.views.RealNameOverlayView.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                RealNameOverlayView.this.overlayHolder = new OverlayHolder();
                RealNameOverlayView.this.lockedBackgroundPath = new Path();
                RealNameOverlayView.this.overlayHolder.overlayWidth = RealNameOverlayView.this.getMeasuredWidth();
                RealNameOverlayView.this.overlayHolder.overlayHeight = RealNameOverlayView.this.getMeasuredHeight();
                RealNameOverlayView.this.setGuideRect();
                DensityUtils densityUtils = DensityUtils.INSTANCE;
                int iDipToPx = densityUtils.dipToPx(context, 3.0f);
                RealNameOverlayView.this.idCardOutlineRectF = new RectF(RealNameOverlayView.this.guide.left - iDipToPx, RealNameOverlayView.this.guide.top - iDipToPx, RealNameOverlayView.this.guide.right + iDipToPx, RealNameOverlayView.this.guide.bottom + iDipToPx);
                if (RealNameOverlayView.this.previewType == 2) {
                    RealNameOverlayView.this.lockedBackgroundPath.addRect(new RectF(0.0f, RealNameOverlayView.this.overlayHolder.overlayHeight - RealNameOverlayView.this.getResources().getDimensionPixelSize(R.dimen.camera_overlay_height), RealNameOverlayView.this.overlayHolder.overlayWidth, RealNameOverlayView.this.overlayHolder.overlayHeight), Path.Direction.CW);
                    return;
                }
                int iDipToPx2 = densityUtils.dipToPx(context, 12.0f);
                RealNameOverlayView.this.lockedBackgroundPath.addRect(new RectF(0.0f, 0.0f, RealNameOverlayView.this.overlayHolder.overlayWidth, RealNameOverlayView.this.overlayHolder.overlayHeight), Path.Direction.CW);
                Path path = RealNameOverlayView.this.lockedBackgroundPath;
                RectF rectF = new RectF(RealNameOverlayView.this.guide);
                float f = iDipToPx2;
                path.addRoundRect(rectF, f, f, Path.Direction.CCW);
            }
        });
    }

    private Paint getBackgroundPaint() {
        Paint paint = this.backgroundPaint;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint(1);
        this.backgroundPaint = paint2;
        paint2.clearShadowLayer();
        this.backgroundPaint.setStyle(Paint.Style.FILL);
        this.backgroundPaint.setColor(getContext().getResources().getColor(R.color.camera_overlay_background));
        return this.backgroundPaint;
    }

    private Paint getGuidePaint() {
        Paint paint = this.guidePaint;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint(1);
        this.guidePaint = paint2;
        paint2.clearShadowLayer();
        this.guidePaint.setStyle(Paint.Style.STROKE);
        this.guidePaint.setColor(getResources().getColor(R.color.camera_id_card_preview_line));
        return this.guidePaint;
    }

    private Bitmap getIdResource() {
        return this.previewType == 1 ? NBSBitmapFactoryInstrumentation.decodeResource(getResources(), R.drawable.bg_passport_guide_line) : NBSBitmapFactoryInstrumentation.decodeResource(getResources(), R.drawable.bg_id_card_guide_line);
    }

    private TextPaint getTextPaint() {
        TextPaint textPaint = this.textPaint;
        if (textPaint != null) {
            return textPaint;
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.textPaint = textPaint2;
        textPaint2.clearShadowLayer();
        this.textPaint.setColor(-1);
        this.textPaint.setStyle(Paint.Style.FILL);
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(TypedValue.applyDimension(2, TEXT_FONT_SIZE_SP, getResources().getDisplayMetrics()));
        float fApplyDimension = TypedValue.applyDimension(2, 20.0f, getResources().getDisplayMetrics());
        Paint.FontMetricsInt fontMetricsInt = this.textPaint.getFontMetricsInt();
        int i = fontMetricsInt.descent - fontMetricsInt.ascent;
        this.textLineSpacingMult = 1.0f;
        this.textLineSpacingAdd = fApplyDimension - i;
        return this.textPaint;
    }

    public OverlayHolder getOverlayHolder() {
        return this.overlayHolder;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        canvas.drawPath(this.lockedBackgroundPath, getBackgroundPaint());
        if (this.previewType != 2) {
            canvas.drawBitmap(getIdResource(), (Rect) null, this.idCardOutlineRectF, getGuidePaint());
        }
        if (this.textId > 0) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            int iDipToPx = densityUtils.dipToPx(getContext(), 12.0f);
            TextPaint textPaint = getTextPaint();
            String string = getResources().getString(this.textId);
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(string, 0, string.length(), textPaint, getWidth() - (iDipToPx * 2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(this.textLineSpacingAdd, this.textLineSpacingMult).setIncludePad(false).build();
            float fDipToPx = this.idCardOutlineRectF.bottom + densityUtils.dipToPx(getContext(), 30.0f);
            canvas.save();
            canvas.translate(iDipToPx, fDipToPx);
            staticLayoutBuild.draw(canvas);
        }
        canvas.restore();
    }

    public void setGuideRect() {
        GuideRectCallback guideRectCallback = this.guideRectCallback;
        if (guideRectCallback != null) {
            Rect guideRect = guideRectCallback.getGuideRect();
            this.guide = guideRect;
            OverlayHolder overlayHolder = this.overlayHolder;
            if (overlayHolder != null) {
                overlayHolder.overlayRect = guideRect;
            }
        }
    }

    public void setGuideRectCallback(GuideRectCallback guideRectCallback) {
        this.guideRectCallback = guideRectCallback;
    }

    public void setOutlinePictureStatus(boolean z) {
        if (this.previewType != 2) {
            if (z) {
                this.textPaint.setColor(-1);
                this.guidePaint.setColor(getResources().getColor(R.color.camera_id_card_preview_line));
            } else {
                this.textPaint.setColor(0);
                this.guidePaint.setColor(0);
            }
            invalidate();
        }
    }

    public void setPreviewType(int i) {
        this.previewType = i;
    }

    public void setText(int i) {
        this.textId = i;
        invalidate();
    }
}
