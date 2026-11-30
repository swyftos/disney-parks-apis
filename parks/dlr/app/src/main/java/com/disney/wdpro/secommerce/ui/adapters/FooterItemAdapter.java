package com.disney.wdpro.secommerce.ui.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.ui.adapters.FooterItemAdapter.FooterItemViewHolder;
import com.disney.wdpro.secommerce.ui.model.TextItem;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class FooterItemAdapter<VH extends FooterItemViewHolder, T extends TextItem> implements c<VH, T> {
    private int layoutId;
    private int textViewId;

    public class FooterItemViewHolder extends f.a {
        private TextView textView;

        public FooterItemViewHolder(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
            super(viewGroup, i, onClickListener);
            this.textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(FooterItemAdapter.this.textViewId);
        }
    }

    public FooterItemAdapter(int i, int i2) {
        this.layoutId = i;
        this.textViewId = i2;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new FooterItemViewHolder(viewGroup, this.layoutId, null);
    }

    public void onBindViewHolder(VH vh, T t) {
        ((FooterItemViewHolder) vh).textView.setText(t.getText());
    }
}
