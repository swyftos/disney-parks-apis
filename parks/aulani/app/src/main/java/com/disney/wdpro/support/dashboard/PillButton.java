package com.disney.wdpro.support.dashboard;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionsView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 B2\u00020\u0001:\u0001BB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0015H\u0002J\u0018\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0010H\u0002J\u0018\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\fH\u0002J\u0010\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0015H\u0014J\u0012\u0010,\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J(\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0014J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0017J\b\u00108\u001a\u00020$H\u0002J\u0010\u00109\u001a\u00020$2\b\b\u0001\u0010\u0011\u001a\u00020\tJ\u0006\u0010:\u001a\u00020$J\u0006\u0010;\u001a\u00020$J\u0012\u0010<\u001a\u00020$2\b\b\u0001\u0010=\u001a\u00020\tH\u0002J\u0010\u0010>\u001a\u00020$2\b\b\u0001\u0010\u0011\u001a\u00020\tJ\u0010\u0010?\u001a\u00020$2\b\b\u0001\u0010\u0011\u001a\u00020\tJ\u0012\u0010@\u001a\u00020$2\b\b\u0001\u0010\u0011\u001a\u00020\tH\u0016J\u001a\u0010@\u001a\u00020$2\b\b\u0001\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010A\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/disney/wdpro/support/dashboard/PillButton;", "Landroidx/appcompat/widget/AppCompatButton;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animationSpeed", "", "animatorSet", "Landroid/animation/AnimatorSet;", "borderPaint", "Landroid/graphics/Paint;", TtmlNode.ATTR_TTS_COLOR, "combine", "Landroid/graphics/Bitmap;", "combineCanvas", "Landroid/graphics/Canvas;", "combinePaint", "fill", "fillAnimator", "Landroid/animation/ValueAnimator;", "fillCanvas", "fillPaint", "fillRadius", "horizontalPadding", "mask", "maskCanvas", "maskPaint", "textAnimator", "verticalMargin", "drawFill", "", "canvas", "drawRoundRect", "paint", "getTargetRadius", "x", "y", "onDraw", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "onSizeChanged", "w", CmcdHeadersFactory.STREAMING_FORMAT_HLS, "oldw", "oldh", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "reset", "setBorderColor", "setBorderFillStyle", "setBorderOutlineStyle", "setBorderWidth", "width", "setDefaultColor", "setFillColor", "setTextColor", "onTouchTextColor", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PillButton extends AppCompatButton {
    private static final String PROPERTY_RADIUS = "radius";
    private static final String PROPERTY_TEXT_COLOR = "text_color";
    public Map<Integer, View> _$_findViewCache;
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

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(PillButton pillButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(pillButton, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue(PROPERTY_RADIUS);
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        pillButton.fillRadius = ((Float) animatedValue).floatValue();
        pillButton.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(PillButton pillButton, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(pillButton, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        super.setTextColor(((Integer) animatedValue).intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PillButton(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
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
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PillButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this._$_findViewCache = new LinkedHashMap();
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
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PillButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this._$_findViewCache = new LinkedHashMap();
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
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        paint.setColor(-16777216);
        paint2.setStyle(Paint.Style.STROKE);
        setBorderWidth(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setTextColor(-13462313);
        setPadding(iApplyDimension, 0, iApplyDimension, 0);
    }

    private final void drawRoundRect(Canvas canvas, Paint paint) {
        canvas.drawRoundRect(1.0f, this.verticalMargin, getWidth() - 1.0f, getHeight() - this.verticalMargin, 1000.0f, 1000.0f, paint);
    }

    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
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
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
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
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        this.combine = bitmapCreateBitmap3;
        this.combineCanvas.setBitmap(bitmapCreateBitmap3);
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.animatorSet.isRunning() || isPressed()) {
            drawRoundRect(canvas, this.borderPaint);
            drawFill(canvas);
        } else {
            reset();
            drawRoundRect(canvas, this.borderPaint);
        }
        super.onDraw(canvas);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (info == null) {
            return;
        }
        info.setClassName("");
    }

    private final void drawFill(Canvas canvas) {
        canvas.save();
        this.fillCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
        this.fillCanvas.drawCircle(getWidth() * 0.5f, getHeight(), this.fillRadius, this.fillPaint);
        this.combineCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Canvas canvas2 = this.combineCanvas;
        Bitmap bitmap = this.mask;
        Intrinsics.checkNotNull(bitmap);
        canvas2.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Canvas canvas3 = this.combineCanvas;
        Bitmap bitmap2 = this.fill;
        Intrinsics.checkNotNull(bitmap2);
        canvas3.drawBitmap(bitmap2, 0.0f, 0.0f, this.combinePaint);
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

    public final void setBorderFillStyle() {
        this.borderPaint.setStyle(Paint.Style.FILL);
    }

    public final void setBorderOutlineStyle() {
        this.borderPaint.setStyle(Paint.Style.STROKE);
    }

    public void setTextColor(int color) {
        this.color = color;
        this.fillPaint.setColor(color);
        this.borderPaint.setColor(color);
        this.textAnimator.setValues(PropertyValuesHolder.ofInt(PROPERTY_TEXT_COLOR, color, -1));
        super.setTextColor(color);
    }

    public final void setTextColor(int color, int onTouchTextColor) {
        this.color = color;
        this.fillPaint.setColor(color);
        this.borderPaint.setColor(color);
        this.textAnimator.setValues(PropertyValuesHolder.ofInt(PROPERTY_TEXT_COLOR, color, onTouchTextColor));
        super.setTextColor(color);
    }

    private final void setBorderWidth(int width) {
        this.borderPaint.setStrokeWidth(TypedValue.applyDimension(1, width, getResources().getDisplayMetrics()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset() {
        super.setTextColor(this.color);
    }

    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (event.getAction() == 0 && !this.animatorSet.isRunning() && isEnabled()) {
            float targetRadius = getTargetRadius(getWidth() * 0.5f, getHeight());
            long j = (long) (targetRadius / this.animationSpeed);
            this.fillAnimator.setValues(PropertyValuesHolder.ofFloat(PROPERTY_RADIUS, 0.0f, targetRadius));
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
