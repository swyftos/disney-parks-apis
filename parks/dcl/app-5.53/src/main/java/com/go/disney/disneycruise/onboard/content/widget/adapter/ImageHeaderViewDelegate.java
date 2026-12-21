package com.go.disney.disneycruise.onboard.content.widget.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.widget.vo.ImageHeaderItem;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ImageHeaderViewDelegate implements Delegate<ViewHolder, ImageHeaderItem> {
    private final ShipImageUtils shipImageUtils;

    public ImageHeaderViewDelegate(ShipImageUtils shipImageUtils) {
        this.shipImageUtils = shipImageUtils;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ImageHeaderItem imageHeaderItem) {
        holder.bind(imageHeaderItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private ImageView headerImageView;
        private View iconView;
        private TextView titleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_image_header, parent, false));
            this.headerImageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.headerImageView);
            this.titleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.headerTitleTextView);
            this.iconView = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.headerIconView);
        }

        public void bind(ImageHeaderItem imageHeaderItem) {
            Picasso.get().load(imageHeaderItem.getImageUrl()).placeholder(ImageHeaderViewDelegate.this.shipImageUtils.getPlaceHolderImageIdForShip()).into(this.headerImageView);
            this.titleTextView.setText(imageHeaderItem.getTitle());
            this.iconView.setVisibility(imageHeaderItem.isIconVisible() ? 0 : 8);
        }
    }
}
