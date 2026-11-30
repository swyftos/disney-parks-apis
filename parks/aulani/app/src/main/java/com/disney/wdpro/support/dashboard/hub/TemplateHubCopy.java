package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubMainCopyCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.StringUtility;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateHubCopy.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateHubCopy;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubMainCopyCardItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateHubCopy extends ViewHolder<CardViewItem<HubMainCopyCardItem>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateHubCopy(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        TextViewCompat.setLineHeight((TextView) view.findViewById(R.id.hub_main_copy_title_view), view.getResources().getDimensionPixelSize(R.dimen.hub_title_line_height));
        TextViewCompat.setLineHeight((TextView) view.findViewById(R.id.hub_main_copy_text_view), view.getResources().getDimensionPixelSize(R.dimen.hub_copy_line_height));
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubMainCopyCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        HubMainCopyCardItem hubMainCopyCardItem = (HubMainCopyCardItem) cardViewItem.getCardItem();
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        TextView textView = (TextView) view.findViewById(R.id.hub_main_copy_title_view);
        Text header = hubMainCopyCardItem.getHeader();
        String text = header != null ? header.getText() : null;
        if (text == null) {
            text = "";
        }
        Text header2 = hubMainCopyCardItem.getHeader();
        StringUtility.linkifyHtmlToTextViewWithColor(textView, text, ViewUtil.computeEffectiveColor(context, header2 != null ? header2.getTextColorHex() : null, android.R.color.black));
        TextView textView2 = (TextView) view.findViewById(R.id.hub_main_copy_title_view);
        Text header3 = hubMainCopyCardItem.getHeader();
        AccessibilityUtil.setTextViewContentDescription(textView2, StringUtility.linkifyHtml(header3 != null ? header3.getAccessibilityText() : null));
        TextView textView3 = (TextView) view.findViewById(R.id.hub_main_copy_title_view);
        Intrinsics.checkNotNullExpressionValue(textView3, "hub_main_copy_title_view");
        TextView textView4 = textView3;
        Text header4 = hubMainCopyCardItem.getHeader();
        String text2 = header4 != null ? header4.getText() : null;
        boolean z = true;
        textView4.setVisibility(text2 == null || StringsKt.isBlank(text2) ? 8 : 0);
        TextView textView5 = (TextView) view.findViewById(R.id.hub_main_copy_text_view);
        Text copy = hubMainCopyCardItem.getCopy();
        String text3 = copy != null ? copy.getText() : null;
        String str = text3 != null ? text3 : "";
        Text copy2 = hubMainCopyCardItem.getCopy();
        StringUtility.linkifyHtmlToTextViewWithColor(textView5, str, ViewUtil.computeEffectiveColor(context, copy2 != null ? copy2.getTextColorHex() : null, android.R.color.black));
        TextView textView6 = (TextView) view.findViewById(R.id.hub_main_copy_text_view);
        Text copy3 = hubMainCopyCardItem.getCopy();
        AccessibilityUtil.setTextViewContentDescription(textView6, StringUtility.linkifyHtml(copy3 != null ? copy3.getAccessibilityText() : null));
        TextView textView7 = (TextView) view.findViewById(R.id.hub_main_copy_text_view);
        Intrinsics.checkNotNullExpressionValue(textView7, "hub_main_copy_text_view");
        TextView textView8 = textView7;
        Text copy4 = hubMainCopyCardItem.getCopy();
        String text4 = copy4 != null ? copy4.getText() : null;
        if (text4 != null && !StringsKt.isBlank(text4)) {
            z = false;
        }
        textView8.setVisibility(z ? 8 : 0);
        view.findViewById(R.id.content_wrapper).setBackgroundColor(ViewUtil.computeEffectiveColor(context, hubMainCopyCardItem.getBackgroundColor(), android.R.color.white));
    }
}
