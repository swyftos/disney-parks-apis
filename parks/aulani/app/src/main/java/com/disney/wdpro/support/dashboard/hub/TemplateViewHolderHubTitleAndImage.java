package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubTitleAndImageCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderHubTitleAndImage.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\u001c\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubTitleAndImage;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubTitleAndImageCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctaVw", "Landroid/widget/TextView;", "ctaWrapperVw", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "dripDesignElement1", "dripDesignElement2", "imgPlaceHolder", "imgVw", "Lcom/airbnb/lottie/LottieAnimationView;", "lineDesignElement", "titleVw", "bind", "", "cardViewItem", "configureDripDesignElement", TtmlNode.ATTR_TTS_COLOR, "", "configureLineDesignElement", "hideDesignElements", "setDesignElement", "designElement", "", "designElementColorHex", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderHubTitleAndImage extends ViewHolder<CardViewItem<HubTitleAndImageCardItem>> {
    private final ActionHandler actionHandler;
    private TextView ctaVw;
    private FrameLayout ctaWrapperVw;
    private final Context ctx;
    private final View dripDesignElement1;
    private final View dripDesignElement2;
    private TextView imgPlaceHolder;
    private LottieAnimationView imgVw;
    private final View lineDesignElement;
    private TextView titleVw;

    /* JADX INFO: compiled from: TemplateViewHolderHubTitleAndImage.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HubDesignElement.values().length];
            try {
                iArr[HubDesignElement.DRIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HubDesignElement.LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubTitleAndImage(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        this.ctx = context;
        TextView textView = (TextView) view.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.title");
        this.titleVw = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.cta);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.cta");
        this.ctaVw = textView2;
        this.ctaWrapperVw = (FrameLayout) view.findViewById(R.id.cta_wrapper);
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "itemView.image");
        this.imgVw = lottieAnimationViewFindViewById;
        TextView textView3 = (TextView) view.findViewById(R.id.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(textView3, "itemView.image_placeholder");
        this.imgPlaceHolder = textView3;
        View viewFindViewById = view.findViewById(R.id.drip_design_element_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.drip_design_element_1");
        this.dripDesignElement1 = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.drip_design_element_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.drip_design_element_2");
        this.dripDesignElement2 = viewFindViewById2;
        TextView textView4 = (TextView) view.findViewById(R.id.line_design_element);
        Intrinsics.checkNotNullExpressionValue(textView4, "itemView.line_design_element");
        this.lineDesignElement = textView4;
        TextViewCompat.setLineHeight(this.titleVw, view.getResources().getDimensionPixelSize(R.dimen.hub_title_and_image_title_line_height));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubTitleAndImageCardItem> cardViewItem) {
        Text text;
        Text text2;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubTitleAndImageCardItem hubTitleAndImageCardItem = (HubTitleAndImageCardItem) cardViewItem.getCardItem();
        TextView textView = this.titleVw;
        Text title = hubTitleAndImageCardItem.getTitle();
        textView.setText(title != null ? title.getText() : null);
        TextView textView2 = this.titleVw;
        Text title2 = hubTitleAndImageCardItem.getTitle();
        AccessibilityUtil.setTextViewContentDescription(textView2, title2 != null ? title2.getAccessibilityText() : null);
        TextView textView3 = this.titleVw;
        Context context = this.ctx;
        Text title3 = hubTitleAndImageCardItem.getTitle();
        textView3.setTextColor(ViewUtil.computeEffectiveColor(context, title3 != null ? title3.getTextColorHex() : null, R.color.black));
        this.titleVw.setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, hubTitleAndImageCardItem.getTitleBackgroundColorHex(), R.color.white));
        TextView textView4 = this.ctaVw;
        CTA cta = hubTitleAndImageCardItem.getCta();
        textView4.setText((cta == null || (text2 = cta.getText()) == null) ? null : text2.getText());
        TextView textView5 = this.ctaVw;
        Resources resources = textView5.getResources();
        int i = R.string.accessibility_dashboard_button;
        CTA cta2 = hubTitleAndImageCardItem.getCta();
        AccessibilityUtil.setTextViewContentDescription(textView5, resources.getString(i, (cta2 == null || (text = cta2.getText()) == null) ? null : text.getAccessibilityText()));
        Context context2 = this.ctx;
        CTA cta3 = hubTitleAndImageCardItem.getCta();
        int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(context2, cta3 != null ? cta3.getDefaultColorHex() : null, R.color.black);
        this.ctaVw.setTextColor(iComputeEffectiveColor);
        Drawable[] compoundDrawablesRelative = this.ctaVw.getCompoundDrawablesRelative();
        Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "ctaVw.compoundDrawablesRelative");
        Iterator it = ArraysKt.filterNotNull(compoundDrawablesRelative).iterator();
        while (it.hasNext()) {
            ((Drawable) it.next()).mutate().setColorFilter(new PorterDuffColorFilter(iComputeEffectiveColor, PorterDuff.Mode.SRC_IN));
        }
        FrameLayout frameLayout = this.ctaWrapperVw;
        Context context3 = this.ctx;
        CTA cta4 = hubTitleAndImageCardItem.getCta();
        frameLayout.setBackgroundColor(ViewUtil.computeEffectiveColor(context3, cta4 != null ? cta4.getDefaultBackgroundColorHex() : null, R.color.white));
        CTA cta5 = hubTitleAndImageCardItem.getCta();
        if (cta5 != null) {
            View view = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            setupAction(view, cta5, this.actionHandler);
            TextView textView6 = this.ctaVw;
            Intrinsics.checkNotNull(textView6, "null cannot be cast to non-null type android.view.View");
            setupAction((View) textView6, cta5, this.actionHandler);
        }
        ImageDefinition image = hubTitleAndImageCardItem.getImage();
        if (image != null) {
            String placeHolderPeptasia = image.getPlaceHolderPeptasia();
            if (placeHolderPeptasia != null) {
                this.imgPlaceHolder.setVisibility(0);
                this.imgPlaceHolder.setText(placeHolderPeptasia);
                this.imgPlaceHolder.setTextColor(ViewUtil.computeEffectiveColor(this.ctx, image.getPlaceHolderPeptasiaColorHex(), R.color.black));
                String imageRef = image.getImageRef();
                if (imageRef != null && !StringsKt.isBlank(imageRef)) {
                    Context context4 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "itemView.context");
                    ImageUtils.loadImage$default(context4, this.imgVw, image, (Integer) null, (Drawable) null, (ImageCallback) null, false, 120, (Object) null);
                }
            }
            this.imgPlaceHolder.setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, image.getPlaceHolderPeptasiaBackgroundColorHex(), R.color.white));
        }
        setDesignElement(hubTitleAndImageCardItem.getDesignElement(), hubTitleAndImageCardItem.getDesignElementColorHex());
    }

    private final void setDesignElement(String designElement, String designElementColorHex) {
        hideDesignElements();
        if (designElement != null) {
            Enum[] enumArr = (Enum[]) HubDesignElement.class.getEnumConstants();
            Enum r1 = null;
            if (enumArr != null) {
                Intrinsics.checkNotNullExpressionValue(enumArr, "enumConstants");
                for (Enum r5 : enumArr) {
                    if (StringsKt.equals(r5.name(), designElement, true)) {
                        r1 = r5;
                        break;
                    }
                }
            }
            HubDesignElement hubDesignElement = (HubDesignElement) r1;
            if (hubDesignElement != null) {
                int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(this.ctx, designElementColorHex, R.color.black);
                int i = WhenMappings.$EnumSwitchMapping$0[hubDesignElement.ordinal()];
                if (i == 1) {
                    configureDripDesignElement(iComputeEffectiveColor);
                } else {
                    if (i != 2) {
                        return;
                    }
                    configureLineDesignElement(iComputeEffectiveColor);
                }
            }
        }
    }

    private final void hideDesignElements() {
        this.dripDesignElement1.setVisibility(8);
        this.dripDesignElement2.setVisibility(8);
        this.lineDesignElement.setVisibility(8);
    }

    private final void configureDripDesignElement(int color) {
        Drawable background = this.dripDesignElement1.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color);
        }
        Drawable background2 = this.dripDesignElement2.getBackground();
        GradientDrawable gradientDrawable2 = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setColor(color);
        }
        this.dripDesignElement1.setVisibility(0);
        this.dripDesignElement2.setVisibility(0);
    }

    private final void configureLineDesignElement(int color) {
        this.lineDesignElement.setBackgroundColor(color);
        this.lineDesignElement.setVisibility(0);
    }
}
