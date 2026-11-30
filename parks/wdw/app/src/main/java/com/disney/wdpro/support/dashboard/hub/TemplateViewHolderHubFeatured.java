package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.f0;
import com.disney.wdpro.facility.flex.s;
import com.disney.wdpro.facility.flex.z;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubFeaturedCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.HyperionButton;
import com.squareup.picasso.Picasso;
import h80.c;
import h80.d;
import h80.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFeatured;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubFeaturedCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "backgroundVw", "Landroidx/constraintlayout/widget/ConstraintLayout;", "backgroundImageVw", "Landroid/widget/ImageView;", "titleVw", "Landroid/widget/TextView;", "subtitleVw", "descriptionVw", "ctaVw", "Lcom/disney/wdpro/support/views/HyperionButton;", "noteVw", "bind", "", "cardViewItem", "scaleAndAlignImageToTopRight", "bitmap", "Landroid/graphics/Bitmap;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHubFeatured.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHubFeatured.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFeatured\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,115:1\n1#2:116\n299#3,2:117\n299#3,2:119\n299#3,2:121\n299#3,2:123\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderHubFeatured.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubFeatured\n*L\n62#1:117,2\n66#1:119,2\n71#1:121,2\n76#1:123,2\n*E\n"})
public final class TemplateViewHolderHubFeatured extends ViewHolder<CardViewItem<HubFeaturedCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private ImageView backgroundImageVw;

    @NotNull
    private ConstraintLayout backgroundVw;

    @NotNull
    private HyperionButton ctaVw;
    private final Context ctx;

    @NotNull
    private TextView descriptionVw;

    @NotNull
    private TextView noteVw;

    @NotNull
    private TextView subtitleVw;

    @NotNull
    private TextView titleVw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubFeatured(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.hub_featured_item_bg);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.backgroundVw = constraintLayoutFindViewById;
        View viewFindViewById = view.findViewById(g.background_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.backgroundImageVw = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(g.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleVw = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleVw = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(g.description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.descriptionVw = (TextView) viewFindViewById4;
        Object objFindViewById = view.findViewById(g.cta);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.ctaVw = (HyperionButton) objFindViewById;
        View viewFindViewById5 = view.findViewById(g.note);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.noteVw = textView;
        i.k(textView, view.getResources().getDimensionPixelSize(d.hub_featured_note_line_height));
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

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubFeaturedCardItem> cardViewItem) {
        Drawable gradientDrawable;
        int iD;
        int iD2;
        int iD3;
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
                Context context = ((RecyclerView.g0) this).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                gradientDrawable = new GradientDrawable(orientation, ColorUI.getColorArray$default(backgroundColor, context, 0, 2, null));
            } else {
                gradientDrawable = null;
            }
        }
        constraintLayout.setBackground(gradientDrawable);
        String backgroundImage = hubFeaturedCardItem.getBackgroundImage();
        if (backgroundImage != null) {
            Context context2 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            s.o(context2, backgroundImage, this.backgroundImageVw, null, null, new z() { // from class: com.disney.wdpro.support.dashboard.hub.TemplateViewHolderHubFeatured$bind$1$3$1
                @Override // com.disney.wdpro.facility.flex.z
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    if (bitmap != null) {
                        this.this$0.scaleAndAlignImageToTopRight(bitmap);
                    }
                }
            }, 24, null);
        }
        ImageView imageView = this.backgroundImageVw;
        String backgroundImage2 = hubFeaturedCardItem.getBackgroundImage();
        boolean z = true;
        imageView.setVisibility(backgroundImage2 == null || StringsKt.isBlank(backgroundImage2) ? 8 : 0);
        TextView textView = this.titleVw;
        Text title = hubFeaturedCardItem.getTitle();
        textView.setText(title != null ? title.getText() : null);
        TextView textView2 = this.titleVw;
        Text title2 = hubFeaturedCardItem.getTitle();
        String accessibilityText = title2 != null ? title2.getAccessibilityText() : null;
        Boolean bool = Boolean.TRUE;
        b.G(textView2, accessibilityText, bool);
        TextView textView3 = this.titleVw;
        Text title3 = hubFeaturedCardItem.getTitle();
        if (title3 == null || (textColor3 = title3.getTextColor()) == null) {
            Context context3 = this.ctx;
            Text title4 = hubFeaturedCardItem.getTitle();
            iD = f0.d(context3, title4 != null ? title4.getTextColorHex() : null, c.black);
        } else {
            Context context4 = this.ctx;
            Intrinsics.checkNotNullExpressionValue(context4, "ctx");
            iD = textColor3.getColor(context4, c.black);
        }
        textView3.setTextColor(iD);
        TextView textView4 = this.titleVw;
        Text title5 = hubFeaturedCardItem.getTitle();
        String text = title5 != null ? title5.getText() : null;
        textView4.setVisibility(text == null || StringsKt.isBlank(text) ? 8 : 0);
        TextView textView5 = this.subtitleVw;
        Text subtitle = hubFeaturedCardItem.getSubtitle();
        textView5.setText(subtitle != null ? subtitle.getText() : null);
        TextView textView6 = this.subtitleVw;
        Text subtitle2 = hubFeaturedCardItem.getSubtitle();
        b.G(textView6, subtitle2 != null ? subtitle2.getAccessibilityText() : null, bool);
        TextView textView7 = this.subtitleVw;
        Text subtitle3 = hubFeaturedCardItem.getSubtitle();
        if (subtitle3 == null || (textColor2 = subtitle3.getTextColor()) == null) {
            Context context5 = this.ctx;
            Text subtitle4 = hubFeaturedCardItem.getSubtitle();
            iD2 = f0.d(context5, subtitle4 != null ? subtitle4.getTextColorHex() : null, c.black);
        } else {
            Context context6 = this.ctx;
            Intrinsics.checkNotNullExpressionValue(context6, "ctx");
            iD2 = textColor2.getColor(context6, c.black);
        }
        textView7.setTextColor(iD2);
        TextView textView8 = this.subtitleVw;
        Text subtitle5 = hubFeaturedCardItem.getSubtitle();
        String text2 = subtitle5 != null ? subtitle5.getText() : null;
        textView8.setVisibility(text2 == null || StringsKt.isBlank(text2) ? 8 : 0);
        TextView textView9 = this.descriptionVw;
        Text description = hubFeaturedCardItem.getDescription();
        textView9.setText(description != null ? description.getText() : null);
        TextView textView10 = this.descriptionVw;
        Text description2 = hubFeaturedCardItem.getDescription();
        b.F(textView10, description2 != null ? description2.getAccessibilityText() : null);
        TextView textView11 = this.descriptionVw;
        Text description3 = hubFeaturedCardItem.getDescription();
        if (description3 == null || (textColor = description3.getTextColor()) == null) {
            Context context7 = this.ctx;
            Text description4 = hubFeaturedCardItem.getDescription();
            iD3 = f0.d(context7, description4 != null ? description4.getTextColorHex() : null, c.black);
        } else {
            Context context8 = this.ctx;
            Intrinsics.checkNotNullExpressionValue(context8, "ctx");
            iD3 = textColor.getColor(context8, c.black);
        }
        textView11.setTextColor(iD3);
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
        b.F(textView14, note2 != null ? note2.getAccessibilityText() : null);
        TextView textView15 = this.noteVw;
        Context context9 = this.ctx;
        Text note3 = hubFeaturedCardItem.getNote();
        textView15.setTextColor(f0.d(context9, note3 != null ? note3.getTextColorHex() : null, c.black));
        this.noteVw.setBackgroundColor(f0.d(this.ctx, hubFeaturedCardItem.getNoteBackgroundColorHex(), c.white));
        TextView textView16 = this.noteVw;
        Text note4 = hubFeaturedCardItem.getNote();
        String text4 = note4 != null ? note4.getText() : null;
        textView16.setVisibility((text4 == null || StringsKt.isBlank(text4)) ? 8 : 0);
    }
}
