package jp.tokyodisneyresort.portalapp.ui.ticket;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;
import jp.tokyodisneyresort.portalapp.ui.ticket.BrightTextView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: BrightTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u0000 #2\u00020\u0001:\u0001$B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0016\u0010 \u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0016\u0010\"\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "Lza/G;", "onDraw", "(Landroid/graphics/Canvas;)V", "s", "()V", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "thickLightPaint", "i", "thinLightPaint", "", "j", "F", "thickLightOffset", "k", "thinLightOffset", "l", "thickLightThickness", "m", "thinLightThickness", "n", "lightSpace", "o", "gap", "p", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrightTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint thickLightPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint thinLightPaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float thickLightOffset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float thinLightOffset;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float thickLightThickness;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float thinLightThickness;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float lightSpace;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float gap;

    /* JADX INFO: compiled from: BrightTextView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView$b", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BrightTextView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            BrightTextView.this.s();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        Paint paint = new Paint();
        this.thickLightPaint = paint;
        Paint paint2 = new Paint();
        this.thinLightPaint = paint2;
        float f10 = getResources().getDisplayMetrics().density;
        float f11 = 8 * f10;
        float f12 = 2;
        this.thickLightOffset = (-f11) / f12;
        this.thickLightThickness = f11;
        float f13 = 3 * f10;
        this.thinLightOffset = (-f13) / f12;
        this.thinLightThickness = f13;
        this.lightSpace = 4 * f10;
        paint.setColor(-1);
        paint.setAntiAlias(false);
        paint.setStrokeWidth(f11);
        paint2.setColor(-1);
        paint2.setAntiAlias(false);
        paint2.setStrokeWidth(f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(BrightTextView brightTextView, float f10, float f11, float f12, ValueAnimator it) {
        C4448t.f(it, "it");
        Object animatedValue = it.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        brightTextView.thickLightOffset = fFloatValue;
        brightTextView.thinLightOffset = fFloatValue - ((f10 + f11) + f12);
        brightTextView.invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        C4448t.f(canvas, "canvas");
        super.onDraw(canvas);
        float height = getHeight();
        float f10 = this.thickLightOffset;
        float f11 = this.thinLightOffset;
        float f12 = this.gap;
        canvas.drawLine(f10, 0.0f, f10 - f12, height, this.thickLightPaint);
        canvas.drawLine(f11, 0.0f, f11 - f12, height, this.thinLightPaint);
    }

    public final void s() {
        int width = getWidth();
        if (width <= 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new b());
            return;
        }
        float f10 = this.thickLightThickness;
        float f11 = this.thinLightThickness;
        final float f12 = this.lightSpace;
        float f13 = 2;
        final float f14 = f10 / f13;
        final float f15 = f11 / f13;
        float fTan = (float) (Math.tan(Math.toRadians(10.0d)) * ((double) getHeight()));
        this.gap = fTan;
        float f16 = width;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-f14, f16 + f14 + f12 + f11 + fTan);
        valueAnimatorOfFloat.setDuration((long) (((f16 + f10 + f12 + f11 + fTan) * 2.0f) + 0.5f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qa.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BrightTextView.t(this.f50456a, f14, f12, f15, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
