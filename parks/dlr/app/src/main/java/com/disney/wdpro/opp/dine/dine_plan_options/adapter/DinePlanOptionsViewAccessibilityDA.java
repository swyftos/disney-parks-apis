package com.disney.wdpro.opp.dine.dine_plan_options.adapter;

import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.DinePlanOptionsEntitlementRecyclerModel;
import com.disney.wdpro.support.accessibility.d;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class DinePlanOptionsViewAccessibilityDA implements a<DinePlanOptionsViewDA.DinePlanEntitlementViewHolder, DinePlanOptionsEntitlementRecyclerModel> {
    public void onBindViewHolderAccessibility(DinePlanOptionsViewDA.DinePlanEntitlementViewHolder dinePlanEntitlementViewHolder, DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel) {
        RadioGroup radioGroup = dinePlanEntitlementViewHolder.getRadioGroup();
        int childCount = radioGroup.getChildCount();
        int i = 0;
        while (i < childCount) {
            RadioButton radioButton = (RadioButton) radioGroup.getChildAt(i);
            i++;
            radioButton.setContentDescription(new d(radioButton.getContext()).m(radioButton.getText().toString()).m(String.valueOf(i)).a(R.string.opp_dine_accessibility_of).f(String.valueOf(childCount)).p());
        }
    }
}
