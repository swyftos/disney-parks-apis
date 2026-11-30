package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0014\u0010\u0010\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderImage;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ImageCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "bind", "", "cardViewItem", "clearLottieAnimationOnViewRecycled", "onViewAttached", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderImage extends ViewHolder<CardViewItem<ImageCardItem>> {
    private final ActionHandler actionHandler;
    private final Context ctx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderImage(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<ImageCardItem> cardViewItem) {
        Unit unit;
        String accessibilityText;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        ImageCardItem imageCardItem = (ImageCardItem) cardViewItem.getCardItem();
        Integer height = imageCardItem.getHeight();
        if (height != null) {
            view.findViewById(R.id.tmpimage_imgvw).getLayoutParams().height = ViewUtil.convertDpToPixel(height.intValue(), ((RecyclerView.ViewHolder) this).itemView.getContext());
        }
        CTA moduleCta = imageCardItem.getModuleCta();
        if (moduleCta != null) {
            View view2 = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            super.setupAction(view2, moduleCta, this.actionHandler);
        }
        ImageDefinition imageDefinition = imageCardItem.getImageDefinition();
        if (imageDefinition != null) {
            if (imageDefinition.getPlaceHolderPeptasia() != null) {
                ((TextView) view.findViewById(R.id.tmp_image_placeholder_icon)).setVisibility(0);
                ((TextView) view.findViewById(R.id.tmp_image_placeholder_icon)).setText(imageDefinition.getPlaceHolderPeptasia());
                TextView textView = (TextView) view.findViewById(R.id.tmp_image_placeholder_icon);
                Context context = this.ctx;
                Integer placeHolderPeptasiaColor = imageDefinition.getPlaceHolderPeptasiaColor();
                textView.setTextColor(ViewUtil.computeEffectiveColor(context, placeHolderPeptasiaColor != null ? placeHolderPeptasiaColor.intValue() : 0, imageDefinition.getPlaceHolderPeptasiaColorHex(), R.color.hub_image_placeholder));
                String imageRef = imageDefinition.getImageRef();
                if (imageRef != null && !StringsKt.isBlank(imageRef)) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.tmpimage_imgvw);
                    Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "tmpimage_imgvw");
                    ImageUtils.loadImage$default(context2, lottieAnimationViewFindViewById, imageDefinition, (Integer) null, (Drawable) null, (ImageCallback) null, false, 120, (Object) null);
                }
            } else {
                ((TextView) view.findViewById(R.id.tmp_image_placeholder_icon)).setVisibility(8);
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                LottieAnimationView lottieAnimationViewFindViewById2 = view.findViewById(R.id.tmpimage_imgvw);
                Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById2, "tmpimage_imgvw");
                ImageUtils.loadImage$default(context3, lottieAnimationViewFindViewById2, imageDefinition, imageDefinition.getPlaceHolderDrawable(), (Drawable) null, (ImageCallback) null, false, 112, (Object) null);
            }
        }
        Text moduleName = imageCardItem.getModuleName();
        if (moduleName == null || (accessibilityText = moduleName.getAccessibilityText()) == null) {
            unit = null;
        } else {
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
            AccessibilityUtil.setCompositeViewContentDescription(((RecyclerView.ViewHolder) this).itemView, accessibilityText);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(2);
        }
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.tmp_image_background);
        Context context4 = this.ctx;
        Integer backgroundColor = imageCardItem.getBackgroundColor();
        constraintLayoutFindViewById.setBackgroundColor(ViewUtil.computeEffectiveColor(context4, backgroundColor != null ? backgroundColor.intValue() : 0, imageCardItem.getBackgroundColorHex(), R.color.white));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void onViewAttached(CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        playAnimation(cardViewItem, (LottieAnimationView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmpimage_imgvw));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmpimage_imgvw);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "itemView.tmpimage_imgvw");
        clearLottieAnimationOnViewRecycled(lottieAnimationView);
    }
}
