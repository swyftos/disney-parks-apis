package com.disney.wdpro.support.dashboard.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.h;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.TopCenteredImageView;
import h70.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J$\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0003H\u0002J\u0019\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0003¢\u0006\u0002\u00100R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/support/dashboard/viewholder/TemplateViewHolderHomeScreenBanner;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "tmpBannerContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "tmpBannerBackground", "Lcom/disney/wdpro/support/views/TopCenteredImageView;", "tmpHomeScreenIcon", "Landroid/widget/ImageView;", "tmpBannerTitle", "Landroid/widget/TextView;", "tmpBannerSubtitle", "tmpBannerTime", "tmpBannerActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "bind", "", "cardViewItem", "setTextView", "view", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "hideWhenNull", "", "setUpModuleCta", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "setUpSolidBg", "background", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "setUpGradientBg", "setUpBackgroundImage", "setUpIcon", "iconImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setUpA11y", "cardItem", "parseColor", "", "hexColor", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHomeScreenBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHomeScreenBanner.kt\ncom/disney/wdpro/support/dashboard/viewholder/TemplateViewHolderHomeScreenBanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
public final class TemplateViewHolderHomeScreenBanner extends ViewHolder<CardViewItem<HomeScreenBannerCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ActionsView tmpBannerActions;

    @NotNull
    private final TopCenteredImageView tmpBannerBackground;

    @NotNull
    private final ConstraintLayout tmpBannerContainer;

    @NotNull
    private final TextView tmpBannerSubtitle;

    @NotNull
    private final TextView tmpBannerTime;

    @NotNull
    private final TextView tmpBannerTitle;

    @NotNull
    private final ImageView tmpHomeScreenIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHomeScreenBanner(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.tmp_banner_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.tmpBannerContainer = constraintLayoutFindViewById;
        View viewFindViewById = view.findViewById(g.tmp_banner_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpBannerBackground = (TopCenteredImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(g.tmp_home_screen_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmpHomeScreenIcon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.tmp_banner_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tmpBannerTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(g.tmp_banner_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tmpBannerSubtitle = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(g.tmp_banner_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tmpBannerTime = (TextView) viewFindViewById5;
        Object objFindViewById = view.findViewById(g.tmp_banner_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmpBannerActions = (ActionsView) objFindViewById;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012 A[Catch: IllegalArgumentException -> 0x002a, TryCatch #0 {IllegalArgumentException -> 0x002a, blocks: (B:5:0x0007, B:11:0x0021, B:10:0x0012), top: B:14:0x0007 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x0012, please report this as an issue */
    private final Integer parseColor(String hexColor) {
        String str;
        if (hexColor != null) {
            try {
                str = StringsKt.contains$default(hexColor, "#", false, 2, (Object) null) ? hexColor : null;
                if (str == null) {
                    str = "#" + hexColor;
                }
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else {
            str = "#" + hexColor;
        }
        return Integer.valueOf(Color.parseColor(str));
    }

    private final void setTextView(TextView view, Text text, boolean hideWhenNull) {
        ColorUI textColor;
        String strColor$default = null;
        view.setText(text != null ? text.getText() : null);
        h hVar = h.INSTANCE;
        if (text != null && (textColor = text.getTextColor()) != null) {
            strColor$default = ColorUI.color$default(textColor, null, 1, null);
        }
        view.setTextColor(h.d(hVar, strColor$default, 0, null, 6, null));
        view.setVisibility((hideWhenNull && text == null) ? 8 : 0);
    }

    static /* synthetic */ void setTextView$default(TemplateViewHolderHomeScreenBanner templateViewHolderHomeScreenBanner, TextView textView, Text text, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        templateViewHolderHomeScreenBanner.setTextView(textView, text, z);
    }

    private final void setUpA11y(HomeScreenBannerCardItem cardItem) {
        ImageDefinition backgroundImage;
        String str;
        String str2;
        ImageDefinition backgroundImage2;
        Text title = cardItem.getTitle();
        String accessibilityText = null;
        String text = title != null ? title.getText() : null;
        if (text == null || StringsKt.isBlank(text)) {
            Text subtitle = cardItem.getSubtitle();
            String text2 = subtitle != null ? subtitle.getText() : null;
            if (text2 == null || StringsKt.isBlank(text2)) {
                HomeScreenBannerCardItem.Background background = cardItem.getBackground();
                String accessibilityText2 = (background == null || (backgroundImage = background.getBackgroundImage()) == null) ? null : backgroundImage.getAccessibilityText();
                if (accessibilityText2 == null || StringsKt.isBlank(accessibilityText2)) {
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
        HomeScreenBannerCardItem.Background background2 = cardItem.getBackground();
        if (background2 != null && (backgroundImage2 = background2.getBackgroundImage()) != null) {
            accessibilityText = backgroundImage2.getAccessibilityText();
        }
        String str3 = str + SpecialEventCommerceConstants.WHITESPACE + str2 + SpecialEventCommerceConstants.WHITESPACE + (accessibilityText != null ? accessibilityText : "");
        if (cardItem.getModuleCta() != null) {
            b.g(((RecyclerView.g0) this).itemView, str3);
            return;
        }
        ((RecyclerView.g0) this).itemView.setImportantForAccessibility(1);
        ((RecyclerView.g0) this).itemView.setFocusable(true);
        ((RecyclerView.g0) this).itemView.setContentDescription(str3);
    }

    private final void setUpBackgroundImage(HomeScreenBannerCardItem.Background background) {
        ImageDefinition backgroundImage = background.getBackgroundImage();
        if (backgroundImage == null) {
            this.tmpBannerBackground.setImageDrawable(null);
            return;
        }
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String imageRef = backgroundImage.getImageRef();
        if (imageRef == null) {
            imageRef = "";
        }
        r.k(context, imageRef, this.tmpBannerBackground, null, null, false, null, 120, null);
    }

    private final void setUpGradientBg(HomeScreenBannerCardItem.Background background) {
        HomeScreenBannerCardItem.Background.GradientBackground gradientBackground = background instanceof HomeScreenBannerCardItem.Background.GradientBackground ? (HomeScreenBannerCardItem.Background.GradientBackground) background : null;
        if (gradientBackground != null) {
            Integer color = parseColor(gradientBackground.getBackgroundGradientStart());
            Integer color2 = parseColor(gradientBackground.getBackgroundGradientEnd());
            if (color != null && color2 != null) {
                this.tmpBannerContainer.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{color.intValue(), color2.intValue()}));
            }
        } else {
            this.tmpBannerContainer.setBackground(null);
        }
        setUpBackgroundImage(background);
    }

    private final void setUpIcon(ImageDefinition iconImageDefinition) {
        if (iconImageDefinition != null) {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String imageRef = iconImageDefinition.getImageRef();
            if (imageRef == null) {
                imageRef = "";
            }
            r.k(context, imageRef, this.tmpHomeScreenIcon, null, null, false, null, 120, null);
        }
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

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    private final void setUpSolidBg(HomeScreenBannerCardItem.Background background) {
        Unit unit;
        HomeScreenBannerCardItem.Background.SolidBackground solidBackground = background instanceof HomeScreenBannerCardItem.Background.SolidBackground ? (HomeScreenBannerCardItem.Background.SolidBackground) background : null;
        if (solidBackground == null) {
            this.tmpBannerContainer.setBackground(null);
        } else {
            Integer color = parseColor(solidBackground.getBackgroundColor());
            if (color != null) {
                int iIntValue = color.intValue();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iIntValue);
                this.tmpBannerContainer.setBackground(gradientDrawable);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.tmpBannerContainer.setBackground(null);
            }
        }
        setUpBackgroundImage(background);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HomeScreenBannerCardItem> cardViewItem) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HomeScreenBannerCardItem homeScreenBannerCardItem = (HomeScreenBannerCardItem) cardViewItem.getCardItem();
        HomeScreenBannerCardItem.Background background = homeScreenBannerCardItem.getBackground();
        if (background instanceof HomeScreenBannerCardItem.Background.GradientBackground) {
            setUpGradientBg(homeScreenBannerCardItem.getBackground());
        } else if (background instanceof HomeScreenBannerCardItem.Background.SolidBackground) {
            setUpSolidBg(homeScreenBannerCardItem.getBackground());
        } else if (background instanceof HomeScreenBannerCardItem.Background.ImageBackground) {
            setUpBackgroundImage(homeScreenBannerCardItem.getBackground());
        } else if (background != null) {
            throw new NoWhenBranchMatchedException();
        }
        setTextView(this.tmpBannerTitle, homeScreenBannerCardItem.getTitle(), true);
        setTextView$default(this, this.tmpBannerSubtitle, homeScreenBannerCardItem.getSubtitle(), false, 4, null);
        setTextView(this.tmpBannerTime, homeScreenBannerCardItem.getTime(), true);
        if (!this.tmpBannerActions.checkSetCtaColors(homeScreenBannerCardItem.getPrimaryCta(), homeScreenBannerCardItem.getSecondaryCta())) {
            CTA primaryCta = homeScreenBannerCardItem.getPrimaryCta();
            if (primaryCta != null) {
                this.tmpBannerActions.setPrimaryButtonColor(primaryCta);
            }
            CTA secondaryCta = homeScreenBannerCardItem.getSecondaryCta();
            if (secondaryCta != null) {
                this.tmpBannerActions.setSecondaryButtonColor(secondaryCta);
            }
        }
        ActionsView.setActions$default(this.tmpBannerActions, homeScreenBannerCardItem.getPrimaryCta(), homeScreenBannerCardItem.getSecondaryCta(), this.actionHandler, false, false, 24, null);
        setUpModuleCta(homeScreenBannerCardItem.getModuleCta());
        setUpIcon(homeScreenBannerCardItem.getIconImageDefinition());
        setUpA11y(homeScreenBannerCardItem);
    }
}
