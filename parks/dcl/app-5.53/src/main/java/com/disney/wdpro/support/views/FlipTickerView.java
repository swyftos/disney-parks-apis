package com.disney.wdpro.support.views;

import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FlipTickerView extends FrameLayout {
    private ValueAnimator animator;
    private final RectF bottomRect;
    private final Camera camera;
    private View currentView;
    private int degreesFlipped;
    private final Matrix matrix;
    private View previousView;
    private final Paint shadePaint;
    private float shadowCornerRadius;
    private final Paint shadowPaint;
    private final Paint shinePaint;
    private final RectF topRect;

    public interface FlipListener {
    }

    public void setFlipListener(FlipListener listener) {
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = View.getDefaultSize(0, widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(0, heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.ViewGroup
    protected void measureChildren(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = View.getDefaultSize(0, widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(0, heightMeasureSpec);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(defaultSize, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(defaultSize2, 1073741824);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            measureChild(getChildAt(i), iMakeMeasureSpec, iMakeMeasureSpec2);
        }
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View child, int parentWidthMeasureSpec, int parentHeightMeasureSpec) {
        child.measure(parentWidthMeasureSpec, parentHeightMeasureSpec);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        layoutChildren();
        RectF rectF = this.topRect;
        rectF.top = 0.0f;
        rectF.left = 0.0f;
        rectF.right = getWidth();
        this.topRect.bottom = getHeight() / 2.0f;
        this.bottomRect.top = getHeight() / 2.0f;
        RectF rectF2 = this.bottomRect;
        rectF2.left = 0.0f;
        rectF2.right = getWidth();
        this.bottomRect.bottom = getHeight();
    }

    private void layoutChildren() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            layoutChild(getChildAt(i));
        }
    }

    private void layoutChild(View child) {
        child.layout(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        drawPreviousHalf(canvas);
        drawNextHalf(canvas);
        drawFlippingHalf(canvas);
    }

    private void drawPreviousHalf(Canvas canvas) {
        canvas.save();
        canvas.clipRect(this.topRect);
        View view = this.currentView;
        if (view == null) {
            view = this.previousView;
        }
        if (view != null) {
            setDrawWithLayer(view, true);
            drawChild(canvas, view, 0L);
        }
        drawPreviousShadow(canvas);
        canvas.restore();
    }

    private void drawPreviousShadow(Canvas canvas) {
        int i = this.degreesFlipped;
        if (i > 90) {
            this.shadowPaint.setAlpha((int) (((i - 90) / 90.0f) * 180.0f));
            RectF rectF = this.topRect;
            float f = this.shadowCornerRadius;
            canvas.drawRoundRect(rectF, f, f, this.shadowPaint);
        }
    }

    private void drawNextHalf(Canvas canvas) {
        canvas.save();
        canvas.clipRect(this.bottomRect);
        View view = this.previousView;
        if (view != null) {
            setDrawWithLayer(view, true);
            drawChild(canvas, view, 0L);
        }
        drawNextShadow(canvas);
        canvas.restore();
    }

    private void drawNextShadow(Canvas canvas) {
        int i = this.degreesFlipped;
        if (i < 90) {
            this.shadowPaint.setAlpha((int) ((Math.abs(i - 90) / 90.0f) * 180.0f));
            RectF rectF = this.bottomRect;
            float f = this.shadowCornerRadius;
            canvas.drawRoundRect(rectF, f, f, this.shadowPaint);
        }
    }

    private void drawFlippingHalf(Canvas canvas) {
        View view;
        canvas.save();
        this.camera.save();
        if (this.degreesFlipped > 90) {
            view = this.previousView;
            canvas.clipRect(this.topRect);
            this.camera.rotateX(this.degreesFlipped - 180.0f);
        } else {
            view = this.currentView;
            canvas.clipRect(this.bottomRect);
            this.camera.rotateX(this.degreesFlipped);
        }
        this.camera.getMatrix(this.matrix);
        positionMatrix();
        canvas.concat(this.matrix);
        setDrawWithLayer(view, true);
        drawChild(canvas, view, 0L);
        drawFlippingShadeShine(canvas);
        this.camera.restore();
        canvas.restore();
    }

    private void drawFlippingShadeShine(Canvas canvas) {
        int i = this.degreesFlipped;
        if (i < 90) {
            this.shinePaint.setAlpha((int) ((i / 90.0f) * 100.0f));
            RectF rectF = this.bottomRect;
            float f = this.shadowCornerRadius;
            canvas.drawRoundRect(rectF, f, f, this.shinePaint);
            return;
        }
        this.shadePaint.setAlpha((int) ((Math.abs(i - 180) / 90.0f) * 130.0f));
        RectF rectF2 = this.topRect;
        float f2 = this.shadowCornerRadius;
        canvas.drawRoundRect(rectF2, f2, f2, this.shadePaint);
    }

    private void positionMatrix() {
        this.matrix.preScale(0.25f, 0.25f);
        this.matrix.postScale(4.0f, 4.0f);
        this.matrix.preTranslate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        this.matrix.postTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
    }

    private void setDrawWithLayer(View v, boolean drawWithLayer) {
        if (v.getLayerType() != 2 && drawWithLayer) {
            v.setLayerType(2, null);
        } else {
            if (v.getLayerType() == 0 || drawWithLayer) {
                return;
            }
            v.setLayerType(0, null);
        }
    }

    public void setFlipDuration(long durationMillis) {
        this.animator.setDuration(durationMillis);
    }

    public void setFlipInterpolator(Interpolator interpolator) {
        this.animator.setInterpolator(interpolator);
    }
}
