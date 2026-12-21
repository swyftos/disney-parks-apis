package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.a;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;
import jp.tokyodisneyresort.portalapp.utils.C4390t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: CircleProgressView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 K2\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0016\u0010%\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010!R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\"\u00102\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00107\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R(\u0010?\u001a\b\u0012\u0004\u0012\u00020\n088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0014\u0010J\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010E¨\u0006L"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/CircleProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "b", "()V", "measureSpec", "c", "(I)I", "", "getProgressAngle", "()F", "invalidate", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/text/TextPaint;", "a", "Landroid/text/TextPaint;", "textPaint", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "progressPaint", "progressBackgroundPaint", "d", "innerCirclePaint", "Landroid/graphics/RectF;", "e", "Landroid/graphics/RectF;", "finishedOuterRect", "f", "unfinishedOuterRect", "g", "I", "getMaxSize", "()I", "setMaxSize", "(I)V", "maxSize", "value", "h", "getProgress", "setProgress", "progress", "Lkotlin/Function0;", "i", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "", "j", "Z", "isCompleted", "k", "F", "countTextSize", "l", "progressStrokeWidth", "m", "minSize", "n", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CircleProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextPaint textPaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Paint progressPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Paint progressBackgroundPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Paint innerCirclePaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RectF finishedOuterRect;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RectF unfinishedOuterRect;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int maxSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int progress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a<G> onCompletionListener;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isCompleted;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float countTextSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final float progressStrokeWidth;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final float minSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    private final void b() {
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(androidx.core.content.a.c(getContext(), R$color.f37726b4));
        textPaint.setTextSize(this.countTextSize);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setAntiAlias(true);
        this.textPaint = textPaint;
        Paint paint = new Paint();
        paint.setColor(androidx.core.content.a.c(getContext(), R$color.f37725b3));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.progressStrokeWidth);
        paint.setAntiAlias(true);
        this.progressPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(androidx.core.content.a.c(getContext(), R$color.f37728g2));
        paint2.setStyle(style);
        paint2.setStrokeWidth(this.progressStrokeWidth);
        paint2.setAntiAlias(true);
        this.progressBackgroundPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(0);
        paint3.setAntiAlias(true);
        this.innerCirclePaint = paint3;
    }

    private final int c(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return size;
        }
        int i10 = (int) this.minSize;
        return mode == Integer.MIN_VALUE ? Math.min(i10, size) : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d() {
        return G.f62060a;
    }

    private final float getProgressAngle() {
        return (this.progress / this.maxSize) * 360.0f;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final a<G> getOnCompletionListener() {
        return this.onCompletionListener;
    }

    public final int getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        b();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        C4448t.f(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.finishedOuterRect;
        float f10 = this.progressStrokeWidth;
        rectF.set(f10, f10, getWidth() - this.progressStrokeWidth, getHeight() - this.progressStrokeWidth);
        RectF rectF2 = this.unfinishedOuterRect;
        float f11 = this.progressStrokeWidth;
        rectF2.set(f11, f11, getWidth() - this.progressStrokeWidth, getHeight() - this.progressStrokeWidth);
        float width = getWidth() - this.progressStrokeWidth;
        float width2 = canvas.getWidth() / 2.0f;
        float height = canvas.getHeight() / 2.0f;
        Paint paint3 = this.innerCirclePaint;
        TextPaint textPaint = null;
        if (paint3 == null) {
            C4448t.w("innerCirclePaint");
            paint3 = null;
        }
        canvas.drawCircle(width2, height, width, paint3);
        RectF rectF3 = this.unfinishedOuterRect;
        Paint paint4 = this.progressBackgroundPaint;
        if (paint4 == null) {
            C4448t.w("progressBackgroundPaint");
            paint = null;
        } else {
            paint = paint4;
        }
        canvas.drawArc(rectF3, -90.0f, 360.0f, false, paint);
        RectF rectF4 = this.finishedOuterRect;
        float progressAngle = getProgressAngle();
        Paint paint5 = this.progressPaint;
        if (paint5 == null) {
            C4448t.w("progressPaint");
            paint2 = null;
        } else {
            paint2 = paint5;
        }
        canvas.drawArc(rectF4, -90.0f, progressAngle, false, paint2);
        if (this.isCompleted) {
            return;
        }
        String str = this.progress + "/" + this.maxSize;
        TextPaint textPaint2 = this.textPaint;
        if (textPaint2 == null) {
            C4448t.w("textPaint");
            textPaint2 = null;
        }
        float fDescent = textPaint2.descent();
        TextPaint textPaint3 = this.textPaint;
        if (textPaint3 == null) {
            C4448t.w("textPaint");
            textPaint3 = null;
        }
        float fAscent = fDescent + textPaint3.ascent();
        float width3 = canvas.getWidth();
        TextPaint textPaint4 = this.textPaint;
        if (textPaint4 == null) {
            C4448t.w("textPaint");
            textPaint4 = null;
        }
        float fMeasureText = (width3 - textPaint4.measureText(str)) / 2.0f;
        float width4 = (canvas.getWidth() - fAscent) / 2.0f;
        TextPaint textPaint5 = this.textPaint;
        if (textPaint5 == null) {
            C4448t.w("textPaint");
        } else {
            textPaint = textPaint5;
        }
        canvas.drawText(str, fMeasureText, width4, textPaint);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(c(widthMeasureSpec), c(heightMeasureSpec));
    }

    public final void setMaxSize(int i10) {
        this.maxSize = i10;
    }

    public final void setOnCompletionListener(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }

    public final void setProgress(int i10) {
        if (this.progress == i10) {
            return;
        }
        this.progress = i10;
        if (i10 >= this.maxSize && !this.isCompleted) {
            this.isCompleted = true;
            this.onCompletionListener.invoke();
        }
        invalidate();
    }

    public /* synthetic */ CircleProgressView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.finishedOuterRect = new RectF();
        this.unfinishedOuterRect = new RectF();
        this.onCompletionListener = new a() { // from class: K8.j
            @Override // Ka.a
            public final Object invoke() {
                return CircleProgressView.d();
            }
        };
        this.countTextSize = C4390t.c(context, 13);
        this.progressStrokeWidth = C4390t.c(context, 4);
        this.minSize = C4390t.c(context, 74);
        b();
    }
}
