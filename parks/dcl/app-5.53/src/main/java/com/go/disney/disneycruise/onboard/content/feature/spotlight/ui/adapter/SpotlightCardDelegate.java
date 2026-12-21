package com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpotlightCardDelegate implements Delegate<ViewHolder, SpotlightItem> {
    private OnSpotlightCardClickListener listener;
    private int placeHolderImageIdForShip;

    public interface OnSpotlightCardClickListener {
        void onSpotlightCardClicked(SpotlightItem spotlightItem, int position);
    }

    public void setListener(OnSpotlightCardClickListener listener) {
        this.listener = listener;
    }

    public void setPlaceHolderImageIdForShip(int placeHolderImageIdForShip) {
        this.placeHolderImageIdForShip = placeHolderImageIdForShip;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, SpotlightItem spotlightItem) {
        holder.bind(spotlightItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView spotlightDescription;
        private final ImageView spotlightImage;
        private final TextView spotlightName;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_spotlight_card, parent, false));
            this.spotlightImage = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.spotlight_image);
            TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.spotlight_name);
            this.spotlightName = textView;
            this.spotlightDescription = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.spotlight_description);
            textView.setSingleLine(true);
            ((RecyclerView.ViewHolder) this).itemView.setTag(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(final SpotlightItem spotlightItem) {
            int i = SpotlightCardDelegate.this.placeHolderImageIdForShip != 0 ? SpotlightCardDelegate.this.placeHolderImageIdForShip : R$drawable.image_not_available_hero;
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).load(spotlightItem.getImageUrl()).centerCrop().placeholder(i).fallback(i).into(this.spotlightImage);
            this.spotlightName.setText(spotlightItem.getName());
            this.spotlightDescription.setText(spotlightItem.getDescription());
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(spotlightItem, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(SpotlightItem spotlightItem, View view) {
            if (SpotlightCardDelegate.this.listener != null) {
                SpotlightCardDelegate.this.listener.onSpotlightCardClicked(spotlightItem, getAdapterPosition());
            }
        }
    }
}
