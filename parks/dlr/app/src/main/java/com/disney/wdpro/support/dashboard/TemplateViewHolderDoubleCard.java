package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.r;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u000f\u001a\u00020\r*\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0016\u0010\u0012\u001a\u00020\r*\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0016\u0010\u0015\u001a\u00020\r*\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0016\u0010\u0016\u001a\u00020\r*\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J \u0010\u0019\u001a\u00020\r*\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderDoubleCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/DoubleCardCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "tmpDoubleCardTile1", "tmpDoubleCardTile2", "bind", "", "cardViewItem", "setTitle", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "setUpAction", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "setUpA11y", "loadImage", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setColors", "backgroundColorHex", "", "textColorHex", "clearLottieAnimationOnViewRecycled", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderDoubleCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2120:1\n257#2,2:2121\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderDoubleCard\n*L\n2032#1:2121,2\n*E\n"})
public final class TemplateViewHolderDoubleCard extends ViewHolder<CardViewItem<DoubleCardCardItem>> {
    public static final int CARDS_COUNT = 2;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final View tmpDoubleCardTile1;

    @NotNull
    private final View tmpDoubleCardTile2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int DEFAULT_BACKGROUND_COLOR_RES = h70.c.snowball_active_blue;
    private static final int DEFAULT_TEXT_COLOR_RES = h70.c.white;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderDoubleCard$Companion;", "", "<init>", "()V", "CARDS_COUNT", "", "DEFAULT_BACKGROUND_COLOR_RES", "getDEFAULT_BACKGROUND_COLOR_RES", "()I", "DEFAULT_TEXT_COLOR_RES", "getDEFAULT_TEXT_COLOR_RES", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDEFAULT_BACKGROUND_COLOR_RES() {
            return TemplateViewHolderDoubleCard.DEFAULT_BACKGROUND_COLOR_RES;
        }

        public final int getDEFAULT_TEXT_COLOR_RES() {
            return TemplateViewHolderDoubleCard.DEFAULT_TEXT_COLOR_RES;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderDoubleCard(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g.tmp_double_card_tile_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpDoubleCardTile1 = viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.tmp_double_card_tile_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmpDoubleCardTile2 = viewFindViewById2;
    }

    private final void loadImage(View view, ImageDefinition imageDefinition) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g.item_double_card_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        r.j(context, lottieAnimationViewFindViewById, imageDefinition, Integer.valueOf(h70.e.card_placeholder), null, null, false, 112, null);
    }

    private final void setColors(View view, String str, String str2) {
        int color;
        int color2;
        try {
            color = Color.parseColor("#" + str);
            color2 = Color.parseColor("#" + str2);
        } catch (IllegalArgumentException unused) {
            color = androidx.core.content.a.getColor(view.getContext(), DEFAULT_BACKGROUND_COLOR_RES);
            color2 = androidx.core.content.a.getColor(view.getContext(), DEFAULT_TEXT_COLOR_RES);
        }
        TextView textView = (TextView) view.findViewById(h70.g.item_double_card_title);
        if (textView != null) {
            textView.setBackgroundColor(color);
        }
        TextView textView2 = (TextView) view.findViewById(h70.g.item_double_card_title);
        if (textView2 != null) {
            textView2.setTextColor(color2);
        }
    }

    private final void setTitle(View view, Text text) {
        TextView textView = (TextView) view.findViewById(h70.g.item_double_card_title);
        if (textView != null) {
            textView.setText(text != null ? text.getText() : null);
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
        com.disney.wdpro.facility.flex.b.g(view, text2);
    }

    private final void setUpAction(View view, CTA cta) {
        if (cta != null) {
            setupAction(view, cta, this.actionHandler);
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<DoubleCardCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new View[]{this.tmpDoubleCardTile1, this.tmpDoubleCardTile2});
        for (int i = 0; i < 2; i++) {
            Object obj = arrayListArrayListOf.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((View) obj).setVisibility(CollectionsKt.getOrNull(((DoubleCardCardItem) cardViewItem.getCardItem()).getCards(), i) != null ? 0 : 8);
            DoubleCardCardItem.Card card = (DoubleCardCardItem.Card) CollectionsKt.getOrNull(((DoubleCardCardItem) cardViewItem.getCardItem()).getCards(), i);
            if (card != null) {
                Object obj2 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                setTitle((View) obj2, card.getTitle());
                Object obj3 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                setUpA11y((View) obj3, card.getTitle());
                Object obj4 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                loadImage((View) obj4, card.getImageDefinition());
                Object obj5 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                setUpAction((View) obj5, card.getModuleCta());
                Object obj6 = arrayListArrayListOf.get(i);
                Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                setColors((View) obj6, card.getBackgroundColor(), card.getTextColor());
                ((View) arrayListArrayListOf.get(i)).setClipToOutline(true);
            }
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void clearLottieAnimationOnViewRecycled() {
        super.clearLottieAnimationOnViewRecycled();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((RecyclerView.g0) this).itemView.findViewById(h70.g.item_double_card_image);
        if (lottieAnimationView != null) {
            clearLottieAnimationOnViewRecycled(lottieAnimationView);
        }
    }
}
