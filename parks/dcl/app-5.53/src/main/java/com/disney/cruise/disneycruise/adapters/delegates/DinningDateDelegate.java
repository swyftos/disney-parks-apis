package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.DiningRotationDateHeader;
import com.disney.cruise.disneycruise.views.MyPlansDateView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DinningDateDelegate implements DelegateAdapter<ViewHolder, DiningRotationDateHeader> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, DiningRotationDateHeader diningRotationDateHeader) {
        holder.bind(diningRotationDateHeader);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private MyPlansDateView dateView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.my_plans_date_item, parent, false));
            this.dateView = (MyPlansDateView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.date);
        }

        public void bind(final DiningRotationDateHeader dateHeader) {
            this.dateView.setDateInfo(dateHeader.getDate(), dateHeader.getDay());
        }
    }
}
