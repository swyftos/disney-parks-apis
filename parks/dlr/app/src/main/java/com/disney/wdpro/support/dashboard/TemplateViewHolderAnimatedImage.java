package com.disney.wdpro.support.dashboard;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0014\u0010\r\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderAnimatedImage;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "heroImageView", "Lcom/disney/wdpro/support/dashboard/HeroImageView;", "bind", "", "cardViewItem", "onViewAttached", "clearLottieAnimationOnViewRecycled", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderAnimatedImage extends ViewHolder<CardViewItem<AnimatedImageCardItem>> {
    public static final int $stable = 8;

    @Nullable
    private final HeroImageView heroImageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateViewHolderAnimatedImage(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.heroImageView = view instanceof HeroImageView ? (HeroImageView) view : null;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<AnimatedImageCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        AnimatedImageCardItem animatedImageCardItem = (AnimatedImageCardItem) cardViewItem.getCardItem();
        HeroImageView heroImageView = this.heroImageView;
        if (heroImageView != null) {
            HeroImageView.setImage$default(heroImageView, animatedImageCardItem, 0, 2, null);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        LottieAnimationView lottieAnimationView;
        super.clearLottieAnimationOnViewRecycled();
        HeroImageView heroImageView = this.heroImageView;
        if (heroImageView == null || (lottieAnimationView = heroImageView.lottieAnimationView()) == null) {
            return;
        }
        clearLottieAnimationOnViewRecycled(lottieAnimationView);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(@NotNull CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HeroImageView heroImageView = this.heroImageView;
        playAnimation(cardViewItem, heroImageView != null ? heroImageView.lottieAnimationView() : null);
    }
}
