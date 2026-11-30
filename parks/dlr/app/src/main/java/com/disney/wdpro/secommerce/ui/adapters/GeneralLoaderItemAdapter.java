package com.disney.wdpro.secommerce.ui.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.ui.adapters.GeneralLoaderItemAdapter.GeneralLoaderItemViewHolder;
import com.disney.wdpro.secommerce.ui.model.GeneralLoaderItem;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class GeneralLoaderItemAdapter<VH extends GeneralLoaderItemViewHolder, T extends GeneralLoaderItem> implements c<VH, T> {
    private int imageViewId;
    private int layoutId;
    private int textViewId;

    public class GeneralLoaderItemViewHolder extends f.a {
        ImageView imageView;
        TextView textView;

        public GeneralLoaderItemViewHolder(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
            super(viewGroup, i, onClickListener);
            this.imageView = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(GeneralLoaderItemAdapter.this.imageViewId);
            this.textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(GeneralLoaderItemAdapter.this.textViewId);
        }
    }

    public GeneralLoaderItemAdapter(int i, int i2) {
        this.layoutId = i;
        this.textViewId = i2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new GeneralLoaderItemViewHolder(viewGroup, this.layoutId, null);
    }

    public void onBindViewHolder(VH vh, T t) {
        ImageView imageView = vh.imageView;
        if (imageView != null) {
            imageView.setImageResource(t.getImageSrc());
        }
        TextView textView = vh.textView;
        if (textView != null) {
            textView.setText(t.getText());
        }
    }

    public GeneralLoaderItemAdapter(int i, int i2, int i3) {
        this.layoutId = i;
        this.textViewId = i2;
        this.imageViewId = i3;
    }
}
