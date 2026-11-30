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
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppDineViewUtils;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.databinding.OppDineRestaurantIconAnimationBinding;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010#R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", OppStringUtils.EMPTY_STRING, "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "height", "width", OppStringUtils.EMPTY_STRING, "setLottieLayoutParams", "(II)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", OppStringUtils.EMPTY_STRING, "alpha", "setCircleAlpha", "(F)V", "Lbe/j;", "composition", "setLottieCompositionAndSize", "(Lbe/j;II)V", OppStringUtils.EMPTY_STRING, "src", "setLottieSrcAndSize", "(Ljava/lang/String;II)V", "Landroid/animation/AnimatorSet;", "createExitAnimation", "()Landroid/animation/AnimatorSet;", "performEnterAnimation", "()V", "scaleUp", "playAnimation", "Lcom/disney/wdpro/opp/dine/databinding/OppDineRestaurantIconAnimationBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineRestaurantIconAnimationBinding;", "Landroid/view/View;", "mainView", "Landroid/view/View;", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "circleBackground", "Landroid/widget/ImageView;", "imgView", "Landroid/widget/ImageView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatingIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatingIconView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n*L\n1#1,133:1\n1#2:134\n115#3,7:135\n*S KotlinDebug\n*F\n+ 1 AnimatingIconView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView\n*L\n105#1:135,7\n*E\n"})
public final class AnimatingIconView extends FrameLayout {
    public static final int $stable = 8;

    @NotNull
    private final OppDineRestaurantIconAnimationBinding binding;

    @NotNull
    private final View circleBackground;

    @NotNull
    private final ImageView imgView;

    @NotNull
    private final LottieAnimationView lottieView;

    @NotNull
    private final View mainView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingIconView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setLottieLayoutParams(int height, int width) {
        ViewGroup.LayoutParams layoutParams = this.lottieView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = height;
        layoutParams2.width = width;
        this.lottieView.setLayoutParams(layoutParams2);
    }

    @NotNull
    public final AnimatorSet createExitAnimation() {
        AnimatorSet animatorSetScaleSequentially = ViewAnimationExtensionKt.scaleSequentially(this.mainView, TuplesKt.to(Float.valueOf(1.0f), 0L), TuplesKt.to(Float.valueOf(1.08f), 300L), TuplesKt.to(Float.valueOf(AnimUtils.SCALE_DOWN), 300L));
        animatorSetScaleSequentially.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.AnimatingIconView$createExitAnimation$lambda$0$$inlined$addOnEndAnimationListener$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ViewExtKt.i(this.this$0.mainView);
            }
        });
        return animatorSetScaleSequentially;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (ViewExtensionKt.isVisible(this.lottieView)) {
            OppDineViewUtils.scaleLottieAnimationView(this.lottieView);
        }
    }

    public final void performEnterAnimation() {
        scaleUp();
        this.lottieView.u();
    }

    public final void playAnimation() {
        this.lottieView.u();
    }

    public final void scaleUp() {
        ViewExtKt.j(this.mainView);
        ViewAnimationExtensionKt.scaleSequentially(this.mainView, TuplesKt.to(Float.valueOf(AnimUtils.SCALE_DOWN), 0L), TuplesKt.to(Float.valueOf(1.08f), 200L), TuplesKt.to(Float.valueOf(0.98f), 80L), TuplesKt.to(Float.valueOf(1.01f), 50L), TuplesKt.to(Float.valueOf(1.0f), 200L)).start();
    }

    public final void setCircleAlpha(float alpha) {
        this.circleBackground.setAlpha(alpha);
    }

    public final void setLottieCompositionAndSize(@NotNull be.j composition, int height, int width) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        this.lottieView.setComposition(composition);
        setLottieLayoutParams(height, width);
    }

    public final void setLottieSrcAndSize(@NotNull String src, int height, int width) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.lottieView.setAnimationFromJson(src);
        setLottieLayoutParams(height, width);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingIconView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingIconView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingIconView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        OppDineRestaurantIconAnimationBinding oppDineRestaurantIconAnimationBindingInflate = OppDineRestaurantIconAnimationBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(oppDineRestaurantIconAnimationBindingInflate, "inflate(...)");
        this.binding = oppDineRestaurantIconAnimationBindingInflate;
        FrameLayout root = oppDineRestaurantIconAnimationBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mainView = root;
        LottieAnimationView lottieAnimationView = oppDineRestaurantIconAnimationBindingInflate.oppDineRestaurantIconLottieView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "oppDineRestaurantIconLottieView");
        this.lottieView = lottieAnimationView;
        FrameLayout frameLayout = oppDineRestaurantIconAnimationBindingInflate.oppDineRestaurantIconCircleBackground;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "oppDineRestaurantIconCircleBackground");
        this.circleBackground = frameLayout;
        ImageView imageView = oppDineRestaurantIconAnimationBindingInflate.oppDineRestaurantIconImageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "oppDineRestaurantIconImageView");
        this.imgView = imageView;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AnimatingIconView, i, i2);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.AnimatingIconView_lottie_src);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.AnimatingIconView_img_src);
            if (string != null) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(typedArrayObtainStyledAttributes.getResourceId(R.styleable.AnimatingIconView_lottie_height, R.dimen.margin_normal));
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(typedArrayObtainStyledAttributes.getResourceId(R.styleable.AnimatingIconView_lottie_width, R.dimen.margin_normal));
                ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = dimensionPixelSize;
                layoutParams2.width = dimensionPixelSize2;
                lottieAnimationView.setLayoutParams(layoutParams2);
                lottieAnimationView.setAnimation(string);
            } else if (drawable != null) {
                ViewExtKt.i(lottieAnimationView);
                ViewExtKt.j(imageView);
                imageView.setImageDrawable(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
            ViewExtensionKt.scaleDown(root);
        }
    }

    public /* synthetic */ AnimatingIconView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
