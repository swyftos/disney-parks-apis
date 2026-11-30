package com.disney.wdpro.commons.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GenericDelegateAdapter<T extends RecyclerViewType> implements DelegateAdapter<GenericViewHolder, T> {
    private int layoutId;
    private View.OnClickListener onClickListener;

    public static class GenericViewHolder extends RecyclerView.ViewHolder {
        public GenericViewHolder(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            if (onClickListener != null) {
                this.itemView.setOnClickListener(onClickListener);
            }
        }
    }

    public GenericDelegateAdapter(int i) {
        this(i, null);
    }

    public GenericDelegateAdapter(int i, View.OnClickListener onClickListener) {
        this.layoutId = i;
        this.onClickListener = onClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(GenericViewHolder genericViewHolder, T t) {
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public GenericViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new GenericViewHolder(viewGroup, this.layoutId, this.onClickListener);
    }
}
