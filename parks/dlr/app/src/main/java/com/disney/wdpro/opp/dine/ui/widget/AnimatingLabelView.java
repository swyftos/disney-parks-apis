package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import be.i0;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.databinding.OppDineRestaurantIconAnimationWithLabelBinding;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0016\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0011J\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010)R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)R\u0014\u0010.\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00102\u001a\u0002018\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108¨\u0006:"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", OppStringUtils.EMPTY_STRING, "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbe/j;", "composition", OppStringUtils.EMPTY_STRING, "animateEnterMapIcon", "(Lbe/j;)V", "animateMapIcon", "()V", OppStringUtils.EMPTY_STRING, "srcAnimation", "height", "width", "setLottieCompositionOrAnimation", "(Lbe/j;Ljava/lang/String;II)V", "Landroid/animation/AnimatorSet;", "animatorExpandLabel", "()Landroid/animation/AnimatorSet;", "createExitAnimation", "Lcom/disney/wdpro/opp/dine/databinding/OppDineRestaurantIconAnimationWithLabelBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineRestaurantIconAnimationWithLabelBinding;", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "iconView", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "Landroid/view/View;", "mainView", "Landroid/view/View;", "collapsedSize", "I", "expandedSize", "expandedWithExtraSize", "iconMapHeight", "iconMapWidth", "mapReenterLottieFile", "Ljava/lang/String;", "mapFullLottieFile", OppStringUtils.EMPTY_STRING, "alphaDefaultValue", "F", "Lcom/disney/wdpro/support/accessibility/d;", "contentDescriptionBuilder", "Lcom/disney/wdpro/support/accessibility/d;", "mapReenterLottieComposition", "Lbe/j;", "mapFullLottieComposition", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatingLabelView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n105#2,17:146\n105#2,17:164\n105#2,17:181\n105#2,17:198\n115#2,7:215\n1#3:163\n*S KotlinDebug\n*F\n+ 1 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n75#1:146,17\n82#1:164,17\n89#1:181,17\n96#1:198,17\n129#1:215,7\n*E\n"})
public final class AnimatingLabelView extends FrameLayout {
    public static final int $stable = 8;
    private final float alphaDefaultValue;

    @NotNull
    private final OppDineRestaurantIconAnimationWithLabelBinding binding;
    private final int collapsedSize;

    @NotNull
    private final com.disney.wdpro.support.accessibility.d contentDescriptionBuilder;
    private final int expandedSize;
    private final int expandedWithExtraSize;
    private final int iconMapHeight;
    private final int iconMapWidth;

    @NotNull
    private final AnimatingIconView iconView;

    @NotNull
    private final TextView labelTextView;

    @NotNull
    private final View mainView;

    @Nullable
    private be.j mapFullLottieComposition;

    @NotNull
    private final String mapFullLottieFile;

    @Nullable
    private be.j mapReenterLottieComposition;

