package com.disney.wdpro.support.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FlipTickerView extends FrameLayout {
    private static final long DEFAULT_FLIP_DURATION_MILLIS = 300;
    private static final int DEGREES_END = 0;
    private static final int DEGREES_START = 180;
    private static final int MAX_SHADE_ALPHA = 130;
    private static final int MAX_SHADOW_ALPHA = 180;
    private static final int MAX_SHINE_ALPHA = 100;
    public static final String TAG = "FlipTickerView";
    private ValueAnimator animator;
    private final RectF bottomRect;
    private final Camera camera;
    private View currentView;
    private int degreesFlipped;
    private FlipListener flipListener;
    private final Matrix matrix;
    private View previousView;
    private final Paint shadePaint;
    private float shadowCornerRadius;
    private final Paint shadowPaint;
    private final Paint shinePaint;
    private final RectF topRect;

    public interface FlipListener {
        void onFlipEnded();

        void onFlipStarted();
    }

    public FlipTickerView(Context context) {
        this(context, null);
    }

    public FlipTickerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FlipTickerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.topRect = new RectF();
        this.bottomRect = new RectF();
        this.camera = new Camera();
        this.matrix = new Matrix();
        this.shadowPaint = new Paint();
        this.shadePaint = new Paint();
        this.shinePaint = new Paint();
        this.shadowCornerRadius = 0.0f;
        this.degreesFlipped = 180;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.FlipTickerView);
        this.shadowCornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.FlipTickerView_shadowCornerRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    private void init() {
        initPaints();
        initFlipAnimator();
        initEmptyView();
    }

    private void initPaints() {
        this.shadowPaint.setColor(-16777216);
        this.shadowPaint.setStyle(Paint.Style.FILL);
        this.shadePaint.setColor(-16777216);
        this.shadePaint.setStyle(Paint.Style.FILL);
        this.shinePaint.setColor(-1);
        this.shinePaint.setStyle(Paint.Style.FILL);
    }

    private void initFlipAnimator() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(180, 0);
        this.animator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(DEFAULT_FLIP_DURATION_MILLIS);
        this.animator.setInterpolator(new DecelerateInterpolator());
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.views.FlipTickerView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.m153xaafa0b3c(valueAnimator);
            }
        });
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.FlipTickerView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                if (FlipTickerView.this.flipListener != null) {
                    FlipTickerView.this.flipListener.onFlipStarted();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                if (FlipTickerView.this.flipListener != null) {
                    FlipTickerView.this.flipListener.onFlipEnded();
                }
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initFlipAnimator$0$com-disney-wdpro-support-views-FlipTickerView, reason: not valid java name */
    /* synthetic */ void m153xaafa0b3c(ValueAnimator valueAnimator) {
        this.degreesFlipped = Math.abs(((Integer) valueAnimator.getAnimatedValue()).intValue());
        invalidate();
    }

    private void initEmptyView() {
        View viewInflate = inflate(getContext(), R.layout.view_flip_ticker_empty, null);
        this.previousView = viewInflate;
        viewInflate.setTag(String.valueOf(-1));
        addView(this.previousView);
    }

    private void addNextView(View view) {
        addView(view);
        this.currentView = view;
    }

    private void resetViews() {
        if (this.currentView != null) {
            removeView(this.previousView);
            this.previousView = this.currentView;
            this.currentView = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = getDefaultSize(0, widthMeasureSpec);
        int defaultSize2 = getDefaultSize(0, heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.ViewGroup
    protected void measureChildren(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = getDefaultSize(0, widthMeasureSpec);
        int defaultSize2 = getDefaultSize(0, heightMeasureSpec);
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
        this.topRect.top = 0.0f;
        this.topRect.left = 0.0f;
        this.topRect.right = getWidth();
        this.topRect.bottom = getHeight() / 2;
        this.bottomRect.top = getHeight() / 2;
        this.bottomRect.left = 0.0f;
        this.bottomRect.right = getWidth();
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
            this.camera.rotateX(this.degreesFlipped - 180);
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
        this.matrix.preTranslate((-getWidth()) / 2, (-getHeight()) / 2);
        this.matrix.postTranslate(getWidth() / 2, getHeight() / 2);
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

    private boolean isViewCurrentlyDisplayed(View view) {
        View view2 = this.currentView;
        return (view2 == null || view2.getTag() == null || !this.currentView.getTag().equals(view.getTag())) ? false : true;
    }

    public void smoothFlipToView(View view) {
        smoothFlipToView(view, false);
    }

    public void smoothFlipToView(View view, boolean skipTagValidation) {
        if (!isViewCurrentlyDisplayed(view) || skipTagValidation) {
            resetViews();
            addNextView(view);
            this.animator.start();
        }
    }

    public void flipToView(View view) {
        if (isViewCurrentlyDisplayed(view)) {
            return;
        }
        resetViews();
        addNextView(view);
        this.degreesFlipped = 0;
        invalidate();
    }

    public void setFlipDuration(long durationMillis) {
        this.animator.setDuration(durationMillis);
    }

    public void setFlipListener(FlipListener listener) {
        this.flipListener = listener;
    }

    public void setFlipInterpolator(Interpolator interpolator) {
        this.animator.setInterpolator(interpolator);
    }
}
