package com.disney.wdpro.support.dashboard;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0012H\u0002J(\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0014J\u0010\u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0010H\u0014J\u0012\u0010.\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0010\u00101\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0010H\u0002J\u0010\u00102\u001a\u00020%2\b\b\u0001\u0010\f\u001a\u00020\nJ\u0010\u00103\u001a\u00020%2\b\b\u0001\u0010\f\u001a\u00020\nJ\u0010\u00104\u001a\u00020%2\b\b\u0001\u0010\f\u001a\u00020\nJ\u0006\u00105\u001a\u00020%J\u0006\u00106\u001a\u00020%J\u0012\u00107\u001a\u00020%2\b\b\u0001\u0010\f\u001a\u00020\nH\u0016J\u001a\u00107\u001a\u00020%2\b\b\u0001\u0010\f\u001a\u00020\n2\b\b\u0001\u00108\u001a\u00020\nJ\u0012\u00109\u001a\u00020%2\b\b\u0001\u0010:\u001a\u00020\nH\u0002J\b\u0010;\u001a\u00020%H\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0017J\u0018\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u0014H\u0002R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/disney/wdpro/support/dashboard/PillButton;", "Landroidx/appcompat/widget/AppCompatButton;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "fill", "Landroid/graphics/Bitmap;", "fillCanvas", "Landroid/graphics/Canvas;", "fillPaint", "Landroid/graphics/Paint;", "fillRadius", "", "mask", "maskCanvas", "maskPaint", "borderPaint", "combine", "combinePaint", "combineCanvas", "fillAnimator", "Landroid/animation/ValueAnimator;", "textAnimator", "animatorSet", "Landroid/animation/AnimatorSet;", "animationSpeed", "verticalMargin", "horizontalPadding", "drawRoundRect", "", "canvas", "paint", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "drawFill", "setDefaultColor", "setBorderColor", "setFillColor", "setBorderFillStyle", "setBorderOutlineStyle", "setTextColor", "onTouchTextColor", "setBorderWidth", "width", "reset", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "getTargetRadius", "x", "y", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PillButton extends AppCompatButton {

    @NotNull
    private static final String PROPERTY_RADIUS = "radius";

    @NotNull
    private static final String PROPERTY_TEXT_COLOR = "text_color";
    private final float animationSpeed;

    @NotNull
    private final AnimatorSet animatorSet;

    @NotNull
    private final Paint borderPaint;
    private int color;

    @Nullable
    private Bitmap combine;

    @NotNull
    private final Canvas combineCanvas;

    @NotNull
    private final Paint combinePaint;

    @Nullable
    private Bitmap fill;

    @NotNull
    private final ValueAnimator fillAnimator;

    @NotNull
    private final Canvas fillCanvas;

    @NotNull
    private final Paint fillPaint;
    private float fillRadius;
    private final int horizontalPadding;

    @Nullable
    private Bitmap mask;

    @NotNull
    private final Canvas maskCanvas;

    @NotNull
    private final Paint maskPaint;

    @NotNull
    private final ValueAnimator textAnimator;
    private final float verticalMargin;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PillButton(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.color = -16777216;
        this.fillCanvas = new Canvas();
        this.fillPaint = new Paint(1);
        this.maskCanvas = new Canvas();
        Paint paint = new Paint(1);
        this.maskPaint = paint;
        Paint paint2 = new Paint(1);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        this.combinePaint = paint3;
        this.combineCanvas = new Canvas();
        ValueAnimator valueAnimator = new ValueAnimator();
        this.fillAnimator = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.textAnimator = valueAnimator2;
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        this.animationSpeed = 1.0f;
        this.verticalMargin = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        this.horizontalPadding = iApplyDimension;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$0(this.a, valueAnimator3);
            }
        });
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$1(this.a, valueAnimator3);
            }
        });
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator2.setInterpolator(new BinaryInterpolator(0.0f, 1, null));
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.support.dashboard.PillButton.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (PillButton.this.isPressed()) {
                    return;
                }
                PillButton.this.reset();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        animatorSet.playTogether(valueAnimator, valueAnimator2);
        setBackgroundColor(androidx.core.content.a.getColor(getContext(), h70.c.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void _init_$lambda$0(PillButton pillButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue(PROPERTY_RADIUS);
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        pillButton.fillRadius = ((Float) animatedValue).floatValue();
        pillButton.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void _init_$lambda$1(PillButton pillButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        super/*android.widget.TextView*/.setTextColor(((Integer) animatedValue).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void drawFill(Canvas canvas) {
        canvas.save();
        Canvas canvas2 = this.fillCanvas;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas2.drawColor(0, mode);
        this.fillCanvas.drawCircle(getWidth() * 0.5f, getHeight(), this.fillRadius, this.fillPaint);
        this.combineCanvas.drawColor(0, mode);
        Canvas canvas3 = this.combineCanvas;
        Bitmap bitmap = this.mask;
        Intrinsics.checkNotNull(bitmap);
        canvas3.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Canvas canvas4 = this.combineCanvas;
        Bitmap bitmap2 = this.fill;
        Intrinsics.checkNotNull(bitmap2);
        canvas4.drawBitmap(bitmap2, 0.0f, 0.0f, this.combinePaint);
        Bitmap bitmap3 = this.combine;
        Intrinsics.checkNotNull(bitmap3);
        canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void drawRoundRect(Canvas canvas, Paint paint) {
        canvas.drawRoundRect(1.0f, this.verticalMargin, getWidth() - 1.0f, getHeight() - this.verticalMargin, 1000.0f, 1000.0f, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float getTargetRadius(float x, float y) {
        Float fValueOf = Float.valueOf(0.0f);
        Float[] fArr = {fValueOf, fValueOf};
        double d = x;
        double dPow = Math.pow(d, 2.0d);
        double dPow2 = Math.pow(d - ((double) getWidth()), 2.0d);
        double dPow3 = Math.pow(y, 2.0d);
        fArr[0] = Float.valueOf((float) Math.sqrt(dPow + dPow3));
        fArr[1] = Float.valueOf((float) Math.sqrt(dPow2 + dPow3));
        return (fArr[0].floatValue() > fArr[1].floatValue() ? fArr[0] : fArr[1]).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void reset() {
        super/*android.widget.TextView*/.setTextColor(this.color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBorderWidth(int width) {
        this.borderPaint.setStrokeWidth(TypedValue.applyDimension(1, width, getResources().getDisplayMetrics()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.animatorSet.isRunning() || isPressed()) {
            drawRoundRect(canvas, this.borderPaint);
            drawFill(canvas);
        } else {
            reset();
            drawRoundRect(canvas, this.borderPaint);
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (info != null) {
            info.setClassName("");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        if (w <= 0 || h <= 0) {
            return;
        }
        if (oldw == w && oldh == h) {
            return;
        }
        Bitmap bitmap = this.fill;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, config);
        this.fill = bitmapCreateBitmap;
        this.fillCanvas.setBitmap(bitmapCreateBitmap);
        Bitmap bitmap2 = this.mask;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(w, h, Bitmap.Config.ALPHA_8);
        this.mask = bitmapCreateBitmap2;
        this.maskCanvas.setBitmap(bitmapCreateBitmap2);
        drawRoundRect(this.maskCanvas, this.maskPaint);
        Bitmap bitmap3 = this.combine;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(w, h, config);
        this.combine = bitmapCreateBitmap3;
        this.combineCanvas.setBitmap(bitmapCreateBitmap3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super/*android.view.View*/.onTouchEvent(event);
        if (event.getAction() != 0 || this.animatorSet.isRunning() || !isEnabled()) {
            if ((event.getAction() == 1 || event.getAction() == 3) && !this.animatorSet.isRunning()) {
                reset();
                invalidate();
            }
            return zOnTouchEvent;
        }
        float targetRadius = getTargetRadius(getWidth() * 0.5f, getHeight());
        long j = (long) (targetRadius / this.animationSpeed);
        this.fillAnimator.setValues(PropertyValuesHolder.ofFloat(PROPERTY_RADIUS, 0.0f, targetRadius));
        this.fillAnimator.setDuration(j);
        this.textAnimator.setDuration(j);
        this.animatorSet.start();
        return zOnTouchEvent;
    }

    public final void setBorderColor(int color) {
        this.borderPaint.setColor(color);
    }

    public final void setBorderFillStyle() {
        this.borderPaint.setStyle(Paint.Style.FILL);
    }

    public final void setBorderOutlineStyle() {
        this.borderPaint.setStyle(Paint.Style.STROKE);
    }

    public final void setDefaultColor(int color) {
        this.color = color;
    }

    public final void setFillColor(int color) {
        this.fillPaint.setColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int color) {
        this.color = color;
        this.fillPaint.setColor(color);
        this.borderPaint.setColor(color);
        this.textAnimator.setValues(PropertyValuesHolder.ofInt(PROPERTY_TEXT_COLOR, color, -1));
        super/*android.widget.TextView*/.setTextColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTextColor(int color, int onTouchTextColor) {
        this.color = color;
        this.fillPaint.setColor(color);
        this.borderPaint.setColor(color);
        this.textAnimator.setValues(PropertyValuesHolder.ofInt(PROPERTY_TEXT_COLOR, color, onTouchTextColor));
        super/*android.widget.TextView*/.setTextColor(color);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PillButton(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.color = -16777216;
        this.fillCanvas = new Canvas();
        this.fillPaint = new Paint(1);
        this.maskCanvas = new Canvas();
        Paint paint = new Paint(1);
        this.maskPaint = paint;
        Paint paint2 = new Paint(1);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        this.combinePaint = paint3;
        this.combineCanvas = new Canvas();
        ValueAnimator valueAnimator = new ValueAnimator();
        this.fillAnimator = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.textAnimator = valueAnimator2;
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        this.animationSpeed = 1.0f;
        this.verticalMargin = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        this.horizontalPadding = iApplyDimension;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$0(this.a, valueAnimator3);
            }
        });
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$1(this.a, valueAnimator3);
            }
        });
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator2.setInterpolator(new BinaryInterpolator(0.0f, 1, null));
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.support.dashboard.PillButton.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (PillButton.this.isPressed()) {
                    return;
                }
                PillButton.this.reset();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        animatorSet.playTogether(valueAnimator, valueAnimator2);
        setBackgroundColor(androidx.core.content.a.getColor(getContext(), h70.c.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PillButton(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.color = -16777216;
        this.fillCanvas = new Canvas();
        this.fillPaint = new Paint(1);
        this.maskCanvas = new Canvas();
        Paint paint = new Paint(1);
        this.maskPaint = paint;
        Paint paint2 = new Paint(1);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        this.combinePaint = paint3;
        this.combineCanvas = new Canvas();
        ValueAnimator valueAnimator = new ValueAnimator();
        this.fillAnimator = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.textAnimator = valueAnimator2;
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        this.animationSpeed = 1.0f;
        this.verticalMargin = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        this.horizontalPadding = iApplyDimension;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$0(this.a, valueAnimator3);
            }
        });
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$1(this.a, valueAnimator3);
            }
        });
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator2.setInterpolator(new BinaryInterpolator(0.0f, 1, null));
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.support.dashboard.PillButton.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (PillButton.this.isPressed()) {
                    return;
                }
                PillButton.this.reset();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        animatorSet.playTogether(valueAnimator, valueAnimator2);
        setBackgroundColor(androidx.core.content.a.getColor(getContext(), h70.c.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }
}
