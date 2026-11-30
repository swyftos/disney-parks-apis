package com.disney.wdpro.opp.dine.menu_list.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.menu_list.model.MenuItemModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuHeaderDelegateAdpater implements c<DiningHeaderMenuViewHolder, MenuItemModel> {

    public class DiningHeaderMenuViewHolder extends RecyclerView.g0 {
        private final TextView txtTitleMeal;

        DiningHeaderMenuViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.menu_card_layout_header, viewGroup, false));
            this.txtTitleMeal = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_title_meal);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public DiningHeaderMenuViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DiningHeaderMenuViewHolder(viewGroup);
    }

    public void onBindViewHolder(DiningHeaderMenuViewHolder diningHeaderMenuViewHolder, MenuItemModel menuItemModel) {
        diningHeaderMenuViewHolder.txtTitleMeal.setText(menuItemModel.getMenuType());
    }
}
