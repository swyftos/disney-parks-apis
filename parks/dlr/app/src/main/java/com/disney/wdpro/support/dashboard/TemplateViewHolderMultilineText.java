package com.disney.wdpro.support.dashboard;

import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultilineText;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/MultilineTextCardItem;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "multilineText", "Landroid/widget/TextView;", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderMultilineText extends ViewHolder<CardViewItem<MultilineTextCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final TextView multilineText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderMultilineText(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        View viewFindViewById = view.findViewById(h70.g.multiline_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.multilineText = (TextView) viewFindViewById;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<MultilineTextCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        MultilineTextCardItem multilineTextCardItem = (MultilineTextCardItem) cardViewItem.getCardItem();
        this.multilineText.setText(multilineTextCardItem.getMultilineText().getText());
        TextView textView = this.multilineText;
        String accessibilityText = multilineTextCardItem.getMultilineText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = multilineTextCardItem.getMultilineText().getText();
        }
        com.disney.wdpro.facility.flex.b.C(textView, accessibilityText);
    }
}
