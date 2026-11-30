package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubShowcaseCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase;
import com.disney.wdpro.support.dashboard.Text;
import h70.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0016J.\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J\"\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubShowcase;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/HubShowcaseCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "setTitle", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", "setSubtitle", "subtitle", "setCTAs", "actionPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionSecondary", "actionModule", "view", "setImage", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "context", "Landroid/content/Context;", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderHubShowcase extends TemplateViewHolderShowcase<HubShowcaseCardItem> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubShowcase(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        ImageView imgvwLeft = getImgvwLeft();
        if (imgvwLeft != null) {
            imgvwLeft.setVisibility(8);
        }
        ImageView imgvwRight = getImgvwRight();
        if (imgvwRight != null) {
            imgvwRight.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubShowcaseCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        HubShowcaseCardItem hubShowcaseCardItem = (HubShowcaseCardItem) cardViewItem.getCardItem();
        View view = ((RecyclerView.g0) this).itemView;
        view.setBackgroundColor(e0.b(view.getContext(), hubShowcaseCardItem.getBackgroundColorHex(), c.white));
        ImageView playButtonVw = getPlayButtonVw();
        if (playButtonVw != null) {
            playButtonVw.setVisibility(hubShowcaseCardItem.isShowPlayButton() ? 0 : 8);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase
    public void setCTAs(@Nullable CTA actionPrimary, @Nullable CTA actionSecondary, @Nullable CTA actionModule, @NotNull View view) {
        ActionsView actionsView;
        ActionsView actionsView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.setCTAs(actionPrimary, actionSecondary, actionModule, view);
        if (actionPrimary != null && (actionsView2 = getActionsView()) != null) {
            actionsView2.setPrimaryButtonColor(actionPrimary);
        }
        if (actionSecondary == null || (actionsView = getActionsView()) == null) {
            return;
        }
        actionsView.setSecondaryButtonColor(actionSecondary);
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase
    public void setImage(@Nullable ImageDefinition imageDefinition, @NotNull Context context, @NotNull ImageOrientation imageOrientation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        ConstraintLayout imgvwTopWrapper = getImgvwTopWrapper();
        if (imgvwTopWrapper != null) {
            imgvwTopWrapper.setVisibility(0);
            imgvwTopWrapper.setClipToOutline(true);
        }
        TextView imgvwTopPlaceholder = getImgvwTopPlaceholder();
        if (imgvwTopPlaceholder != null) {
            imgvwTopPlaceholder.setVisibility(0);
            String placeHolderPeptasia = imageDefinition != null ? imageDefinition.getPlaceHolderPeptasia() : null;
            if (placeHolderPeptasia == null) {
                placeHolderPeptasia = "";
            }
            imgvwTopPlaceholder.setText(placeHolderPeptasia);
            imgvwTopPlaceholder.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), imageDefinition != null ? imageDefinition.getPlaceHolderPeptasiaColorHex() : null, c.dashboard_default_img_placeholder_text_color));
            imgvwTopPlaceholder.setBackgroundColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), imageDefinition != null ? imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex() : null, c.dashboard_default_img_placeholder_bg_color));
        }
        LottieAnimationView imgvwTop = getImgvwTop();
        if (imgvwTop != null) {
            imgvwTop.setVisibility(0);
            String imageRef = imageDefinition != null ? imageDefinition.getImageRef() : null;
            if (imageRef == null || StringsKt.isBlank(imageRef) || imageDefinition == null) {
                return;
            }
            r.j(context, imgvwTop, imageDefinition, null, null, null, false, 120, null);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase
    public void setSubtitle(@Nullable Text subtitle) {
        super.setSubtitle(subtitle);
        TextView txvwSubtitle = getTxvwSubtitle();
        if (txvwSubtitle != null) {
            txvwSubtitle.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), subtitle != null ? subtitle.getTextColorHex() : null, c.black));
        }
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase
    public void setTitle(@Nullable Text title) {
        super.setTitle(title);
        TextView txvwTitle = getTxvwTitle();
        if (txvwTitle != null) {
            txvwTitle.setTextColor(e0.b(((RecyclerView.g0) this).itemView.getContext(), title != null ? title.getTextColorHex() : null, c.black));
        }
    }
}
