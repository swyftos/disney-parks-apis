package com.disney.cruise.disneycruise.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.feature.menu.model.MenuListItem;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: DiningMenuListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\u0014\u0010\u0019\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0018\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter$DiningMenuViewHolder;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter$OnDiningMenuListAdapterListener;", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter$OnDiningMenuListAdapterListener;)V", OnBoardMetricsAnalyticsConstants.MENUS, "", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListItem;", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getValue", "", "context", "Landroid/content/Context;", "type", "getItemCount", "updateMenus", "getMenuCategoryItemContentDescription", "menuCategory", "DiningMenuViewHolder", "OnDiningMenuListAdapterListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiningMenuListAdapter extends RecyclerView.Adapter<DiningMenuViewHolder> {
    private final OnDiningMenuListAdapterListener listener;
    private List<MenuListItem> menus;

    /* JADX INFO: compiled from: DiningMenuListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter$OnDiningMenuListAdapterListener;", "", "onItemListSelected", "", "menuListItem", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListItem;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnDiningMenuListAdapterListener {
        void onItemListSelected(MenuListItem menuListItem);
    }

    public DiningMenuListAdapter(OnDiningMenuListAdapterListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.menus = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DiningMenuViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_dining_menu_list, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new DiningMenuViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(DiningMenuViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AppCompatTextView menuTitle = holder.getMenuTitle();
        if (menuTitle != null) {
            menuTitle.setText(Utils.getMenuTitle(holder.itemView.getContext(), this.menus.get(position).getDisplayName()));
        }
        MenuListItem.Companion companion = MenuListItem.INSTANCE;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer accessibilityId = companion.getAccessibilityId(context, this.menus.get(position).getType(), this.menus.get(position).getDisplayName());
        if (accessibilityId != null) {
            holder.getMenuTitle().setId(accessibilityId.intValue());
        }
        AppCompatTextView menuTitle2 = holder.getMenuTitle();
        Context context2 = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        menuTitle2.setContentDescription(getMenuCategoryItemContentDescription(context2, this.menus.get(position).getDisplayName()));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.DiningMenuListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DiningMenuListAdapter.onBindViewHolder$lambda$1(this.f$0, position, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(DiningMenuListAdapter diningMenuListAdapter, int i, View view) {
        diningMenuListAdapter.listener.onItemListSelected(diningMenuListAdapter.menus.get(i));
    }

    private final String getValue(Context context, String type) {
        if (Intrinsics.areEqual(type, Constants.ADULT)) {
            String string = context.getString(R$string.view_menu_dinner_menu_tab_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!Intrinsics.areEqual(type, Constants.CHILD)) {
            return type;
        }
        String string2 = context.getString(R$string.view_menu_kid_menu_tab_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.menus.size();
    }

    public final void updateMenus(List<MenuListItem> menus) {
        Intrinsics.checkNotNullParameter(menus, "menus");
        this.menus = menus;
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: DiningMenuListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/DiningMenuListAdapter$DiningMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "menuTitle", "Landroidx/appcompat/widget/AppCompatTextView;", "getMenuTitle", "()Landroidx/appcompat/widget/AppCompatTextView;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DiningMenuViewHolder extends RecyclerView.ViewHolder {
        private final AppCompatTextView menuTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DiningMenuViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.menu_title_texview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.menuTitle = (AppCompatTextView) viewFindViewById;
        }

        public final AppCompatTextView getMenuTitle() {
            return this.menuTitle;
        }
    }

    private final String getMenuCategoryItemContentDescription(Context context, String menuCategory) {
        String string = context.getResources().getString(R$string.accessibility_menu_category_event, getValue(context, menuCategory));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
