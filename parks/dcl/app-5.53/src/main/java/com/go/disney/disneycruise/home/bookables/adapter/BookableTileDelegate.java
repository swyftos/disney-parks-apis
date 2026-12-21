package com.go.disney.disneycruise.home.bookables.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BookableTileDelegate implements Delegate<ViewHolder, HomeScreenContent.Bookables.Section.Tile>, DelegateAdapter<ViewHolder, HomeScreenContent.Bookables.Section.Tile> {
    private OnBookableTileClickListener listener;

    public interface OnBookableTileClickListener {
        void onBookableTileClicked(HomeScreenContent.Bookables.Section.Tile tile, int i);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public void setListener(OnBookableTileClickListener onBookableTileClickListener) {
        this.listener = onBookableTileClickListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, HomeScreenContent.Bookables.Section.Tile tile) {
        viewHolder.bind(tile);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView bookableTileImage;
        private final TextView bookableTileText;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.bookable_tile_view_item, viewGroup, false));
            ImageView imageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.bookable_tile_image);
            this.bookableTileImage = imageView;
            imageView.setClipToOutline(true);
            this.bookableTileText = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.bookable_tile_text);
            ((RecyclerView.ViewHolder) this).itemView.setTag(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(final HomeScreenContent.Bookables.Section.Tile tile) {
            int i = R$drawable.image_not_available_hero;
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).load(tile.getMedia().getMediaPath()).centerCrop().placeholder(i).fallback(i).into(this.bookableTileImage);
            this.bookableTileText.setText(tile.getLabel());
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(tile, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(HomeScreenContent.Bookables.Section.Tile tile, View view) {
            if (BookableTileDelegate.this.listener != null) {
                BookableTileDelegate.this.listener.onBookableTileClicked(tile, getAdapterPosition());
            }
        }
    }
}
