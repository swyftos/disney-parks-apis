package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.i;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubDisclaimerCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import h70.c;
import h70.d;
import h70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubDisclaimer;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubDisclaimerCardItem;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "multilineText", "Landroid/widget/TextView;", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderHubDisclaimer extends ViewHolder<CardViewItem<HubDisclaimerCardItem>> {
    public static final int $stable = 8;
    private final Context ctx;

    @NotNull
    private final TextView multilineText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubDisclaimer(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.ctx = view.getContext();
        View viewFindViewById = view.findViewById(g.multiline_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.multilineText = textView;
        i.k(textView, view.getResources().getDimensionPixelSize(d.hub_disclaimer_line_height));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubDisclaimerCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubDisclaimerCardItem hubDisclaimerCardItem = (HubDisclaimerCardItem) cardViewItem.getCardItem();
        String colorHex = hubDisclaimerCardItem.getColorHex();
        if (colorHex != null) {
            this.multilineText.setTextColor(e0.b(this.ctx, colorHex, c.black));
        }
        this.multilineText.setBackgroundColor(e0.b(this.ctx, hubDisclaimerCardItem.getBackgroundColorHex(), c.white));
        this.multilineText.setText(hubDisclaimerCardItem.getMultilineText().getText());
        TextView textView = this.multilineText;
        String accessibilityText = hubDisclaimerCardItem.getMultilineText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = hubDisclaimerCardItem.getMultilineText().getText();
        }
        b.C(textView, accessibilityText);
    }
}
