package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderImageItem;
import com.google.common.base.y;
import com.squareup.picasso.Picasso;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class HeaderImageDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ImageViewHolder, HeaderImageItem> {

    public static class ImageViewHolder extends RecyclerView.g0 {
        private Context context;
        private ImageView imageView;

        public ImageViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ticket_commerce_image_header, viewGroup, false));
            this.imageView = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.ticket_sales_header_image);
            this.context = viewGroup.getContext();
        }

        public Drawable getPlaceHolderDrawable(int i) {
            return this.context.getDrawable(i);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ImageViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ImageViewHolder(viewGroup);
    }

    public void onBindViewHolder(ImageViewHolder imageViewHolder, HeaderImageItem headerImageItem) {
        if (headerImageItem != null && !y.b(headerImageItem.getImageURL())) {
            Picasso.get().load(headerImageItem.getImageURL()).into(imageViewHolder.imageView);
        } else {
            imageViewHolder.imageView.setBackground(imageViewHolder.getPlaceHolderDrawable(headerImageItem.getPlaceHolderResource()));
        }
    }
}
