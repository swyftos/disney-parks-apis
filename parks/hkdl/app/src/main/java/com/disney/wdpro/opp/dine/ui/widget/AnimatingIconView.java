package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import iy.m;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.l;
import ud.j;
import v00.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010#R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "height", "width", "", "g", "(II)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "alpha", "setCircleAlpha", "(F)V", "Lud/j;", "composition", "f", "(Lud/j;II)V", "", "src", "h", "(Ljava/lang/String;II)V", "Landroid/animation/AnimatorSet;", "b", "()Landroid/animation/AnimatorSet;", "c", "()V", "e", "d", "Liy/m;", "binding", "Liy/m;", "Landroid/view/View;", "mainView", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "circleBackground", "Landroid/widget/ImageView;", "imgView", "Landroid/widget/ImageView;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatingIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatingIconView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n*L\n1#1,133:1\n1#2:134\n115#3,7:135\n*S KotlinDebug\n*F\n+ 1 AnimatingIconView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView\n*L\n105#1:135,7\n*E\n"})
public final class AnimatingIconView extends FrameLayout {
    private final m binding;
    private final View circleBackground;
    private final ImageView imgView;
    private final LottieAnimationView lottieView;
    private final View mainView;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/ui/widget/AnimatingIconView$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 AnimatingIconView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView\n*L\n1#1,201:1\n105#2:202\n*E\n"})
    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ViewExtKt.f(AnimatingIconView.this.mainView);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void g(int height, int width) {
        ViewGroup.LayoutParams layoutParams = this.lottieView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = height;
        layoutParams2.width = width;
        this.lottieView.setLayoutParams(layoutParams2);
    }

    public final AnimatorSet b() {
        AnimatorSet animatorSetJ = u00.f.j(this.mainView, TuplesKt.to(Float.valueOf(1.0f), 0L), TuplesKt.to(Float.valueOf(1.08f), 300L), TuplesKt.to(Float.valueOf(0.0f), 300L));
        animatorSetJ.addListener(new a());
        return animatorSetJ;
    }

    public final void c() {
        e();
        this.lottieView.t();
    }

    public final void d() {
        this.lottieView.t();
    }

    public final void e() {
        ViewExtKt.g(this.mainView);
        u00.f.j(this.mainView, TuplesKt.to(Float.valueOf(0.0f), 0L), TuplesKt.to(Float.valueOf(1.08f), 200L), TuplesKt.to(Float.valueOf(0.98f), 80L), TuplesKt.to(Float.valueOf(1.01f), 50L), TuplesKt.to(Float.valueOf(1.0f), 200L)).start();
    }

    public final void f(j composition, int height, int width) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        this.lottieView.setComposition(composition);
        g(height, width);
    }

    public final void h(String src, int height, int width) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.lottieView.setAnimationFromJson(src);
        g(height, width);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (u00.g.c(this.lottieView)) {
            i.b(this.lottieView);
        }
    }

    public final void setCircleAlpha(float alpha) {
        this.circleBackground.setAlpha(alpha);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingIconView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        m mVarC = m.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(mVarC, "inflate(...)");
        this.binding = mVarC;
        FrameLayout root = mVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mainView = root;
        LottieAnimationView lottieAnimationView = mVarC.oppDineRestaurantIconLottieView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "oppDineRestaurantIconLottieView");
        this.lottieView = lottieAnimationView;
        FrameLayout frameLayout = mVarC.oppDineRestaurantIconCircleBackground;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "oppDineRestaurantIconCircleBackground");
        this.circleBackground = frameLayout;
        ImageView imageView = mVarC.oppDineRestaurantIconImageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "oppDineRestaurantIconImageView");
        this.imgView = imageView;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.AnimatingIconView, i, i2);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(l.AnimatingIconView_lottie_src);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(l.AnimatingIconView_img_src);
            if (string != null) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(typedArrayObtainStyledAttributes.getResourceId(l.AnimatingIconView_lottie_height, rx.c.margin_normal));
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(typedArrayObtainStyledAttributes.getResourceId(l.AnimatingIconView_lottie_width, rx.c.margin_normal));
                ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = dimensionPixelSize;
                layoutParams2.width = dimensionPixelSize2;
                lottieAnimationView.setLayoutParams(layoutParams2);
                lottieAnimationView.setAnimation(string);
            } else if (drawable != null) {
                ViewExtKt.f(lottieAnimationView);
                ViewExtKt.g(imageView);
                imageView.setImageDrawable(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
            u00.g.d(root);
        }
    }

    public /* synthetic */ AnimatingIconView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
