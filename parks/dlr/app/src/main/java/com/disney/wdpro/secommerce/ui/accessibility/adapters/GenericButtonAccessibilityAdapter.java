package com.disney.wdpro.secommerce.ui.accessibility.adapters;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.support.accessibility.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class GenericButtonAccessibilityAdapter implements a {
    private int buttonId;
    private String contentDescription;
    private String doubleTapToActivateAccessibilityString;

    public GenericButtonAccessibilityAdapter(String str, int i, @NotNull String str2) {
        this.contentDescription = str;
        this.buttonId = i;
        this.doubleTapToActivateAccessibilityString = str2;
    }

    public void onBindViewHolderAccessibility(RecyclerView.g0 g0Var, g gVar) {
        g0Var.itemView.setImportantForAccessibility(2);
        View viewFindViewById = g0Var.itemView.findViewById(this.buttonId);
        b.g(viewFindViewById, this.contentDescription);
        d dVar = new d(g0Var.itemView.getContext());
        dVar.m(viewFindViewById.getContentDescription().toString());
        dVar.m(this.doubleTapToActivateAccessibilityString);
        viewFindViewById.setContentDescription(dVar.toString());
    }
}
