package com.disney.wdpro.support.dashboard.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ShowcaseBannerCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ColorUtil;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.TopCenteredImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderShowcaseBanner.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0003J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0003J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0003J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0003J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\nH\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0003H\u0002J$\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%2\b\b\u0001\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0012\u0010(\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\f\u0010'\u001a\u00020\u0013*\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/dashboard/viewholder/TemplateViewHolderShowcaseBanner;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "darkCtaColorRes", "", "darkTextColorRes", "defaultDarkBackgroundRes", "lightColorRes", "bind", "", "cardViewItem", "getCtaActiveColorResId", "darkMode", "", "getCtaColorResId", "getDefaultBackgroundColorResId", "getTextColorResId", "parseColor", "hexColor", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "setTextView", "view", "Landroid/widget/TextView;", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "colorDefault", "setUpA11y", "cardItem", "setUpImage", "backgroundImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundColorInt", "forceLightMode", "setUpModuleCta", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderShowcaseBanner extends ViewHolder<CardViewItem<ShowcaseBannerCardItem>> {
    private final ActionHandler actionHandler;
    private final int darkCtaColorRes;
    private final int darkTextColorRes;
    private final int defaultDarkBackgroundRes;
    private final int lightColorRes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcaseBanner(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.lightColorRes = R.color.white;
        this.darkTextColorRes = R.color.text_dark_blue;
        this.defaultDarkBackgroundRes = R.color.disney_teal;
        this.darkCtaColorRes = R.color.disney_blue;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<ShowcaseBannerCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        ShowcaseBannerCardItem showcaseBannerCardItem = (ShowcaseBannerCardItem) cardViewItem.getCardItem();
        boolean zForceLightMode = forceLightMode(showcaseBannerCardItem);
        boolean z = false;
        int textColorResId = getTextColorResId(!zForceLightMode && Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), true));
        int ctaColorResId = getCtaColorResId(!zForceLightMode && Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), true));
        int ctaActiveColorResId = getCtaActiveColorResId(!zForceLightMode && Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), true));
        if (!zForceLightMode && Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), true)) {
            z = true;
        }
        int defaultBackgroundColorResId = getDefaultBackgroundColorResId(z);
        int color = ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), textColorResId);
        Integer color2 = parseColor(showcaseBannerCardItem.getBackgroundColor());
        int iIntValue = color2 != null ? color2.intValue() : ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), defaultBackgroundColorResId);
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_title);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.tmp_banner_title");
        setTextView(textView, showcaseBannerCardItem.getTitle(), color);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_subtitle);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.tmp_banner_subtitle");
        setTextView(textView2, showcaseBannerCardItem.getSubtitle(), color);
        if (!((ActionsView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_actions)).checkSetCtaColors(showcaseBannerCardItem.getPrimaryCta(), showcaseBannerCardItem.getSecondaryCta())) {
            ((ActionsView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_actions)).setPrimaryButtonColor(ctaColorResId, ctaActiveColorResId);
            ((ActionsView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_actions)).setSecondaryButtonColor(ctaColorResId);
        }
        ((ActionsView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_actions)).setActions(showcaseBannerCardItem.getPrimaryCta(), showcaseBannerCardItem.getSecondaryCta(), this.actionHandler, CommonExtensionsKt.isDeeplinkSame(showcaseBannerCardItem.getPrimaryCta(), showcaseBannerCardItem.getModuleCta()), CommonExtensionsKt.isDeeplinkSame(showcaseBannerCardItem.getSecondaryCta(), showcaseBannerCardItem.getModuleCta()));
        setUpModuleCta(showcaseBannerCardItem.getModuleCta());
        setUpImage(showcaseBannerCardItem.getBackgroundImageDefinition(), iIntValue, zForceLightMode);
        setUpA11y(showcaseBannerCardItem);
    }

    private final void setTextView(TextView view, Text text, int colorDefault) {
        view.setText(text != null ? text.getText() : null);
        view.setTextColor(ColorUtil.INSTANCE.parseColor(text != null ? text.getTextColorHex() : null, colorDefault));
    }

    private final void setUpModuleCta(CTA moduleCta) {
        if (moduleCta == null) {
            ((RecyclerView.ViewHolder) this).itemView.setClickable(false);
            return;
        }
        ((RecyclerView.ViewHolder) this).itemView.setClickable(true);
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        setupAction(view, moduleCta, this.actionHandler);
    }

    private final void setUpImage(ImageDefinition backgroundImageDefinition, int backgroundColorInt, boolean forceLightMode) {
        if (!forceLightMode) {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
            String imageRef = backgroundImageDefinition != null ? backgroundImageDefinition.getImageRef() : null;
            if (imageRef == null) {
                imageRef = "";
            }
            TopCenteredImageView topCenteredImageView = (TopCenteredImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_background);
            Intrinsics.checkNotNullExpressionValue(topCenteredImageView, "itemView.tmp_banner_background");
            ImageUtils.loadImage$default(context, imageRef, (ImageView) topCenteredImageView, (Integer) null, (Drawable) new ColorDrawable(backgroundColorInt), false, (Bitmap) null, 104, (Object) null);
            return;
        }
        ((TopCenteredImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_banner_background)).setImageDrawable(null);
    }

    private final void setUpA11y(ShowcaseBannerCardItem cardItem) {
        String string;
        String string2;
        Text title = cardItem.getTitle();
        String text = title != null ? title.getText() : null;
        if (text == null || StringsKt.isBlank(text)) {
            Text subtitle = cardItem.getSubtitle();
            String text2 = subtitle != null ? subtitle.getText() : null;
            if (text2 == null || StringsKt.isBlank(text2)) {
                ImageDefinition backgroundImageDefinition = cardItem.getBackgroundImageDefinition();
                String accessibilityText = backgroundImageDefinition != null ? backgroundImageDefinition.getAccessibilityText() : null;
                if (accessibilityText == null || StringsKt.isBlank(accessibilityText)) {
                    ((RecyclerView.ViewHolder) this).itemView.setFocusable(false);
                    ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(2);
                    return;
                }
            }
        }
        Text title2 = cardItem.getTitle();
        String text3 = title2 != null ? title2.getText() : null;
        if (text3 == null || StringsKt.isBlank(text3)) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            Text title3 = cardItem.getTitle();
            string = sb.append(title3 != null ? title3.getText() : null).append('.').toString();
        }
        Text subtitle2 = cardItem.getSubtitle();
        String text4 = subtitle2 != null ? subtitle2.getText() : null;
        if (text4 == null || StringsKt.isBlank(text4)) {
            string2 = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            Text subtitle3 = cardItem.getSubtitle();
            string2 = sb2.append(subtitle3 != null ? subtitle3.getText() : null).append('.').toString();
        }
        ImageDefinition backgroundImageDefinition2 = cardItem.getBackgroundImageDefinition();
        String accessibilityText2 = backgroundImageDefinition2 != null ? backgroundImageDefinition2.getAccessibilityText() : null;
        String str = string + ' ' + string2 + ' ' + (accessibilityText2 != null ? accessibilityText2 : "");
        if (cardItem.getModuleCta() == null) {
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
            ((RecyclerView.ViewHolder) this).itemView.setFocusable(true);
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(str);
            return;
        }
        AccessibilityUtil.addButtonSuffix(((RecyclerView.ViewHolder) this).itemView, str);
    }

    private final boolean forceLightMode(ShowcaseBannerCardItem showcaseBannerCardItem) {
        if (showcaseBannerCardItem.getDarkMode() == null) {
            return true;
        }
        ImageDefinition backgroundImageDefinition = showcaseBannerCardItem.getBackgroundImageDefinition();
        String imageRef = backgroundImageDefinition != null ? backgroundImageDefinition.getImageRef() : null;
        return (imageRef == null || StringsKt.isBlank(imageRef)) && parseColor(showcaseBannerCardItem.getBackgroundColor()) == null;
    }

    private final int getTextColorResId(boolean darkMode) {
        if (darkMode) {
            return this.lightColorRes;
        }
        return this.darkTextColorRes;
    }

    private final int getDefaultBackgroundColorResId(boolean darkMode) {
        if (darkMode) {
            return this.defaultDarkBackgroundRes;
        }
        return this.lightColorRes;
    }

    private final int getCtaColorResId(boolean darkMode) {
        if (darkMode) {
            return this.lightColorRes;
        }
        return this.darkCtaColorRes;
    }

    private final int getCtaActiveColorResId(boolean darkMode) {
        if (darkMode) {
            return this.darkCtaColorRes;
        }
        return this.lightColorRes;
    }

    private final Integer parseColor(String hexColor) {
        try {
            return Integer.valueOf(Color.parseColor("#" + hexColor));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
