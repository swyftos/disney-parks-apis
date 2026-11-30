package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.support.views.ProgressIndicator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J9\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001aH\u0002J\u0017\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\fH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseSmall;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "extraWidget", "Landroid/view/ViewStub;", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "setMiniText", "miniText", "Lcom/disney/wdpro/support/dashboard/Text;", "loadImage", "context", "Landroid/content/Context;", "imageUrl", "", "imgvw", "Landroid/widget/ImageView;", "placeholder", "", "peptasiaDrawable", "Landroid/graphics/drawable/Drawable;", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "setTextViewDrawableColor", "textView", "Landroid/widget/TextView;", "color", "setProgressIndicator", "selectedIndexForProgressIndicator", "(Ljava/lang/Integer;)V", "clearLottieAnimationOnViewRecycled", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseSmall\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2120:1\n257#2,2:2121\n299#2,2:2124\n1#3:2123\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderShowcaseSmall\n*L\n798#1:2121,2\n803#1:2124,2\n*E\n"})
public final class TemplateViewHolderShowcaseSmall extends TemplateViewHolderShowcase<ShowcaseSmallCardItem> {
    public static final int $stable = 8;

    @NotNull
    private final ViewStub extraWidget;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderShowcaseSmall(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        setTxvwTitle((TextView) view.findViewById(h70.g.tmpshowcase_small_txvw_title));
        setTxvwSubtitle((TextView) view.findViewById(h70.g.tmpshowcase_small_txvw_subtitle));
        setTxvwMiniText((TextView) view.findViewById(h70.g.tmpshowcase_small_txvw_minitext));
        setImgvwRight((ImageView) view.findViewById(h70.g.tmpshowcase_small_imgvw_right));
        setActionsView((ActionsView) view.findViewById(h70.g.tmpshowcase_small_vw_actions));
        View viewFindViewById = view.findViewById(h70.g.tmpshowcase_small_extra_widget);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.extraWidget = (ViewStub) viewFindViewById;
    }

    private final void setProgressIndicator(Integer selectedIndexForProgressIndicator) {
        if (selectedIndexForProgressIndicator == null) {
            this.extraWidget.setVisibility(8);
            return;
        }
        int iIntValue = selectedIndexForProgressIndicator.intValue();
        ViewStub viewStub = this.extraWidget;
        ProgressIndicator.Companion companion = ProgressIndicator.INSTANCE;
        int iA = companion.a();
        int iIntValue2 = selectedIndexForProgressIndicator.intValue();
        viewStub.setVisibility(1 <= iIntValue2 && iIntValue2 <= iA ? 0 : 8);
        int iA2 = companion.a();
        int iIntValue3 = selectedIndexForProgressIndicator.intValue();
        if (1 > iIntValue3 || iIntValue3 > iA2) {
            return;
        }
        ((ProgressIndicator) ((RecyclerView.g0) this).itemView.findViewById(h70.g.tmpshowcase_small_extra_widget)).setProgress(iIntValue);
    }

    private final void setTextViewDrawableColor(TextView textView, int color) {
        Intrinsics.checkNotNull(textView);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<ShowcaseSmallCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        setProgressIndicator(((ShowcaseSmallCardItem) cardViewItem.getCardItem()).getSelectedIndexForProgressIndicator());
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        ImageView imgvwRight = getImgvwRight();
        LottieAnimationView lottieAnimationView = imgvwRight instanceof LottieAnimationView ? (LottieAnimationView) imgvwRight : null;
        if (lottieAnimationView != null) {
            clearLottieAnimationOnViewRecycled(lottieAnimationView);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void loadImage(@NotNull Context context, @NotNull String imageUrl, @NotNull ImageView imgvw, @Nullable Integer placeholder, @Nullable Drawable peptasiaDrawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        r.k(context, imageUrl, imgvw, null, peptasiaDrawable, false, null, 96, null);
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase
    public void setMiniText(@Nullable Text miniText) {
        super.setMiniText(miniText);
        TextView txvwMiniText = getTxvwMiniText();
        if ((txvwMiniText == null || txvwMiniText.getVisibility() != 8) && miniText != null) {
            if (TextStyle.VERIFIED == miniText.getTextStyle()) {
                Context context = ((RecyclerView.g0) this).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                r70.a aVar = new r70.a(context, h70.f.peptasia, h70.l.icon_dashboard_checkmark, 20.0f, (Integer) null, 16, (DefaultConstructorMarker) null);
                TextView txvwMiniText2 = getTxvwMiniText();
                if (txvwMiniText2 != null) {
                    txvwMiniText2.setCompoundDrawablesWithIntrinsicBounds(aVar, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                setTextViewDrawableColor(getTxvwMiniText(), androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), h70.c.snowball_active_green));
            } else {
                TextView txvwMiniText3 = getTxvwMiniText();
                if (txvwMiniText3 != null) {
                    txvwMiniText3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                TextView txvwMiniText4 = getTxvwMiniText();
                if (txvwMiniText4 != null) {
                    androidx.core.widget.i.n(txvwMiniText4, TextStyle.IMPORTANT == miniText.getTextStyle() ? h70.m.DashboardTextMedium_Alert : h70.m.DashboardTextMedium);
                }
            }
            TextView txvwMiniText5 = getTxvwMiniText();
            if (txvwMiniText5 != null) {
                String accessibilityText = miniText.getAccessibilityText();
                if (accessibilityText == null) {
                    accessibilityText = miniText.getText();
                }
                txvwMiniText5.setContentDescription(accessibilityText);
            }
        }
    }
}
