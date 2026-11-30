package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes5.dex */
public class DynamicSpaceDelegate implements Delegate<ViewHolder, Dimension> {

    public static class Dimension implements RecyclerViewType {
        private int dimenHeight;
        private String dimenType;
        private int dimenWidth;

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        /* JADX INFO: renamed from: getViewType */
        public int getRecyclerViewType() {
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
            if (dimenType.equals("height")) {
                this.itemView.getLayoutParams().height = this.itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenHeight());
            } else if (dimenType.equals("width")) {
                this.itemView.getLayoutParams().width = this.itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenWidth());
            } else {
                this.itemView.getLayoutParams().width = this.itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenWidth());
                this.itemView.getLayoutParams().height = this.itemView.getContext().getResources().getDimensionPixelSize(dimension.getDimenHeight());
            }
        }
    }
}
