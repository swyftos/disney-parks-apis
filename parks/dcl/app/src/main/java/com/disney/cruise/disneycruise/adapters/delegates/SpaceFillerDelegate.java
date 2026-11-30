package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.model.SpaceFillerModel;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;

/* JADX INFO: loaded from: classes3.dex */
public class SpaceFillerDelegate implements DelegateAdapter<ViewHolder, SpaceFillerModel> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, SpaceFillerModel spaceFillerDelegate) {
        holder.bind(spaceFillerDelegate.getSize());
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_empty_space, parent, false));
        }

        public void bind(int size) {
            this.itemView.getLayoutParams().height = size;
        }
    }
}
