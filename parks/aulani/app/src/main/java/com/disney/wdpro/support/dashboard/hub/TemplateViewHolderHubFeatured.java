package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubFeaturedCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.PicassoTarget;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.HyperionButton;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderHubFeatured.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFeatured;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubFeaturedCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "backgroundImageVw", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "backgroundVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ctaVw", "Lcom/disney/wdpro/support/views/HyperionButton;", "ctx", "Landroid/content/Context;", "descriptionVw", "Landroid/widget/TextView;", "noteVw", "subtitleVw", "titleVw", "bind", "", "cardViewItem", "scaleAndAlignImageToTopRight", "bitmap", "Landroid/graphics/Bitmap;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderHubFeatured extends ViewHolder<CardViewItem<HubFeaturedCardItem>> {
    private final ActionHandler actionHandler;
    private ImageView backgroundImageVw;
    private ConstraintLayout backgroundVw;
    private HyperionButton ctaVw;
    private final Context ctx;
    private TextView descriptionVw;
    private TextView noteVw;
    private TextView subtitleVw;
    private TextView titleVw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubFeatured(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
        this.backgroundVw = view.findViewById(R.id.hub_featured_item_bg);
        this.backgroundImageVw = (ImageView) view.findViewById(R.id.background_image);
        TextView textView = (TextView) view.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.title");
        this.titleVw = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.subtitle");
        this.subtitleVw = textView2;
        TextView textView3 = (TextView) view.findViewById(R.id.description);
        Intrinsics.checkNotNullExpressionValue(textView3, "itemView.description");
        this.descriptionVw = textView3;
        HyperionButton hyperionButton = (HyperionButton) view.findViewById(R.id.cta);
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "itemView.cta");
        this.ctaVw = hyperionButton;
        TextView textView4 = (TextView) view.findViewById(R.id.note);
        Intrinsics.checkNotNullExpressionValue(textView4, "itemView.note");
        this.noteVw = textView4;
        TextViewCompat.setLineHeight(textView4, view.getResources().getDimensionPixelSize(R.dimen.hub_featured_note_line_height));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubFeaturedCardItem> cardViewItem) {
        GradientDrawable gradientDrawable;
        int iComputeEffectiveColor;
        int iComputeEffectiveColor2;
        int iComputeEffectiveColor3;
        ColorUI textColor;
        ColorUI textColor2;
        ColorUI textColor3;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubFeaturedCardItem hubFeaturedCardItem = (HubFeaturedCardItem) cardViewItem.getCardItem();
        ConstraintLayout constraintLayout = this.backgroundVw;
        String backgroundColorHex = hubFeaturedCardItem.getBackgroundColorHex();
        if (backgroundColorHex == null || (gradientDrawable = ViewHolder.computeBackground$default(this, hubFeaturedCardItem.getBackgroundGradientColor1Hex(), hubFeaturedCardItem.getBackgroundGradientColor2Hex(), backgroundColorHex, null, 0, 24, null)) == null) {
            ColorUI backgroundColor = hubFeaturedCardItem.getBackgroundColor();
            if (backgroundColor != null) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                gradientDrawable = new GradientDrawable(orientation, ColorUI.getColorArray$default(backgroundColor, context, 0, 2, null));
            } else {
                gradientDrawable = null;
            }
        }
        constraintLayout.setBackground(gradientDrawable);
        String backgroundImage = hubFeaturedCardItem.getBackgroundImage();
        if (backgroundImage != null) {
            Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
            ImageView imageView = this.backgroundImageVw;
            Intrinsics.checkNotNullExpressionValue(imageView, "backgroundImageVw");
            ImageUtils.loadImageWithCustomTarget$default(context2, backgroundImage, imageView, null, null, new PicassoTarget() { // from class: com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFeatured$bind$1$3$1
                @Override // com.disney.wdpro.support.util.PicassoTarget, com.squareup.picasso.Target
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    if (bitmap != null) {
                        this.this$0.scaleAndAlignImageToTopRight(bitmap);
                    }
                }
            }, 24, null);
        }
        ImageView imageView2 = this.backgroundImageVw;
        Intrinsics.checkNotNullExpressionValue(imageView2, "backgroundImageVw");
        ImageView imageView3 = imageView2;
        String backgroundImage2 = hubFeaturedCardItem.getBackgroundImage();
        boolean z = true;
        imageView3.setVisibility(backgroundImage2 == null || StringsKt.isBlank(backgroundImage2) ? 8 : 0);
        TextView textView = this.titleVw;
        Text title = hubFeaturedCardItem.getTitle();
        textView.setText(title != null ? title.getText() : null);
        TextView textView2 = this.titleVw;
        Text title2 = hubFeaturedCardItem.getTitle();
        AccessibilityUtil.setTextViewContentDescription(textView2, title2 != null ? title2.getAccessibilityText() : null, (Boolean) true);
        TextView textView3 = this.titleVw;
        Text title3 = hubFeaturedCardItem.getTitle();
        if (title3 == null || (textColor3 = title3.getTextColor()) == null) {
            Context context3 = this.ctx;
            Text title4 = hubFeaturedCardItem.getTitle();
            iComputeEffectiveColor = ViewUtil.computeEffectiveColor(context3, title4 != null ? title4.getTextColorHex() : null, R.color.black);
        } else {
            Context context4 = this.ctx;
            Intrinsics.checkNotNullExpressionValue(context4, "ctx");
            iComputeEffectiveColor = textColor3.getColor(context4, R.color.black);
        }
        textView3.setTextColor(iComputeEffectiveColor);
        TextView textView4 = this.titleVw;
        Text title5 = hubFeaturedCardItem.getTitle();
        String text = title5 != null ? title5.getText() : null;
        textView4.setVisibility(text == null || StringsKt.isBlank(text) ? 8 : 0);
        TextView textView5 = this.subtitleVw;
        Text subtitle = hubFeaturedCardItem.getSubtitle();
        textView5.setText(subtitle != null ? subtitle.getText() : null);
        TextView textView6 = this.subtitleVw;
        Text subtitle2 = hubFeaturedCardItem.getSubtitle();
        AccessibilityUtil.setTextViewContentDescription(textView6, subtitle2 != null ? subtitle2.getAccessibilityText() : null, (Boolean) true);
        TextView textView7 = this.subtitleVw;
        Text subtitle3 = hubFeaturedCardItem.getSubtitle();
        if (subtitle3 == null || (textColor2 = subtitle3.getTextColor()) == null) {
            Context context5 = this.ctx;
            Text subtitle4 = hubFeaturedCardItem.getSubtitle();
            iComputeEffectiveColor2 = ViewUtil.computeEffectiveColor(context5, subtitle4 != null ? subtitle4.getTextColorHex() : null, R.color.black);
        } else {
            Context context6 = this.ctx;
            Intrinsics.checkNotNullExpressionValue(context6, "ctx");
            iComputeEffectiveColor2 = textColor2.getColor(context6, R.color.black);
        }
        textView7.setTextColor(iComputeEffectiveColor2);
        TextView textView8 = this.subtitleVw;
        Text subtitle5 = hubFeaturedCardItem.getSubtitle();
        String text2 = subtitle5 != null ? subtitle5.getText() : null;
        textView8.setVisibility(text2 == null || StringsKt.isBlank(text2) ? 8 : 0);
        TextView textView9 = this.descriptionVw;
        Text description = hubFeaturedCardItem.getDescription();
        textView9.setText(description != null ? description.getText() : null);
        TextView textView10 = this.descriptionVw;
        Text description2 = hubFeaturedCardItem.getDescription();
        AccessibilityUtil.setTextViewContentDescription(textView10, description2 != null ? description2.getAccessibilityText() : null);
        TextView textView11 = this.descriptionVw;
        Text description3 = hubFeaturedCardItem.getDescription();
        if (description3 == null || (textColor = description3.getTextColor()) == null) {
            Context context7 = this.ctx;
            Text description4 = hubFeaturedCardItem.getDescription();
            iComputeEffectiveColor3 = ViewUtil.computeEffectiveColor(context7, description4 != null ? description4.getTextColorHex() : null, R.color.black);
        } else {
            Context context8 = this.ctx;
            Intrinsics.checkNotNullExpressionValue(context8, "ctx");
            iComputeEffectiveColor3 = textColor.getColor(context8, R.color.black);
        }
        textView11.setTextColor(iComputeEffectiveColor3);
        TextView textView12 = this.descriptionVw;
        Text description5 = hubFeaturedCardItem.getDescription();
        String text3 = description5 != null ? description5.getText() : null;
        if (text3 != null && !StringsKt.isBlank(text3)) {
            z = false;
        }
        textView12.setVisibility(z ? 8 : 0);
        CTA cta = hubFeaturedCardItem.getCta();
        if (cta != null) {
            setHyperionButtonProperties(this.ctaVw, cta, this.actionHandler);
        }
        TextView textView13 = this.noteVw;
        Text note = hubFeaturedCardItem.getNote();
        textView13.setText(note != null ? note.getText() : null);
        TextView textView14 = this.noteVw;
        Text note2 = hubFeaturedCardItem.getNote();
        AccessibilityUtil.setTextViewContentDescription(textView14, note2 != null ? note2.getAccessibilityText() : null);
        TextView textView15 = this.noteVw;
        Context context9 = this.ctx;
        Text note3 = hubFeaturedCardItem.getNote();
        textView15.setTextColor(ViewUtil.computeEffectiveColor(context9, note3 != null ? note3.getTextColorHex() : null, R.color.black));
        this.noteVw.setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, hubFeaturedCardItem.getNoteBackgroundColorHex(), R.color.white));
        TextView textView16 = this.noteVw;
        Text note4 = hubFeaturedCardItem.getNote();
        String text4 = note4 != null ? note4.getText() : null;
        textView16.setVisibility((text4 == null || StringsKt.isBlank(text4)) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleAndAlignImageToTopRight(Bitmap bitmap) {
        ImageView imageView = this.backgroundImageVw;
        Matrix matrix = new Matrix();
        float f = this.backgroundImageVw.getResources().getDisplayMetrics().density;
        matrix.setScale(f, f);
        matrix.postTranslate(this.backgroundImageVw.getResources().getDisplayMetrics().widthPixels - (bitmap.getWidth() * f), 0.0f);
        imageView.setImageMatrix(matrix);
        this.backgroundImageVw.setImageBitmap(bitmap);
    }
}
