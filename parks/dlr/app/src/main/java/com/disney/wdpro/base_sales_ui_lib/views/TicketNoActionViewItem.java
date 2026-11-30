package com.disney.wdpro.base_sales_ui_lib.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketAssignModel;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketNoActionViewItem extends TicketAssignViewItem {
    private final Context context;
    private final ImageView ticketAssignIcon;
    private final TicketAssignModel ticketAssignModel;
    private final TicketAssignViewItem.TicketAssignViewItemActions ticketAssignViewItemActions;
    private final TextView ticketTitleForAssignment;

    public TicketNoActionViewItem(Context context, AttributeSet attributeSet, TicketSalesConfigManager ticketSalesConfigManager, TicketAssignModel ticketAssignModel, TicketAssignViewItem.TicketAssignViewItemActions ticketAssignViewItemActions) {
        super(context, attributeSet, ticketSalesConfigManager);
        this.context = context;
        this.ticketAssignModel = ticketAssignModel;
        this.ticketAssignViewItemActions = ticketAssignViewItemActions;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_no_action_assign_ticket_item, (ViewGroup) this, true);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ticket_title_for_assignment);
        this.ticketTitleForAssignment = textView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.addRule(13, -1);
        textView.setLayoutParams(layoutParams);
        this.ticketAssignIcon = (ImageView) viewInflate.findViewById(R.id.ticket_assign_icon);
        populate();
        buildContentDescription();
    }

    private void buildContentDescription() {
        setContentDescription(getResources().getString(R.string.ticket_sales_no_action_view_content_description, EntitlementType.ANNUAL_PASS.equals(this.ticketAssignModel.getTicketUpgradeEntitlement().getEntitlementType()) ? getResources().getString(R.string.ticket_sales_accessibility_pass_holder) : getResources().getString(R.string.ticket_sales_accessibility_ticket_holder), this.ticketAssignModel.getTicketUpgradeEntitlement().getTicketAssignmentLabel()));
    }

    private void setEntitlementIcon(int i) {
        this.ticketAssignIcon.setImageDrawable(getResources().getDrawable(i, this.context.getTheme()));
        this.ticketTitleForAssignment.setTextAppearance(R.style.TWDCFont_Light_B2_D);
    }

    public void populate() {
        String ticketAssignmentLabel = this.ticketAssignModel.getTicketUpgradeEntitlement().getTicketAssignmentLabel();
        this.ticketTitleForAssignment.setText(ticketAssignmentLabel);
        this.ticketAssignModel.getUserDataContainer().getPersonName().setGuestName(ticketAssignmentLabel);
        if (EntitlementType.ANNUAL_PASS.equals(this.ticketAssignModel.getTicketUpgradeEntitlement().getEntitlementType())) {
            setEntitlementIcon(R.drawable.ts_dlr_annual_pass_icon);
        } else {
            setEntitlementIcon(R.drawable.icon_ticket_dark);
        }
        this.ticketAssignViewItemActions.onNameAdded(this.ticketAssignModel);
    }
}
