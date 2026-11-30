package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u001bB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0016\u0010\r\u001a\u00020\n*\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J \u0010\u0010\u001a\u00020\n*\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010\u0014\u001a\u00020\n*\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0016\u0010\u0017\u001a\u00020\n*\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0016\u0010\u0018\u001a\u00020\n*\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderDoubleCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/DoubleCardCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bind", "", "cardViewItem", "clearLottieAnimationOnViewRecycled", "loadImage", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setColors", "backgroundColorHex", "", "textColorHex", "setTitle", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "setUpA11y", "setUpAction", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderDoubleCard extends ViewHolder<CardViewItem<DoubleCardCardItem>> {
    public static final int CARDS_COUNT = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_BACKGROUND_COLOR_RES = R.color.snowball_active_blue;
    private static final int DEFAULT_TEXT_COLOR_RES = R.color.white;
    private final ActionHandler actionHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderDoubleCard(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
    }

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderDoubleCard$Companion;", "", "()V", "CARDS_COUNT", "", "DEFAULT_BACKGROUND_COLOR_RES", "getDEFAULT_BACKGROUND_COLOR_RES", "()I", "DEFAULT_TEXT_COLOR_RES", "getDEFAULT_TEXT_COLOR_RES", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getDEFAULT_BACKGROUND_COLOR_RES() {
            return TemplateViewHolderDoubleCard.DEFAULT_BACKGROUND_COLOR_RES;
        }

        public final int getDEFAULT_TEXT_COLOR_RES() {
            return TemplateViewHolderDoubleCard.DEFAULT_TEXT_COLOR_RES;
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<DoubleCardCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new View[]{((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_double_card_tile_1), ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmp_double_card_tile_2)});
        for (int i = 0; i < 2; i++) {
            Object obj = arrayListArrayListOf.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "cardViews[i]");
            ((View) obj).setVisibility(CollectionsKt.getOrNull(((DoubleCardCardItem) cardViewItem.getCardItem()).getCards(), i) != null ? 0 : 8);
            DoubleCardCardItem.Card card = (DoubleCardCardItem.Card) CollectionsKt.getOrNull(((DoubleCardCardItem) cardViewItem.getCardItem()).getCards(), i);
            if (card != null) {
                Object obj2 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "cardViews[i]");
                setTitle((View) obj2, card.getTitle());
                Object obj3 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj3, "cardViews[i]");
                setUpA11y((View) obj3, card.getTitle());
                Object obj4 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj4, "cardViews[i]");
                loadImage((View) obj4, card.getImageDefinition());
                Object obj5 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj5, "cardViews[i]");
                setUpAction((View) obj5, card.getModuleCta());
                Object obj6 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj6, "cardViews[i]");
                setColors((View) obj6, card.getBackgroundColor(), card.getTextColor());
                ((View) arrayListArrayListOf.get(i)).setClipToOutline(true);
            }
        }
    }

    private final void setTitle(View view, Text text) {
        ((TextView) view.findViewById(R.id.item_double_card_title)).setText(text != null ? text.getText() : null);
    }

    private final void setUpAction(View view, CTA cta) {
        if (cta != null) {
            setupAction(view, cta, this.actionHandler);
        }
    }

    private final void setUpA11y(View view, Text text) {
        String text2 = null;
        String accessibilityText = text != null ? text.getAccessibilityText() : null;
        if (accessibilityText == null || StringsKt.isBlank(accessibilityText)) {
            String text3 = text != null ? text.getText() : null;
            if (text3 == null || StringsKt.isBlank(text3)) {
                text2 = "";
            } else if (text != null) {
                text2 = text.getText();
            }
        } else if (text != null) {
            text2 = text.getAccessibilityText();
        }
        AccessibilityUtil.addButtonSuffix(view, text2);
    }

    private final void loadImage(View view, ImageDefinition imageDefinition) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.item_double_card_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "this.item_double_card_image");
        ImageUtils.loadImage$default(context, lottieAnimationViewFindViewById, imageDefinition, Integer.valueOf(R.drawable.card_placeholder), (Drawable) null, (ImageCallback) null, false, 112, (Object) null);
    }

    private final void setColors(View view, String str, String str2) {
        int color;
        int color2;
        try {
            color = Color.parseColor("#" + str);
            color2 = Color.parseColor("#" + str2);
        } catch (IllegalArgumentException unused) {
            color = ContextCompat.getColor(view.getContext(), DEFAULT_BACKGROUND_COLOR_RES);
            color2 = ContextCompat.getColor(view.getContext(), DEFAULT_TEXT_COLOR_RES);
        }
        ((TextView) view.findViewById(R.id.item_double_card_title)).setBackgroundColor(color);
        ((TextView) view.findViewById(R.id.item_double_card_title)).setTextColor(color2);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        if (((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.item_double_card_image) == null || ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.item_double_card_image) == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.item_double_card_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "itemView.item_double_card_image");
        clearLottieAnimationOnViewRecycled(lottieAnimationView);
    }
}
