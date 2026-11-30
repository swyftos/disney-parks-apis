package com.disney.wdpro.ticketcommerce.ui.adapters.accessibility;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.adapters.SelectableGuestDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;

/* JADX INFO: loaded from: classes28.dex */
public class SelectableGuestAccessibilityAdapter implements com.disney.wdpro.commons.adapter.a<SelectableGuestDelegateAdapter.SelectableGuestViewHolder, SelectableGuestItem> {
    private e<SelectableGuestItem> accessibilityProvider;

    public SelectableGuestAccessibilityAdapter(e<SelectableGuestItem> eVar) {
        this.accessibilityProvider = eVar;
    }

    public void onBindViewHolderAccessibility(SelectableGuestDelegateAdapter.SelectableGuestViewHolder selectableGuestViewHolder, SelectableGuestItem selectableGuestItem) {
        Context context = ((RecyclerView.g0) selectableGuestViewHolder).itemView.getContext();
        d dVarF = new d(context).f(selectableGuestItem.getFullName());
        if (selectableGuestItem.isLoggedInUser()) {
            dVarF.a(R.string.ticket_sales_selection_me_accessibility_suffix);
        }
        if (selectableGuestItem.getAge().equals("Ages 3-9")) {
            dVarF.m(context.getString(R.string.accessibility_ticket_sales_guest_3_to_9));
        } else {
            dVarF.m(context.getString(R.string.ticket_sales_guest_10_plus));
        }
        dVarF.k(R.string.accessibility_checkbox);
        dVarF.k(selectableGuestItem.isChecked() ? R.string.accessibility_checkbox_checked : R.string.accessibility_checkbox_unchecked);
        ((RecyclerView.g0) selectableGuestViewHolder).itemView.setContentDescription(dVarF.toString());
        b.u(context).m(((RecyclerView.g0) selectableGuestViewHolder).itemView, new f(this.accessibilityProvider, selectableGuestItem));
    }
}
