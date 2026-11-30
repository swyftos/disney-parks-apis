package com.disney.wdpro.ticket_sales_managers.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.ticket_sales_managers.R;
import com.disney.wdpro.ticket_sales_managers.models.PartyMember;
import com.disney.wdpro.ticket_sales_managers.models.ViewTypeDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class PartyMemberDelegateAdapter implements ViewTypeDelegateAdapter<PartyMemberViewHolder, PartyMember> {
    private Drawable annualPassIcon;
    private Drawable themeParkIcon;

    public final class PartyMemberViewHolder extends RecyclerView.g0 {
        private CheckBox chooseToBuy;
        private View.OnClickListener clickListener;
        private final Context context;
        private ImageView entitlementType;
        private PartyMember partyMember;
        private TextView partyMemberName;

        private PartyMemberViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ticket_sales_party_member_list_item, viewGroup, false));
            this.context = viewGroup.getContext();
            this.partyMemberName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.entitlement_lable);
            this.entitlementType = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.entitlement_type);
            this.chooseToBuy = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.check_shouldbuy);
            this.clickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ticket_sales_managers.adapters.PartyMemberDelegateAdapter.PartyMemberViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ((RecyclerView.g0) PartyMemberViewHolder.this).itemView.setOnClickListener(null);
                    PartyMemberViewHolder.this.partyMember.changeStatus(!PartyMemberViewHolder.this.chooseToBuy.isChecked());
                }
            };
        }
    }

    private String getPartyMemberAllSetContentDescription(PartyMemberViewHolder partyMemberViewHolder, PartyMember partyMember) {
        StringBuilder sb = new StringBuilder();
        sb.append(partyMember.getEntitlement().getEntitlementType() == EntitlementType.ANNUAL_PASS ? partyMemberViewHolder.context.getString(R.string.ticket_sales_accessibility_pass_holder) : partyMemberViewHolder.context.getString(R.string.ticket_sales_accessibility_ticket_holder));
        sb.append(partyMemberViewHolder.context.getString(R.string.ticket_sales_comma));
        sb.append(partyMember.getEntitlement().getTicketAssignmentLabel());
        return sb.toString();
    }

    private String getPartyMemberSelectableContentDescription(PartyMemberViewHolder partyMemberViewHolder, PartyMember partyMember) {
        StringBuilder sb = new StringBuilder();
        sb.append(partyMemberViewHolder.chooseToBuy.isChecked() ? partyMemberViewHolder.context.getString(R.string.accessibility_checkbox_checked) : partyMemberViewHolder.context.getString(R.string.accessibility_checkbox_not_checked));
        sb.append(partyMemberViewHolder.context.getString(R.string.ticket_sales_comma));
        sb.append(partyMember.getEntitlement().getEntitlementType() == EntitlementType.ANNUAL_PASS ? partyMemberViewHolder.context.getString(R.string.ticket_sales_accessibility_pass_holder) : partyMemberViewHolder.context.getString(R.string.ticket_sales_accessibility_ticket_holder));
        sb.append(partyMemberViewHolder.context.getString(R.string.ticket_sales_comma));
        sb.append(partyMember.getEntitlement().getTicketAssignmentLabel());
        sb.append(partyMemberViewHolder.context.getString(R.string.ticket_sales_comma));
        sb.append(partyMemberViewHolder.context.getString(R.string.accessibility_checkbox));
        return sb.toString();
    }

    @Override // com.disney.wdpro.ticket_sales_managers.models.ViewTypeDelegateAdapter
    public void onBindViewHolder(PartyMemberViewHolder partyMemberViewHolder, PartyMember partyMember) {
        partyMemberViewHolder.partyMember = partyMember;
        partyMemberViewHolder.partyMemberName.setText(partyMember.getEntitlement().getTicketAssignmentLabel());
        partyMemberViewHolder.entitlementType.setImageDrawable(partyMember.getEntitlement().getEntitlementType() == EntitlementType.ANNUAL_PASS ? this.annualPassIcon : this.themeParkIcon);
        if (partyMember.getEntitlement().hasMaxPassEntitlement()) {
            partyMemberViewHolder.chooseToBuy.setVisibility(8);
            ((RecyclerView.g0) partyMemberViewHolder).itemView.setContentDescription(getPartyMemberAllSetContentDescription(partyMemberViewHolder, partyMember));
        } else {
            ((RecyclerView.g0) partyMemberViewHolder).itemView.setOnClickListener(partyMemberViewHolder.clickListener);
            partyMemberViewHolder.chooseToBuy.setVisibility(0);
            partyMemberViewHolder.chooseToBuy.setChecked(partyMember.getEntitlement().getEntitlementState() == TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE);
            ((RecyclerView.g0) partyMemberViewHolder).itemView.setContentDescription(getPartyMemberSelectableContentDescription(partyMemberViewHolder, partyMember));
        }
    }

    @Override // com.disney.wdpro.ticket_sales_managers.models.ViewTypeDelegateAdapter
    public PartyMemberViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        this.annualPassIcon = context.getResources().getDrawable(R.drawable.ts_dlr_annual_pass_icon, context.getTheme());
        this.themeParkIcon = context.getResources().getDrawable(R.drawable.icon_ticket_dark, context.getTheme());
        return new PartyMemberViewHolder(viewGroup);
    }
}
