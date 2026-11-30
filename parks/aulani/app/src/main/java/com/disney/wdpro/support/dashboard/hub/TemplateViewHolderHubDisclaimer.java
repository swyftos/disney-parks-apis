package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubDisclaimerCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderHubDisclaimer.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubDisclaimer;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubDisclaimerCardItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderHubDisclaimer extends ViewHolder<CardViewItem<HubDisclaimerCardItem>> {
    private final Context ctx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubDisclaimer(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.ctx = view.getContext();
        TextViewCompat.setLineHeight((TextView) view.findViewById(R.id.multiline_text), view.getResources().getDimensionPixelSize(R.dimen.hub_disclaimer_line_height));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubDisclaimerCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        HubDisclaimerCardItem hubDisclaimerCardItem = (HubDisclaimerCardItem) cardViewItem.getCardItem();
        String colorHex = hubDisclaimerCardItem.getColorHex();
        if (colorHex != null) {
            ((TextView) view.findViewById(R.id.multiline_text)).setTextColor(ViewUtil.computeEffectiveColor(this.ctx, colorHex, R.color.black));
        }
        ((TextView) view.findViewById(R.id.multiline_text)).setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, hubDisclaimerCardItem.getBackgroundColorHex(), R.color.white));
        ((TextView) view.findViewById(R.id.multiline_text)).setText(hubDisclaimerCardItem.getMultilineText().getText());
        TextView textView = (TextView) view.findViewById(R.id.multiline_text);
        String accessibilityText = hubDisclaimerCardItem.getMultilineText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = hubDisclaimerCardItem.getMultilineText().getText();
        }
        AccessibilityUtil.setTextViewContentDescription(textView, accessibilityText);
    }
}
