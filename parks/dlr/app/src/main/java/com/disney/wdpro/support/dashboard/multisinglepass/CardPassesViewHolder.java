package com.disney.wdpro.support.dashboard.multisinglepass;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.p;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.h;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.VerticalModuleSubCardItem;
import com.disney.wdpro.support.extensions.a;
import com.disney.wdpro.support.flex.ColorUI;
import h70.c;
import h70.e;
import h70.g;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/dashboard/multisinglepass/CardPassesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Landroid/widget/TextView;", "view", "", "text", "", "setAccessibilityText", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/dashboard/VerticalModuleSubCardItem;", "cardViewItem", "bindCtas", "(Lcom/disney/wdpro/support/dashboard/VerticalModuleSubCardItem;)V", "bindPlayAnimation", "Lcom/airbnb/lottie/LottieAnimationView;", "thumbnail", "clearAnimationFor", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "bind", "clearLottieAnimationOnViewRecycled", "()V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "tvHeader", "Landroid/widget/TextView;", "tvTitle", "tvSubtitle", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "ctaActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "cardContent", "Landroid/view/View;", "backgroundImage", "Landroidx/constraintlayout/widget/ConstraintLayout;", "outerCardContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "EMPTY", "Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CardPassesViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final String EMPTY;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final LottieAnimationView backgroundImage;

    @NotNull
    private final View cardContent;

    @NotNull
    private final ActionsView ctaActions;

    @NotNull
    private final ConstraintLayout outerCardContent;

    @NotNull
    private final LottieAnimationView thumbnail;

    @NotNull
    private final TextView tvHeader;

    @NotNull
    private final TextView tvSubtitle;

    @NotNull
    private final TextView tvTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardPassesViewHolder(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(g.txt_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvHeader = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(g.txt_passes_sub_card_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.txt_passes_sub_card_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvSubtitle = (TextView) viewFindViewById3;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(g.img_thumbnail);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.thumbnail = lottieAnimationViewFindViewById;
        Object objFindViewById = view.findViewById(g.passes_sub_card_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.ctaActions = (ActionsView) objFindViewById;
        View viewFindViewById4 = view.findViewById(g.card_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.cardContent = viewFindViewById4;
        LottieAnimationView lottieAnimationViewFindViewById2 = view.findViewById(g.subcard_background_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById2, "findViewById(...)");
        this.backgroundImage = lottieAnimationViewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.outer_card_content);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.outerCardContent = constraintLayoutFindViewById;
        this.EMPTY = "";
    }

    private final void bindCtas(VerticalModuleSubCardItem cardViewItem) {
        if (cardViewItem.getPrimaryCta() == null && cardViewItem.getSecondaryCta() == null) {
            this.ctaActions.setVisibility(8);
            return;
        }
        this.ctaActions.setVisibility(0);
        ActionsView.setActions$default(this.ctaActions, cardViewItem.getPrimaryCta(), cardViewItem.getSecondaryCta(), this.actionHandler, false, false, 24, null);
        if (cardViewItem.getPrimaryCta() != null) {
            this.ctaActions.setPrimaryButtonColor(cardViewItem.getPrimaryCta());
        }
        if (cardViewItem.getSecondaryCta() != null) {
            this.ctaActions.setSecondaryButtonColor(cardViewItem.getSecondaryCta());
        }
    }

    private final void bindPlayAnimation(VerticalModuleSubCardItem cardViewItem) {
        if (cardViewItem.getPlayAnimation()) {
            this.thumbnail.u();
            cardViewItem.setPlayAnimation(false);
        } else {
            if (this.thumbnail.s()) {
                return;
            }
            this.thumbnail.setProgress(1.0f);
        }
    }

    private final void clearAnimationFor(LottieAnimationView thumbnail) {
        thumbnail.l();
        p drawable = thumbnail.getDrawable();
        if (drawable == null || !(drawable instanceof p)) {
            return;
        }
        drawable.x();
    }

    private final void setAccessibilityText(TextView view, String text) {
        if (text == null || text.length() == 0) {
            return;
        }
        view.setContentDescription(text);
    }

    public void bind(@NotNull VerticalModuleSubCardItem cardViewItem) {
        int color;
        String text;
        int color2;
        String text2;
        String text3;
        String text4;
        String text5;
        String accessibilityText;
        ColorUI textColor;
        ColorUI textColor2;
        ColorUI textColor3;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VerticalPassesModuleViewHolderKt.loadImage$default(context, this.thumbnail, cardViewItem.getThumbnail(), Integer.valueOf(e.card_placeholder), 0, false, 48, null);
        Context context2 = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        VerticalPassesModuleViewHolderKt.loadImage$default(context2, this.backgroundImage, cardViewItem.getBackgroundImage(), null, 0, true, 24, null);
        h.INSTANCE.e(this.outerCardContent, cardViewItem.getBackgroundGradient(), cardViewItem.getBackgroundGradientDirection());
        Text header = cardViewItem.getHeader();
        String text6 = null;
        a.g(this.tvHeader, header != null ? header.getText() : null, 0, 2, null);
        TextView textView = this.tvHeader;
        int color3 = -16777216;
        if (header == null || (textColor3 = header.getTextColor()) == null) {
            color = -16777216;
        } else {
            Context context3 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            color = textColor3.getColor(context3, c.black);
        }
        textView.setTextColor(color);
        TextView textView2 = this.tvHeader;
        if (header == null || (text = header.getAccessibilityText()) == null) {
            text = header != null ? header.getText() : null;
        }
        setAccessibilityText(textView2, text);
        Text title = cardViewItem.getTitle();
        a.g(this.tvTitle, title != null ? title.getText() : null, 0, 2, null);
        TextView textView3 = this.tvTitle;
        if (title == null || (textColor2 = title.getTextColor()) == null) {
            color2 = -16777216;
        } else {
            Context context4 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            color2 = textColor2.getColor(context4, c.black);
        }
        textView3.setTextColor(color2);
        TextView textView4 = this.tvTitle;
        if (title == null || (text2 = title.getAccessibilityText()) == null) {
            text2 = title != null ? title.getText() : null;
        }
        setAccessibilityText(textView4, text2);
        Text subtitle = cardViewItem.getSubtitle();
        a.g(this.tvSubtitle, subtitle != null ? subtitle.getText() : null, 0, 2, null);
        TextView textView5 = this.tvSubtitle;
        if (subtitle != null && (textColor = subtitle.getTextColor()) != null) {
            Context context5 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            color3 = textColor.getColor(context5, c.black);
        }
        textView5.setTextColor(color3);
        TextView textView6 = this.tvSubtitle;
        if (subtitle == null || (text3 = subtitle.getAccessibilityText()) == null) {
            text3 = subtitle != null ? subtitle.getText() : null;
        }
        setAccessibilityText(textView6, text3);
        if (cardViewItem.getModuleCTA() != null) {
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(l.accessibility_dashboard_card);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Text header2 = cardViewItem.getHeader();
            if (header2 == null || (text4 = header2.getAccessibilityText()) == null) {
                Text header3 = cardViewItem.getHeader();
                text4 = header3 != null ? header3.getText() : null;
            }
            Text title2 = cardViewItem.getTitle();
            if (title2 == null || (text5 = title2.getAccessibilityText()) == null) {
                Text title3 = cardViewItem.getTitle();
                text5 = title3 != null ? title3.getText() : null;
            }
            Text subtitle2 = cardViewItem.getSubtitle();
            if (subtitle2 == null || (accessibilityText = subtitle2.getAccessibilityText()) == null) {
                Text subtitle3 = cardViewItem.getSubtitle();
                if (subtitle3 != null) {
                    text6 = subtitle3.getText();
                }
            } else {
                text6 = accessibilityText;
            }
            String str = this.EMPTY;
            String strE = m.e(string, new Object[]{text4, text5, text6, str, str});
            this.cardContent.setImportantForAccessibility(1);
            a.i(this.cardContent, cardViewItem.getModuleCTA(), this.actionHandler, false, 0, 12, null);
            b.g(this.cardContent, strE);
        } else {
            this.cardContent.setImportantForAccessibility(2);
            this.cardContent.setContentDescription(null);
        }
        bindCtas(cardViewItem);
        bindPlayAnimation(cardViewItem);
    }

    public final void clearLottieAnimationOnViewRecycled() {
        clearAnimationFor(this.thumbnail);
    }
}
