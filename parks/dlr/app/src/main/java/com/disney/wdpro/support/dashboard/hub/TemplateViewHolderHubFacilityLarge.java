package com.disney.wdpro.support.dashboard.hub;

import android.R;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubFacilityCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.views.HyperionButton;
import h70.c;
import h70.g;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001cH\u0014J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacilityLarge;", "Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacility;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "storeWaitTimeVw", "Landroid/widget/TextView;", "getStoreWaitTimeVw", "()Landroid/widget/TextView;", "setStoreWaitTimeVw", "(Landroid/widget/TextView;)V", "storeWaitTimeIcon", "getStoreWaitTimeIcon", "setStoreWaitTimeIcon", "storeServeMethodVw", "getStoreServeMethodVw", "setStoreServeMethodVw", "storeServeMethodIcon", "getStoreServeMethodIcon", "setStoreServeMethodIcon", "initViews", "", "bind", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "setupImages", "cardItem", "displayImagePlaceholder", "setSecondaryCtaProperties", "ctaVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHubFacilityLarge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHubFacilityLarge.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacilityLarge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,147:1\n1#2:148\n299#3,2:149\n299#3,2:151\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderHubFacilityLarge.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFacilityLarge\n*L\n67#1:149,2\n81#1:151,2\n*E\n"})
public final class TemplateViewHolderHubFacilityLarge extends TemplateViewHolderHubFacility {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;
    protected TextView storeServeMethodIcon;
    protected TextView storeServeMethodVw;
    protected TextView storeWaitTimeIcon;
    protected TextView storeWaitTimeVw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubFacilityLarge(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
    }

    private final void displayImagePlaceholder() {
        getImageVw().setVisibility(8);
        getImagePlaceHolderVw().setText(getImagePlaceHolderVw().getResources().getString(l.icon_view_gallery));
        getImagePlaceHolderVw().setTextColor(a.getColor(getImagePlaceHolderVw().getContext(), c.default_img_placeholder_text_color));
        getImagePlaceHolderVw().setBackgroundColor(a.getColor(getImagePlaceHolderVw().getContext(), c.default_img_placeholder_bg_color));
    }

    private final void setSecondaryCtaProperties(ConstraintLayout ctaVw, CTA cta) {
        String string = ((RecyclerView.g0) this).itemView.getContext().getString(l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ctaVw.setContentDescription(m.e(string, new Object[]{cta.getText().getAccessibilityText()}));
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[]{R.attr.state_enabled}};
        int iB = e0.b(getCtx(), cta.getDefaultColorHex(), c.black);
        int[] iArr2 = {e0.b(getCtx(), cta.getDisabledColorHex(), c.gray), e0.b(getCtx(), cta.getActiveColorHex(), c.black), iB};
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

    @Override // com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubFacilityCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        HubFacilityCardItem hubFacilityCardItem = (HubFacilityCardItem) cardViewItem.getCardItem();
        CTA secondaryCta = hubFacilityCardItem.getSecondaryCta();
        int i = 8;
        if (secondaryCta != null) {
            setSecondaryCtaProperties(getSecondaryCtaVw(), secondaryCta);
        } else {
            getSecondaryCtaVw().setVisibility(8);
        }
        TextView storeWaitTimeVw = getStoreWaitTimeVw();
        String storeWaitTime = hubFacilityCardItem.getStoreWaitTime();
        storeWaitTimeVw.setVisibility((storeWaitTime == null || storeWaitTime.length() == 0) ? 8 : 0);
        getStoreWaitTimeIcon().setVisibility(getStoreWaitTimeVw().getVisibility());
        String storeWaitTime2 = hubFacilityCardItem.getStoreWaitTime();
        if (storeWaitTime2 != null && storeWaitTime2.length() != 0) {
            getStoreWaitTimeVw().setText(hubFacilityCardItem.getStoreWaitTime());
        }
        TextView storeServeMethodVw = getStoreServeMethodVw();
        String storeServeMethod = hubFacilityCardItem.getStoreServeMethod();
        if (storeServeMethod != null && storeServeMethod.length() != 0) {
            i = 0;
        }
        storeServeMethodVw.setVisibility(i);
        getStoreServeMethodIcon().setVisibility(getStoreServeMethodVw().getVisibility());
        String storeServeMethod2 = hubFacilityCardItem.getStoreServeMethod();
        if (storeServeMethod2 == null || storeServeMethod2.length() == 0) {
            return;
        }
        getStoreServeMethodVw().setText(hubFacilityCardItem.getStoreServeMethod());
    }

    @NotNull
    protected final TextView getStoreServeMethodIcon() {
        TextView textView = this.storeServeMethodIcon;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeServeMethodIcon");
        return null;
    }

    @NotNull
    protected final TextView getStoreServeMethodVw() {
        TextView textView = this.storeServeMethodVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeServeMethodVw");
        return null;
    }

    @NotNull
    protected final TextView getStoreWaitTimeIcon() {
        TextView textView = this.storeWaitTimeIcon;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeWaitTimeIcon");
        return null;
    }

    @NotNull
    protected final TextView getStoreWaitTimeVw() {
        TextView textView = this.storeWaitTimeVw;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeWaitTimeVw");
        return null;
    }

