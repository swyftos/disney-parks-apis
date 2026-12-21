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
import androidx.core.content.ContextCompat;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionsView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001LB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0014¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\"\u0010\u0010J\u0019\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\f2\b\b\u0001\u0010'\u001a\u00020\u0011¢\u0006\u0004\b(\u0010\u0014J\u0017\u0010)\u001a\u00020\f2\b\b\u0001\u0010'\u001a\u00020\u0011¢\u0006\u0004\b)\u0010\u0014J\u0017\u0010*\u001a\u00020\f2\b\b\u0001\u0010'\u001a\u00020\u0011¢\u0006\u0004\b*\u0010\u0014J\u0019\u0010+\u001a\u00020\f2\b\b\u0001\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010\u0014J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b/\u00100R\u0016\u0010'\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00104R\u0014\u0010<\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106R\u0014\u0010=\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00108R\u0014\u0010>\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u0018\u0010?\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00104R\u0014\u0010@\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00108R\u0014\u0010A\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00106R\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010DR\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010:R\u0014\u0010J\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010:R\u0014\u0010K\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00101¨\u0006M"}, d2 = {"Lcom/disney/wdpro/support/dashboard/PillButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Paint;", "paint", "", "drawRoundRect", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V", "drawFill", "(Landroid/graphics/Canvas;)V", "", "width", "setBorderWidth", "(I)V", "reset", "()V", "", "x", "y", "getTargetRadius", "(FF)F", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "onDraw", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "color", "setDefaultColor", "setBorderColor", "setFillColor", "setTextColor", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "I", "Landroid/graphics/Bitmap;", "fill", "Landroid/graphics/Bitmap;", "fillCanvas", "Landroid/graphics/Canvas;", "fillPaint", "Landroid/graphics/Paint;", "fillRadius", "F", "mask", "maskCanvas", "maskPaint", "borderPaint", "combine", "combinePaint", "combineCanvas", "Landroid/animation/ValueAnimator;", "fillAnimator", "Landroid/animation/ValueAnimator;", "textAnimator", "Landroid/animation/AnimatorSet;", "animatorSet", "Landroid/animation/AnimatorSet;", "animationSpeed", "verticalMargin", "horizontalPadding", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PillButton extends AppCompatButton {
    private final float animationSpeed;
    private final AnimatorSet animatorSet;
    private final Paint borderPaint;
    private int color;
    private Bitmap combine;
    private final Canvas combineCanvas;
    private final Paint combinePaint;
    private Bitmap fill;
    private final ValueAnimator fillAnimator;
    private final Canvas fillCanvas;
    private final Paint fillPaint;
    private float fillRadius;
    private final int horizontalPadding;
    private Bitmap mask;
    private final Canvas maskCanvas;
    private final Paint maskPaint;
    private final ValueAnimator textAnimator;
    private final float verticalMargin;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void _init_$lambda$0(PillButton pillButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(pillButton, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue("radius");
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        pillButton.fillRadius = ((Float) animatedValue).floatValue();
        pillButton.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void _init_$lambda$1(PillButton pillButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(pillButton, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        super/*android.widget.TextView*/.setTextColor(((Integer) animatedValue).intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PillButton(Context context, AttributeSet attributeSet) {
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
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.PillButton$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$0(this.f$0, valueAnimator3);
            }
        });
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.PillButton$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                PillButton._init_$lambda$1(this.f$0, valueAnimator3);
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
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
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
        });
        animatorSet.playTogether(valueAnimator, valueAnimator2);
        setBackgroundColor(ContextCompat.getColor(getContext(), R$color.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void drawRoundRect(Canvas canvas, Paint paint) {
        canvas.drawRoundRect(1.0f, this.verticalMargin, getWidth() - 1.0f, getHeight() - this.verticalMargin, 1000.0f, 1000.0f, paint);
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
    protected void onDraw(Canvas canvas) {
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

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (info == null) {
            return;
        }
        info.setClassName("");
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

    public final void setDefaultColor(int color) {
        this.color = color;
    }

    public final void setBorderColor(int color) {
        this.borderPaint.setColor(color);
    }

    public final void setFillColor(int color) {
        this.fillPaint.setColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int color) {
        this.color = color;
        this.fillPaint.setColor(color);
        this.borderPaint.setColor(color);
        this.textAnimator.setValues(PropertyValuesHolder.ofInt(InAppMessageBase.MESSAGE_TEXT_COLOR, color, -1));
        super/*android.widget.TextView*/.setTextColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBorderWidth(int width) {
        this.borderPaint.setStrokeWidth(TypedValue.applyDimension(1, width, getResources().getDisplayMetrics()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void reset() {
        super/*android.widget.TextView*/.setTextColor(this.color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super/*android.view.View*/.onTouchEvent(event);
        if (event.getAction() == 0 && !this.animatorSet.isRunning() && isEnabled()) {
            float targetRadius = getTargetRadius(getWidth() * 0.5f, getHeight());
            long j = (long) (targetRadius / this.animationSpeed);
            this.fillAnimator.setValues(PropertyValuesHolder.ofFloat("radius", 0.0f, targetRadius));
            this.fillAnimator.setDuration(j);
            this.textAnimator.setDuration(j);
            this.animatorSet.start();
            return zOnTouchEvent;
        }
        if ((event.getAction() == 1 || event.getAction() == 3) && !this.animatorSet.isRunning()) {
            reset();
            invalidate();
        }
        return zOnTouchEvent;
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
}
