package com.disney.wdpro.apcommerce.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.PassAndGuestsInfoTextItem;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.AgeGroup;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PassAndGuestsInfoDelegateAdapter implements com.disney.wdpro.commons.adapter.c<APPassSelectionHeaderViewHolder, PassAndGuestsInfoTextItem> {
    private List<AgeGroup> ageGroups;
    private final PassesResourceManager passesResourceManager;

    public class APPassSelectionHeaderViewHolder extends RecyclerView.g0 {
        public LinearLayout ageGroupLayout;
        public Map<AgeGroup, TextView> ageGroupTextViewMap;
        public TextView allAssigned;
        public TextView passName;

        public APPassSelectionHeaderViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_pass_and_guest_assigned_info, viewGroup, false));
            this.ageGroupTextViewMap = q1.t();
            this.passName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_pass_name);
            this.ageGroupLayout = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.age_group_layout);
            this.allAssigned = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_all_assigned_info);
            for (AgeGroup ageGroup : PassAndGuestsInfoDelegateAdapter.this.ageGroups) {
                TextView textView = new TextView(viewGroup.getContext());
                i.n(textView, R.style.AnnualPass_TWDCFont_Light_B2_G);
                this.ageGroupLayout.addView(textView);
                this.ageGroupTextViewMap.put(ageGroup, textView);
            }
        }
    }

    public PassAndGuestsInfoDelegateAdapter(List<AgeGroup> list, PassesResourceManager passesResourceManager) {
        this.ageGroups = list;
        this.passesResourceManager = passesResourceManager;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public APPassSelectionHeaderViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new APPassSelectionHeaderViewHolder(viewGroup);
    }

    public void onBindViewHolder(APPassSelectionHeaderViewHolder aPPassSelectionHeaderViewHolder, PassAndGuestsInfoTextItem passAndGuestsInfoTextItem) {
        aPPassSelectionHeaderViewHolder.passName.setText(passAndGuestsInfoTextItem.getPassName());
        Iterator<AgeGroup> it = this.ageGroups.iterator();
        boolean z = true;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AgeGroup next = it.next();
            boolean zB = y.b(passAndGuestsInfoTextItem.getGuestsAssignedInfo().get(next));
            z = z && zB;
            aPPassSelectionHeaderViewHolder.ageGroupTextViewMap.get(next).setVisibility(zB ? 8 : 0);
            if (!zB) {
                TextView textView = aPPassSelectionHeaderViewHolder.ageGroupTextViewMap.get(next);
                Context context = textView.getContext();
                String strReplace = passAndGuestsInfoTextItem.getGuestsAssignedInfo().get(next).replace(context.getString(R.string.ticket_sales_cd_hyphen), context.getString(R.string.ticket_sales_cd_through));
                textView.setText(passAndGuestsInfoTextItem.getGuestsAssignedInfo().get(next));
                textView.setContentDescription(strReplace);
            }
        }
        if (z) {
            aPPassSelectionHeaderViewHolder.ageGroupLayout.setVisibility(8);
            aPPassSelectionHeaderViewHolder.allAssigned.setVisibility(0);
            aPPassSelectionHeaderViewHolder.allAssigned.setText(this.passesResourceManager.getSalesAssignGuests(PassesResourceConstants.SalesAssignGuestsConstants.ALL_PASSES_HAVE_BEEN_ASSIGNED));
        } else {
            aPPassSelectionHeaderViewHolder.ageGroupLayout.setVisibility(0);
            aPPassSelectionHeaderViewHolder.allAssigned.setVisibility(8);
        }
    }
}
