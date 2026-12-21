package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.MenuItemImage;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningMenuLegendDelegate implements Delegate<ViewHolder, MenuItemImage> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, MenuItemImage item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView iconTextView;
        private ImageView legendIcon;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_dining_menu_footer, viewGroup, false));
            this.legendIcon = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.legend_icon);
            this.iconTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.legend_icon_name);
        }

        public void bind(MenuItemImage menuItemImage) {
            String alt = menuItemImage.getAlt();
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.finder_details_menu_legend, alt, Integer.valueOf(menuItemImage.getLegendPosition()), Integer.valueOf(menuItemImage.getLegendCount())));
            this.legendIcon.setImageResource(menuItemImage.getMenuIconResource());
            this.iconTextView.setText(alt);
        }
    }
}
