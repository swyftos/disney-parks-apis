package com.disney.wdpro.secommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SingleCTADelegateAdapter<T extends g> implements com.disney.wdpro.commons.adapter.c<SingleCTAViewHolder, T> {
    private String label;
    private int layoutId;
    private View.OnClickListener onClickListener;
    private int textViewId;

    public static class SingleCTAViewHolder extends RecyclerView.g0 {
        public SingleCTAViewHolder(ViewGroup viewGroup, int i, int i2, String str, View.OnClickListener onClickListener) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            if (onClickListener != null) {
                ((RecyclerView.g0) this).itemView.setOnClickListener(onClickListener);
            }
            if (i2 == 0 || y.b(str)) {
                return;
            }
            ((TextView) ((RecyclerView.g0) this).itemView.findViewById(i2)).setText(str);
        }
    }

    public SingleCTADelegateAdapter(int i, int i2, String str) {
        this(i, i2, str, null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public SingleCTADelegateAdapter(int i, int i2, String str, View.OnClickListener onClickListener) {
        this.layoutId = i;
        this.textViewId = i2;
        this.label = str;
        this.onClickListener = onClickListener;
    }

    public void onBindViewHolder(SingleCTAViewHolder singleCTAViewHolder, T t) {
    }

    public SingleCTAViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SingleCTAViewHolder(viewGroup, this.layoutId, this.textViewId, this.label, this.onClickListener);
    }
}
