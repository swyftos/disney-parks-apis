package com.disney.wdpro.support.recyclerview;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.AccessibilityDelegateAdapter;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AccessibilityDelegateDecorator extends DelegateAdapterDecorator {
    private final AccessibilityDelegateAdapter accessibilityDelegateAdapter;

    public AccessibilityDelegateDecorator(DelegateAdapter delegateAdapter, AccessibilityDelegateAdapter accessibilityDelegateAdapter) {
        super(delegateAdapter);
        this.accessibilityDelegateAdapter = accessibilityDelegateAdapter;
    }

    @Override // com.disney.wdpro.support.recyclerview.DelegateAdapterDecorator
    public void onBindViewHolder(final RecyclerView.ViewHolder holder, final RecyclerViewType item) {
        super.onBindViewHolder(holder, item);
        this.accessibilityDelegateAdapter.onBindViewHolderAccessibility(holder, item);
    }
}
