package com.disney.wdpro.support.dashboard.hub;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubFacilityCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderHubFacilityLarge.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacilityLarge;", "Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacility;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "displayImagePlaceholder", "initViews", "setSecondaryCtaProperties", "ctaVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "setupImages", "cardItem", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderHubFacilityLarge extends TemplateViewHolderHubFacility {
    private final ActionHandler actionHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubFacilityLarge(View view, ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
    }

    @Override // com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility
    public void initViews() {
        ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.content_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "itemView.content_wrapper");
        setContentWrapper((View) constraintLayoutFindViewById);
        ConstraintLayout constraintLayout = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image_wrapper);
        constraintLayout.setClipToOutline(true);
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "itemView.image_wrapper.a…oOutline = true\n        }");
        setImageWrapperVw(constraintLayout);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "itemView.image");
        setImageVw(lottieAnimationView);
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.image_placeholder");
        setImagePlaceHolderVw(textView);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.entity_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "itemView.entity_wrapper");
        setEntityWrapper(constraintLayout2);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.entity_type_icon);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.entity_type_icon");
        setEntityTypeIconVw(textView2);
        TextView textView3 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.entity_type);
        Intrinsics.checkNotNullExpressionValue(textView3, "itemView.entity_type");
        setEntityTypeVw(textView3);
        TextView textView4 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(textView4, "itemView.title");
        setTitleVw(textView4);
        TextView textView5 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(textView5, "itemView.subtitle");
        setSubtitleVw(textView5);
        HyperionButton hyperionButton = (HyperionButton) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.primary_cta);
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "itemView.primary_cta");
        setPrimaryCtaVw(hyperionButton);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.secondary_cta);
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "itemView.secondary_cta");
        setSecondaryCtaVw(constraintLayout3);
        TextView textView6 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.secondary_cta_text);
        Intrinsics.checkNotNullExpressionValue(textView6, "itemView.secondary_cta_text");
        setSecondaryCtaTextVw(textView6);
        TextView textView7 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.secondary_cta_icon);
        Intrinsics.checkNotNullExpressionValue(textView7, "itemView.secondary_cta_icon");
        setSecondaryCtaIconVw(textView7);
        setLineDesignElementVw((TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.line_design_element));
        ConstraintLayout constraintLayout4 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayout4, "itemView.wait_time_container");
        setWaitTimeContainerVw(constraintLayout4);
        ConstraintLayout constraintLayout5 = (ConstraintLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time_value_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout5, "itemView.wait_time_value_wrapper");
        setWaitTimeValueWrapper(constraintLayout5);
        TextView textView8 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time);
        Intrinsics.checkNotNullExpressionValue(textView8, "itemView.wait_time");
        setWaitTimeVw(textView8);
        TextView textView9 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.wait_time_description);
        Intrinsics.checkNotNullExpressionValue(textView9, "itemView.wait_time_description");
        setWaitTimeDescriptionVw(textView9);
        TextView textView10 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.attraction_status);
        Intrinsics.checkNotNullExpressionValue(textView10, "itemView.attraction_status");
        setAttractionStatusVw(textView10);
    }

    @Override // com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubFacilityCardItem> cardViewItem) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        CTA secondaryCta = ((HubFacilityCardItem) cardViewItem.getCardItem()).getSecondaryCta();
        if (secondaryCta != null) {
            setSecondaryCtaProperties(getSecondaryCtaVw(), secondaryCta);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            getSecondaryCtaVw().setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    @Override // com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility
    protected void setupImages(HubFacilityCardItem cardItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        View waitTimeContainerVw = getWaitTimeContainerVw();
        String str = null;
        if (cardItem.getFullImage() != null) {
            z = true;
        } else {
            Text waitTime = cardItem.getWaitTime();
            String text = waitTime != null ? waitTime.getText() : null;
            if (text == null || StringsKt.isBlank(text)) {
                z = true;
            } else {
                z = false;
            }
        }
        waitTimeContainerVw.setVisibility(z ? 8 : 0);
        ImageDefinition fullImage = cardItem.getFullImage();
        if (fullImage == null) {
            fullImage = cardItem.getTopImage();
        }
        if (fullImage != null) {
            getImageVw().setVisibility(0);
            TextView imagePlaceHolderVw = getImagePlaceHolderVw();
            String accessibilityText = fullImage.getAccessibilityText();
            imagePlaceHolderVw.setContentDescription(accessibilityText != null ? getImageVw().getContext().getString(R.string.accessibility_hub_image, accessibilityText) : null);
            setImageProperties(getImagePlaceHolderVw(), getImageVw(), fullImage);
            str = Unit.INSTANCE;
        }
        if (str == null) {
            displayImagePlaceholder();
        }
    }

    private final void displayImagePlaceholder() {
        getImageVw().setVisibility(8);
        getImagePlaceHolderVw().setText(getImagePlaceHolderVw().getResources().getString(R.string.icon_view_gallery));
        getImagePlaceHolderVw().setTextColor(ContextCompat.getColor(getImagePlaceHolderVw().getContext(), R.color.default_img_placeholder_text_color));
        getImagePlaceHolderVw().setBackgroundColor(ContextCompat.getColor(getImagePlaceHolderVw().getContext(), R.color.default_img_placeholder_bg_color));
    }

    private final void setSecondaryCtaProperties(ConstraintLayout ctaVw, CTA cta) {
        ctaVw.setContentDescription(ctaVw.getResources().getString(R.string.accessibility_dashboard_button, cta.getText().getAccessibilityText()));
        int[][] iArr = {new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}};
        int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(getCtx(), cta.getDefaultColorHex(), R.color.black);
        int[] iArr2 = {ViewUtil.computeEffectiveColor(getCtx(), cta.getDisabledColorHex(), R.color.gray), ViewUtil.computeEffectiveColor(getCtx(), cta.getActiveColorHex(), R.color.black), iComputeEffectiveColor};
        TextView secondaryCtaTextVw = getSecondaryCtaTextVw();
        secondaryCtaTextVw.setText(cta.getText().getText());
        secondaryCtaTextVw.setTextColor(new ColorStateList(iArr, iArr2));
        secondaryCtaTextVw.setEnabled(cta.getEnabled());
        TextView secondaryCtaIconVw = getSecondaryCtaIconVw();
        secondaryCtaIconVw.setTextColor(new ColorStateList(iArr, iArr2));
        secondaryCtaIconVw.setEnabled(cta.getEnabled());
        ctaVw.setEnabled(cta.getEnabled());
        Intrinsics.checkNotNull(ctaVw, "null cannot be cast to non-null type android.view.View");
        setupAction((View) ctaVw, cta, this.actionHandler);
    }
}
