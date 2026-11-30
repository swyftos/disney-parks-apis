package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.ProgressIndicator;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J9\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0017\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010 J\u001a\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0017H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateDLRParkReservations;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/DLRParkReservationShowcaseSmallCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "extraWidget", "Landroid/view/ViewStub;", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "clearLottieAnimationOnViewRecycled", "loadImage", "context", "Landroid/content/Context;", "imageUrl", "", "imgvw", "Landroid/widget/ImageView;", "placeholder", "", "peptasiaDrawable", "Landroid/graphics/drawable/Drawable;", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "setMiniText", "miniText", "Lcom/disney/wdpro/support/dashboard/Text;", "setProgressIndicator", "selectedIndexForProgressIndicator", "(Ljava/lang/Integer;)V", "setTextViewDrawableColor", "textView", "Landroid/widget/TextView;", TtmlNode.ATTR_TTS_COLOR, "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateDLRParkReservations extends TemplateViewHolderShowcase<DLRParkReservationShowcaseSmallCardItem> {
    private final ViewStub extraWidget;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDLRParkReservations(View view, ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        setTxvwTitle((TextView) view.findViewById(R.id.tmpshowcase_small_txvw_title));
        setTxvwSubtitle((TextView) view.findViewById(R.id.tmpshowcase_small_txvw_subtitle));
        setTxvwMiniText((TextView) view.findViewById(R.id.tmpshowcase_small_txvw_minitext));
        setImgvwRight((ImageView) view.findViewById(R.id.tmpshowcase_small_imgvw_right));
        setActionsView((ActionsView) view.findViewById(R.id.tmpshowcase_small_vw_actions));
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.tmpshowcase_small_extra_widget);
        Intrinsics.checkNotNullExpressionValue(viewStub, "itemView.tmpshowcase_small_extra_widget");
        this.extraWidget = viewStub;
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<DLRParkReservationShowcaseSmallCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        setProgressIndicator(((DLRParkReservationShowcaseSmallCardItem) cardViewItem.getCardItem()).getSelectedIndexForProgressIndicator());
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase
    public void setMiniText(Text miniText) {
        super.setMiniText(miniText);
        TextView txvwMiniText = getTxvwMiniText();
        if ((txvwMiniText == null || txvwMiniText.getVisibility() != 8) && miniText != null) {
            if (TextStyle.VERIFIED == miniText.getTextStyle()) {
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                FontDrawable fontDrawable = new FontDrawable(context, R.font.peptasia, R.string.icon_dashboard_checkmark, 20.0f, (Integer) null, 16, (DefaultConstructorMarker) null);
                TextView txvwMiniText2 = getTxvwMiniText();
                if (txvwMiniText2 != null) {
                    txvwMiniText2.setCompoundDrawablesWithIntrinsicBounds(fontDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                setTextViewDrawableColor(getTxvwMiniText(), ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.snowball_active_green));
            } else {
                TextView txvwMiniText3 = getTxvwMiniText();
                if (txvwMiniText3 != null) {
                    txvwMiniText3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                TextView txvwMiniText4 = getTxvwMiniText();
                if (txvwMiniText4 != null) {
                    TextViewCompat.setTextAppearance(txvwMiniText4, TextStyle.IMPORTANT == miniText.getTextStyle() ? R.style.DashboardTextMedium_Alert : R.style.DashboardTextMedium);
                }
            }
            TextView txvwMiniText5 = getTxvwMiniText();
            if (txvwMiniText5 == null) {
                return;
            }
            String accessibilityText = miniText.getAccessibilityText();
            txvwMiniText5.setContentDescription(accessibilityText != null ? accessibilityText : miniText.getText());
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void loadImage(Context context, String imageUrl, ImageView imgvw, Integer placeholder, Drawable peptasiaDrawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        ImageUtils.loadImage$default(context, imageUrl, imgvw, (Integer) null, peptasiaDrawable, false, (Bitmap) null, 96, (Object) null);
    }

    private final void setTextViewDrawableColor(TextView textView, int color) {
        Intrinsics.checkNotNull(textView);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "textView!!.compoundDrawables");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    private final void setProgressIndicator(Integer selectedIndexForProgressIndicator) {
        Unit unit;
        if (selectedIndexForProgressIndicator != null) {
            int iIntValue = selectedIndexForProgressIndicator.intValue();
            if (new IntRange(1, ProgressIndicator.INSTANCE.getMAX_PROGRESS()).contains(selectedIndexForProgressIndicator.intValue())) {
                this.extraWidget.setVisibility(0);
                ((ProgressIndicator) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmpshowcase_small_extra_widget)).setProgress(iIntValue);
            } else {
                this.extraWidget.setVisibility(8);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.extraWidget.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmpshowcase_small_imgvw_right);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "itemView.tmpshowcase_small_imgvw_right");
        clearLottieAnimationOnViewRecycled(lottieAnimationView);
    }
}
