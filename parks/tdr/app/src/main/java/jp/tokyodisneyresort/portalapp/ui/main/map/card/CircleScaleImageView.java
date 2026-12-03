package jp.tokyodisneyresort.portalapp.ui.main.map.card;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: CircleScaleImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ,2\u00020\u0001:\u0001-B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R.\u0010+\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "startHeight", "startWidth", "endHeight", "endWidth", "Landroid/animation/Animator;", "g", "(IIII)Landroid/animation/Animator;", "Landroid/graphics/Canvas;", "canvas", "Lza/G;", "onDraw", "(Landroid/graphics/Canvas;)V", "", "d", "Ljava/lang/Float;", "circleRadius", "e", "F", "circleCenterX", "Landroid/graphics/Bitmap;", "f", "Landroid/graphics/Bitmap;", "iconBitmap", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "clipPath", "value", "h", "Ljava/lang/Integer;", "getIcon", "()Ljava/lang/Integer;", "setIcon", "(Ljava/lang/Integer;)V", "icon", "i", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class CircleScaleImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Float circleRadius;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float circleCenterX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Bitmap iconBitmap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Path clipPath;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Integer icon;

    /* JADX INFO: compiled from: CircleScaleImageView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationRepeat", "onAnimationStart", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ float b;
        final /* synthetic */ float c;

        b(float f, float f2) {
            this.b = f;
            this.c = f2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C1346t.f(animation, "animation");
            CircleScaleImageView.this.circleRadius = Float.valueOf(this.b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
            CircleScaleImageView.this.circleRadius = Float.valueOf(this.b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            C1346t.f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            CircleScaleImageView.this.circleRadius = Float.valueOf(this.c);
        }
    }

    /* JADX INFO: compiled from: CircleScaleImageView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/card/CircleScaleImageView$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationRepeat", "onAnimationStart", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ int b;

        c(int i) {
            this.b = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            C1346t.f(animation, "animation");
            CircleScaleImageView.this.circleCenterX = this.b / 2.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C1346t.f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            C1346t.f(animation, "animation");
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView] */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C1346t.f(animation, "animation");
            ?? r1 = CircleScaleImageView.this;
            ((CircleScaleImageView) r1).circleCenterX = r1.getWidth() / 2.0f;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleScaleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(CircleScaleImageView circleScaleImageView, ValueAnimator valueAnimator) {
        C1346t.f(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        circleScaleImageView.circleRadius = (Float) animatedValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(CircleScaleImageView circleScaleImageView, ValueAnimator valueAnimator) {
        C1346t.f(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        C1346t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        circleScaleImageView.circleCenterX = ((Float) animatedValue).floatValue();
    }

    public final Animator g(int startHeight, int startWidth, int endHeight, int endWidth) {
        float fMax;
        float fMin;
        ValueAnimator valueAnimatorOfFloat;
        char c2;
        char c3;
        ValueAnimator valueAnimatorOfFloat2;
        AnimatorSet animatorSet = new AnimatorSet();
        if (startWidth < endWidth) {
            fMax = Math.min(startHeight, startWidth) / 2.0f;
            float fMin2 = Math.min(endHeight, endWidth) / 2.0f;
            float fMax2 = Math.max(endHeight, endWidth) / ((float) Math.sqrt(2.0d));
            this.circleRadius = Float.valueOf(fMax);
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fMax, (fMax + fMin2) / 2.0f, fMin2, fMax2);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            valueAnimatorOfFloat2 = ValueAnimator.ofFloat(startWidth / 2.0f, endWidth / 2.0f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
            fMin = fMax2;
            c2 = 1;
            c3 = 0;
        } else {
            fMax = Math.max(startHeight, startWidth) / ((float) Math.sqrt(2.0d));
            float fMin3 = Math.min(startHeight, startWidth) / 2.0f;
            fMin = Math.min(endHeight, endWidth) / 2.0f;
            this.circleRadius = Float.valueOf(fMax);
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fMax, fMin3, (fMin3 + fMin) / 2.0f, fMin);
            c2 = 1;
            c3 = 0;
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat2 = ValueAnimator.ofFloat(startWidth / 2.0f, endWidth / 2.0f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s9.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircleScaleImageView.h(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(fMin, fMax));
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s9.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircleScaleImageView.i(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new c(endWidth));
        Animator[] animatorArr = new Animator[2];
        animatorArr[c3] = valueAnimatorOfFloat;
        animatorArr[c2] = valueAnimatorOfFloat2;
        animatorSet.playTogether(animatorArr);
        return animatorSet;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        C1346t.f(canvas, "canvas");
        if (getDrawable() == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.circleCenterX == 0.0f) {
            this.circleCenterX = getWidth() / 2.0f;
        }
        Float f = this.circleRadius;
        if (f != null) {
            float fFloatValue = f.floatValue();
            this.clipPath.reset();
            this.clipPath.addCircle(this.circleCenterX, getHeight() / 2.0f, fFloatValue, Path.Direction.CCW);
            canvas.clipPath(this.clipPath);
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setIcon(Integer num) {
        this.icon = num;
        if (num != null) {
            this.iconBitmap = BitmapFactory.decodeResource(getResources(), num.intValue());
        }
    }

    public /* synthetic */ CircleScaleImageView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleScaleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.clipPath = new Path();
    }
}
