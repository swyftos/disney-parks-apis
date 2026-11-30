package com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001f\u0010\u0015J\u0017\u0010 \u001a\u00020\u000b2\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010!J\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b,\u0010-J+\u00102\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020)H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u000b2\b\b\u0002\u00104\u001a\u00020/¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0006H\u0015¢\u0006\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010<R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010!R\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010I\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u00106R(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010N\u001a\u0004\u0018\u00010\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010HR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006V"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/SegmentedProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "initPropertiesModel", "(Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/PropertiesModel;", "properties", "initPaint", "(Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/PropertiesModel;)V", "Landroid/graphics/Canvas;", "canvas", "drawProcess", "(Landroid/graphics/Canvas;)V", "drawCurrentRectangle", "color", "Landroid/graphics/Paint;", "buildPaint", "(I)Landroid/graphics/Paint;", "Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/DrawingTimer;", "drawingTimer", "setDrawingTimer", "(Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/DrawingTimer;)V", "onDraw", "setContainerColor", "(I)V", "setFillColor", "segmentCount", "setSegmentTotalCount", "Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/CompletedSegmentListener;", "listener", "setCompletedSegmentListener", "(Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/CompletedSegmentListener;)V", "", "pause", "()Ljava/lang/Boolean;", "resume", "()Lkotlin/Unit;", "completedSegments", "", "seconds", "invokeCallBack", "setCompletedSegments", "(IJZ)V", "timeInMilliseconds", "playSegment", "(J)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "containerRectanglePaint", "Landroid/graphics/Paint;", "fillRectanglePaint", "Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/PropertiesModel;", "segmentCompletedListener", "Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/CompletedSegmentListener;", "lastCompletedSegment", "I", "getLastCompletedSegment", "()I", "setLastCompletedSegment", "", "currentSegmentProgressInPx", "F", "defTimeInMilliseconds", "J", "getDefTimeInMilliseconds", "()J", "setDefTimeInMilliseconds", UIProperty.action_value, "Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/DrawingTimer;", "getDrawingTimer", "()Lcom/disney/wdpro/media_player_lib/banner/controller/progressIndicator/segmentedProgressBar/DrawingTimer;", "segmentWidth", "Landroid/graphics/RectF;", "progressRectF", "Landroid/graphics/RectF;", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SegmentedProgressBar extends View {
    private Paint containerRectanglePaint;
    private float currentSegmentProgressInPx;
    private long defTimeInMilliseconds;
    private DrawingTimer drawingTimer;
    private Paint fillRectanglePaint;
    private int lastCompletedSegment;
    private RectF progressRectF;
    private PropertiesModel properties;
    private CompletedSegmentListener segmentCompletedListener;
    private float segmentWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentedProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedProgressBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defTimeInMilliseconds = 5000L;
        initPropertiesModel(attributeSet);
        PropertiesModel propertiesModel = this.properties;
        if (propertiesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel = null;
        }
        initPaint(propertiesModel);
    }

    public /* synthetic */ SegmentedProgressBar(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? -1 : i, (i3 & 8) != 0 ? -1 : i2);
    }

    private final Paint buildPaint(int color) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(false);
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    private final void drawCurrentRectangle(Canvas canvas) {
        RectF rectF = new RectF();
        RectF rectF2 = this.progressRectF;
        Paint paint = null;
        if (rectF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRectF");
            rectF2 = null;
        }
        rectF.set(rectF2);
        float f = this.lastCompletedSegment;
        float f2 = this.segmentWidth;
        PropertiesModel propertiesModel = this.properties;
        if (propertiesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel = null;
        }
        float segmentGapWidth = f * (f2 + propertiesModel.getSegmentGapWidth());
        rectF.left = segmentGapWidth;
        rectF.right = segmentGapWidth + this.currentSegmentProgressInPx;
        PropertiesModel propertiesModel2 = this.properties;
        if (propertiesModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel2 = null;
        }
        float cornerRadius = propertiesModel2.getCornerRadius();
        PropertiesModel propertiesModel3 = this.properties;
        if (propertiesModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel3 = null;
        }
        float cornerRadius2 = propertiesModel3.getCornerRadius();
        Paint paint2 = this.fillRectanglePaint;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fillRectanglePaint");
        } else {
            paint = paint2;
        }
        canvas.drawRoundRect(rectF, cornerRadius, cornerRadius2, paint);
    }

    private final void drawProcess(Canvas canvas) {
        RectF rectF = new RectF();
        RectF rectF2 = this.progressRectF;
        if (rectF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRectF");
            rectF2 = null;
        }
        rectF.set(rectF2);
        canvas.save();
        int i = this.lastCompletedSegment;
        for (int i2 = 0; i2 < i; i2++) {
            PropertiesModel propertiesModel = this.properties;
            if (propertiesModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel = null;
            }
            float cornerRadius = propertiesModel.getCornerRadius();
            PropertiesModel propertiesModel2 = this.properties;
            if (propertiesModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel2 = null;
            }
            float cornerRadius2 = propertiesModel2.getCornerRadius();
            Paint paint = this.fillRectanglePaint;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fillRectanglePaint");
                paint = null;
            }
            canvas.drawRoundRect(rectF, cornerRadius, cornerRadius2, paint);
            float f = this.segmentWidth;
            PropertiesModel propertiesModel3 = this.properties;
            if (propertiesModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel3 = null;
            }
            canvas.translate(f + propertiesModel3.getSegmentGapWidth(), 0.0f);
        }
        PropertiesModel propertiesModel4 = this.properties;
        if (propertiesModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel4 = null;
        }
        int segmentCount = propertiesModel4.getSegmentCount();
        for (int i3 = this.lastCompletedSegment; i3 < segmentCount; i3++) {
            PropertiesModel propertiesModel5 = this.properties;
            if (propertiesModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel5 = null;
            }
            float cornerRadius3 = propertiesModel5.getCornerRadius();
            PropertiesModel propertiesModel6 = this.properties;
            if (propertiesModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel6 = null;
            }
            float cornerRadius4 = propertiesModel6.getCornerRadius();
            Paint paint2 = this.containerRectanglePaint;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerRectanglePaint");
                paint2 = null;
            }
            canvas.drawRoundRect(rectF, cornerRadius3, cornerRadius4, paint2);
            float f2 = this.segmentWidth;
            PropertiesModel propertiesModel7 = this.properties;
            if (propertiesModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel7 = null;
            }
            canvas.translate(f2 + propertiesModel7.getSegmentGapWidth(), 0.0f);
        }
        canvas.restore();
    }

    private final void initPaint(PropertiesModel properties) {
        this.containerRectanglePaint = buildPaint(properties.getContainerColor());
        this.fillRectanglePaint = buildPaint(properties.getFillColor());
    }

    private final void initPropertiesModel(AttributeSet attrs) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.properties = new PropertiesModel(context, attrs);
    }

    public static /* synthetic */ void setCompletedSegments$default(SegmentedProgressBar segmentedProgressBar, int i, long j, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = segmentedProgressBar.defTimeInMilliseconds;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        segmentedProgressBar.setCompletedSegments(i, j, z);
    }

    public final long getDefTimeInMilliseconds() {
        return this.defTimeInMilliseconds;
    }

    public final DrawingTimer getDrawingTimer() {
        return this.drawingTimer;
    }

    public final int getLastCompletedSegment() {
        return this.lastCompletedSegment;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawProcess(canvas);
        drawCurrentRectangle(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        float measuredWidth = getMeasuredWidth();
        PropertiesModel propertiesModel = this.properties;
        PropertiesModel propertiesModel2 = null;
        if (propertiesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel = null;
        }
        float segmentCount = measuredWidth / propertiesModel.getSegmentCount();
        PropertiesModel propertiesModel3 = this.properties;
        if (propertiesModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
        } else {
            propertiesModel2 = propertiesModel3;
        }
        this.segmentWidth = segmentCount - propertiesModel2.getSegmentGapWidth();
        this.progressRectF = new RectF(0.0f, 0.0f, this.segmentWidth, getMeasuredHeight());
    }

    public final Boolean pause() {
        DrawingTimer drawingTimer = this.drawingTimer;
        if (drawingTimer != null) {
            return Boolean.valueOf(drawingTimer.pause());
        }
        return null;
    }

    public final void playSegment(long timeInMilliseconds) {
        DrawingTimer drawingTimer = this.drawingTimer;
        if (drawingTimer == null || drawingTimer.isRunning()) {
            return;
        }
        this.defTimeInMilliseconds = timeInMilliseconds;
        DrawingTimer drawingTimer2 = this.drawingTimer;
        if (drawingTimer2 != null) {
            drawingTimer2.start(timeInMilliseconds);
        }
    }

    public final Unit resume() {
        DrawingTimer drawingTimer = this.drawingTimer;
        if (drawingTimer == null) {
            return null;
        }
        drawingTimer.resume();
        return Unit.INSTANCE;
    }

    public final void setCompletedSegmentListener(CompletedSegmentListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.segmentCompletedListener = listener;
    }

    public final void setCompletedSegments(int i) {
        setCompletedSegments$default(this, i, 0L, false, 6, null);
    }

    public final void setCompletedSegments(int completedSegments, long seconds, boolean invokeCallBack) {
        CompletedSegmentListener completedSegmentListener;
        if (completedSegments >= 0) {
            PropertiesModel propertiesModel = this.properties;
            if (propertiesModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("properties");
                propertiesModel = null;
            }
            if (completedSegments > propertiesModel.getSegmentCount() || seconds <= 1000) {
                return;
            }
            this.currentSegmentProgressInPx = 0.0f;
            DrawingTimer drawingTimer = this.drawingTimer;
            if (drawingTimer != null) {
                drawingTimer.reset();
            }
            this.lastCompletedSegment = completedSegments;
            invalidate();
            if (invokeCallBack && (completedSegmentListener = this.segmentCompletedListener) != null) {
                completedSegmentListener.onSegmentCompleted(this.lastCompletedSegment);
            }
            playSegment(seconds);
        }
    }

    public final void setContainerColor(int color) {
        this.containerRectanglePaint = buildPaint(color);
    }

    public final void setDefTimeInMilliseconds(long j) {
        this.defTimeInMilliseconds = j;
    }

    public final void setDrawingTimer(DrawingTimer drawingTimer) {
        Intrinsics.checkNotNullParameter(drawingTimer, "drawingTimer");
        this.drawingTimer = drawingTimer;
        drawingTimer.setListener(new DrawingTimer.Listener() { // from class: com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.SegmentedProgressBar.setDrawingTimer.1
            @Override // com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.DrawingTimer.Listener
            public void onTick(int i, int i2) {
                CompletedSegmentListener completedSegmentListener;
                SegmentedProgressBar segmentedProgressBar = SegmentedProgressBar.this;
                float f = segmentedProgressBar.segmentWidth;
                float f2 = (i * SegmentedProgressBar.this.segmentWidth) / i2;
                PropertiesModel propertiesModel = SegmentedProgressBar.this.properties;
                if (propertiesModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("properties");
                    propertiesModel = null;
                }
                segmentedProgressBar.currentSegmentProgressInPx = RangesKt.coerceAtMost(f, f2 + (propertiesModel.getCornerRadius() * 2));
                if (i2 <= i) {
                    SegmentedProgressBar.this.setLastCompletedSegment(SegmentedProgressBar.this.getLastCompletedSegment() + 1);
                    SegmentedProgressBar.this.currentSegmentProgressInPx = 0.0f;
                }
                if (i2 == i && (completedSegmentListener = SegmentedProgressBar.this.segmentCompletedListener) != null) {
                    completedSegmentListener.onSegmentCompleted(SegmentedProgressBar.this.getLastCompletedSegment());
                }
                SegmentedProgressBar.this.invalidate();
            }
        });
    }

    public final void setFillColor(int color) {
        this.fillRectanglePaint = buildPaint(color);
    }

    public final void setLastCompletedSegment(int i) {
        this.lastCompletedSegment = i;
    }

    public final void setSegmentTotalCount(int segmentCount) {
        PropertiesModel propertiesModel = this.properties;
        if (propertiesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("properties");
            propertiesModel = null;
        }
        propertiesModel.setSegmentCount(segmentCount);
    }
}
