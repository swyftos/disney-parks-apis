package com.disney.wdpro.support.dashboard;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderMultilineText;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/MultilineTextCardItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderMultilineText extends ViewHolder<CardViewItem<MultilineTextCardItem>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderMultilineText(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<MultilineTextCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        MultilineTextCardItem multilineTextCardItem = (MultilineTextCardItem) cardViewItem.getCardItem();
        ((TextView) view.findViewById(R.id.multiline_text)).setText(multilineTextCardItem.getMultilineText().getText());
        TextView textView = (TextView) view.findViewById(R.id.multiline_text);
        String accessibilityText = multilineTextCardItem.getMultilineText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = multilineTextCardItem.getMultilineText().getText();
        }
        AccessibilityUtil.setTextViewContentDescription(textView, accessibilityText);
    }
}
