package com.disney.wdpro.apcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.model.HeaderImageItem;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import com.squareup.picasso.Picasso;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class HeaderImageDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ImageViewHolder, HeaderImageItem> {
    private final int headerImageView;

    public static class ImageViewHolder extends RecyclerView.g0 {
        private final ImageView imageView;

        public ImageViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.imageView = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.landingHeaderImage);
        }
    }

    public HeaderImageDelegateAdapter(int i) {
        this.headerImageView = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ImageViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ImageViewHolder(viewGroup, this.headerImageView);
    }

    public void onBindViewHolder(ImageViewHolder imageViewHolder, HeaderImageItem headerImageItem) {
        if (headerImageItem != null && !y.b(headerImageItem.getImageURL())) {
            Picasso.get().load(headerImageItem.getImageURL()).into(imageViewHolder.imageView);
        } else {
            imageViewHolder.imageView.setVisibility(8);
        }
    }
}
