package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.feature.menu.model.DiningMenuFootNote;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningMenuFootNoteDelegate implements Delegate<ViewHolder, DiningMenuFootNote> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, DiningMenuFootNote diningMenuFootNote) {
        holder.bind(diningMenuFootNote);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView dinnerMenuFooter;
        private TextView roomServiceFootNote;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_dining_menu_footnote, parent, false));
            this.dinnerMenuFooter = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.dinner_menu_footer);
            this.roomServiceFootNote = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.room_service_footer);
        }

        public void bind(DiningMenuFootNote diningMenuFootNote) {
            this.roomServiceFootNote.setVisibility(diningMenuFootNote.getIsRoomService() ? 0 : 8);
            String string = diningMenuFootNote.getHasPrice() ? ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.menu_detail_footer_all_price_include) : "";
            this.dinnerMenuFooter.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.menu_detail_footer_consuming_detail) + string);
        }
    }
}
