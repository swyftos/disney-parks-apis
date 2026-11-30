package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.util.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ButtonAccessibilityAdapter implements a {
    private int buttonId;
    private String contentDescription;

    public ButtonAccessibilityAdapter(String str, int i) {
        this.contentDescription = str;
        this.buttonId = i;
    }

    public void onBindViewHolderAccessibility(RecyclerView.g0 g0Var, g gVar) {
        g0Var.itemView.setImportantForAccessibility(2);
        b.g(g0Var.itemView.findViewById(this.buttonId), this.contentDescription);
    }
}
