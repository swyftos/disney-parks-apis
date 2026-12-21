package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DynamicSpaceDelegate implements Delegate<ViewHolder, Dimension> {

    public static class Dimension implements RecyclerViewType {
        private int dimenHeight;
        private String dimenType;
        private int dimenWidth;

        public int getViewType() {
            return 0;
        }

        public Dimension(String type, int width, int height) {
            this.dimenType = type;
            this.dimenWidth = width;
            this.dimenHeight = height;
        }

        public String getDimenType() {
            return this.dimenType;
        }

        public int getDimenWidth() {
            return this.dimenWidth;
        }

        public int getDimenHeight() {
            return this.dimenHeight;
        }
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Dimension dimension) {
        holder.bind(dimension);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.dynamic_space, parent, false));
        }

        public void bind(Dimension dimension) {
            String dimenType = dimension.getDimenType();
            dimenType.getClass();
            if (dimenType.equals(Constants.HEIGHT)) {
                ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenHeight());
            } else if (dimenType.equals(Constants.WIDTH)) {
                ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().width = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenWidth());
            } else {
                ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().width = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenWidth());
                ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenHeight());
            }
        }
    }
}
