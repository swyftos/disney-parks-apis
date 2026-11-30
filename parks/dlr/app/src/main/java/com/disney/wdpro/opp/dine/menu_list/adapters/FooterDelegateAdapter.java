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
public class FooterDelegateAdapter implements c<FooterMenuViewHolder, MenuItemModel> {

    public class FooterMenuViewHolder extends RecyclerView.g0 {
        TextView txtFooter;

        FooterMenuViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.menu_card_layout_footer, viewGroup, false));
            this.txtFooter = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_footer_legal_disclaimer);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public FooterMenuViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FooterMenuViewHolder(viewGroup);
    }

    public void onBindViewHolder(FooterMenuViewHolder footerMenuViewHolder, MenuItemModel menuItemModel) {
        footerMenuViewHolder.txtFooter.setText(menuItemModel.getMenuName());
    }
}
