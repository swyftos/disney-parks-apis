package com.go.disney.disneycruise.widget.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class EmptySpaceDelegate implements Delegate<ViewHolder, Dimension> {

    public enum Dimension {
        DIMEN_8dp(R.dimen.margin_small),
        DIMEN_16dp(R.dimen.margin_normal),
        DIMEN_24dp(R.dimen.margin_xlarge),
        DIMEN_32dp(R.dimen.margin_xxlarge),
        DIMEN_11dp(R.dimen.hub_attractions_notch_width);

        private final int dimenRes;

        Dimension(int i) {
            this.dimenRes = i;
        }

        public int getDimenRes() {
            return this.dimenRes;
        }
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, Dimension dimension) {
        viewHolder.bind(dimension);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_empty_space, viewGroup, false));
        }

        public void bind(Dimension dimension) {
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenRes());
        }
    }
}
