package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestWithAgeItem;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import com.disney.wdpro.support.util.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SelectablePassHolderAccessibilityAdapter implements a<SelectableGuestDelegateAdapter.SelectableGuestViewHolder, SelectableGuestItem> {
    private e<SelectableGuestItem> accessibilityProvider;

    public SelectablePassHolderAccessibilityAdapter(e<SelectableGuestItem> eVar) {
        this.accessibilityProvider = eVar;
    }

    public void onBindViewHolderAccessibility(SelectableGuestDelegateAdapter.SelectableGuestViewHolder selectableGuestViewHolder, SelectableGuestItem selectableGuestItem) {
        Context context = ((RecyclerView.g0) selectableGuestViewHolder).itemView.getContext();
        boolean zIsLoggedInUser = selectableGuestItem.getGuest().isLoggedInUser();
        d dVarF = new d(context).f(selectableGuestItem.getGuest().getFullName());
        if (zIsLoggedInUser) {
            dVarF.a(R.string.ap_guest_selection_me_accessibility_suffix);
        }
        boolean z = selectableGuestItem instanceof SelectableGuestWithAgeItem;
        if (z) {
            SelectableGuestWithAgeItem selectableGuestWithAgeItem = (SelectableGuestWithAgeItem) selectableGuestItem;
            if (selectableGuestWithAgeItem.getAge() != null) {
                int i = Integer.parseInt(selectableGuestWithAgeItem.getAge());
                if (i < 2) {
                    dVarF.f(context.getString(R.string.ap_sales_guest_infant));
                } else if (i >= 18) {
                    dVarF.f(context.getString(R.string.ap_sales_guest_18_plus));
                } else {
                    dVarF.f(context.getString(R.string.ap_sales_guest_age, selectableGuestWithAgeItem.getAge()));
                }
            }
        }
        if (selectableGuestItem.getProductInstanceName() != null) {
            dVarF.m(selectableGuestItem.getProductInstanceName());
        }
        if (!selectableGuestItem.isChecked() && selectableGuestItem.getEndDate() != null) {
            dVarF.m(context.getString(R.string.ap_renew_pass_expire_date_title, selectableGuestItem.getEndDate()));
        }
        if (selectableGuestItem.getValueApplied() != null) {
            dVarF.m(context.getString(R.string.ap_guest_selection_value_applied, selectableGuestItem.getValueApplied()));
        }
        dVarF.k(selectableGuestItem.isChecked() ? R.string.accessibility_checkbox_checked : R.string.accessibility_checkbox_unchecked);
        ((RecyclerView.g0) selectableGuestViewHolder).itemView.setContentDescription(dVarF.toString());
        if (selectableGuestItem.isEnabled()) {
            b.r(context).j(((RecyclerView.g0) selectableGuestViewHolder).itemView, new f(this.accessibilityProvider, selectableGuestItem));
        }
        if (selectableGuestItem.shouldShowChangePass()) {
            d dVar = new d(context);
            if (zIsLoggedInUser) {
                dVar.a(R.string.change_pass_logged_user_accessibility_name);
            } else {
                dVar.f(context.getString(R.string.change_pass_guest_accessibility_name, selectableGuestItem.getGuest().getFullName()));
            }
            b.g(selectableGuestViewHolder.changePass, dVar.toString());
        }
        if (z && ((SelectableGuestWithAgeItem) selectableGuestItem).shouldShowUpdateAge()) {
            d dVar2 = new d(context);
            dVar2.f(context.getString(R.string.update_age_guest_accessibility_name, selectableGuestItem.getGuest().getFullName()));
            b.g(selectableGuestViewHolder.updateAgeCTA, dVar2.toString());
        }
    }
}
