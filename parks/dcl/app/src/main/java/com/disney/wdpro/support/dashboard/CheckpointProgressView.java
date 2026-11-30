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
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$id;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.sm.packet.StreamManagement;
import org.jivesoftware.smackx.reference.element.ReferenceElement;
import org.jivesoftware.smackx.xhtmlim.XHTMLText;

/* JADX INFO: compiled from: CheckpointProgressView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 l2\u00020\u0001:\u0002mlB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0016J\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\bH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0011H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0014¢\u0006\u0004\b'\u0010(J/\u0010-\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0011¢\u0006\u0004\b5\u0010$J\r\u00106\u001a\u00020\u0011¢\u0006\u0004\b6\u0010$R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00109R\u0014\u0010?\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u0018\u0010@\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00109R\u0014\u0010A\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR*\u0010M\u001a\u00020K2\u0006\u0010L\u001a\u00020K8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010T\u001a\u00020S2\u0006\u0010L\u001a\u00020S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR*\u0010Z\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010IR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010[R$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010\u0014\u001a\u00020\b2\u0006\u0010L\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010\u001d\"\u0004\b\u001e\u0010\u0019¨\u0006n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CheckpointProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "progress", "", "notify", "", "setProgress", "(FZ)V", "checkpoint", "setCurrentCheckpoint", "(IZ)V", "width", "computeCheckpointWidth", "(I)V", ReferenceElement.ATTR_BEGIN, "animateFrom", "getCheckpoints", "()I", "setCheckpoint", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onDetachedFromWindow", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "w", XHTMLText.H, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "isPaused", "()Z", "pause", StreamManagement.Resume.ELEMENT, "Landroid/graphics/Bitmap;", "maskBuffer", "Landroid/graphics/Bitmap;", "maskCanvas", "Landroid/graphics/Canvas;", "maskDirty", "Z", "progressBuffer", "progressCanvas", "combineBuffer", "combineCanvas", "Landroid/graphics/Paint;", "combinePaint", "Landroid/graphics/Paint;", "Landroid/animation/ValueAnimator;", "animator", "Landroid/animation/ValueAnimator;", "start", "Ljava/lang/Float;", "end", "", "value", "interval", "J", "getInterval", "()J", "setInterval", "(J)V", "Landroid/graphics/drawable/LayerDrawable;", "indicator", "Landroid/graphics/drawable/LayerDrawable;", "getIndicator", "()Landroid/graphics/drawable/LayerDrawable;", "setIndicator", "(Landroid/graphics/drawable/LayerDrawable;)V", "indicatorSpacing", CoreConstants.Wrapper.Type.FLUTTER, "getIndicatorSpacing", "()F", "setIndicatorSpacing", "(F)V", "checkpoints", "I", "currentCheckpoint", "checkpointWidth", "Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", "getListener", "()Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", "setListener", "(Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;)V", "getCheckpoint", "Companion", "CheckpointListener", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CheckpointProgressView extends View {
    private ValueAnimator animator;
    private Float checkpointWidth;
    private int checkpoints;
    private Bitmap combineBuffer;
    private final Canvas combineCanvas;
    private final Paint combinePaint;
    private int currentCheckpoint;
    private Float end;
    private LayerDrawable indicator;
    private float indicatorSpacing;
    private long interval;
    private Bitmap maskBuffer;
    private final Canvas maskCanvas;
    private boolean maskDirty;
    private float progress;
    private Bitmap progressBuffer;
    private final Canvas progressCanvas;
    private Float start;

    /* JADX INFO: compiled from: CheckpointProgressView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CheckpointProgressView$CheckpointListener;", "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CheckpointListener {
    }

    public final CheckpointListener getListener() {
        return null;
    }

    public final void setListener(CheckpointListener checkpointListener) {
    }

    public final long getInterval() {
        return this.interval;
    }

    public final void setInterval(long j) {
        if (this.interval != j) {
            this.interval = j;
            animateFrom(getCheckpoint(), isPaused());
        }
    }

    public final LayerDrawable getIndicator() {
        return this.indicator;
    }

    public final void setIndicator(LayerDrawable value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.findDrawableByLayerId(R.id.mask) == null || value.findDrawableByLayerId(R$id.foreground) == null || value.findDrawableByLayerId(R$id.background) == null) {
            throw new IllegalArgumentException("Must have a android.R.id.mask, R.id.foreground, and R.id.background");
        }
        if (Intrinsics.areEqual(this.indicator, value)) {
            return;
        }
        this.indicator = value;
        this.maskDirty = true;
        invalidate();
    }

    public final float getIndicatorSpacing() {
        return this.indicatorSpacing;
    }

    public final void setIndicatorSpacing(float f) {
        if (this.indicatorSpacing == f) {
            return;
        }
        this.indicatorSpacing = f;
        this.maskDirty = true;
        invalidate();
    }

    public final int getCheckpoint() {
        int i = this.currentCheckpoint;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    public final void setCheckpoint(int i) {
        setCheckpoint$default(this, i, false, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckpointProgressView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maskCanvas = new Canvas();
        this.maskDirty = true;
        this.progressCanvas = new Canvas();
        this.combineCanvas = new Canvas();
        Paint paint = new Paint(1);
        this.combinePaint = paint;
        this.interval = 6000L;
        this.checkpoints = 1;
        Drawable drawable = ContextCompat.getDrawable(context, R$drawable.default_indicator);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        setIndicator((LayerDrawable) drawable);
        setIndicatorSpacing(TypedValue.applyDimension(1, 4.0f, context.getResources().getDisplayMetrics()));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public final int getCheckpoints() {
        return this.checkpoints;
    }

    public static /* synthetic */ void setCheckpoint$default(CheckpointProgressView checkpointProgressView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        checkpointProgressView.setCheckpoint(i, z);
    }

    public final void setCheckpoint(int checkpoint, boolean notify) {
        if (checkpoint < -1 || checkpoint > this.checkpoints) {
            String str = "currentCheckpoint outside bounds: " + checkpoint;
            DLog.e(new IllegalStateException(str), str, new Object[0]);
            return;
        }
        setProgress((((getWidth() - getPaddingLeft()) - getPaddingRight()) * checkpoint) / this.checkpoints, notify);
        animateFrom(checkpoint, !isPaused());
    }

    static /* synthetic */ void setProgress$default(CheckpointProgressView checkpointProgressView, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        checkpointProgressView.setProgress(f, z);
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

    private final void setCurrentCheckpoint(int checkpoint, boolean notify) {
        if (checkpoint < -1 || checkpoint > this.checkpoints) {
            String str = "currentCheckpoint outside bounds: " + checkpoint;
            DLog.e(new IllegalStateException(str), str, new Object[0]);
            return;
        }
        if (this.currentCheckpoint == checkpoint) {
            return;
        }
        this.currentCheckpoint = checkpoint;
        invalidate();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            resume();
        } else {
            pause();
        }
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

    private final void computeCheckpointWidth(int width) {
        this.checkpointWidth = Float.valueOf((((width - ((this.checkpoints - 1) * this.indicatorSpacing)) - getPaddingLeft()) - getPaddingRight()) / this.checkpoints);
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
    protected void onDraw(Canvas canvas) {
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
        Drawable drawableFindDrawableByLayerId2 = this.indicator.findDrawableByLayerId(R$id.background);
        drawableFindDrawableByLayerId2.setBounds(0, 0, getWidth(), getHeight());
        drawableFindDrawableByLayerId2.draw(this.progressCanvas);
        Drawable drawableFindDrawableByLayerId3 = this.indicator.findDrawableByLayerId(R$id.foreground);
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

    static /* synthetic */ void animateFrom$default(CheckpointProgressView checkpointProgressView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        checkpointProgressView.animateFrom(i, z);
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
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.dashboard.CheckpointProgressView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CheckpointProgressView.animateFrom$lambda$3$lambda$2(this.f$0, valueAnimator2);
                }
            });
            valueAnimatorOfFloat.setCurrentPlayTime(this.interval * ((long) checkpoint));
            if (begin) {
                valueAnimatorOfFloat.start();
            }
            this.animator = valueAnimatorOfFloat;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateFrom$lambda$3$lambda$2(CheckpointProgressView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        setProgress$default(this$0, ((Float) animatedValue).floatValue(), false, 2, null);
    }

    public final boolean isPaused() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.animator;
        return (valueAnimator2 != null && valueAnimator2.isPaused()) || !((valueAnimator = this.animator) == null || valueAnimator.isStarted());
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
}
