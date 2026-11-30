package com.disney.wdpro.support.dashboard.hub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubMenuCardItem;
import com.disney.wdpro.support.dashboard.HubMenuItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import h70.c;
import h70.d;
import h70.g;
import h70.i;
import h70.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubMenu;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubMenuCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "dividerColorHex", "", "menuList", "Landroid/widget/LinearLayout;", "bind", "", "cardViewItem", "addMenuItem", "menuItem", "Lcom/disney/wdpro/support/dashboard/HubMenuItem;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHubMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHubMenu.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1869#2,2:67\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderHubMenu.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubMenu\n*L\n36#1:67,2\n*E\n"})
public final class TemplateViewHolderHubMenu extends ViewHolder<CardViewItem<HubMenuCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;
    private final Context ctx;

    @Nullable
    private String dividerColorHex;

    @NotNull
    private final LinearLayout menuList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubMenu(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
        View viewFindViewById = view.findViewById(g.menuList);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.menuList = (LinearLayout) viewFindViewById;
    }

    private final void addMenuItem(HubMenuItem menuItem) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext());
        int i = i.hub_menu_item_dynamic;
        View view = ((RecyclerView.g0) this).itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) view, false);
        TextView textView = (TextView) viewInflate.findViewById(g.hub_menu_icon);
        androidx.core.widget.i.k(textView, ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(d.dynamic_hub_menu_item_icon_line_height));
        textView.setText(menuItem.getIcon().getImageRef());
        textView.setTextColor(e0.b(this.ctx, menuItem.getIcon().getPlaceHolderPeptasiaColorHex(), c.hub_menu_text_color));
        TextView textView2 = (TextView) viewInflate.findViewById(g.hub_menu_content);
        androidx.core.widget.i.k(textView2, ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(d.dynamic_hub_menu_item_content_line_height));
        textView2.setText(menuItem.getModuleCta().getText().getText());
        textView2.setTextColor(e0.b(this.ctx, menuItem.getModuleCta().getText().getTextColorHex(), c.hub_menu_text_color));
        String string = viewInflate.getContext().getString(l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String accessibilityText = menuItem.getModuleCta().getText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = menuItem.getModuleCta().getText().getText();
        }
        viewInflate.setContentDescription(m.e(string, new Object[]{accessibilityText}));
        viewInflate.findViewById(g.divider).setBackgroundColor(e0.b(this.ctx, this.dividerColorHex, c.hub_menu_line_separator_color));
        Intrinsics.checkNotNull(viewInflate);
        setupAction(viewInflate, menuItem.getModuleCta(), this.actionHandler);
        this.menuList.addView(viewInflate);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubMenuCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        this.dividerColorHex = ((HubMenuCardItem) cardViewItem.getCardItem()).getDividerColorHex();
        ((RecyclerView.g0) this).itemView.setBackgroundColor(e0.b(this.ctx, ((HubMenuCardItem) cardViewItem.getCardItem()).getBackgroundColorHex(), c.window_background));
        this.menuList.removeAllViews();
        Iterator<T> it = ((HubMenuCardItem) cardViewItem.getCardItem()).getMenuItems().iterator();
        while (it.hasNext()) {
            addMenuItem((HubMenuItem) it.next());
        }
    }
}
