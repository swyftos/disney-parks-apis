package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class NoMarginDividingLineDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NoMarginDividingLineViewHolder, NoMarginDivideLineItem> {

    public class NoMarginDividingLineViewHolder extends RecyclerView.g0 {
        public NoMarginDividingLineViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dividing_line_no_margin, viewGroup, false));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(NoMarginDividingLineViewHolder noMarginDividingLineViewHolder, NoMarginDivideLineItem noMarginDivideLineItem) {
    }

    public NoMarginDividingLineViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new NoMarginDividingLineViewHolder(viewGroup);
    }
}
