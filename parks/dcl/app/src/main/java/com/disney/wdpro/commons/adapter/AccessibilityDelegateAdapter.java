package com.disney.wdpro.commons.adapter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface AccessibilityDelegateAdapter<H extends RecyclerView.ViewHolder, T extends RecyclerViewType> {
    void onBindViewHolderAccessibility(H h, T t);
}