    @NotNull
    private final String mapReenterLottieFile;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingLabelView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateEnterMapIcon$lambda$1$0(AnimatingLabelView animatingLabelView, be.j jVar) {
        animatingLabelView.mapReenterLottieComposition = jVar;
        if (jVar != null) {
            animatingLabelView.animateEnterMapIcon(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateMapIcon() {
        setLottieCompositionOrAnimation(this.mapFullLottieComposition, this.mapFullLottieFile, this.iconMapHeight, this.iconMapWidth);
        this.iconView.playAnimation();
    }

    private final void setLottieCompositionOrAnimation(be.j composition, String srcAnimation, int height, int width) {
        if (composition != null) {
            this.iconView.setLottieCompositionAndSize(composition, height, width);
        } else {
            this.iconView.setLottieSrcAndSize(srcAnimation, height, width);
        }
    }

    public final void animateEnterMapIcon() {
        be.j jVar = this.mapReenterLottieComposition;
        if (jVar != null) {
            animateEnterMapIcon(jVar);
        } else {
            be.j.b.a(getContext(), this.mapReenterLottieFile, new i0() { // from class: com.disney.wdpro.opp.dine.ui.widget.a
                public final void a(be.j jVar2) {
                    AnimatingLabelView.animateEnterMapIcon$lambda$1$0(this.a, jVar2);
                }
            });
        }
    }

    @NotNull
    public final AnimatorSet animatorExpandLabel() {
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView$animatorExpandLabel$lambda$0$$inlined$createAnimatorSingleAction$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ViewExtKt.j(this.this$0.mainView);
                ViewExtKt.j(this.this$0.labelTextView);
                this.this$0.iconView.scaleUp();
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        ValueAnimator duration = ViewAnimationExtensionKt.animatorCircleAlpha(this.iconView, this.alphaDefaultValue, 1.0f).setDuration(300L);
        duration.setStartDelay(500L);
        Unit unit = Unit.INSTANCE;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt2);
        valueAnimatorOfInt2.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView$animatorExpandLabel$lambda$0$$inlined$createAnimatorSingleAction$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.this$0.labelTextView.setAlpha(1.0f);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt2, "apply(...)");
        ValueAnimator duration2 = ViewAnimationExtensionKt.animatorWidth(this.labelTextView, this.collapsedSize, this.expandedWithExtraSize).setDuration(800L);
        ValueAnimator duration3 = ViewAnimationExtensionKt.animatorWidth(this.labelTextView, this.expandedWithExtraSize, this.expandedSize).setDuration(200L);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt3);
        valueAnimatorOfInt3.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView$animatorExpandLabel$lambda$0$$inlined$createAnimatorSingleAction$3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.this$0.animateMapIcon();
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt3, "apply(...)");
        ValueAnimator duration4 = ViewAnimationExtensionKt.animatorWidth(this.labelTextView, this.expandedSize, this.expandedWithExtraSize).setDuration(200L);
        duration4.setStartDelay(2500L);
        ValueAnimator duration5 = ViewAnimationExtensionKt.animatorWidth(this.labelTextView, this.expandedWithExtraSize, this.collapsedSize).setDuration(300L);
        ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt4);
        valueAnimatorOfInt4.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView$animatorExpandLabel$lambda$0$$inlined$createAnimatorSingleAction$4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.this$0.labelTextView.setAlpha(AnimUtils.SCALE_DOWN);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt4, "apply(...)");
        animatorSet.playSequentially(valueAnimatorOfInt, duration, valueAnimatorOfInt2, duration2, duration3, valueAnimatorOfInt3, duration4, duration5, valueAnimatorOfInt4, ViewAnimationExtensionKt.animatorCircleAlpha(this.iconView, 1.0f, this.alphaDefaultValue).setDuration(500L));
        return animatorSet;
    }

    @NotNull
    public final AnimatorSet createExitAnimation() {
        AnimatorSet animatorSetCreateExitAnimation = this.iconView.createExitAnimation();
        animatorSetCreateExitAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView$createExitAnimation$lambda$0$$inlined$addOnEndAnimationListener$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ViewExtKt.i(this.this$0.mainView);
            }
        });
        return animatorSetCreateExitAnimation;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        OppDineRestaurantIconAnimationWithLabelBinding oppDineRestaurantIconAnimationWithLabelBindingInflate = OppDineRestaurantIconAnimationWithLabelBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(oppDineRestaurantIconAnimationWithLabelBindingInflate, "inflate(...)");
        this.binding = oppDineRestaurantIconAnimationWithLabelBindingInflate;
        TextView textView = oppDineRestaurantIconAnimationWithLabelBindingInflate.oppDineRestaurantIconLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "oppDineRestaurantIconLabel");
        this.labelTextView = textView;
        AnimatingIconView animatingIconView = oppDineRestaurantIconAnimationWithLabelBindingInflate.oppDineRestaurantIcon;
        Intrinsics.checkNotNullExpressionValue(animatingIconView, "oppDineRestaurantIcon");
        this.iconView = animatingIconView;
        FrameLayout root = oppDineRestaurantIconAnimationWithLabelBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mainView = root;
        this.collapsedSize = getResources().getDimensionPixelSize(R.dimen.opp_dine_restaurant_icon_label_collapsed_size);
        this.expandedSize = getResources().getDimensionPixelSize(R.dimen.opp_dine_restaurant_icon_label_expanded_size);
        this.expandedWithExtraSize = getResources().getDimensionPixelSize(R.dimen.opp_dine_restaurant_icon_label_expanded_extra_size);
        this.iconMapHeight = getResources().getDimensionPixelSize(R.dimen.opp_dine_restaurant_icon_map_height);
        this.iconMapWidth = getResources().getDimensionPixelSize(R.dimen.opp_dine_restaurant_icon_map_width);
        this.mapReenterLottieFile = "lottie_anim/opp_dine_restaurant_icon_map_reenter.json";
        this.mapFullLottieFile = "lottie_anim/opp_dine_restaurant_icon_map_full.json";
        this.alphaDefaultValue = 0.75f;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        this.contentDescriptionBuilder = dVar;
        dVar.k(R.string.opp_dine_restaurant_icon_map_label_content_description).k(R.string.opp_dine_accessibility_button_suffix);
        root.setContentDescription(dVar.p());
        be.j.b.a(getContext(), "lottie_anim/opp_dine_restaurant_icon_map_reenter.json", new i0() { // from class: com.disney.wdpro.opp.dine.ui.widget.b
            public final void a(be.j jVar) {
                this.a.mapReenterLottieComposition = jVar;
            }
        });
        be.j.b.a(getContext(), "lottie_anim/opp_dine_restaurant_icon_map_full.json", new i0() { // from class: com.disney.wdpro.opp.dine.ui.widget.c
            public final void a(be.j jVar) {
                this.a.mapFullLottieComposition = jVar;
            }
        });
    }

    private final void animateEnterMapIcon(be.j composition) {
        ViewExtKt.j(this.mainView);
        setLottieCompositionOrAnimation(composition, this.mapReenterLottieFile, this.iconMapHeight, this.iconMapWidth);
        this.iconView.performEnterAnimation();
    }

    public /* synthetic */ AnimatingLabelView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
