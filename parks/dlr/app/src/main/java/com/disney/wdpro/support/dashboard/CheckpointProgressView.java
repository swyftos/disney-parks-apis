package com.disney.wdpro.support.dashboard;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0002\\]B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\rJ\u0018\u0010A\u001a\u00020B2\u0006\u00102\u001a\u00020\n2\b\b\u0002\u0010C\u001a\u00020\u0013J\u0006\u0010D\u001a\u00020\nJ\u0018\u0010=\u001a\u00020B2\u0006\u0010:\u001a\u00020\n2\b\b\u0002\u0010C\u001a\u00020\u0013J\u001a\u0010E\u001a\u00020B2\u0006\u0010@\u001a\u00020\u001d2\b\b\u0002\u0010C\u001a\u00020\u0013H\u0002J\u001a\u0010F\u001a\u00020B2\u0006\u0010:\u001a\u00020\n2\b\b\u0002\u0010C\u001a\u00020\u0013H\u0002J\u0018\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\nH\u0014J\b\u0010J\u001a\u00020BH\u0014J\u0018\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0014J\u0010\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020\nH\u0002J(\u0010P\u001a\u00020B2\u0006\u0010Q\u001a\u00020\n2\u0006\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\nH\u0014J\u0010\u0010U\u001a\u00020B2\u0006\u0010V\u001a\u00020\u0011H\u0014J\u001a\u0010W\u001a\u00020B2\u0006\u0010:\u001a\u00020\n2\b\b\u0002\u0010X\u001a\u00020\u0013H\u0002J\u0006\u0010Y\u001a\u00020\u0013J\u0006\u0010Z\u001a\u00020BJ\u0006\u0010[\u001a\u00020BR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR$\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020!@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020'@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010-\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u000e\u00102\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u00109\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010:\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0012\u0010?\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010@\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CheckpointProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "maskBuffer", "Landroid/graphics/Bitmap;", "maskCanvas", "Landroid/graphics/Canvas;", "maskDirty", "", "progressBuffer", "progressCanvas", "combineBuffer", "combineCanvas", "combinePaint", "Landroid/graphics/Paint;", "animator", "Landroid/animation/ValueAnimator;", "start", "", "Ljava/lang/Float;", "end", Constants.VALUE, "", "interval", "getInterval", "()J", "setInterval", "(J)V", "Landroid/graphics/drawable/LayerDrawable;", "indicator", "getIndicator", "()Landroid/graphics/drawable/LayerDrawable;", "setIndicator", "(Landroid/graphics/drawable/LayerDrawable;)V", "indicatorSpacing", "getIndicatorSpacing", "()F", "setIndicatorSpacing", "(F)V", "checkpoints", "listener", "Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", "getListener", "()Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", "setListener", "(Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;)V", "currentCheckpoint", "checkpoint", "getCheckpoint", "()I", "setCheckpoint", "(I)V", "checkpointWidth", "progress", "setCheckpoints", "", "notify", "getCheckpoints", "setProgress", "setCurrentCheckpoint", "onVisibilityChanged", "changedView", "visibility", "onDetachedFromWindow", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "computeCheckpointWidth", "width", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "animateFrom", "begin", "isPaused", "pause", "resume", "Companion", "CheckpointListener", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckpointProgressView extends View {
    public static final int DEFAULT_CHECKPOINTS = 1;
    public static final float DEFAULT_INDICATOR_SPACING = 4.0f;
    public static final long DEFAULT_INTERVAL = 6000;
    public static final int DEFAULT_STROKE = 2;

    @Nullable
    private ValueAnimator animator;

    @Nullable
    private Float checkpointWidth;
    private int checkpoints;

    @Nullable
    private Bitmap combineBuffer;

    @NotNull
    private final Canvas combineCanvas;

    @NotNull
    private final Paint combinePaint;
    private int currentCheckpoint;

    @Nullable
    private Float end;

    @NotNull
    private LayerDrawable indicator;
    private float indicatorSpacing;
    private long interval;

    @Nullable
    private CheckpointListener listener;

    @Nullable
    private Bitmap maskBuffer;

    @NotNull
    private final Canvas maskCanvas;
    private boolean maskDirty;
    private float progress;

    @Nullable
    private Bitmap progressBuffer;

    @NotNull
    private final Canvas progressCanvas;

    @Nullable
    private Float start;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", "", "onReached", "", "position", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CheckpointListener {
        void onReached(int position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void animateFrom(int checkpoint, boolean begin) {
        if (this.start == null || this.end == null || this.checkpointWidth == null) {
            return;
        }
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (isShown()) {
            Float f = this.start;
            Intrinsics.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Float f2 = this.end;
            Intrinsics.checkNotNull(f2);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, f2.floatValue());
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setDuration(this.interval * ((long) this.checkpoints));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CheckpointProgressView.animateFrom$lambda$0$0(this.a, valueAnimator2);
                }
            });
            valueAnimatorOfFloat.setCurrentPlayTime(this.interval * ((long) checkpoint));
            if (begin) {
                valueAnimatorOfFloat.start();
            }
            this.animator = valueAnimatorOfFloat;
        }
    }

    static /* synthetic */ void animateFrom$default(CheckpointProgressView checkpointProgressView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        checkpointProgressView.animateFrom(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateFrom$lambda$0$0(CheckpointProgressView checkpointProgressView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        setProgress$default(checkpointProgressView, ((Float) animatedValue).floatValue(), false, 2, null);
    }

    private final void computeCheckpointWidth(int width) {
        this.checkpointWidth = Float.valueOf((((width - ((this.checkpoints - 1) * this.indicatorSpacing)) - getPaddingLeft()) - getPaddingRight()) / this.checkpoints);
    }

    public static /* synthetic */ void setCheckpoint$default(CheckpointProgressView checkpointProgressView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        checkpointProgressView.setCheckpoint(i, z);
    }

    public static /* synthetic */ void setCheckpoints$default(CheckpointProgressView checkpointProgressView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        checkpointProgressView.setCheckpoints(i, z);
    }

    private final void setCurrentCheckpoint(int checkpoint, boolean notify) {
        int i;
        CheckpointListener checkpointListener;
        if (checkpoint < -1 || checkpoint > (i = this.checkpoints)) {
            new IllegalStateException("currentCheckpoint outside bounds: " + checkpoint);
            return;
        }
        if (this.currentCheckpoint == checkpoint) {
            return;
        }
        this.currentCheckpoint = checkpoint;
        if (checkpoint != i && notify && (checkpointListener = this.listener) != null) {
            checkpointListener.onReached(checkpoint);
        }
        invalidate();
    }

    static /* synthetic */ void setCurrentCheckpoint$default(CheckpointProgressView checkpointProgressView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        checkpointProgressView.setCurrentCheckpoint(i, z);
    }

    private final void setProgress(float progress, boolean notify) {
        if (this.progress == progress) {
            return;
        }
        this.progress = progress;
        Float f = this.checkpointWidth;
        Intrinsics.checkNotNull(f);
        int iFloatValue = (int) (progress / f.floatValue());
        if (iFloatValue != this.checkpoints) {
            setCurrentCheckpoint(iFloatValue, notify);
        }
        invalidate();
    }

    static /* synthetic */ void setProgress$default(CheckpointProgressView checkpointProgressView, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        checkpointProgressView.setProgress(f, z);
    }

    public final int getCheckpoint() {
        int i = this.currentCheckpoint;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    public final int getCheckpoints() {
        return this.checkpoints;
    }

    @NotNull
    public final LayerDrawable getIndicator() {
        return this.indicator;
    }

    public final float getIndicatorSpacing() {
        return this.indicatorSpacing;
    }

    public final long getInterval() {
        return this.interval;
    }

    @Nullable
    public final CheckpointListener getListener() {
        return this.listener;
    }

    public final boolean isPaused() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.animator;
        return (valueAnimator2 != null && valueAnimator2.isPaused()) || !((valueAnimator = this.animator) == null || valueAnimator.isStarted());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.maskDirty) {
            computeCheckpointWidth(getWidth());
            Drawable drawableFindDrawableByLayerId = this.indicator.findDrawableByLayerId(R.id.mask);
            Float f = this.checkpointWidth;
            Intrinsics.checkNotNull(f);
            drawableFindDrawableByLayerId.setBounds(0, 0, (int) f.floatValue(), drawableFindDrawableByLayerId.getIntrinsicHeight());
            this.maskCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            this.maskCanvas.save();
            this.maskCanvas.translate(getPaddingLeft(), getPaddingTop());
            int i = this.checkpoints;
            for (int i2 = 0; i2 < i; i2++) {
                drawableFindDrawableByLayerId.draw(this.maskCanvas);
                Canvas canvas2 = this.maskCanvas;
                Float f2 = this.checkpointWidth;
                Intrinsics.checkNotNull(f2);
                canvas2.translate(f2.floatValue() + this.indicatorSpacing, 0.0f);
            }
            this.maskCanvas.restore();
            animateFrom(getCheckpoint(), !isPaused());
            this.maskDirty = false;
        }
        Canvas canvas3 = this.progressCanvas;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas3.drawColor(0, mode);
        Drawable drawableFindDrawableByLayerId2 = this.indicator.findDrawableByLayerId(h70.g.background);
        drawableFindDrawableByLayerId2.setBounds(0, 0, getWidth(), getHeight());
        drawableFindDrawableByLayerId2.draw(this.progressCanvas);
        Drawable drawableFindDrawableByLayerId3 = this.indicator.findDrawableByLayerId(h70.g.foreground);
        drawableFindDrawableByLayerId3.setBounds(0, 0, (int) this.progress, getHeight());
        drawableFindDrawableByLayerId3.draw(this.progressCanvas);
        this.combineCanvas.drawColor(0, mode);
        Canvas canvas4 = this.combineCanvas;
        Bitmap bitmap = this.maskBuffer;
        Intrinsics.checkNotNull(bitmap);
        canvas4.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Canvas canvas5 = this.combineCanvas;
        Bitmap bitmap2 = this.progressBuffer;
        Intrinsics.checkNotNull(bitmap2);
        canvas5.drawBitmap(bitmap2, 0.0f, 0.0f, this.combinePaint);
        Bitmap bitmap3 = this.combineBuffer;
        Intrinsics.checkNotNull(bitmap3);
        canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int paddingTop = getPaddingTop() + getPaddingBottom() + (this.indicator.getIntrinsicHeight() != -1 ? this.indicator.getIntrinsicHeight() : 20);
        int defaultSize = View.getDefaultSize(size, widthMeasureSpec);
        this.start = Float.valueOf(getPaddingLeft());
        this.end = Float.valueOf(defaultSize - getPaddingRight());
        setMeasuredDimension(defaultSize, paddingTop);
        computeCheckpointWidth(defaultSize);
        animateFrom$default(this, getCheckpoint(), false, 2, null);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Bitmap bitmap = this.maskBuffer;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ALPHA_8);
        this.maskBuffer = bitmapCreateBitmap;
        this.maskCanvas.setBitmap(bitmapCreateBitmap);
        Bitmap bitmap2 = this.progressBuffer;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        int width = getWidth();
        int height = getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
        this.progressBuffer = bitmapCreateBitmap2;
        this.progressCanvas.setBitmap(bitmapCreateBitmap2);
        Bitmap bitmap3 = this.combineBuffer;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(getWidth(), getHeight(), config);
        this.combineBuffer = bitmapCreateBitmap3;
        this.combineCanvas.setBitmap(bitmapCreateBitmap3);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            resume();
        } else {
            pause();
        }
    }

    public final void pause() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    public final void resume() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            if (valueAnimator.isStarted()) {
                valueAnimator.resume();
            } else {
                valueAnimator.start();
            }
        }
    }

    public final void setCheckpoint(int i) {
        setCheckpoint$default(this, i, false, 2, null);
    }

    public final void setCheckpoints(int checkpoints, boolean notify) {
        if (checkpoints != this.checkpoints) {
            this.checkpoints = checkpoints;
            if (checkpoints <= this.currentCheckpoint) {
                setCurrentCheckpoint(checkpoints - 1, notify);
            }
            this.maskDirty = true;
            invalidate();
        }
    }

    public final void setIndicator(@NotNull LayerDrawable layerDrawable) {
        Intrinsics.checkNotNullParameter(layerDrawable, Constants.VALUE);
        if (layerDrawable.findDrawableByLayerId(R.id.mask) == null || layerDrawable.findDrawableByLayerId(h70.g.foreground) == null || layerDrawable.findDrawableByLayerId(h70.g.background) == null) {
            throw new IllegalArgumentException("Must have a android.R.id.mask, R.id.foreground, and R.id.background");
        }
        if (Intrinsics.areEqual(this.indicator, layerDrawable)) {
            return;
        }
        this.indicator = layerDrawable;
        this.maskDirty = true;
        invalidate();
    }

    public final void setIndicatorSpacing(float f) {
        if (this.indicatorSpacing == f) {
            return;
        }
        this.indicatorSpacing = f;
        this.maskDirty = true;
        invalidate();
    }

    public final void setInterval(long j) {
        if (this.interval != j) {
            this.interval = j;
            animateFrom(getCheckpoint(), isPaused());
        }
    }

    public final void setListener(@Nullable CheckpointListener checkpointListener) {
        this.listener = checkpointListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setCheckpoint(int checkpoint, boolean notify) {
        if (checkpoint >= -1 && checkpoint <= this.checkpoints) {
            setProgress((((getWidth() - getPaddingLeft()) - getPaddingRight()) * checkpoint) / this.checkpoints, notify);
            animateFrom(checkpoint, !isPaused());
        } else {
            new IllegalStateException("currentCheckpoint outside bounds: " + checkpoint);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maskCanvas = new Canvas();
        this.maskDirty = true;
        this.progressCanvas = new Canvas();
        this.combineCanvas = new Canvas();
        Paint paint = new Paint(1);
        this.combinePaint = paint;
        this.interval = DEFAULT_INTERVAL;
        this.indicator = new LayerDrawable(new LayerDrawable[0]);
        this.checkpoints = 1;
        Drawable drawable = androidx.core.content.a.getDrawable(context, h70.e.default_indicator);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        setIndicator((LayerDrawable) drawable);
        setIndicatorSpacing(TypedValue.applyDimension(1, 4.0f, context.getResources().getDisplayMetrics()));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }
}