    @Override // com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility
    public void initViews() {
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(g.content_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setContentWrapper(viewFindViewById);
        View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(g.image_wrapper);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById2;
        constraintLayout.setClipToOutline(true);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        setImageWrapperVw(constraintLayout);
        View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(g.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setImageVw((LottieAnimationView) viewFindViewById3);
        View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(g.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setImagePlaceHolderVw((TextView) viewFindViewById4);
        View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(g.entity_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        setEntityWrapper((ConstraintLayout) viewFindViewById5);
        View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(g.entity_type_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        setEntityTypeIconVw((TextView) viewFindViewById6);
        View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(g.entity_type);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setEntityTypeVw((TextView) viewFindViewById7);
        View viewFindViewById8 = ((RecyclerView.g0) this).itemView.findViewById(g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        setTitleVw((TextView) viewFindViewById8);
        View viewFindViewById9 = ((RecyclerView.g0) this).itemView.findViewById(g.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        setSubtitleVw((TextView) viewFindViewById9);
        Object objFindViewById = ((RecyclerView.g0) this).itemView.findViewById(g.primary_cta);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        setPrimaryCtaVw((HyperionButton) objFindViewById);
        View viewFindViewById10 = ((RecyclerView.g0) this).itemView.findViewById(g.secondary_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        setSecondaryCtaVw((ConstraintLayout) viewFindViewById10);
        View viewFindViewById11 = ((RecyclerView.g0) this).itemView.findViewById(g.secondary_cta_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        setSecondaryCtaTextVw((TextView) viewFindViewById11);
        View viewFindViewById12 = ((RecyclerView.g0) this).itemView.findViewById(g.secondary_cta_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        setSecondaryCtaIconVw((TextView) viewFindViewById12);
        setLineDesignElementVw(((RecyclerView.g0) this).itemView.findViewById(g.line_design_element));
        View viewFindViewById13 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        setWaitTimeContainerVw((ConstraintLayout) viewFindViewById13);
        View viewFindViewById14 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time_value_wrapper);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        setWaitTimeValueWrapper((ConstraintLayout) viewFindViewById14);
        View viewFindViewById15 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        setWaitTimeVw((TextView) viewFindViewById15);
        View viewFindViewById16 = ((RecyclerView.g0) this).itemView.findViewById(g.wait_time_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        setWaitTimeDescriptionVw((TextView) viewFindViewById16);
        View viewFindViewById17 = ((RecyclerView.g0) this).itemView.findViewById(g.attraction_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        setAttractionStatusVw((TextView) viewFindViewById17);
        View viewFindViewById18 = ((RecyclerView.g0) this).itemView.findViewById(g.store_wait_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        setStoreWaitTimeVw((TextView) viewFindViewById18);
        View viewFindViewById19 = ((RecyclerView.g0) this).itemView.findViewById(g.store_wait_time_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        setStoreWaitTimeIcon((TextView) viewFindViewById19);
        View viewFindViewById20 = ((RecyclerView.g0) this).itemView.findViewById(g.store_serve_method);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        setStoreServeMethodVw((TextView) viewFindViewById20);
        View viewFindViewById21 = ((RecyclerView.g0) this).itemView.findViewById(g.store_serve_method_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        setStoreServeMethodIcon((TextView) viewFindViewById21);
    }

    protected final void setStoreServeMethodIcon(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.storeServeMethodIcon = textView;
    }

    protected final void setStoreServeMethodVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.storeServeMethodVw = textView;
    }

    protected final void setStoreWaitTimeIcon(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.storeWaitTimeIcon = textView;
    }

    protected final void setStoreWaitTimeVw(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.storeWaitTimeVw = textView;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    @Override // com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFacility
    protected void setupImages(@NotNull HubFacilityCardItem cardItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(cardItem, "cardItem");
        ConstraintLayout waitTimeContainerVw = getWaitTimeContainerVw();
        String strE = null;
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
            if (accessibilityText != null) {
                String string = getImageVw().getContext().getResources().getString(l.accessibility_hub_image);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                strE = m.e(string, new Object[]{accessibilityText});
            }
            imagePlaceHolderVw.setContentDescription(strE);
            setImageProperties(getImagePlaceHolderVw(), getImageVw(), fullImage);
        } else {
            displayImagePlaceholder();
        }
        TextView storeWaitTimeVw = getStoreWaitTimeVw();
        String storeWaitTime = cardItem.getStoreWaitTime();
        storeWaitTimeVw.setVisibility((storeWaitTime == null || storeWaitTime.length() == 0) ? 8 : 0);
        getStoreWaitTimeIcon().setVisibility(getStoreWaitTimeVw().getVisibility());
        String storeWaitTime2 = cardItem.getStoreWaitTime();
        if (storeWaitTime2 != null && storeWaitTime2.length() != 0) {
            getStoreWaitTimeVw().setText(cardItem.getStoreWaitTime());
        }
        TextView storeServeMethodVw = getStoreServeMethodVw();
        String storeServeMethod = cardItem.getStoreServeMethod();
        storeServeMethodVw.setVisibility((storeServeMethod == null || storeServeMethod.length() == 0) ? 8 : 0);
        getStoreServeMethodIcon().setVisibility(getStoreServeMethodVw().getVisibility());
        String storeServeMethod2 = cardItem.getStoreServeMethod();
        if (storeServeMethod2 == null || storeServeMethod2.length() == 0) {
            return;
        }
        getStoreServeMethodVw().setText(cardItem.getStoreServeMethod());
    }
}
