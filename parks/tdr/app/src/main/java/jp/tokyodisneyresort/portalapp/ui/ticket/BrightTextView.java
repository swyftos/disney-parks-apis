package jp.tokyodisneyresort.portalapp.ui.ticket;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;
import jp.tokyodisneyresort.portalapp.ui.ticket.BrightTextView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: BrightTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u0000 #2\u00020\u0001:\u0001$B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0016\u0010 \u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0016\u0010\"\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "Lza/G;", "onDraw", "(Landroid/graphics/Canvas;)V", "s", "()V", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "thickLightPaint", "i", "thinLightPaint", "", "j", "F", "thickLightOffset", "k", "thinLightOffset", "l", "thickLightThickness", "m", "thinLightThickness", "n", "lightSpace", "o", "gap", "p", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class BrightTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Paint thickLightPaint;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Paint thinLightPaint;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float thickLightOffset;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float thinLightOffset;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float thickLightThickness;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float thinLightThickness;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float lightSpace;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float gap;

    /* JADX INFO: compiled from: BrightTextView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView$b", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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
    /* JADX WARN: Multi-variable type inference failed */
    public BrightTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        C1346t.f(context, "context");
        C1346t.f(attrs, "attrs");
        Paint paint = new Paint();
        this.thickLightPaint = paint;
        Paint paint2 = new Paint();
        this.thinLightPaint = paint2;
        float f = getResources().getDisplayMetrics().density;
        float f2 = 8 * f;
        float f3 = 2;
        this.thickLightOffset = (-f2) / f3;
        this.thickLightThickness = f2;
        float f4 = 3 * f;
        this.thinLightOffset = (-f4) / f3;
        this.thinLightThickness = f4;
        this.lightSpace = 4 * f;
        paint.setColor(-1);
        paint.setAntiAlias(false);
        paint.setStrokeWidth(f2);
        paint2.setColor(-1);
        paint2.setAntiAlias(false);
        paint2.setStrokeWidth(f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void t(BrightTextView brightTextView, float f, float f2, float f3, ValueAnimator it) {
        C1346t.f(it, "it");
        Object animatedValue = it.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        brightTextView.thickLightOffset = fFloatValue;
        brightTextView.thinLightOffset = fFloatValue - ((f + f2) + f3);
        brightTextView.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        C1346t.f(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        float height = getHeight();
        float f = this.thickLightOffset;
        float f2 = this.thinLightOffset;
        float f3 = this.gap;
        canvas.drawLine(f, 0.0f, f - f3, height, this.thickLightPaint);
        canvas.drawLine(f2, 0.0f, f2 - f3, height, this.thinLightPaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        int width = getWidth();
        if (width <= 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new b());
            return;
        }
        float f = this.thickLightThickness;
        float f2 = this.thinLightThickness;
        final float f3 = this.lightSpace;
        float f4 = 2;
        final float f5 = f / f4;
        final float f6 = f2 / f4;
        float fTan = (float) (Math.tan(Math.toRadians(10.0d)) * ((double) getHeight()));
        this.gap = fTan;
        float f7 = width;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-f5, f7 + f5 + f3 + f2 + fTan);
        valueAnimatorOfFloat.setDuration((long) (((f7 + f + f3 + f2 + fTan) * 2.0f) + 0.5f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ra.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BrightTextView.t(this.a, f5, f3, f6, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
