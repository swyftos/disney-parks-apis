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

/* JADX INFO: loaded from: classes3.dex */
public class DiningMenuFootNoteDelegate implements Delegate<ViewHolder, DiningMenuFootNote> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DiningMenuFootNote diningMenuFootNote) {
        holder.bind(diningMenuFootNote);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView dinnerMenuFooter;
        private TextView roomServiceFootNote;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_dining_menu_footnote, parent, false));
            this.dinnerMenuFooter = (TextView) this.itemView.findViewById(R$id.dinner_menu_footer);
            this.roomServiceFootNote = (TextView) this.itemView.findViewById(R$id.room_service_footer);
        }

        public void bind(DiningMenuFootNote diningMenuFootNote) {
            this.roomServiceFootNote.setVisibility(diningMenuFootNote.getIsRoomService() ? 0 : 8);
            String string = diningMenuFootNote.getHasPrice() ? this.itemView.getContext().getString(R$string.menu_detail_footer_all_price_include) : "";
            this.dinnerMenuFooter.setText(this.itemView.getContext().getString(R$string.menu_detail_footer_consuming_detail) + string);
        }
    }
}
