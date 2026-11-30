package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.ExtendedDetail;
import com.disney.wdpro.ticketcommerce.util.DescriptionUtil;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ExtendedDetailAdapter extends RecyclerView.h<ExtendedDetailViewHolder> {
    private final List<ExtendedDetail> detailList;

    public static class ExtendedDetailViewHolder extends RecyclerView.g0 {
        public TextView descriptionTextView;
        public ImageView icon;

        public ExtendedDetailViewHolder(View view) {
            super(view);
            this.descriptionTextView = (TextView) view.findViewById(R.id.text_view_description);
            this.icon = (ImageView) view.findViewById(R.id.image_view_icon);
        }
    }

    public ExtendedDetailAdapter(List<ExtendedDetail> list) {
        this.detailList = list;
    }

    public int getItemCount() {
        return this.detailList.size();
    }

    public void onBindViewHolder(ExtendedDetailViewHolder extendedDetailViewHolder, int i) {
        ExtendedDetail extendedDetail = this.detailList.get(i);
        extendedDetailViewHolder.descriptionTextView.setText(DescriptionUtil.createBoldSpannableString(extendedDetail.getDetail(), extendedDetail.getStartBoldPosition(), extendedDetail.getEndBoldPosition()));
        extendedDetailViewHolder.icon.setImageResource(extendedDetail.getIcon());
    }

    public ExtendedDetailViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ExtendedDetailViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_detail, viewGroup, false));
    }
}
