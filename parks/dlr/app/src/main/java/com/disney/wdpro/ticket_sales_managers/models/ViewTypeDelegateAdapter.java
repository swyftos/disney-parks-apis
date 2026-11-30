package com.disney.wdpro.ticket_sales_managers.models;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface ViewTypeDelegateAdapter<VH extends RecyclerView.g0, T extends ViewType> {
    void onBindViewHolder(VH vh, T t);

    VH onCreateViewHolder(ViewGroup viewGroup);
}
