package com.disney.wdpro.support.dashboard.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.h;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ShowcaseBannerCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.TopCenteredImageView;
import h70.c;
import h70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\"\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J\u0012\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u001c\u0010!\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010$\u001a\u00020\u000bH\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)H\u0003J\u0010\u0010*\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)H\u0003J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)H\u0003J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)H\u0003J\u0019\u0010-\u001a\u0004\u0018\u00010\u000b2\b\u0010.\u001a\u0004\u0018\u00010/H\u0003¢\u0006\u0002\u00100R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/support/dashboard/viewholder/TemplateViewHolderShowcaseBanner;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "lightColorRes", "", "darkTextColorRes", "defaultDarkBackgroundRes", "darkCtaColorRes", "tmpBannerBackground", "Lcom/disney/wdpro/support/views/TopCenteredImageView;", "tmpBannerTitle", "Landroid/widget/TextView;", "tmpBannerSubtitle", "tmpBannerActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "bind", "", "cardViewItem", "setTextView", "view", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "colorDefault", "setUpModuleCta", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "setUpImage", "backgroundImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundColorInt", "setUpA11y", "cardItem", "getTextColorResId", "darkMode", "", "getDefaultBackgroundColorResId", "getCtaColorResId", "getCtaActiveColorResId", "parseColor", "hexColor", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderShowcaseBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderShowcaseBanner.kt\ncom/disney/wdpro/support/dashboard/viewholder/TemplateViewHolderShowcaseBanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class TemplateViewHolderShowcaseBanner extends ViewHolder<CardViewItem<ShowcaseBannerCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;
    private final int darkCtaColorRes;
    private final int darkTextColorRes;
    private final int defaultDarkBackgroundRes;
    private final int lightColorRes;

    @NotNull
    private final ActionsView tmpBannerActions;

    @NotNull
    private final TopCenteredImageView tmpBannerBackground;

    @NotNull
    private final TextView tmpBannerSubtitle;

    @NotNull
    private final TextView tmpBannerTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcaseBanner(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.lightColorRes = c.white;
        this.darkTextColorRes = c.text_dark_blue;
        this.defaultDarkBackgroundRes = c.disney_teal;
        this.darkCtaColorRes = c.disney_blue;
        View viewFindViewById = view.findViewById(g.tmp_banner_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpBannerBackground = (TopCenteredImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(g.tmp_banner_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmpBannerTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.tmp_banner_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tmpBannerSubtitle = (TextView) viewFindViewById3;
        Object objFindViewById = view.findViewById(g.tmp_banner_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmpBannerActions = (ActionsView) objFindViewById;
    }

    private final int getCtaActiveColorResId(boolean darkMode) {
        return darkMode ? this.darkCtaColorRes : this.lightColorRes;
    }

    private final int getCtaColorResId(boolean darkMode) {
        return darkMode ? this.lightColorRes : this.darkCtaColorRes;
    }

    private final int getDefaultBackgroundColorResId(boolean darkMode) {
        return darkMode ? this.defaultDarkBackgroundRes : this.lightColorRes;
    }

    private final int getTextColorResId(boolean darkMode) {
        return darkMode ? this.lightColorRes : this.darkTextColorRes;
    }

    private final Integer parseColor(String hexColor) {
        try {
            return Integer.valueOf(Color.parseColor("#" + hexColor));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private final void setTextView(TextView view, Text text, int colorDefault) {
        ColorUI textColor;
        String strColor$default = null;
        view.setText(text != null ? text.getText() : null);
        h hVar = h.INSTANCE;
        if (text != null && (textColor = text.getTextColor()) != null) {
            strColor$default = ColorUI.color$default(textColor, null, 1, null);
        }
        view.setTextColor(h.d(hVar, strColor$default, colorDefault, null, 4, null));
    }

    private final void setUpA11y(ShowcaseBannerCardItem cardItem) {
        String str;
        String str2;
        Text title = cardItem.getTitle();
        String text = title != null ? title.getText() : null;
        if (text == null || StringsKt.isBlank(text)) {
            Text subtitle = cardItem.getSubtitle();
            String text2 = subtitle != null ? subtitle.getText() : null;
            if (text2 == null || StringsKt.isBlank(text2)) {
                ImageDefinition backgroundImageDefinition = cardItem.getBackgroundImageDefinition();
                String accessibilityText = backgroundImageDefinition != null ? backgroundImageDefinition.getAccessibilityText() : null;
                if (accessibilityText == null || StringsKt.isBlank(accessibilityText)) {
                    ((RecyclerView.g0) this).itemView.setFocusable(false);
                    ((RecyclerView.g0) this).itemView.setImportantForAccessibility(2);
                    return;
                }
            }
        }
        Text title2 = cardItem.getTitle();
        String text3 = title2 != null ? title2.getText() : null;
        if (text3 == null || StringsKt.isBlank(text3)) {
            str = "";
        } else {
            Text title3 = cardItem.getTitle();
            str = (title3 != null ? title3.getText() : null) + ".";
        }
        Text subtitle2 = cardItem.getSubtitle();
        String text4 = subtitle2 != null ? subtitle2.getText() : null;
        if (text4 == null || StringsKt.isBlank(text4)) {
            str2 = "";
        } else {
            Text subtitle3 = cardItem.getSubtitle();
            str2 = (subtitle3 != null ? subtitle3.getText() : null) + ".";
        }
        ImageDefinition backgroundImageDefinition2 = cardItem.getBackgroundImageDefinition();
        String accessibilityText2 = backgroundImageDefinition2 != null ? backgroundImageDefinition2.getAccessibilityText() : null;
        String str3 = str + SpecialEventCommerceConstants.WHITESPACE + str2 + SpecialEventCommerceConstants.WHITESPACE + (accessibilityText2 != null ? accessibilityText2 : "");
        if (cardItem.getModuleCta() != null) {
            b.g(((RecyclerView.g0) this).itemView, str3);
            return;
        }
        ((RecyclerView.g0) this).itemView.setImportantForAccessibility(1);
        ((RecyclerView.g0) this).itemView.setFocusable(true);
        ((RecyclerView.g0) this).itemView.setContentDescription(str3);
    }

    private final void setUpImage(ImageDefinition backgroundImageDefinition, int backgroundColorInt) {
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String imageRef = backgroundImageDefinition != null ? backgroundImageDefinition.getImageRef() : null;
        if (imageRef == null) {
            imageRef = "";
        }
        r.k(context, imageRef, this.tmpBannerBackground, null, new ColorDrawable(backgroundColorInt), false, null, 104, null);
    }

    private final void setUpModuleCta(CTA moduleCta) {
        if (moduleCta == null) {
            ((RecyclerView.g0) this).itemView.setClickable(false);
            return;
        }
        ((RecyclerView.g0) this).itemView.setClickable(true);
        View view = ((RecyclerView.g0) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        setupAction(view, moduleCta, this.actionHandler);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<ShowcaseBannerCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        ShowcaseBannerCardItem showcaseBannerCardItem = (ShowcaseBannerCardItem) cardViewItem.getCardItem();
        Boolean darkMode = showcaseBannerCardItem.getDarkMode();
        Boolean bool = Boolean.TRUE;
        int textColorResId = getTextColorResId(Intrinsics.areEqual(darkMode, bool));
        int ctaColorResId = getCtaColorResId(Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), bool));
        int ctaActiveColorResId = getCtaActiveColorResId(Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), bool));
        int defaultBackgroundColorResId = getDefaultBackgroundColorResId(Intrinsics.areEqual(showcaseBannerCardItem.getDarkMode(), bool));
        int color = a.getColor(((RecyclerView.g0) this).itemView.getContext(), textColorResId);
        Integer color2 = parseColor(showcaseBannerCardItem.getBackgroundColor());
        int iIntValue = color2 != null ? color2.intValue() : a.getColor(((RecyclerView.g0) this).itemView.getContext(), defaultBackgroundColorResId);
        setTextView(this.tmpBannerTitle, showcaseBannerCardItem.getTitle(), color);
        setTextView(this.tmpBannerSubtitle, showcaseBannerCardItem.getSubtitle(), color);
        if (this.tmpBannerActions.hasUserColors(showcaseBannerCardItem.getPrimaryCta())) {
            CTA primaryCta = showcaseBannerCardItem.getPrimaryCta();
            if (primaryCta != null) {
                this.tmpBannerActions.setPrimaryButtonColor(primaryCta);
            }
        } else {
            this.tmpBannerActions.setPrimaryButtonColor(ctaColorResId, ctaActiveColorResId);
        }
        if (this.tmpBannerActions.hasUserColors(showcaseBannerCardItem.getSecondaryCta())) {
            CTA secondaryCta = showcaseBannerCardItem.getSecondaryCta();
            if (secondaryCta != null) {
                this.tmpBannerActions.setSecondaryButtonColor(secondaryCta);
            }
        } else {
            this.tmpBannerActions.setSecondaryButtonColor(ctaColorResId);
        }
        this.tmpBannerActions.setActions(showcaseBannerCardItem.getPrimaryCta(), showcaseBannerCardItem.getSecondaryCta(), this.actionHandler, com.disney.wdpro.support.extensions.a.a(showcaseBannerCardItem.getPrimaryCta(), showcaseBannerCardItem.getModuleCta()), com.disney.wdpro.support.extensions.a.a(showcaseBannerCardItem.getSecondaryCta(), showcaseBannerCardItem.getModuleCta()));
        setUpModuleCta(showcaseBannerCardItem.getModuleCta());
        setUpImage(showcaseBannerCardItem.getBackgroundImageDefinition(), iIntValue);
        setUpA11y(showcaseBannerCardItem);
    }
}
