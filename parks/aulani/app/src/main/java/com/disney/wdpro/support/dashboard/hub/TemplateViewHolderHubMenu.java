package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubMenuCardItem;
import com.disney.wdpro.support.dashboard.HubMenuItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderHubMenu.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubMenu;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubMenuCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "dividerColorHex", "", "addMenuItem", "", "menuItem", "Lcom/disney/wdpro/support/dashboard/HubMenuItem;", "bind", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderHubMenu extends ViewHolder<CardViewItem<HubMenuCardItem>> {
    private final ActionHandler actionHandler;
    private final Context ctx;
    private String dividerColorHex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubMenu(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<HubMenuCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        this.dividerColorHex = ((HubMenuCardItem) cardViewItem.getCardItem()).getDividerColorHex();
        ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, ((HubMenuCardItem) cardViewItem.getCardItem()).getBackgroundColorHex(), R.color.window_background));
        ((LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.menuList)).removeAllViews();
        Iterator<T> it = ((HubMenuCardItem) cardViewItem.getCardItem()).getMenuItems().iterator();
        while (it.hasNext()) {
            addMenuItem((HubMenuItem) it.next());
        }
    }

    private final void addMenuItem(HubMenuItem menuItem) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext());
        int i = R.layout.hub_menu_item_dynamic;
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) view, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.hub_menu_icon);
        TextViewCompat.setLineHeight(textView, ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(R.dimen.dynamic_hub_menu_item_icon_line_height));
        textView.setText(menuItem.getIcon().getImageRef());
        textView.setTextColor(ViewUtil.computeEffectiveColor(this.ctx, menuItem.getIcon().getPlaceHolderPeptasiaColorHex(), R.color.hub_menu_text_color));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.hub_menu_content);
        TextViewCompat.setLineHeight(textView2, ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(R.dimen.dynamic_hub_menu_item_content_line_height));
        textView2.setText(menuItem.getModuleCta().getText().getText());
        textView2.setTextColor(ViewUtil.computeEffectiveColor(this.ctx, menuItem.getModuleCta().getText().getTextColorHex(), R.color.hub_menu_text_color));
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        int i2 = R.string.accessibility_dashboard_button;
        String accessibilityText = menuItem.getModuleCta().getText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = menuItem.getModuleCta().getText().getText();
        }
        viewInflate.setContentDescription(context.getString(i2, accessibilityText));
        viewInflate.findViewById(R.id.divider).setBackgroundColor(ViewUtil.computeEffectiveColor(this.ctx, this.dividerColorHex, R.color.hub_menu_line_separator_color));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "itemView");
        setupAction(viewInflate, menuItem.getModuleCta(), this.actionHandler);
        ((LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.menuList)).addView(viewInflate);
    }
}
