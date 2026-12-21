package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BlankSpaceDelegate implements DelegateAdapter<ViewHolder, Dimension> {

    public static class Dimension implements RecyclerViewType {
        private int dimenRes;

        public Dimension(int dimenRes) {
            this.dimenRes = dimenRes;
        }

        public int getDimenRes() {
            return this.dimenRes;
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return ViewType.EMPTY_SPACE.ordinal();
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, Dimension dimension) {
        holder.bind(dimension);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_empty_space, parent, false));
        }

        public void bind(Dimension dimension) {
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenRes());
        }
    }
}
