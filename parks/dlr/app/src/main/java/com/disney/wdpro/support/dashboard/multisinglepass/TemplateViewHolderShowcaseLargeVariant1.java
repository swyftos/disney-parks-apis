package com.disney.wdpro.support.dashboard.multisinglepass;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.BackgroundDTO;
import com.disney.wdpro.facility.flex.h;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.MultiSinglePassBannerCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.TopCenteredImageView;
import h70.c;
import h70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J$\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/dashboard/multisinglepass/TemplateViewHolderShowcaseLargeVariant1;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/MultiSinglePassBannerCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "tmpBannerBackground", "Lcom/disney/wdpro/support/views/TopCenteredImageView;", "tmpBannerTitle", "Landroid/widget/ImageView;", "tmpBannerDescription", "Landroid/widget/TextView;", "tmpBannerActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "bind", "", "cardViewItem", "setTextView", "view", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "hideWhenNull", "", "setUpModuleCta", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "setUpA11y", "cardItem", "scaleAndAlignImageToTopRight", "bitmap", "Landroid/graphics/Bitmap;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderShowcaseLargeVariant1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderShowcaseLargeVariant1.kt\ncom/disney/wdpro/support/dashboard/multisinglepass/TemplateViewHolderShowcaseLargeVariant1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class TemplateViewHolderShowcaseLargeVariant1 extends ViewHolder<CardViewItem<MultiSinglePassBannerCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ActionsView tmpBannerActions;

    @NotNull
    private final TopCenteredImageView tmpBannerBackground;

    @NotNull
    private final TextView tmpBannerDescription;

    @NotNull
    private final ImageView tmpBannerTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcaseLargeVariant1(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(g.tmp_banner_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpBannerBackground = (TopCenteredImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(g.tmp_banner_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmpBannerTitle = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.tmp_banner_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tmpBannerDescription = (TextView) viewFindViewById3;
        Object objFindViewById = view.findViewById(g.tmp_banner_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmpBannerActions = (ActionsView) objFindViewById;
    }

    private final void scaleAndAlignImageToTopRight(Bitmap bitmap) {
        TopCenteredImageView topCenteredImageView = this.tmpBannerBackground;
        Matrix matrix = new Matrix();
        float f = this.tmpBannerTitle.getResources().getDisplayMetrics().density;
        matrix.setScale(f, f);
        matrix.postTranslate(this.tmpBannerBackground.getResources().getDisplayMetrics().widthPixels - (bitmap.getWidth() * f), 0.0f);
        topCenteredImageView.setImageMatrix(matrix);
        this.tmpBannerBackground.setImageBitmap(bitmap);
    }

    private final void setTextView(TextView view, Text text, boolean hideWhenNull) {
        ColorUI textColor;
        String strColor = null;
        view.setText(text != null ? text.getText() : null);
        h hVar = h.INSTANCE;
        if (text != null && (textColor = text.getTextColor()) != null) {
            strColor = textColor.color(BackgroundDTO.BLACK_COLOR_STRING);
        }
        view.setTextColor(h.d(hVar, strColor, 0, null, 6, null));
        view.setVisibility((hideWhenNull && text == null) ? 8 : 0);
    }

    static /* synthetic */ void setTextView$default(TemplateViewHolderShowcaseLargeVariant1 templateViewHolderShowcaseLargeVariant1, TextView textView, Text text, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        templateViewHolderShowcaseLargeVariant1.setTextView(textView, text, z);
    }

    private final void setUpA11y(MultiSinglePassBannerCardItem cardItem) {
        ImageView imageView = this.tmpBannerTitle;
        ImageDefinition imageTitleUrl = cardItem.getImageTitleUrl();
        imageView.setContentDescription(imageTitleUrl != null ? imageTitleUrl.getAccessibilityText() : null);
        ((RecyclerView.g0) this).itemView.setFocusable(false);
        ((RecyclerView.g0) this).itemView.setImportantForAccessibility(2);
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
    public void bind(@NotNull CardViewItem<MultiSinglePassBannerCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        int i = c.disney_blue;
        int i2 = c.disney_actionable_blue;
        a.getColor(((RecyclerView.g0) this).itemView.getContext(), c.white);
        MultiSinglePassBannerCardItem multiSinglePassBannerCardItem = (MultiSinglePassBannerCardItem) cardViewItem.getCardItem();
        ImageDefinition imageTitleUrl = multiSinglePassBannerCardItem.getImageTitleUrl();
        if (imageTitleUrl != null) {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String imageRef = imageTitleUrl.getImageRef();
            r.k(context, imageRef == null ? "" : imageRef, this.tmpBannerTitle, null, null, false, null, 120, null);
        }
        TopCenteredImageView topCenteredImageView = this.tmpBannerBackground;
        ColorUI backgroundGradient = multiSinglePassBannerCardItem.getBackgroundGradient();
        GradientDrawable gradientDrawable = null;
        if (backgroundGradient != null) {
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            Context context2 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            gradientDrawable = new GradientDrawable(orientation, ColorUI.getColorArray$default(backgroundGradient, context2, 0, 2, null));
        }
        topCenteredImageView.setBackground(gradientDrawable);
        ImageDefinition backgroundImageURL = multiSinglePassBannerCardItem.getBackgroundImageURL();
        if (backgroundImageURL != null) {
            Context context3 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String imageRef2 = backgroundImageURL.getImageRef();
            r.k(context3, imageRef2 == null ? "" : imageRef2, this.tmpBannerBackground, null, null, false, null, 120, null);
        }
        setTextView(this.tmpBannerDescription, multiSinglePassBannerCardItem.getDescription(), true);
        if (!this.tmpBannerActions.checkSetCtaColors(multiSinglePassBannerCardItem.getPrimaryCta(), multiSinglePassBannerCardItem.getSecondaryCta())) {
            this.tmpBannerActions.setPrimaryButtonColor(i, i2);
            this.tmpBannerActions.setSecondaryButtonColor(i);
        }
        ActionsView.setActions$default(this.tmpBannerActions, multiSinglePassBannerCardItem.getPrimaryCta(), multiSinglePassBannerCardItem.getSecondaryCta(), this.actionHandler, false, false, 24, null);
        setUpModuleCta(multiSinglePassBannerCardItem.getModuleCta());
        setUpA11y(multiSinglePassBannerCardItem);
    }
}
