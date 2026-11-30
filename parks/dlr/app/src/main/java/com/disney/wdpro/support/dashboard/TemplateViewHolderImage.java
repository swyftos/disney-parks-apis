package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0014\u0010\u0016\u001a\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderImage;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ImageCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "tmpImageBackground", "Landroidx/constraintlayout/widget/ConstraintLayout;", "tmpImagePlaceholderIcon", "Landroid/widget/TextView;", "tmpimageImgvw", "Lcom/airbnb/lottie/LottieAnimationView;", "bind", "", "cardViewItem", "onViewAttached", "clearLottieAnimationOnViewRecycled", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderImage extends ViewHolder<CardViewItem<ImageCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;
    private final Context ctx;

    @NotNull
    private final ConstraintLayout tmpImageBackground;

    @NotNull
    private final TextView tmpImagePlaceholderIcon;

    @NotNull
    private final LottieAnimationView tmpimageImgvw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderImage(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.tmp_image_background);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.tmpImageBackground = constraintLayoutFindViewById;
        View viewFindViewById = view.findViewById(h70.g.tmp_image_placeholder_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpImagePlaceholderIcon = (TextView) viewFindViewById;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g.tmpimage_imgvw);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.tmpimageImgvw = lottieAnimationViewFindViewById;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<ImageCardItem> cardViewItem) {
        String accessibilityText;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.g0) this).itemView;
        ImageCardItem imageCardItem = (ImageCardItem) cardViewItem.getCardItem();
        Integer height = imageCardItem.getHeight();
        if (height != null) {
            this.tmpimageImgvw.getLayoutParams().height = e0.d(height.intValue(), ((RecyclerView.g0) this).itemView.getContext());
        }
        CTA moduleCta = imageCardItem.getModuleCta();
        if (moduleCta != null) {
            View view2 = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            super.setupAction(view2, moduleCta, this.actionHandler);
        }
        ImageDefinition imageDefinition = imageCardItem.getImageDefinition();
        if (imageDefinition != null) {
            if (imageDefinition.getPlaceHolderPeptasia() != null) {
                this.tmpImagePlaceholderIcon.setVisibility(0);
                this.tmpImagePlaceholderIcon.setText(imageDefinition.getPlaceHolderPeptasia());
                TextView textView = this.tmpImagePlaceholderIcon;
                Context context = this.ctx;
                Integer placeHolderPeptasiaColor = imageDefinition.getPlaceHolderPeptasiaColor();
                textView.setTextColor(e0.a(context, placeHolderPeptasiaColor != null ? placeHolderPeptasiaColor.intValue() : 0, imageDefinition.getPlaceHolderPeptasiaColorHex(), h70.c.hub_image_placeholder));
                String imageRef = imageDefinition.getImageRef();
                if (imageRef != null && !StringsKt.isBlank(imageRef)) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    r.j(context2, this.tmpimageImgvw, imageDefinition, null, null, null, false, 120, null);
                }
            } else {
                this.tmpImagePlaceholderIcon.setVisibility(8);
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                r.j(context3, this.tmpimageImgvw, imageDefinition, imageDefinition.getPlaceHolderDrawable(), null, null, false, 112, null);
            }
        }
        Text moduleName = imageCardItem.getModuleName();
        if (moduleName == null || (accessibilityText = moduleName.getAccessibilityText()) == null) {
            ((RecyclerView.g0) this).itemView.setImportantForAccessibility(2);
        } else {
            ((RecyclerView.g0) this).itemView.setImportantForAccessibility(1);
            com.disney.wdpro.facility.flex.b.z(((RecyclerView.g0) this).itemView, accessibilityText);
        }
        ConstraintLayout constraintLayout = this.tmpImageBackground;
        Context context4 = this.ctx;
        Integer backgroundColor = imageCardItem.getBackgroundColor();
        constraintLayout.setBackgroundColor(e0.a(context4, backgroundColor != null ? backgroundColor.intValue() : 0, imageCardItem.getBackgroundColorHex(), h70.c.white));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        clearLottieAnimationOnViewRecycled(this.tmpimageImgvw);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(@NotNull CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        playAnimation(cardViewItem, this.tmpimageImgvw);
    }
}
